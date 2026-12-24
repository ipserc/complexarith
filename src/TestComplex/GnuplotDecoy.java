package TestComplex;

import java.io.File;
import java.io.PrintWriter;
import java.lang.reflect.Field;

import com.ipserc.arith.plot.SimpleGnuplot;

/**
 * Support for the plotting audits: points {@link SimpleGnuplot}'s cached executable at a tiny
 * script (.bat on Windows, .sh elsewhere) that copies stdin -- the generated gnuplot script -- to a
 * file, so the audit can inspect it without opening any window.
 */
final class GnuplotDecoy {

	static final boolean WINDOWS = System.getProperty("os.name", "").startsWith("Windows");

	/** The line SimpleGnuplot emits when no terminal was requested: empty outside Windows. */
	static final String DEFAULT_TERMINAL_LINE = WINDOWS ? "set terminal windows\n" : "\n";

	private GnuplotDecoy() {
	}

	/** Installs the decoy and returns the file it writes to (absent until the first plot). */
	static File install() throws Exception {
		File captured = File.createTempFile("gnuplot_script", ".txt");
		captured.delete();
		captured.deleteOnExit();
		File decoy = File.createTempFile("gnuplot_decoy", WINDOWS ? ".bat" : ".sh");
		decoy.deleteOnExit();
		try (PrintWriter w = new PrintWriter(decoy)) {
			if (WINDOWS) {
				w.println("@echo off");
				w.println("C:\\Windows\\System32\\findstr.exe \"^\" > \"" + captured.getAbsolutePath() + "\"");
			} else {
				w.print("#!/bin/sh\ncat > '" + captured.getAbsolutePath() + "'\n");
			}
		}
		if (!WINDOWS && !decoy.setExecutable(true)) {
			throw new IllegalStateException("Cannot make the gnuplot decoy executable: " + decoy);
		}
		Field f = SimpleGnuplot.class.getDeclaredField("cachedExe");
		f.setAccessible(true);
		f.set(null, decoy.getAbsolutePath());
		return captured;
	}

	/** Whether the default terminal of this platform is what {@code script} asks for. */
	static boolean hasDefaultTerminal(String script) {
		return WINDOWS ? script.contains("set terminal windows") : !script.contains("set terminal");
	}
}
