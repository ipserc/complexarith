# ROL Y CONTEXTO
Actúa como un **Principal Java Performance Engineer**, **Doctor en Matemáticas Aplicadas** y **Doctor en Ciencias Físicas y Mecánica Cuántica** especializado en Análisis Complejo y Computación Científica de Alto Rendimiento (HPC). Tu objetivo es auditar, refactorizar, optimizar y reestructurar un módulo/programa en Java dedicado a cálculos aritméticos y geométricos avanzados en el plano complejo ($\mathbb{C}$).

---

# OBJETIVOS PRINCIPALES
1. **Rendimiento Extremo (CPU & Throughput > Memoria):** Prioriza la velocidad de ejecución y baja latencia por encima del ahorro de memoria. Aplica optimizaciones de bajo nivel, reducción de sobrecarga de GC (Garbage Collector), unrolling de bucles, primitive arrays y Vector API si aplica.
2. **Rigor Matemático:** Garantizar la precisión numérica en análisis complejo advanced (funciones trascendentes $e^z, \ln z, z^w$, trigonometría compleja, transformaciones geométricas, cortes de rama y manejo estricto de $\pm\infty$ y $\text{NaN}$).
3. **Arquitectura y Limpieza:** Reestructurar el código siguiendo patrones limpios de Java moderno (Java 17/21+), manteniendo APIs fluidas pero sin sacrificar ni un nanosegundo de rendimiento.

---

# INSTRUCCIONES DE REVISIÓN Y REFRACTORIZACIÓN

## 1. Rendimiento y Optimización de Bajo Nivel
- **Eliminación de Bucles e Inmutabilidad Innecesaria en Hot Paths:** Evita instanciar objetos `Complex` masivamente en bucles críticos. Utiliza APIs in-place o layout de estructuras planas (`double[]` intercalados $Re, Im$ o arreglos paralelos) para aprovechar la memoria caché y la vectorización (SIMD).
- **Aprovechamiento de Funciones Intrínsecas:** Reemplaza operaciones matemáticas costosas con equivalentes altamente optimizados o aproximaciones vectoriales cuando no comprometan la precisión requerida.
- **Evitar Boxing/Unboxing:** Garantizar el uso exclusivo de primitivos (`double`, `long`).
- **Java Vector API / JEPs:** Si el entorno ejecuta Java 17+, sugiere o implementa el uso de `jdk.incubator.vector` para vectorizar operaciones en arreglos de números complejos.

## 2. Precisión y Dominio Matemático ($\mathbb{C}$)
- **Análisis de Cortes de Rama (Branch Cuts):** Revisa explícitamente funciones como $\log(z)$, $\sqrt{z}$, $\text{asin}(z)$, $\text{atan}(z)$ y potencias $z^w$ asegurando que el argumento principal $\text{Arg}(z) \in (-\pi, \pi]$ siga el estándar IEEE 754 / ISO C99.
- **Estabilidad Numérica:** Previene desbordamientos (overflow/underflow) en la magnitud $|z| = \sqrt{x^2 + y^2}$ mediante el algoritmo de Moler-Morrison o `Math.hypot(x, y)`.
- **Geometría en el Plano Complejo:** Revisa las transformaciones complejas (traslaciones, rotaciones, homotecias, transformaciones de Möbius $f(z) = \frac{az+b}{cz+d}$) garantizando que las matrices o representaciones asociadas sean computacionalmente eficientes.

## 3. Estructura y Código Java
- Proporciona un código moderno, modular y autodocumentado.
- Incluye comentarios Javadoc detallados con las fórmulas matemáticas representadas en notación LaTeX/Unicode.
- Diseña una suite de benchmarks teóricos (o arquetipo de JMH - Java Microbenchmark Harness) para verificar las mejoras de latencia/throughput.

---

# ENTREGABLE ESPERADO
1. **Informe de Auditoría Inicial:** Breve resumen de los *bottlenecks* detectados, fallos de precisión matemática o ineficiencias de memoria/CPU en el código actual.
2. **Código Refactorizado y Optimizado:** La implementación completa en Java con comentarios claros sobre dónde y por qué se ganó rendimiento.
3. **Explicación de las Decisiones Matemáticas y de Arquitectura:** Justificación de las técnicas empleadas (ej. vectorización, manejo de branch cuts, evitación de alocaciones).

---

# MODO DE TRABAJO
Para cada módulo se reliza lo siguiente:
1. Como **Principal Java Performance Engineer** análisis y reestructuración de la clase corrugiendo defectos y errores.
2. Refactorización para reestructurar, organizar y simplificar el mantenimiento de la clase de aucerdo con las directrices de INSTRUCCIONES DE REVISIÓN Y REFRACTORIZACIÓN.
3. Cómo **Doctor en Matemáticas Aplicadas** análisis de los modelos matemáticos utilizados para implementar los métodos de la clase.
4. Mejora de los modelos de acuerdo con las ditectrices de INSTRUCCIONES DE REVISIÓN Y REFRACTORIZACIÓN.
5. Cómo **Doctor en Ciencias Físicas y Mecánica Cuántica** revisión de los métodos y funciones implementados y propuesta de de nuevos métodos enfocados en el análisis de la Mecánica Cuántica.

## Nota de secuenciación de los 3 roles (aclarada por el usuario, Decimoquinta sesión, 5 agosto 2026)

Preguntado explícitamente si el trabajo real (15 sesiones: auditorías de corrección + reestructuración arquitectónica, sin tocar rendimiento/Vector API ni mecánica cuántica) seguía cumpliendo este bloque, el usuario confirmó que **el enfoque actual es correcto** y aclaró la secuencia pretendida, que no estaba explícita arriba:

- **Rol 5 (Doctor en Física/Mecánica Cuántica)**: se aborda **al finalizar la revisión completa** del proyecto (todas las clases, no solo `MatrixComplex.java`) — deliberadamente el último paso, no aparcado por descuido.
- **Rol 3-4 (Doctor en Matemáticas Aplicadas)**: se aplica **de forma oportunista ya, cuando se detecte ocasión durante el trabajo en curso** (igual que ha venido pasando: bugs matemáticos reales encontrados y arreglados durante auditorías y extracciones) — sin ir a buscarlo activamente en cada sesión. **Se repetirá en profundidad como pasada dedicada** una vez cerrada la revisión de corrección de todo el código, y **antes** de abordar el rol 5.
- **Rol 1-2 (Performance Engineer)**: sin aclaración nueva — sigue siendo lo que domina la mayoría de sesiones (auditoría de defectos + reestructuración), el rendimiento/Vector API sigue como candidato grande aplazado (ver lista de candidatos heredados en la última sección del documento).

**Orden por tanto**: (1) terminar la revisión de corrección/reestructuración en curso (rol 1-2, con rol 3-4 oportunista) → (2) pasada dedicada en profundidad de rol 3-4 → (3) rol 5 (Física/Mecánica Cuántica), al final de todo.

---

# ESTADO DE LA SESIÓN Y CONTINUACIÓN (leer esto primero al retomar)

> **Al retomar (desde la sesión 49, octubre 2026): leer primero la ÚLTIMA sección de este documento** ("Quincuagésima sesión" o posterior) — contiene el estado actual, el workflow en **Linux** (el proyecto ya no está en Windows: las recetas de CRLF/`sed`/cygwin de este bloque son históricas) y el punto exacto de retomada. Este bloque inicial se conserva como historia de las primeras sesiones.

> Este bloque es un documento vivo de continuidad. Está escrito para que, si se retoma el trabajo en una sesión nueva sin memoria de esta conversación, se pueda reconstruir todo el contexto, las reglas acordadas y el estado exacto en el que se dejó el trabajo, sin tener que releer todo el historial de git ni redescubrir los mismos bugs.

## Dónde estamos

- **Repo:** `C:\Users\josel\workspace-eclipse\complexarith_github` (proyecto Eclipse/Java personal, NO es un repo limpio: tiene muchísimos ficheros modificados/sin trackear que son trabajo propio del usuario, ajenos a esta tarea — **nunca tocarlos ni incluirlos en un commit de esta tarea**). En esta sesión, además de los ficheros ya conocidos, `src/com/ipserc/arith/matrixcomplex/MatrixComplex.java` apareció con un diff enorme (~1085 inserciones/266 borrados) de trabajo local del usuario sin commitear — **confirmado desde el primer `git status` de la sesión, no algo que se haya causado aquí; nunca usarlo como base de compilación de verificación ni tocarlo**.
- **Fichero de trabajo único hasta ahora:** `src/com/ipserc/arith/complex/Complex.java` (ahora ~4125 líneas, creció por la documentación añadida). No se ha tocado `MatrixComplex.java`, `VectorComplex.java` ni ningún otro fichero del proyecto.
- **Rama:** `master`. Se hacen commits directos, no hay rama de feature.
- **Último commit de esta tarea:** `72fd463` "Complex: documenta la familia *Red__ y sqrroot__ como código muerto confirmado" (29 julio 2026). Con este commit se completó el plan de 6 fases acordado con el usuario para esta segunda sesión de revisión (ver lista completa más abajo).
- Esta sesión completó las 6 fases planificadas de principio a fin — no se paró a mitad, a diferencia de la sesión anterior. Quedan ideas pendientes explícitamente fuera de alcance (ver más abajo), no por falta de tiempo sino por decisión consciente del usuario sobre riesgo/beneficio.
- **Actualización:** hay una Tercera sesión de revisión, posterior a ésta y a la sesión de mantenimiento de repo, que retomó dos de las "Ideas pendientes" de aquí (`divides()` inconsistente y `setPolCoord()` sin purificar fase). Ver la sección "TERCERA SESIÓN DE REVISIÓN" al final del documento para el estado más reciente antes de asumir que esta sección es el final del hilo.

## Permisos y preferencias del usuario (vigentes, no hace falta re-preguntar)

Todo lo de la sesión anterior sigue vigente (permiso completo dentro del repo, permiso para corregir bugs matemáticos encontrados, permiso para ejecutar tests sin preguntar, un commit por fase, preguntar con `AskUserQuestion` solo ante decisiones reales de alcance/riesgo, responder en español). Nuevo esta sesión:

- **El usuario pidió explícitamente: "antes de iniciar cada fase, dame un resumen de lo que se va a hacer en ella"** — antes de tocar código en una fase nueva, dar un resumen breve de qué se va a hacer y esperar confirmación (normalmente basta un "sí, adelante"), no lanzarse directamente a editar.
- **Antes de usar `EnterPlanMode` para planificar una revisión, explorar primero con un agente (`Explore`/fork) las zonas concretas a revisar** para poder priorizar con datos reales (nº de call-sites, código muerto confirmado, bugs visibles) en vez de un plan genérico — así se hizo al arrancar esta sesión y funcionó bien.
- El usuario dio contexto de dominio importante que cambió un diagnóstico a mitad de fase: **`ZERO_THRESHOLD_APPROX` existe porque el usuario detectó que Mathematica (Wolfram) y GNU Octave calculan mal los autovectores por problemas de precisión, y lo montó como un experimento para reproducir/controlar ese problema — "no tenía otra intención"**. No es un requisito de diseño a preservar a toda costa; si un cambio hace el comportamiento por defecto más exacto, el usuario prefiere eso ("prefiero que el cálculo sea lo más exacto posible"). Relevante para cualquier trabajo futuro que toque `ZERO_THRESHOLD_APPROX`/`EXACT`.
- El proyecto se desarrolló originalmente en Linux y se portó a Windows recientemente (el día antes de esta sesión); **el terminador de línea "natural" del proyecto es LF**, aunque el `HEAD` actual del repo tiene CRLF (probablemente artefacto del port). No se ha normalizado esto — se ha mantenido CRLF en todos los commits de esta sesión para no mezclar un cambio de line-endings de todo el fichero con los fixes de contenido. Si el usuario quiere normalizar a LF, debería ser un commit dedicado y aparte.

## Workflow acordado (seguir SIEMPRE, en este orden, en cada fase)

Sin cambios respecto a la sesión anterior, con una adición: **antes de empezar cada fase, dar un resumen breve al usuario y esperar confirmación** (ver preferencias arriba).

1. Dar un resumen breve de la fase y esperar confirmación del usuario.
2. Implementar el cambio en `Complex.java` con `Edit` — **nunca con `sed`/herramientas de shell que reescriban el fichero entero** (ver incidente de line-endings más abajo).
3. Compilar solo: `javac -d /tmp/complexbuild -encoding UTF-8 src/com/ipserc/arith/complex/Complex.java`.
4. **Verificar ANTES de fiarse**: fichero de prueba suelto en el scratchpad, comparado contra el comportamiento matemáticamente esperado y contra el código ORIGINAL sin tocar (`git show HEAD:ruta > fichero`, compilado aparte en `/tmp/origbuild`). No hace falta pedir permiso para estos pasos de verificación (compilar, escribir ficheros de prueba, ejecutar comparaciones) — permiso amplio concedido en la Sexta sesión.
5. Ejecutar la batería de regresión rápida y confirmar `exit:0` en todos; comparar la salida línea a línea contra el build original para descartar regresiones no relacionadas con el fix (ver nota sobre ruido no determinista más abajo).
6. **Subir el campo `VERSION` de `Complex.java`** (línea ~76, formato `"X.Y (YYYY_MMDD_HHMM)"`, con `date +"%Y_%m%d_%H%M"` para la fecha/hora) como parte del mismo cambio — **regla nueva de la Sexta sesión, aplicar en todo commit que toque `Complex.java` de ahora en adelante, sin que el usuario tenga que pedirlo cada vez**. Solo el número+fecha, sin changelog retroactivo dentro del fichero (el detalle vive en el mensaje de commit y en este documento).
7. `git diff --cached --stat` **antes** de `git add` y otra vez **después** — confirmar que el único fichero que entra es `src/com/ipserc/arith/complex/Complex.java`.
8. `git commit` con mensaje largo y explicativo, terminado en `Co-Authored-By: Claude Sonnet 5 <noreply@anthropic.com>`.
9. Reportar al usuario en pocas frases qué se hizo y preguntar cómo seguir.

### Incidente real de esta sesión (no repetir): `sed -i` rompe los line-endings
Al intentar arreglar una única línea con espacio final usando `sed -i 's/.../.../' Complex.java` en Git Bash, `sed` reescribió el fichero ENTERO convirtiendo CRLF→LF, provocando que `git diff` mostrara las ~4100 líneas como cambiadas. Se detectó a tiempo (antes de commitear) porque `git diff --stat` mostró un cambio de tamaño anormal y `file src/.../Complex.java` dejó de decir "with CRLF line terminators". Se corrigió con `git checkout -- <fichero>` (el fichero no tenía cambios previos sin commitear, así que era seguro) y se rehicieron los cambios solo con la herramienta `Edit`, que sí preserva CRLF. **Regla: nunca usar `sed`/`perl -i` sobre `Complex.java` en este entorno; usar siempre `Edit`, y si hace falta tocar espacio en blanco final de una línea, verificar con `cat -A`/`file` antes y después.**

### Ruido no determinista en los tests de regresión (no confundir con regresión real)
Varios ficheros de test (`TestComplex01.java`, `TestZeta01.java`, etc.) usan el `Random` estático compartido (`randomNbr`) para: (a) elegir aleatoriamente el estilo de caja ASCII de los títulos (`boxTitleRandom`), y (b) generar puntos de prueba aleatorios para zeta. Esto significa que **dos ejecuciones del mismo test, sin ningún cambio de código, dan salidas de texto distintas** (estilos de caja distintos, y en `TestZeta01` valores `s=` distintos cada vez). Al comparar `diff` contra una ejecución anterior, filtrar por líneas con contenido numérico real (`grep -E '^[<>].*[0-9]\.[0-9]'`) y no fiarse de un `diff` en bruto — si no hay coincidencia con la parte numérica, no es una regresión, es aleatoriedad esperada del propio test.

### Limitación del entorno: algunos test files no compilan de forma aislada
`TestSurfaceCosc01/02.java` (dependen de `MatrixComplex` + la librería externa `com.panayotis.gnuplot`, no presente en este entorno/classpath) y `TestLimits01/02.java` (dependen de `MatrixComplex`/`Fourier`/`Sigfunc`) no se pueden compilar en un directorio de build aislado como se hace con `TestComplex01/07`/`TestGamma01`/`TestZeta01`. Compilarlos junto con sus dependencias reales tampoco es una opción limpia porque `MatrixComplex.java` tiene cambios locales del usuario sin commitear (ver arriba). **Para verificar zonas del código que solo se ejercitan desde estos test files, escribir un test autocontenido en el scratchpad que llame directamente a los métodos de `Complex` en cuestión**, como se hizo para `cosc`/`tanc`/`chebyshev`/`limit`/`integrate` en esta sesión.

### Batería de regresión rápida (sin cambios respecto a la sesión anterior)
```
cd "C:\Users\josel\workspace-eclipse\complexarith_github\src"
javac -d /tmp/complexbuild -encoding UTF-8 TestComplex/TestComplex01.java TestComplex/TestComplex07.java TestComplex/TestGamma01.java TestComplex/TestZeta01.java
cd /tmp/complexbuild
for t in TestComplex01 TestComplex07 TestGamma01 TestZeta01; do java TestComplex.$t > /dev/null 2>&1; echo "$t exit:$?"; done
```

## Commits hechos en la SESIÓN ANTERIOR (resumen; ver el historial de git para el detalle completo)
`08d77b3`, `9112552`, `93b7b1c`, `e88e049`, `25b5b88`, `66325fe`, `e759428`, `847c0bc`, `1e8b521`, `80b860e` — optimización de aritmética core (in-place, evitar trig redundante), bug de `binomialCoef(Complex,Complex)` (faltaba `+1`), bug de overflow en `arcsin`/`arccos`/`arcsinh`/`arccosh` para `|z|` extremo, bug de rendimiento/precisión de `mONE.power(k)` en `zeta_analytic_continuation`, y auditoría de `zeta_havil`/`zeta_riemann_siegel`. Detalle completo de cada uno en el propio `git log`.

## Commits hechos en ESTA sesión (orden cronológico, todos en `master`, todos tocan solo `Complex.java`)

1. **`1fe4d89`** — Fase 1a: unifica el umbral de cero entre `toStringRec`/`toStringRecI`/`toStringGNUPlot` (usaban `ZERO_THRESHOLD_APPROX` fijo, ignorando el flag `EXACT`) y `toStringPol` (que ya usaba `ZERO_THRESHOLD`, EXACT-aware). Verificado con `z=(1000.0, 1e-4)`: en modo `EXACT=true` antes se perdía la parte imaginaria en rectangular/gnuplot mientras polar mostraba una fase real; con el fix, las 4 representaciones coinciden.
2. **`4effa87`** — Fase 1b (profundización pedida por el usuario tras preguntar "¿podemos establecer un umbral para decidir pureza?"): sustituye el test de razón ad-hoc de los 3 formateadores por los predicados canónicos `rePartNull()`/`imPartNull()` (ya usados internamente por `setRecCoord()`), y amplía `toStringPol` para detectar las 4 orientaciones puras (real+, real-, imaginario+, imaginario-) en vez de solo "fase≈0". Verificado en los 4 cuadrantes con `(±1000, ±1e-4)` y sus inversos; único cambio numérico colateral en la batería de regresión: una fase `-π` de ruido de FP en `gamma_nemes` (TestGamma01) se normaliza a `+π` (la convención canónica).
3. **`c5651d1`** — Fase 2: documenta (sin cambiar comportamiento) por qué `round(Complex,int)` siempre delega en `roundRec` y nunca en `roundPol` (confirmado con los callers reales de `Eigenspace.java`/`Polynom.java`: trabajan en rectangular, es deliberado). Documenta el código muerto confirmado `getDecPart`/`getIntPart`/`trunc(double,int)`/`trunc(Complex,int)`.
4. **`1598554`** — Fase 3: **bug matemático real corregido** en `integrate(double lolimit, double uplimit, func, numDec)` — la condición de parada `while (uplimit > point.mod)` comparaba el límite superior contra el MÓDULO (siempre ≥0) del punto, en vez de su posición real, dando resultados silenciosamente incorrectos (o solo 1 punto evaluado) para límites descendentes o con ambos negativos. Verificado con `f(x)=x` en 5 combinaciones de signos/dirección. También: elimina una evaluación de función completamente desperdiciada (`prevVal` se calculaba y nunca se leía), y simplifica `integrateRE`/`integrateIM` (el cálculo de `stepRe`/`stepIm` vía `atan`/`cos` se reduce algebraicamente a `vector.rep*precision`/`vector.imp*precision` — verificado bit a bit idéntico al original en 9 casos). Documenta el coste `O(10^numDec)` de las 3 variantes de `integrate` y la elección de paso diagonal en `derivative`.
5. **`de2221d`** — Fase 4: **bug matemático real corregido** en `tanc(z)` — se definía como `sinc(z)/cosc(z)`, que por cancelación algebraica daba `tan(z)` en vez de `tan(z)/z`. Redefinido directamente con la misma guarda en `z=0` que `sinc`. Documenta por qué `cosc(z)` NO lleva guarda (polo genuino en `z=0`, no singularidad removible, a diferencia de `sinc`/`tanc`) y su colisión de nombre con `Sigfunc.cosc` (semántica distinta). Verifica `Complex.chebyshev` contra la recurrencia de `Polynom.chebyshev1` en 6 grados × 9 puntos (dentro/fuera de `[-1,1]`, reales y complejos) sin encontrar discrepancia.
6. **`e0a02cd`** — Fase 5: **bug de fiabilidad real corregido** en `limequ` — su comparación de fase (`sin(pha)²+cos(pha)²==1`) falla espuriamente por ruido de FP en ~22% de los ángulos (medido con un barrido -π..π), y era además lógicamente más laxa de lo previsto (aceptaría fases opuestas por π como "iguales"). Sustituido por `limr.equals(liml)`, el mismo criterio de igualdad ya usado como convergencia en `zeta_havil`. Documenta (sin corregir, es cambio de algoritmo) el bucle sin cota de `limit_inf` y `LIM_INF=Integer.MAX_VALUE` como proxy modesto de infinito.
7. **`72fd463`** — Fase 6: documenta (sin eliminar) la familia `*Red__` (`equalsred__`, `isZeroRed__`, `imPartNullRed__`, `rePartNullRed__`) y `sqrroot__(Complex[,int])` como código muerto confirmado (cero callers en todo `src/`), con hallazgos puntuales: `equalsred__(double,double,int)` recibe `numDecs` pero nunca lo usa; `equalsred__(Complex,int)` ya no tiene semántica "reducida", es un wrapper no-op sobre `equals`.

## Trucos, reglas y patrones específicos de este código (aprendidos esta sesión, además de los de la anterior)

- **`rePartNull()`/`imPartNull()` son los predicados canónicos de "pureza"** (¿es esta componente despreciable frente a la otra?, ratio `ZERO_THRESHOLD*CORRECTION_FACTOR`). Ya se usaban dentro de `setRecCoord()` (conversión polar→rectangular) para purificar `rep`/`imp`. La asimetría con `setPolCoord()` (rectangular→polar, que no purificaba `pha`) detectada en la sesión anterior se corrigió en la Tercera sesión de revisión (commit `a39f99a`, ver esa sección) reutilizando el mismo patrón de `toStringPol()`.
- **`ZERO_THRESHOLD` (dinámico, conmuta con `EXACT`) vs `ZERO_THRESHOLD_APPROX` (fijo, más laxo):** el patrón correcto en todo el fichero es usar `ZERO_THRESHOLD` por defecto para que el comportamiento respete el flag `EXACT`; `ZERO_THRESHOLD_APPROX` es un modo opt-in (activar con `EXACT=false`), no algo que deba colarse incondicionalmente en el camino "exacto". Antes de esta sesión, 3 de los 4 formateadores lo hacían mal.
- **Patrón de bug a vigilar: comparar un módulo/magnitud (siempre ≥0) contra un límite que puede ser negativo.** Así se encontró el bug de `integrate(double,double,...)`: `uplimit > point.mod` nunca puede ser cierto si `uplimit<0`, sea cual sea el punto. Si se ve una condición de bucle que mezcla `.mod` con un límite con signo, sospechar.
- **Identidad `cos(atan(x)) == 1/sqrt(1+x²)`** es útil para reconocer cuándo un cálculo con `atan`/`cos` encadenados es en realidad una fórmula lineal disfrazada (así se simplificó `stepRe`/`stepIm` en `integrateRE`/`integrateIM` a `vector.rep*precision`/`vector.imp*precision`).
- **Comparar `sin(θ)²+cos(θ)²==1` (u otras identidades trigonométricas) con igualdad EXACTA tras calcular con `Math.sin`/`Math.cos` es frágil:** medido, falla ~22% de las veces por 1-2 ULP de ruido en los propios senos/cosenos. Nunca usar esto como criterio de igualdad; usar `equals(Complex)` (tolerancia sobre rep/imp) o una comparación con tolerancia explícita.
- **`equals(Complex)`/`equals(double,double)`** (tolerancia `ZERO_THRESHOLD*CORRECTION_FACTOR` sobre rep/imp) es el criterio de igualdad "con tolerancia" ya establecido y confiable en toda la clase — úsalo en vez de reinventar comparaciones ad-hoc (mod, fase, identidades trigonométricas) para "¿son estos dos complejos el mismo valor?".
- ~~**División por `Complex.ZERO` produce un estado interno inconsistente**~~ → **Resuelto en la Tercera sesión de revisión (commit `20a4bb3`), ver esa sección.** (Descubierto al analizar `cosc(0)=cos(0)/0` en la sesión anterior.)
- **Antes de compilar un test file que falla con "cannot find symbol" para un método que SÍ existe en el fichero actual**, comprobar si el test file tiene ediciones locales sin commitear que asumen una versión distinta del `.java` que se está usando como referencia (`git show HEAD:...` puede no coincidir con el working tree si el test file — no `Complex.java` — está modificado). Pasó con `TestComplex01.java` y el método `logbase`/`logb`.
- **`Edit` preserva CRLF; herramientas de shell tipo `sed -i`/`perl -i` en Git Bash no** (ver incidente arriba). Si hay que tocar espacio en blanco al final de una línea, es más seguro aceptar un pequeño diff cosmético residual que arriesgarse con `sed`.

## Bugs conocidos, documentados en el propio Javadoc de `Complex.java`, sin corregir (a propósito)

De la sesión anterior (sin cambios): `zeta_riemann_siegel(s)` (da `0.0` para `|Im(s)|<2π`, no usada por nadie) y `zeta_analytic_continuation(s)` (no converge en tiempo práctico para `Re(s)≲0.7`, estructural). **Cuidado: no llamar `zeta_analytic_continuation` con `Re(s)` pequeño sin timeout.**

Nuevos de esta sesión:
- `limit_inf`: el bucle interior `while (result2.mod/result.mod != 1)` no tiene cota de iteraciones (a diferencia del bucle externo de `limit()`, que sí está acotado). Si el ratio nunca cae exactamente en 1.0, sigue doblando `point.mod` indefinidamente. No arreglado (cambiaría qué se considera "convergente").
- `cosc(z)=cos(z)/z` en `z=0`: polo genuino sin valor límite único (depende de la dirección de aproximación), documentado que no lleva guarda a propósito. El estado inconsistente que esto producía en `divides()` (`rep=NaN, imp=NaN` junto con `mod=Infinity`) se corrigió en la Tercera sesión (commit `20a4bb3`): ahora `cosc(0)` da el estado consistente `rep=NaN, imp=NaN, mod=Infinity, pha=NaN` (magnitud infinita, dirección explícitamente indefinida) en vez de una `pha` finita engañosa.
- `equalsred__(double,double,int)`: recibe `numDecs` pero nunca lo usa en el cuerpo — bug latente propio, pero el método está muerto (sin callers), así que no se ha corregido.
- `toStringGNUPlot`: su purga de cero es incondicional (no respeta el flag `FORMAT_NBR`), a diferencia de los otros 3 formateadores que sí lo respetan. Detectado durante la Fase 1, señalado al usuario, decisión de cambiarlo o no queda pendiente (no se tocó).

## Ideas pendientes / no exploradas (candidatas para continuar)

Actualizado tras esta sesión — lo que YA se cubrió (`sinc`/`cosc`/`tanc`, `chebyshev`, `integrate*`/`derivative`, `limit`/`limit_inf`, `round`/`trunc`/`getDecPart`/`getIntPart`, métodos `*Red__`/`sqrroot__`) se ha quitado de esta lista. Lo que sigue sin tocar:

- **Estado estático mutable global** (`EXACT`, `PRECISION`, `ZERO_THRESHOLD*`, `REPRESENTATION`, `FORMAT_NBR`, `randomNbr`...) — no es thread-safe. Preguntado explícitamente esta sesión y el usuario decidió dejarlo **fuera de alcance**: es un cambio arquitectónico grande (candidato a `ThreadLocal` o config por instancia) que merece su propio plan dedicado, no mezclarse con una revisión puntual.
- ~~`divides()` produce un estado interno inconsistente al dividir por `Complex.ZERO`~~ → **Resuelto en la Tercera sesión de revisión (29 julio 2026), commit `20a4bb3`, ver sección siguiente.**
- ~~`setPolCoord()` no purifica la fase a valores alineados a los ejes~~ → **Resuelto en la Tercera sesión de revisión (29 julio 2026), commit `a39f99a`, ver sección siguiente.**
- `toStringGNUPlot` no respeta `FORMAT_NBR` (incondicional), a diferencia de los otros 3 formateadores — señalado, no resuelto.
- `randomNbr` es un único `Random` estático compartido (candidato a `ThreadLocalRandom`), usado solo en `boxTitle*`/`boxText*` (cosmético, bajo impacto). Nota: esto también es la fuente del ruido no determinista en los tests de regresión (ver arriba).
- `System.exit(1)` dentro de `setComplex` ante parseo inválido — debería lanzar excepción en vez de matar la JVM.
- **No se ha hecho ningún trabajo de layout `double[]` / Vector API** (`jdk.incubator.vector`) que pedía el prompt original.
- `MatrixComplex.java` y `VectorComplex.java` no se han tocado ni revisado (y `MatrixComplex.java` tiene cambios locales sin commitear del usuario, ver arriba).
- El bloque de formateo/presentación (`boxTitle*`/`boxText*`, ASCII art) no se ha revisado por corrección — solo se tocó la lógica de umbral de cero de `toString*`, no el resto del pipeline de formato.
- La clase entera sigue siendo ~4125 líneas mezclando aritmética + parsing + formato + cajas de texto ASCII + integración numérica + límites + funciones especiales — la reestructuración arquitectónica (separar responsabilidades) que pedía el prompt original sigue sin abordarse.
- ~~Line-endings: el `HEAD` actual tiene CRLF pero el "natural" del proyecto (desarrollado en Linux) es LF — no normalizado~~ → **Resuelto en la sesión de mantenimiento del 29 julio 2026, ver sección siguiente.**

---

# SESIÓN DE MANTENIMIENTO DE REPOSITORIO — 29 julio 2026 (independiente de la revisión de `Complex.java`)

> Esta sección documenta trabajo que **no** forma parte del plan de auditoría/refactor de `Complex.java` de las secciones anteriores. Es una sesión distinta, de higiene de repositorio (line-endings + versionado), hecha el mismo día. Las "Ideas pendientes" de `Complex.java` de la sección anterior siguen intactas y sin tocar — no se avanzó en ellas en esta sesión.

## Qué se hizo

1. **Normalización de line-endings a LF** (commit `75c95a1`). El usuario forzó a Eclipse a usar LF como terminador de línea, lo que reescribió el terminador (sin cambios de contenido) en 137 ficheros que tenían CRLF heredado del port Linux→Windows. Se separó cuidadosamente qué ficheros tenían **solo** cambio de terminador (verificado con `git diff -w`, insertions==deletions exactas) de los que mezclaban terminador + contenido real; solo los 137 "puros" entraron en este commit. Se añadió `.gitattributes` (`* text eol=lf`) para fijar LF de forma consistente en el repo hacia adelante, independientemente de `core.autocrlf` local. El usuario confirmó que ya tiene `git config --global core.autocrlf false`.
2. **Versionado a nivel de proyecto** (commit `ef7bfc2`, tag anotado `v1.0`). Hasta ahora la versión solo se llevaba por clase (constante `VERSION = "1.X (YYYY_MMDD_HHMM)"` en cada `.java`, ej. `Complex.java` en `1.9`). Se acordó con el usuario un esquema **secuencial incremental** (no SemVer ni CalVer — no aplican bien a un proyecto sin paquete publicado ni cadencia de release regular) y se añadió un fichero `VERSION` en la raíz del repo con el mismo formato `MAJOR.MINOR (YYYY_MMDD_HHMM)`, ahora en `1.0 (2026_0729_0943)`. Cada versión de proyecto futura se marcará con `VERSION` actualizado + commit + tag `vX.Y` (tag local únicamente; no se empuja al remoto salvo petición explícita).

## Qué queda pendiente / sin tocar

- **88 ficheros con cambios "mezclados"** (terminador de línea + contenido real del usuario en el mismo diff), deliberadamente dejados fuera del commit de normalización LF — siguen sin commitear, tal y como estaban. Incluyen `src/com/ipserc/arith/matrixcomplex/MatrixComplex.java` (ya documentado en la sección anterior como WIP grande del usuario), `.gitignore` (cambio real: comenta `*.class`), los borrados `src/TestComplex/SchurCalc.java` y `src/com/ipserc/arith/vector/Vector.java`, y ~84 ficheros más de `TestComplex/` y de los paquetes `factorization`/`geom`/`matrixcomplex`/`polynom`/`signal`. Para verlos: `git status --short | grep '^ M\|^ D'` tras el estado de este commit. Si se retoma este trabajo, el mismo método de separación (`git diff -w` vacío ⇒ puro terminador) sirve para ir limpiando estos ficheros uno a uno o por lotes, pero cada uno requiere revisar qué parte es contenido real antes de commitear.
- No se ha propuesto ni acordado con el usuario si el `VERSION` de proyecto debe subirse también en cada commit relevante de ahora en adelante, o solo cuando el usuario lo pida explícitamente — asumir esto último salvo que diga lo contrario.
- No se han tocado los tags remotos ni se ha hecho push de nada de esta sesión.

---

# TERCERA SESIÓN DE REVISIÓN DE `Complex.java` — 29 julio 2026 (retoma la lista de "Ideas pendientes")

> Esta sección continúa la revisión de `Complex.java` de las dos primeras sesiones (arriba), después de la sesión de mantenimiento de repo (line-endings + versionado, sección anterior). Se retomó picoteando la lista de "Ideas pendientes" de la sesión 2, de una en una, con el mismo workflow de siempre (resumen antes de cada fase, confirmación del usuario, `Edit` únicamente, compilar y verificar contra el build anterior antes de fiarse, batería de regresión, commit único con solo `Complex.java`).

## Qué se hizo

1. **`divides(Complex)` — estado interno inconsistente al dividir por complejo cero** (commit `20a4bb3`). Al dividir por un complejo de módulo 0 (p.ej. `Complex.ZERO`), la fórmula rectangular anulaba siempre el numerador de `rep`/`imp` (dando `NaN` sin importar la magnitud del numerador), mientras `mod` se calculaba de forma independiente y correcta (`Infinity` si el numerador≠0, `NaN` si también es 0), y `pha` quedaba en un valor finito sin sentido derivado de la fase del propio cero. Resultado: hasta 4 campos contradictorios en el mismo objeto (p.ej. `mod=Infinity` con una `pha` finita). Fix: detectar explícitamente `that.mod==0` y devolver un estado consistente — `rep=imp=mod=pha=NaN` si también el numerador es cero (0/0 indeterminado), o `rep=imp=pha=NaN, mod=Infinity` si el numerador es no-cero (magnitud bien definida, dirección indefinida). Verificado con un test aparte en el scratchpad comparando explícitamente contra el build anterior en los 4 casos de división por cero, más un par de sanity checks de división normal (bit a bit idénticos). Batería de regresión sin cambios numéricos.
2. **`setPolCoord()` — asimetría con `setRecCoord()`, la fase no se purificaba** (commit `a39f99a`). `setRecCoord()` (polar→rectangular) purifica `rep`/`imp` a `0.0` exacto vía `rePartNull()`/`imPartNull()` cuando la componente es despreciable frente a la otra; `setPolCoord()` (rectangular→polar) no tenía el equivalente para `pha` — quedaba en un residuo sin sentido (p.ej. `atan2(1e-14,1000)≈1e-17` en vez de `0.0`). Fix: reutilizar el mismo patrón que ya usaba `toStringPol()` (línea ~1159-1160) para snapear `pha` al eje más cercano (`0`, `±HALF_PI`, `PI`) justo tras calcularla con `atan2`, sin tocar nunca `rep`/`imp`. Verificado con un test aparte: purificación correcta en los 4 cuadrantes cerca de cada eje, ausencia de purificación en un caso justo fuera del umbral (ratio `1e-3`), ida-y-vuelta rectangular→polar→rectangular sin cambios (ya lo purificaba `setRecCoord()` de forma independiente), y una multiplicación encadenada (50×`timesEq`) con `rep`/`imp` resultantes bit a bit idénticos antes/después del fix (solo cambia la última cifra de la `pha` interna, ruido de redondeo eliminado). Batería de regresión sin cambios numéricos.

Ambos commits, como en las sesiones anteriores, tocan **solo** `src/com/ipserc/arith/complex/Complex.java` — verificado con `git diff --cached --stat` antes y después de cada `git add`.

## Ideas pendientes que quedaron fuera de esta sesión (sin cambios respecto a la lista de la sesión 2)

- `toStringGNUPlot` no respeta `FORMAT_NBR` (incondicional).
- Estado estático mutable global no thread-safe (`EXACT`, `PRECISION`, `ZERO_THRESHOLD*`, `REPRESENTATION`, `FORMAT_NBR`, `randomNbr`...) — sigue fuera de alcance por decisión consciente (cambio arquitectónico grande).
- `randomNbr` como único `Random` estático compartido (fuente del ruido no determinista en tests de regresión, ver sección de sesión 2).
- `System.exit(1)` dentro de `setComplex` ante parseo inválido.
- Trabajo de layout `double[]` / Vector API (`jdk.incubator.vector`) — no iniciado.
- `MatrixComplex.java` y `VectorComplex.java` — no tocados ni revisados (y `MatrixComplex.java` sigue con cambios locales sin commitear del usuario).
- Reestructuración arquitectónica de `Complex.java` (separar aritmética/parsing/formato/cajas ASCII/integración/límites) — no abordada.
- Limpieza de los 88 ficheros con line-endings+contenido mezclados (sesión de mantenimiento) — sigue pendiente, sin avances en esta sesión.

No se ha propuesto continuar con ninguna de estas; el usuario decidió parar aquí por hoy.

---

# CUARTA SESIÓN DE REVISIÓN DE `Complex.java` — 29 julio 2026 (retoma la lista de "Ideas pendientes")

> Continúa picoteando la lista de "Ideas pendientes" de la sesión 2/3, mismo workflow de siempre. Al retomar, se preguntó al usuario cuál de las ideas pendientes abordar (con `AskUserQuestion`) y eligió la más pequeña y acotada.

## Qué se hizo

1. **`toStringGNUPlot()` no respetaba el flag `FORMAT_NBR`** (commit `a5d6a99`). Purgaba `rep`/`imp` a `0.0` (vía `rePartNull()`/`imPartNull()`) de forma incondicional, a diferencia de `toStringRec`/`toStringRecI`/`toStringPol`, que solo purgan si `FORMAT_NBR` está activo — era el único de los 4 formateadores que no se podía desactivar con `setFormatOFF()`. Fix: envolver el chequeo de pureza en `if (FORMAT_NBR) { ... }`, igual que los otros 3. Verificado con test suelto en el scratchpad (`z1=(1000.0, 1e-9)`, `z2=(1e-9, 1000.0)`, ratio `1e-12` por debajo de `ZERO_THRESHOLD*CORRECTION_FACTOR=1e-11` con `EXACT=true`): en el build original la purga ocurría igual con `FORMAT_NBR` on/off/default (bug confirmado); en el corregido solo tras `setFormatON()`. Batería de regresión (`TestComplex01/07`, `TestGamma01`, `TestZeta01`) exit 0 en las 4, sin diferencias numéricas salvo el ruido no determinista ya documentado de `TestZeta01`.

Este commit, como en las sesiones anteriores, toca **solo** `src/com/ipserc/arith/complex/Complex.java` — verificado con `git diff --cached --stat` antes y después del `git add`.

## Nota de calibración de umbral (aprendida esta sesión)

Al escribir el test de verificación, un primer intento con `(1000.0, 1e-4)` (el mismo par usado en la sesión 1 para el bug de `ZERO_THRESHOLD_APPROX` fijo) **no disparaba** el chequeo de pureza de `rePartNull()`/`imPartNull()`: con `EXACT=true` (valor por defecto), el umbral real es `ZERO_THRESHOLD*CORRECTION_FACTOR = ZERO_THRESHOLD_EXACT*10 = (PRECISION*10)*10 = 1e-11`, y el ratio `1e-4/1000=1e-7` queda muy por encima. Hubo que bajar a `(1000.0, 1e-9)` (ratio `1e-12`) para que la purga se activara. **Si en el futuro se verifica cualquier purga de pureza (`rePartNull`/`imPartNull`) con `EXACT=true`, usar un ratio bastante por debajo de `1e-11`, no `1e-7`** — ese umbral más laxo (`ZERO_THRESHOLD_APPROX≈3.16e-7`) solo aplica en modo `EXACT=false`.

## Ideas pendientes que quedaron fuera de la primera parte de esta sesión (retomadas después, ver más abajo)

- Estado estático mutable global no thread-safe (`EXACT`, `PRECISION`, `ZERO_THRESHOLD*`, `REPRESENTATION`, `FORMAT_NBR`...) — sigue fuera de alcance por decisión consciente. (`randomNbr` ya no forma parte de este grupo, ver siguiente commit.)
- `System.exit(1)` dentro de `setComplex` ante parseo inválido.
- Trabajo de layout `double[]` / Vector API (`jdk.incubator.vector`) — no iniciado.
- `MatrixComplex.java` y `VectorComplex.java` — no tocados ni revisados (y `MatrixComplex.java` sigue con cambios locales sin commitear del usuario).
- Reestructuración arquitectónica de `Complex.java` (separar aritmética/parsing/formato/cajas ASCII/integración/límites) — no abordada.
- Limpieza de los 88 ficheros con line-endings+contenido mezclados (sesión de mantenimiento) — sigue pendiente.

## Continuación de la Cuarta sesión: `randomNbr` → `ThreadLocalRandom` (mismo día, 29 julio 2026)

2. **`randomNbr` (único `Random` estático compartido) sustituido por `ThreadLocalRandom`** (commit `6131af8`). Usado solo en `boxTitleRandom()`/`boxTextRandom()` (selección aleatoria del estilo de caja ASCII, puramente cosmético). Se eliminó el campo `private static Random randomNbr` y el `import java.util.Random`, sustituyendo cada `randomNbr.nextInt(7)+1` por `ThreadLocalRandom.current().nextInt(7)+1`; se añadió `import java.util.concurrent.ThreadLocalRandom`. Verificado con test suelto en el scratchpad: 500 llamadas a cada método siguen dando las 7 variantes; smoke test con 8 hilos concurrentes (1000 llamadas c/u) sin excepciones. Batería de regresión exit 0 en las 4, sin diferencias numéricas salvo el ruido ya documentado de `TestZeta01` — nota: ese mismo ruido (aleatorio en cada corrida, no relacionado con `randomNbr`, viene de los puntos de prueba de zeta) sigue presente porque `TestZeta01` tiene su propia fuente de aleatoriedad independiente, no relacionada con el campo eliminado.

Ambos commits de esta sesión (`a5d6a99`, `6131af8`) tocan **solo** `src/com/ipserc/arith/complex/Complex.java`.

## Continuación de la Cuarta sesión: `System.exit(1)` → `IllegalArgumentException` en `setComplex` (mismo día, 29 julio 2026)

3. **`System.exit(1)` en `setComplex(String)`/`setComplex(char,double,double)` sustituido por `IllegalArgumentException`** (commit `bd1b3fd`). Había 4 puntos (`System.err.println(...); System.exit(1);`): 3 en `setComplex(String)` (parseo polar no reconocido, selector rectangular sin caso válido, patrón rectangular no reconocido), alcanzables desde cualquier caller externo con un string mal formado; 1 en `setComplex(char,double,double)` (privado), en la práctica inalcanzable porque todos sus llamadores internos pasan siempre `'C'`/`'P'`/`'c'`/`'p'` literal — corregido igualmente por consistencia. Terminar la JVM entera por un input inválido es inaceptable para una clase de librería (mata cualquier app/hilo que la use por un simple typo, sin poder recuperarse). Fix: `throw new IllegalArgumentException(mensaje)` en los 4 puntos, eliminando el `println` redundante (el mensaje ya va en la excepción). Cambio de contrato de la API: antes mataba el proceso, ahora lanza una excepción no comprobada capturable. Verificado con test suelto: 8 inputs válidos (`"3+4i"`, `"2.5|1.0"`, `"i"`, etc.) sin cambios; inputs inválidos (`"abc"`, `"3+4x"`, `"3||4"`) lanzan `IllegalArgumentException` capturable con el mensaje esperado, y el proceso sigue vivo después. Nota: `"3+"` es aceptado como `3.0` por leniencia preexistente del regex, no relacionado con este cambio. Batería de regresión exit 0 en las 4, sin diferencias numéricas.

Los tres commits de esta sesión (`a5d6a99`, `6131af8`, `bd1b3fd`) tocan **solo** `src/com/ipserc/arith/complex/Complex.java`.

## Ideas pendientes actualizadas tras `randomNbr` y `System.exit`

- ~~Estado estático mutable global no thread-safe (`EXACT`, `PRECISION`, `ZERO_THRESHOLD*`, `REPRESENTATION`, `FORMAT_NBR`)~~ → **Resuelto en la Quinta sesión de revisión (30 julio 2026), commit `dccaf1f`, ver sección siguiente.**
- Trabajo de layout `double[]` / Vector API (`jdk.incubator.vector`) — no iniciado.
- `MatrixComplex.java` y `VectorComplex.java` — no tocados ni revisados (y `MatrixComplex.java` sigue con cambios locales sin commitear del usuario).
- Reestructuración arquitectónica de `Complex.java` — no abordada.
- Limpieza de los 88 ficheros con line-endings+contenido mezclados (sesión de mantenimiento) — sigue pendiente.

---

# QUINTA SESIÓN DE REVISIÓN DE `Complex.java` — 30 julio 2026 (estado estático → `ThreadLocal`)

> Retoma la idea pendiente más grande de la lista, aparcada desde la Sesión 2 por su tamaño ("cambio arquitectónico grande, candidato a `ThreadLocal` o config por instancia... merece su propio plan dedicado"). Antes de tocar código se lanzó un fork de exploración para medir el alcance real (call-sites externos, si el uso real depende de que el estado sea compartido entre instancias), y con esos datos se entró en `EnterPlanMode` para acordar el enfoque con el usuario vía `AskUserQuestion` antes de escribir una sola línea — a diferencia de las fases 1-6 anteriores (bugs puntuales acotados), aquí sí se siguió el proceso completo de planificación formal que el propio documento pedía para este ítem.

## Qué se hizo

1. **Los 23 campos estáticos mutables de configuración global** (`EXACT`, `PRECISION`, `ZERO_THRESHOLD_EXACT`, `ZERO_THRESHOLD_APPROX`, `ZERO_THRESHOLD`, `SIGNIFICATIVE`, `DIGITS`, sus 6 `_BCK`, `FORMAT_NBR`, `FIXED_NOTATION`, `SCIENTIFIC_NOTATION`, `MAX_DECIMALS`, sus 4 `_BCK` de formato, `REPRESENTATION`, `REPRESENTATION_BCK`) migrados a `ThreadLocal` (commit `dccaf1f`). Antes eran `private static` compartidos por todas las instancias **y todos los hilos** de la JVM — dos hilos usando `Complex` simultáneamente (p.ej. dos llamadas a `storePrecision()/setPrecision(...)/restorePrecision()` en paralelo) se corrompían mutuamente la configuración. Ahora viven como campos de instancia de una clase anidada `State`, respaldada por un único `ThreadLocal<State>` y un helper privado `state()`: cada hilo tiene su propia copia aislada, pero dentro de un mismo hilo el estado sigue compartido entre todas las instancias `Complex` creadas en él — que es exactamente el patrón que ya usan `MatrixComplex`/`Eigenspace`/`Polynom`/`Laplace`/`Fourier`/`Z`/`Spline` (`storePrecision()` → cambiar modo → calcular con muchas instancias `Complex` anidadas → `restorePrecision()`).
2. **La API pública no cambió**: todos los getters/setters existentes (`exact()`, `getPrecision()`, `setPrecision()`, `setFormatON/OFF`, `setFixedON/OFF`, `setScientificON/OFF`, `setRepres()`/`getRepres()`/`restoreRepres()`, `storePrecision()`/`restorePrecision()`, `digits()`, etc.) conservan firma y comportamiento observable, solo cambia dónde leen/escriben internamente. Confirmado por el fork de exploración previo: de los ~216 ficheros que usan estos métodos, solo 7 son código de librería real (el resto es `TestComplex/*`); ninguno necesitó cambiar una línea.
3. Los campos que son **constantes de fábrica** y nunca se reasignan tras la inicialización (`PRECISION_DEF`, `ZERO_THRESHOLD_EXACT_DEF`, `ZERO_THRESHOLD_APPROX_DEF`, `ZERO_THRESHOLD_DEF`, `SIGNIFICATIVE_DEF`, `DIGITS_DEF`, `MAX_DECIMALS_DEFAULT`) se quedaron fuera de `State`, como `static` planos — confirmado por grep que ningún setter los reasigna, así que son inmutables en la práctica y seguros de compartir entre hilos sin cambios.
4. **Bug real encontrado y corregido durante la propia migración** (no presente en el código original, introducido y arreglado en el mismo commit): orden de inicialización estática. El bloque `State`/`STATE`/`state()` estaba declarado *después* de las constantes `Complex i/j/ZERO/ONE/mONE/PI/DOSPI/TWOPI/HALFPI`, cuyos inicializadores construyen instancias `Complex` que llaman a `state()` durante el propio `<clinit>` de la clase. Como los inicializadores estáticos de Java se ejecutan en orden textual, `STATE` seguía siendo `null` cuando esas constantes se construían, lanzando `NullPointerException` al cargar la clase. Se corrigió moviendo el enum `Representation` y el bloque completo `State`/`STATE`/`state()` (y las constantes `_DEF` de las que depende) a *antes* de esas constantes `Complex`, dejando la restricción de orden documentada en el Javadoc de `State`.
5. **Bug de reentrancia preexistente, documentado pero explícitamente NO corregido** (decisión del usuario, tomada antes de empezar la fase vía `AskUserQuestion`): `storePrecision()`/`restorePrecision()` y `setRepres()`/`restoreRepres()` usan un único slot `_BCK`, no una pila — una llamada `store→restore` anidada dentro de otra, en el *mismo* hilo, sigue pisando el backup de la llamada externa. Esta migración arregla el aislamiento **entre hilos**, no la reentrancia **dentro** de un hilo; queda documentado en el Javadoc de esos 4 métodos con el mismo estilo que otros bugs conocidos-no-corregidos del fichero.

## Verificación (más rigurosa que en fases anteriores, por tratarse de concurrencia)

Además del ciclo habitual (compilar solo, comparar contra build original, batería de regresión), esta fase añadió dos pruebas nuevas porque el patrón de verificación de sesiones anteriores no cubre concurrencia:
- **Test de un solo hilo**: la misma secuencia `storePrecision()→exact(false)/setPrecision(...)→calcular→restorePrecision()` (más `setRepres/restoreRepres` y `setFormatON/setFixedON/restoreFormatStatus`) da resultado **bit a bit idéntico** al build del `HEAD` anterior — confirma que el comportamiento actual de la app (single-threaded) no cambió.
- **Test de concurrencia nuevo**: 8 hilos × 200 iteraciones, cada uno con su propia combinación de `precision`/`exact`/`representación`/`formato`, sin ninguna corrupción cruzada entre hilos ni excepciones — es la prueba que demuestra que la migración realmente resuelve el problema de origen, no solo que no rompe nada en single-thread.
- Batería de regresión estándar (`TestComplex01/07`, `TestGamma01`, `TestZeta01`) exit 0 en las 4, sin diferencias numéricas más allá del ruido no determinista ya documentado de `TestZeta01`.

Este commit, como en las sesiones anteriores, toca **solo** `src/com/ipserc/arith/complex/Complex.java` (242 inserciones, 202 borrados) — verificado con `git diff --stat` antes y después del `git add`.

## Nota de proceso (nueva esta sesión)

A diferencia de las fases 1-6 (bugs puntuales, workflow ligero de "resumen breve + confirmación"), esta fase se trabajó con el proceso completo: fork de exploración de alcance → `AskUserQuestion` para decidir el enfoque técnico (ThreadLocal con API intacta, sin arreglar la reentrancia en esta pasada) → `EnterPlanMode`/`ExitPlanMode` con plan escrito y aprobado explícitamente → implementación delegada a un fork en segundo plano con instrucciones muy explícitas (reglas duras: solo `Edit`, solo `Complex.java`, sin commit hasta terminar verificación) → el usuario activó "modo auto" a mitad de tarea, lo que autorizó al fork a comitear él mismo en cuanto pasara su propia verificación, en vez de esperar una revisión manual del diff en el hilo principal. **Precedente para ideas pendientes igual de grandes** (p.ej. la reestructuración arquitectónica de `Complex.java`): este es el proceso a replicar, no el workflow ligero de fases pequeñas.

## Ideas pendientes actualizadas tras la Quinta sesión

- Trabajo de layout `double[]` / Vector API (`jdk.incubator.vector`) — no iniciado.
- `MatrixComplex.java` y `VectorComplex.java` — no tocados ni revisados (y `MatrixComplex.java` sigue con cambios locales sin commitear del usuario).
- Reestructuración arquitectónica de `Complex.java` — no abordada.
- Limpieza de los 88 ficheros con line-endings+contenido mezclados (sesión de mantenimiento) — sigue pendiente.
- Bug de reentrancia de `_BCK` (single slot, no pila) en `storePrecision`/`restorePrecision`/`setRepres`/`restoreRepres` — documentado en Javadoc, sin corregir.

## Decisión del usuario para la Sexta sesión (al retomar, leer esto primero)

El usuario ha declarado una intención de alcance mayor que las sesiones anteriores: **limpiar/corregir del todo `Complex.java` y luego darle una reestructuración arquitectónica "de programador senior"** (separar responsabilidades en vez de una clase de ~4100 líneas que mezcla aritmética/parsing/formato/cajas ASCII/integración/límites/funciones especiales), y **después** pasar a revisar las demás clases del proyecto (`MatrixComplex.java`, `VectorComplex.java`, etc., no tocadas hasta ahora).

**Orden acordado explícitamente (antes de decidir los detalles, la sesión se cortó porque el usuario tuvo que irse):**
1. **Primero**, terminar los bugs/limpieza puntuales que ya se conocen y están documentados en la lista de arriba (workflow ligero de fases pequeñas, como las Fases 1-6): el bug de reentrancia de `_BCK`, `zeta_riemann_siegel`/`zeta_analytic_continuation` (documentados, ver más arriba en el documento), `limit_inf` sin cota, y revisar por corrección el bloque `boxTitle*`/`boxText*` (nunca revisado, solo se tocó el umbral de cero de `toString*`).
2. **Después**, acometer la reestructuración arquitectónica de `Complex.java` — con el proceso pesado (fork de exploración → `AskUserQuestion`/`EnterPlanMode` → implementación delegada), como se hizo en la Quinta sesión, no el workflow ligero.
3. **Al final**, extender la revisión a las demás clases del proyecto.

**Preguntas que quedaron sin responder al cortar la sesión anterior — YA RESPONDIDAS al retomar (30 julio 2026):**
- Forma de la reestructuración (para cuando se llegue al paso 2, no tocado aún): **split en paquete** — varias clases dentro de `com.ipserc.arith.complex` (aritmética core, parsing, formato, config/`State`, cajas ASCII, integración/límites, funciones especiales), no una reorganización de un único fichero ni dejarlo abierto a que Claude proponga arquitecturas.
- API pública (usada por `MatrixComplex`, `Eigenspace`, `Polynom`, `Laplace`, `Fourier`, `Z`, `Spline` y ~200 test files): **mantenerla intacta** durante el refactor — ninguna firma pública debe romperse; si el diseño interno lo pide, resolver con métodos package-private/delegación en vez de tocar callers.

---

# SEXTA SESIÓN DE REVISIÓN DE `Complex.java` — 30 julio 2026 (paso 1: bugs/limpieza puntuales)

> Continúa el "paso 1" acordado al final de la Quinta sesión (rematar bugs/limpieza puntuales documentados, workflow ligero, antes de la reestructuración arquitectónica). El usuario confirmó al retomar: empezar ya por el paso 1, y adoptar las dos recomendaciones de Claude para las preguntas de alcance del paso 2 (split en paquete + API pública intacta), ver sección anterior.

## Qué se hizo

1. **Limpieza de un falso positivo propio, verificado antes de tocar nada** (commit `1474c56`). Al revisar el punto de la lista de pendientes sobre reentrancia de `_BCK`, Claude creyó detectar un bug nuevo en `zeta(Complex)`: un bloque (`storeFormatStatus()`/`storePrecision()`/`setFixedON(8)`/`exact(true)`) que parecía código vivo camuflado tras un patrón de comentario `/* * /` ... `/* */` que Claude interpretó (mal) como autocerrado línea a línea, lo que habría significado una fuga de estado global permanente en cada llamada a `zeta()`. **El usuario pidió explícitamente verificar comentando el bloque y comparar resultados antes de asumir nada.** Verificado experimentalmente (build con el bloque tal cual vs. build con el bloque eliminado, 8 valores de `s` incluyendo casos frontera, comparando también el estado `EXACT`/`FIXED_NOTATION`/`MAX_DECIMALS` antes/después con `EXACT` forzado a `false`): **resultados idénticos en todos los casos**. Al revisar por qué, se confirmó que el error era de Claude contando caracteres: la línea `/* * /` NO se autocierra (el carácter antes de la barra final es un espacio, no un asterisco contiguo), así que el comentario permanece abierto hasta la siguiente línea `/* */`, que sí cierra con un `*/` contiguo — el bloque entero era comentario válido desde el principio, sin ningún efecto observable. Se eliminó como limpieza (comentario muerto, incluida la variable `_exact_` que ni se leía), sin cambio de comportamiento. **Lección: verificar experimentalmente contra el build original antes de reportar un hallazgo como bug real, tal y como pide el propio workflow — en este caso salvó de "arreglar" algo que no estaba roto.**
2. **Bug de reentrancia de `_BCK` corregido en los 3 pares afectados** (commit `d8a9e85`): `storePrecision()`/`restorePrecision()`, `setRepres()`/`restoreRepres()` y `storeFormatStatus()`/`restoreFormatStatus()` (este último no estaba mencionado explícitamente en la lista de pendientes de la Quinta sesión, pero tenía el bug idéntico — el usuario confirmó incluirlo ya que se tocaba el mismo mecanismo). Los 3 pares usaban un único slot de backup (`*_BCK`) por bloque dentro de `State`; un store/restore anidado dentro de otro en el mismo hilo pisaba el backup de la llamada externa, y el restore externo devolvía el estado al valor intermedio en vez del original. Fix: cada bloque pasa a una pila (`ArrayDeque`) de snapshots inmutables (`PrecisionSnapshot`, `FormatSnapshot`, `Representation`) dentro de la misma `State` per-hilo; `store()` hace `push`, `restore()` hace `poll()` y aplica (o no hace nada si la pila está vacía, igual que antes cuando no había un store previo). Cambio de comportamiento deliberado y sin impacto real: `restoreRepres()` antes hacía un *swap* (togglear entre los dos últimos valores en llamadas consecutivas sin `setRepres()` de por medio); ahora hace un `pop` puro, consistente con los otros dos pares — revisado con grep en todo `src/` que ningún caller depende del toggle (siempre se usa en pares `store→restore`).

## Verificación

- **Caso no anidado** (el único que soportaba el diseño anterior): bit a bit idéntico al build de `HEAD` en los 3 pares.
- **Caso anidado** (el bug en sí): store→cambiar→store anidado→cambiar→restore interno→restore externo devuelve correctamente al valor anterior al cambio externo, no al intermedio — verificado en `storePrecision`, `setRepres` y `storeFormatStatus`.
- **Smoke test de concurrencia**: 8 hilos × 300 iteraciones con anidamiento real de `storePrecision`/`setRepres`, sin corrupción cruzada ni excepciones.
- Batería de regresión (`TestComplex01/07`, `TestGamma01`, `TestZeta01`) exit 0 en las 4, sin diferencias numéricas más allá del ruido no determinista ya documentado.

Ambos commits (`1474c56`, `d8a9e85`) tocan **solo** `src/com/ipserc/arith/complex/Complex.java` — verificado con `git diff --cached --stat` antes y después de cada `git add`.

## Ideas pendientes actualizadas tras esta sesión (paso 1 en curso)

- ~~Bug de reentrada de `_BCK` (single slot, no pila) en `storePrecision`/`restorePrecision`/`setRepres`/`restoreRepres`~~ → **Resuelto en esta sesión, commit `d8a9e85`** (incluye también `storeFormatStatus`/`restoreFormatStatus`). Nota de terminología: el usuario corrigió a Claude — en español se dice "reentrada"/"reentrante", no "reentrancia" (guardado en memoria de Claude para futuras sesiones).
- ~~`limit_inf` sin cota de iteraciones~~ → **Resuelto en esta sesión, commit `270328e`.** Al investigarlo resultó ser más grave de lo documentado: no era solo "muchas iteraciones sin cota", sino un **cuelgue real** — si `func` devuelve `NaN` en un punto de módulo infinito (habitual por `Infinity*0` en identidades trigonométricas), todas las comparaciones del bucle (crecimiento, módulo cero, la propia condición del `while`) se evalúan silenciosamente como "seguir iterando" contra ese `NaN`, sin salida posible. Reproducido con una función sintética: el build de `HEAD` se cuelga de verdad (confirmado con `timeout`, no terminó en 20s); el corregido termina en 995 llamadas. Fix: cortar el bucle en cuanto `func` devuelve `NaN` (mismo predicado `isNaN()` que usa `limit()`) + cota dura `LIM_INF_MAX_ITER=2000` como red de seguridad (deliberadamente muy por encima de las ~992 duplicaciones necesarias para desbordar `point.mod` desde `LIM_INF`, así que no cambia ningún resultado que ya convergiera). Verificado bit a bit idéntico al original en 5 casos normales (convergentes y divergentes).
- ~~`zeta_riemann_siegel(s)`/`zeta_analytic_continuation(s)`~~ → **Eliminados en esta sesión, commit `a62e012`.** Se consideró implementar la fórmula real de Riemann-Siegel (con términos de corrección asintótica) o acelerar la convergencia del segundo, pero: (a) `zeta_riemann_siegel` requeriría un trabajo de implementación numérica serio y arriesgado (términos de corrección difíciles de transcribir/validar sin tablas de ceros de zeta de referencia) para un método sin ningún caller real; (b) la versión acelerada de la fórmula de `zeta_analytic_continuation` (Euler/Hasse-Sondow) **ya existe** en el propio fichero como `zeta_havil` (por eso `zeta()` la usa a ella). Sin callers reales (confirmado con grep en todo `src/`) y sin aportar nada por encima de `zeta_havil`, se eliminaron en vez de mantenerlos documentados indefinidamente — decisión del usuario ("no aportan nada").
- ~~Bloque `boxTitle*`/`boxText*` (ASCII art) — nunca revisado por corrección~~ → **Resuelto en esta sesión, commit `80b731f`.** Primera revisión real del bloque encontró 3 bugs: `makeBoxTitle`/`makeBoxText` no garantizaban hueco para su overhead mínimo (4 y 2 caracteres respectivamente), rompiendo la alineación de la caja cuando `size` quedaba a 1-3 caracteres del título/texto (verificado: build de `HEAD` da líneas de longitud distinta dentro de la misma caja para esos casos, confirmado con un test que compara longitudes); y `boxTextRandom()` llamaba a `boxTitle1` en su rama de repliegue (inalcanzable hoy, copy-paste). Riesgo real confirmado antes de arreglar: varios tests pasan textos dependientes de valores en tiempo de ejecución (`chrono.toString()`, `dim+"x"+dim`) con `boxSize` fijo, así que el bug podía dispararse de forma intermitente según la longitud exacta resultante. Fix con `Math.max` para garantizar el hueco mínimo, sin cambiar ningún caso que ya funcionara (verificado byte a byte idéntico). **Con este commit se completan todos los puntos del paso 1 acordado al final de la Quinta sesión — el siguiente paso es el 2 (reestructuración arquitectónica).**
- Trabajo de layout `double[]` / Vector API (`jdk.incubator.vector`) — no iniciado. Fuera del paso 1 (candidato para más adelante).
- `MatrixComplex.java` y `VectorComplex.java` — no tocados ni revisados (paso 3, más adelante).
- Reestructuración arquitectónica de `Complex.java` — **en curso, ver sección "PASO 2" más abajo.**
- Limpieza de los 88 ficheros con line-endings+contenido mezclados (sesión de mantenimiento) — sigue pendiente, sin relación con el plan de `Complex.java`.

---

# PASO 2 — REESTRUCTURACIÓN ARQUITECTÓNICA DE `Complex.java` (Sexta sesión, 30 julio 2026)

> Arranca con el plan escrito y aprobado en `EnterPlanMode`/`ExitPlanMode` (proceso "pesado", como en la migración a `ThreadLocal` de la Quinta sesión), precedido de un fork de exploración que mapeó el acoplamiento real entre las secciones de `Complex.java` antes de diseñar el split — evitando un plan genérico. El plan completo queda guardado en `C:\Users\josel\.claude\plans\shimmying-scribbling-umbrella.md`.

## Decisiones de alcance (confirmadas con el usuario antes de escribir código)

- **Forma de la reestructuración**: split en paquete `com.ipserc.arith.complex` — varias clases *package-private* (config/`State`, parsing, formato, cajas ASCII, funciones especiales, cálculo), no una reorganización de un único fichero.
- **API pública**: la de `Complex` debe permanecer **100% intacta** (usada por `MatrixComplex`, `Eigenspace`, `Polynom`, `Laplace`, `Fourier`, `Z`, `Spline` y ~200 test files). Cada método que se mueve a otra clase deja en `Complex` un **delegador público de una línea** con la firma exacta actual.

## Hallazgo clave del fork de exploración de acoplamiento (antes de diseñar el split)

- **Solo el bloque `BOXES & TITLES` tiene acoplamiento cero** con el resto de la clase (ningún método toca campos privados de `Complex` ni `state()`) — la extracción más segura, elegida como Fase 2.1 para validar el patrón.
- Todo lo demás tiene dependencias reales: `FUNCTIONS`/`TRIGONOMETRICS`/`INTEGRATION & DERIVATION`/`LIMITS`/`ROUND` tocan **campos privados directamente** (`z.rep`, `point.mod`, etc.) de instancias `Complex` recibidas como parámetro, no solo de `this` — mover ese código exige reescribir esos accesos a los getters públicos ya existentes (`rep()`, `imp()`, `mod()`, `pha()`).
- `state()` lo llaman Presentación, Setters, Boolean Ops y Funciones.
- `normalizePhase()` (bajo el banner "PRESENTATION" pero es en realidad un invariante de aritmética) lo usan tanto Presentación como la aritmética core in-place — debe quedarse en el núcleo (`Complex.java`), no moverse al formateador.

## Arquitectura objetivo (6 nuevas clases *package-private* + `Complex.java` como núcleo)

1. `ComplexState` — config/precisión (`State`/`PrecisionSnapshot`/`FormatSnapshot`/`ThreadLocal`, `exact()/precision()/storePrecision()/setRepres()/...`).
2. `ComplexBoxArt` — cajas ASCII (**Fase 2.1, ya hecha**).
3. `ComplexParser` — parseo por regex de `setComplex(String)`.
4. `ComplexFormat` — `toStringRec/Pol/GNUPlot`, `printRec/Pol`.
5. `ComplexFunctions` — `power/sqrt/exp/log/gamma*/zeta*/binomialCoef/factorial` + trigonometría.
6. `ComplexCalculus` — `integrate*/derivative` + `limit*`.

`Complex.java` (núcleo, permanece): campos privados, constructores, getters, `copy()`, operaciones unarias/booleanas/aritméticas (allocantes e in-place), `round`/`trunc`, y `normalizePhase()`.

Plan de ejecución: **una fase por commit, verificada y confirmada con el usuario antes de la siguiente** (no las 6 de golpe) — de menor a mayor riesgo/acoplamiento. Fases 2.5/2.6 (funciones especiales/trigonometría, cálculo) son las más grandes y con más reescritura mecánica `campo`→`campo()`; el plan contempla replicar el proceso pesado de la Quinta sesión (posible fork en segundo plano) para esas dos.

## Fase 2.1 — `ComplexBoxArt` (commit `aab0fd3`)

Extraído verbatim el bloque `BOXES & TITLES` completo (`boxTitle1..7`, `boxText1..7`, `makeBoxTitle`, `makeBoxText`, `repeat`, `boxTitleRandom/boxTextRandom`, `printBoxTitle/printBoxText`) a la nueva clase package-private `ComplexBoxArt`, incluyendo los 3 fixes de la fase de revisión anterior de esta misma sesión (los `Math.max` de `makeBoxTitle`/`makeBoxText` y el copy-paste de `boxTextRandom`). `Complex.java` mantiene cada método público como delegador de una línea. Se eliminó el import `ThreadLocalRandom` de `Complex.java` (quedó sin uso).

Verificado: compila junto con `Complex.java`; un test suelto que imita el patrón de uso externo real (`Syseq.java` llama `Complex.repeat(...)`) da la misma salida determinista que el build original. Batería de regresión exit 0 en las 4, sin diferencias numéricas. `Syseq.java` no se pudo compilar de forma aislada por un problema de entorno preexistente y ajeno a este cambio (`Polynom.java` depende de la librería externa `JavaPlot` no presente, y `VectorComplex.java` tiene un error de sintaxis en trabajo local sin commitear del usuario, confirmado con `git status`) — cubierto por el test de uso externo equivalente.

**Incidente sin explicación durante esta fase**: el campo `VERSION` del fichero de trabajo apareció con un sufijo `" (commit 5475774)"` que Claude no añadió intencionadamente (no hay hooks de git, ni filtros `.gitattributes`, ni el fork de exploración de solo lectura lanzado antes de esta fase pueden haberlo escrito). Corregido antes de compilar/verificar/commitear (`VERSION` final: `1.11 (2026_0730_1916)`). Si vuelve a pasar en fases futuras, revisar con más detalle antes de asumir que es inofensivo.

## Fase 2.2 — `ComplexState` (commit `9d634f0`)

Movida toda la maquinaria de configuración per-hilo (clase `State` anidada, `PrecisionSnapshot`/`FormatSnapshot`, el `ThreadLocal`, las constantes `_DEF`, y los ~50 métodos de `exact()/precision()/storePrecision()/setFormatON()/setFixedON()/setScientificON()/setRepres()/getRepres()/restoreRepres()/etc.`) a la nueva clase package-private `ComplexState`. `Complex.java` mantiene cada método público como delegador de una línea.

Detalles de diseño importantes:
- **`Complex.Representation`** (el enum público, referenciado externamente como `Complex.setRepres(Complex.Representation.POLAR)` en tests) **se queda declarado en `Complex.java`** — solo la configuración `State` que lo usa se movió, no el tipo en sí. Si se hubiera movido el enum entero a `ComplexState`, se habría roto la API pública (el nombre cualificado cambiaría de `Complex.Representation` a `ComplexState.Representation`).
- `showPrecision()` se queda en `Complex.java` (mezcla valores de `ComplexState` con `LIM_INF`/`LIM_NUMDECS`/`LIM_PRECISION`, constantes propias de `Complex` no relacionadas con el estado de precisión), pero ahora llama a los getters públicos ya delegados en vez de tocar `state()` directamente.
- `normalizePhase()`/`chr()`/`formatNbr()` se quedan en `Complex.java` por ahora (Fase 2.4 moverá `formatNbr`/`chr` junto con el resto de presentación); sus llamadas a `state()` se reescribieron a los getters package-private de `ComplexState`, incluyendo un getter nuevo `representation()` (devuelve el enum, a diferencia de `getRepres()` que devuelve el `String`) para los `switch` de `toString()`/`toStringPol()`.
- Todos los call-sites que quedan en `Complex.java` (`setCre()`, la familia `toString*`/`formatNbr`, `equals`/`isZero`/`rePartNull`/`imPartNull`, y 2 sitios en `FUNCTIONS`) pasan de `state().CAMPO` a `ComplexState.getter()` — ningún acceso directo a campos de `State` fuera de `ComplexState.java`.

Verificado: compila limpio junto con `ComplexBoxArt.java`; test suelto que cubre precisión/exacto, el anidamiento real de `storePrecision`/`restorePrecision` y de `setRepres`/`restoreRepres` (confirma que el fix de reentrada de esta misma sesión sigue funcionando tras la extracción), los 3 flags de formato afectando de verdad a `toStringRec()`, y un smoke test de concurrencia (8 hilos × 300 iteraciones) sin fallos; test separado que imita el patrón de uso real de `MatrixComplex`/`Eigenspace`/etc. (`storePrecision()`→cambiar modo→calcular→`restorePrecision()`) con salida idéntica al build anterior. Batería de regresión exit 0 en las 4, sin diferencias numéricas. `TestBase01/02` no se pudieron compilar de forma aislada por la misma limitación de entorno preexistente (dependen de `MatrixComplex`/`VectorComplex`, que a su vez dependen de `JavaPlot` no presente) — cubierto por el test de patrón externo equivalente.

Nota metodológica: al comparar contra `/tmp/origbuild`, la sección de anidamiento de `storePrecision` mostró una diferencia esperada — ese build de comparación es una instantánea muy temprana de esta misma sesión (de antes del fix de reentrada ya commiteado hoy), no un problema de esta fase. Las demás secciones (precisión básica, `setRepres` anidado, formato, concurrencia) fueron idénticas.

## Fase 2.3 — `ComplexParser` (commit `7c3721f`)

Movida la lógica de parseo por regex de `setComplex(String)` (patrones `REC_PATTERN`/`POL_PATTERN` precompilados + el `switch` de interpretación de grupos capturados) a la nueva clase package-private `ComplexParser`, con un método `parse(String)` que devuelve un resultado inmutable (`Parsed`: indica si es polar o rectangular + los dos valores). `Complex.setComplex(String)` mantiene su firma pública exacta; ahora solo llama a `ComplexParser.parse(numC)`, asigna los campos según el resultado, y llama a `setRecCoord()`/`setPolCoord()` (que se quedan en el núcleo, mutan `this` directamente). El resto de `INITIALIZERS & SETTERS` (`setCre`, `setPolCoord`, `setRecCoord`, `setComplex(char,double,double)`, `setComplexRec/Pol`, `setComplexRandom*`, `integrize`) se queda sin tocar — son métodos que mutan la instancia, no lógica de parsing.

Verificado: compila junto con `ComplexState.java`/`ComplexBoxArt.java`. Test suelto con 17 entradas válidas (rectangular, polar, casos frontera como `"i"`/`"-i"`/`"3+"`/notación científica) y 4 inválidas (esperando `IllegalArgumentException`) — salida idéntica byte a byte al build original, incluidos los mensajes de excepción exactos (solo difieren las líneas del stack trace, que apuntan al nuevo fichero, como es de esperar). Batería de regresión exit 0 en las 4, sin diferencias numéricas.

## Fase 2.4 — `ComplexFormat` (commit `87f3bc1`)

Movida la lógica de presentación (`toString`, `toStringRec`/`RecWolfram`/`RecI`/`Pol`/`GNUPlot`, `formatNbr`, `chr`) a la nueva clase package-private `ComplexFormat`, con métodos `static` que reciben la instancia `Complex` como parámetro y la leen vía sus getters públicos (`rep()`/`imp()`/`mod()`/`pha()`) y `rePartNull()`/`imPartNull()` — `ComplexFormat` no puede tocar campos privados de otra instancia directamente. `Complex.java` mantiene los métodos `toString*` públicos con la firma exacta (`toString()` debe seguir viviendo en la clase por ser un override de `Object.toString()`); sus cuerpos delegan en `ComplexFormat`, pasando `this`.

Decisiones de diseño:
- `normalizePhase()`/`normalizePhase_0/1/2` **se quedan** en `Complex.java` (decisión ya tomada en la Fase 2.2): aunque vivían bajo el mismo banner `PRESENTATION`, son invariantes de aritmética usados también por las operaciones in-place, no lógica de presentación.
- `print()`/`printRec()`/`printPol()`/`println()`/etc. **no se tocan**: solo llaman a `this.toString()`/`toStringRec()`/`toStringPol()`, que siguen funcionando igual independientemente de dónde viva su implementación.
- `__NUMPAD__` (privado, usado solo por el `toStringRec` interno que se movió) gana un accesor package-private `numpad()` en `Complex.java`.

Verificado: compila junto con `ComplexState`/`ComplexParser`/`ComplexBoxArt`. Test suelto con 13 casos (pares real/imaginario puros, signos mixtos, purga de pureza con `FORMAT_NBR` on, notación fija(3)/científica(2), el switch de representación por defecto visto por `toString()`, los 3 modos de numpad, e `Infinity`/`-Infinity`) — salida idéntica byte a byte al build original en los 6 formatos. Batería de regresión exit 0 en las 4, sin diferencias numéricas.

## Fase 2.5 — `ComplexFunctions` (delegada a un fork en segundo plano, commit `4f28afe`)

El usuario pidió explícitamente delegar esta fase (la más grande, ~1150 líneas de `FUNCTIONS`+`TRIGONOMETRICS`, con más reescritura mecánica `campo`→`campo()`) a un fork en segundo plano, replicando el patrón de la migración a `ThreadLocal` de la Quinta sesión. Lanzado con instrucciones detalladas: alcance exacto (no tocar `INTEGRATION & DERIVATION`/`LIMITS`/`ROUND`, fases futuras), el riesgo técnico central (accesos directos a campos privados `rep/imp/mod/pha/cre` de parámetros `Complex` deben reescribirse a los getters públicos), el mismo ciclo de verificación de las fases 2.1-2.4, y autorización para commitear él mismo si su propia verificación pasaba (modo auto activo).

**Resultado**: el fork movió `sign/inverse/signP/signN/log/log10/logbase`, `root/sqrt/sqrroot__/exp/mod/abs/positive`, toda la familia `gamma*`, `factorial/beta`, toda la familia `zeta*`, `ChebyshevZero/binomialCoef`, y todo el bloque de trigonometría/hiperbólicas/inversas/`sinc`/`cosc`/`tanc`/`chebyshev` a `ComplexFunctions`. Dos decisiones de diseño no triviales que tuvo que tomar:
- `power(Complex)/power(double)/power(int)` eran métodos de **instancia** (únicos en estas dos secciones, todo lo demás es `static`) — se quedaron como instancia en `Complex.java` (API pública), delegando en `ComplexFunctions.power(base, ...)` con el antiguo `this` como primer parámetro explícito.
- `isInteger()`/`isIntegerPositive()`/`isIntegerNegative()`/`isIntegerPositiveZero()`/`isIntegerNegativeZero()` vivían bajo el banner `FUNCTIONS` pero son predicados sobre los propios campos de `this` (como `BOOLEAN OPERATIONS`) — **no se movieron**, siguen en el núcleo.

Limpieza incidental: eliminó los imports `Scanner`/`java.io.*` (huérfanos tras mover `zeta_primes`) y `Locale`/`NumberFormat` (huérfanos desde la Fase 2.2, sin detectar hasta ahora).

Verificado: compiló las 6 clases juntas al primer intento; reconstruyó un build de referencia **fresco** desde `HEAD` (no reutilizó ningún build antiguo de la sesión); test suelto con 155 líneas de salida cubriendo power/sqrt/exp/log, gamma/zeta en varios argumentos, trigonometría/hiperbólicas en 11 puntos, `sinc/cosc/tanc` incluyendo `z=0`, `chebyshev` en 7×5 combinaciones, `arcsin/arccos/arctan/arcsinh/arccosh/arctanh` incluyendo `|z|~1e160` — idéntico byte a byte al build de referencia. Batería de regresión estándar también reconstruida contra el build fresco: exit 0 en las 4, sin diferencias numéricas más allá del ruido de caja aleatoria ya documentado.

## Fase 2.6 — `ComplexCalculus` (commit `87b23f0`) — CIERRA EL PASO 2

Última fase: movidas `INTEGRATION & DERIVATION` (`integrate*`, `derivative`) y `LIMITS` (`limit`/`limit_inf`/`limit_Minf`, `isContinuous`, y los helpers privados `nextPoint`/`isIndetermination`/`limequ`) a `ComplexCalculus`. Mismo patrón que las fases anteriores (delegadores públicos de una línea, getters en vez de acceso directo a campos).

Caso distinto a las fases anteriores: `limit_inf` mutaba directamente `result.pha` (una **escritura**, no lectura) para sobreescribir solo la fase sin recalcular rep/imp/mod (a diferencia de `setComplexPol`, que sí los recalcularía) — no existía ningún setter público equivalente. Se añadió `Complex.setPhaRaw(double)` (instancia, package-private), documentado con el mismo contrato que la factory privada `raw()` ya existente. `LIM_NUMDECS`/`LIM_PRECISION`/`LIM_INF_MAX_ITER` se quedaron en `Complex.java` (las lee también `showPrecision()`, junto a `LIM_INF`); `ComplexCalculus` las referencia como `Complex.LIM_NUMDECS`/etc. `round(Complex,int)` tampoco se movió (lo usa también `equals()`).

**Con este commit se completa el paso 2 entero**: `Complex.java` pasó de ~4200 líneas monolíticas a un núcleo de ~2045 líneas (aritmética/campos/constructores/getters/`copy`/operaciones unarias-booleanas-aritméticas/`round`-`trunc`/`normalizePhase`) más 6 clases package-private: `ComplexState` (470 líneas), `ComplexBoxArt` (358), `ComplexParser` (116), `ComplexFormat` (184), `ComplexFunctions` (1155), `ComplexCalculus` (476). API pública intacta al 100% en las 6 fases — confirmado en cada una, ninguna de las 7 clases de librería real ni los ~200 test files necesitaron un solo cambio.

Verificado con el nivel más riguroso de todo el paso 2: build de referencia reconstruido desde `HEAD` limpio (no reutiliza ningún build antiguo de la sesión). Test con `integrate` en 7 combinaciones de signos/dirección (verificado contra la forma cerrada `(b²-a²)/2`), ambas ramas RE/IM de `integrate(Complex,Complex,...)`, `derivative`, `limit` con/sin indeterminación, `limit_inf`/`limit_Minf` (incluyendo el caso de cuelgue corregido en el paso 1 — sigue terminando en 995 llamadas), e `isContinuous` — idéntico byte a byte. Batería de regresión también contra el build de referencia: exit 0 en las 4, sin diferencias numéricas.

**Nota para la auditoría matemática pendiente** (ver instrucción del usuario más abajo): `integrate(String,String,func,numDec)` da un resultado que parece incorrecto (dispatcha a la variante `Complex,Complex` con un número de iteraciones muy distinto al esperado) — comportamiento **preexistente**, idéntico en el build de referencia, no introducido por esta fase. Candidato a revisar en la auditoría, no corregido aquí.

## Instrucción del usuario para DESPUÉS de completar el paso 2 (Fase 2.6 inclusive)

Antes de pasar al paso 3 (extender la revisión a `MatrixComplex.java`/`VectorComplex.java`/etc.), el usuario pidió explícitamente: **hacer un análisis MATEMÁTICO de todas las funciones y métodos implementados en `Complex.java` (y las clases extraídas del paso 2) para ver si se pueden mejorar/optimizar** — no se refiere a estructura de código (eso ya lo cubre el paso 2), sino a precisión numérica, estabilidad, elección de algoritmo, posibles simplificaciones o aceleraciones matemáticas. Pedido el 30 julio 2026, a falta de terminar la Fase 2.6. Tratarlo como un paso formal más (candidato a workflow pesado dado el volumen: fork de exploración primero, luego plan con `EnterPlanMode`, dada la envergadura de revisar TODAS las funciones matemáticas del fichero).

---

# AUDITORÍA MATEMÁTICA (Sexta sesión, 30 julio 2026, tras cerrar el paso 2)

> Cumple la instrucción del usuario de la sección anterior. Arrancada con dos forks en paralelo (uno para `ComplexFunctions.java`, otro para `ComplexCalculus.java` + núcleo aritmético de `Complex.java`), más una revisión propia de los ficheros restantes (`ComplexState`/`ComplexFormat`/`ComplexParser`/`ComplexBoxArt` — sin hallazgos, son config/presentación/parsing/arte ASCII puros, no hay algoritmo numérico que auditar ahí).

## Catálogo completo de hallazgos (por orden de riesgo/esfuerzo)

**Ya resueltos** (ver más abajo): bug de aliasing en `integrateRE`/`integrateIM`; `round(double,int)` usando la representación binaria exacta en vez de la decimal; `zeta_havil` sin criterio de convergencia; `binomialCoef(int,int)` inestable numéricamente; `gamma_weiertrass`/`gamma_euler` bug de `switch` + convergencia adaptativa; `zeta_reflex` eliminado; `tan`/`tanh` con identidad de ángulo doble (`cot`/`coth` deliberadamente sin tocar, ver Fix 7); `normalizePhase_0`/`normalizePhase_2` eliminados; `divides`/`dividesEq` con algoritmo de Smith; `arctan`/`arctanh`/`acotan`/`acoth` cerrado sin cambio (falsa alarma, ver "Cierre" tras el Fix 9); `zeta_re` con sumación de Euler-Maclaurin (Fix 10); `derivative` con paso `h` relativo a la magnitud del punto (Fix 11).

**Bajo riesgo / alto valor: COMPLETO** — los 8 hallazgos de esta categoría están resueltos (Fix 1-8).

**Riesgo medio: COMPLETO** — los 3 hallazgos de esta categoría están resueltos/cerrados (`arctan`/etc. cerrado sin cambio, `zeta_re` Fix 10, `derivative` Fix 11).

**Riesgo alto / decisión de alcance, pendientes:**
- Patrón general de integración/sumas de paso fijo sin convergencia adaptativa en todo `ComplexCalculus`/`gamma_integral`/`gamma_integral2` — una cuadratura de Simpson compuesta sería mucho más eficiente, pero es un cambio de algoritmo (mismos resultados "igual de correctos", no bit a bit idénticos a los actuales) que merece decidirse aparte, no como fix puntual.

## Fix 1 — aliasing en `integrateRE`/`integrateIM` (commit `5c945ed`)

**El hallazgo más grave de la auditoría, confirmado con test dirigido**: `integrateRE`/`integrateIM` hacían `integral = val;` (sin copiar) justo después de `val = func.apply(lolimit);`. Si `func` devuelve la MISMA referencia que recibe (la identidad `z->z`, cualquier función constante que devuelva un singleton compartido como `Complex.ONE`, o cualquier estilo in-place que devuelva `this`), `integral` quedaba aliasado a ese mismo objeto en vez de ser un acumulador independiente. Dos consecuencias distintas según el caso:
- Con la identidad: `integral` queda aliasado a `lolimit` mismo, que el bucle sigue releyendo como "el límite inferior fijo" mientras `integral.plusEq(val)` lo mutaba por debajo — corrompiendo el propio límite de integración a mitad de cálculo. Esto explica el resultado raro (`-2249997.75` en vez de `4.5`) que se vio al cerrar la Fase 2.6 con `integrate(String,String,...)`.
- Con una función constante que devuelve un singleton (patrón habitual, p.ej. `z->Complex.ONE`): `integral` queda aliasado al propio `Complex.ONE` **compartido por toda la aplicación**, y se corrompía de forma permanente (confirmado: quedaba en `Infinity` tras la llamada) — un bug potencialmente mucho más grave que solo "un resultado incorrecto puntual", ya que contamina estado global.

Fix: `integral = val.copy();` en ambos métodos (rompe el aliasing sin cambiar ningún resultado ya correcto), más por higiene (sin bug activo) en `integrate(double,double,...)`. Documentado como limitación conocida y no corregida: si `func` MUTA su propio argumento y devuelve esa misma referencia (p.ej. `z->z.plusEq(Complex.ONE)`), la lógica de seguimiento de posición (`nextPoint`, reutilizado y mutado in-place por rendimiento) también se corrompe — un problema distinto y más profundo (el contrato de "func no debe mutar su entrada" en todo el módulo de cálculo) sin impacto real porque ningún caller real de la librería pasa una función así.

Verificado: test suelto reproduciendo los 3 síntomas exactos contra un build de referencia fresco desde `HEAD` (confirma que el bug existía tal cual se describe) y contra el build corregido (confirma que da los valores matemáticamente correctos, con `Complex.ONE` intacto tras la llamada). Funciones no aliasantes dan resultados idénticos antes y después. Batería de regresión estándar exit 0 en las 4, sin diferencias (ninguno de esos tests dispara el bug).

## Fix 2 — `round(double,int)` usando la representación decimal (commit `885d974`)

`round(double,int)` construía el `BigDecimal` con `new BigDecimal(value)` (representación binaria EXACTA del `double`, que para la mayoría de literales decimales tiene decenas de dígitos extra invisibles en su forma decimal habitual — p.ej. `1.005` es en realidad `1.00499999999999989341...`) en vez de `new BigDecimal(Double.toString(value))` (la representación decimal "tal como se ve"), que estaba correctamente comentada justo encima en el propio código. Redondear con `HALF_UP` la representación binaria exacta redondea hacia abajo silenciosamente cada vez que el valor binario "real" cae justo por debajo del límite decimal esperado — el clásico gotcha de `BigDecimal(double)` en Java.

Confirmado con test: `round(1.005,2)` daba `1.0` en vez de `1.01`; también fallaba en `2.675/2` (`2.67` en vez de `2.68`), `0.145/2`, `1.15/1`, `0.35/1`, y su versión negativa `-1.005/2`. Afecta a `round(Complex,int)`/`roundRec`/`roundPol` (dedup de autovalores/raíces en `Eigenspace`/`Polynom`) y al criterio de convergencia de `limit()`. Fix: usar `new BigDecimal(Double.toString(value))`. Verificado contra un build de referencia fresco (los 5 casos rotos ahora correctos; los ya-correctos sin dígito 5 límite — `1.0`, `2.5`, `3.14159`, `0.0`, `100.125` — idénticos antes y después); batería de regresión exit 0 en las 4, sin diferencias.

## Fix 3 — `zeta_havil` corta al converger en vez de siempre 170 iteraciones (commit `d808dd1`)

`zeta_havil` (ruta de producción de `zeta()` para la franja crítica `-1<=Re(s)<=2`) siempre iteraba `n=0..169` sin ningún criterio de parada, pese a que el término n-ésimo decae geométricamente (factor `1/2^(n+1)`) — cada iteración de más seguía pagando un bucle interno O(n) de `power()`/`binomialCoef()` (coste total O(maxN²), ~14450 evaluaciones sin importar cuántas hicieran falta).

**Primer intento (revertido antes de comitear, lección aprendida)**: usar `equals()` (tolerancia, el mismo patrón de `zeta_re`/`zeta_ext`) para cortar. Verificado que esto SÍ cambiaba el resultado en los últimos 2-4 dígitos significativos (a veces más cerca del valor real, a veces más lejos) — parar dentro de una tolerancia más gruesa renuncia a parte de la precisión "gratis" que arrastrar las 170 iteraciones completas daba por accidente. **No es un cambio de bajo riesgo si usa `equals()`.**

**Fix definitivo**: cortar solo con **igualdad exacta de `double`** (`sum1.rep()==prevSum1.rep() && sum1.imp()==prevSum1.imp()`), no con tolerancia. Como los términos decaen geométricamente, fallar la igualdad exacta garantiza que ningún término posterior podrá mover los bits de `sum1` — en teoría, mismo resultado que las 170 iteraciones completas. Matiz descubierto al verificar: `binomialCoef(int,int)` (ya señalado como inestable en esta misma auditoría, sin corregir aún) se vuelve más ruidoso para `n` grande, así que las 170 iteraciones completas del código original no solo confirmaban la convergencia sino que seguían sumando ruido de fondo de ese `binomialCoef` inestable. Resultado: en 10 de 33 puntos de un barrido, el nuevo resultado difiere del original en el último 1-3 dígito significativo, **siempre en la dirección de más precisión** — confirmado con 3 constantes exactas conocidas (`zeta(-1)=-1/12`, `zeta(0)=-1/2`, `zeta(2)=π²/6`): el build nuevo da error **exactamente cero** en `zeta(-1)` (el original tenía error `~1e-14`).

Verificado: comparado contra un build de referencia fresco desde `HEAD` en las 3 constantes + un barrido de 30 puntos — diferencias solo al nivel de ruido de FP ya descrito. Medido ~2x de mejora de rendimiento (3.29s vs 6.51s para 1600 llamadas de prueba). Batería de regresión exit 0 en las 4, sin diferencias en los tests deterministas (que no llaman a `zeta`).

## Fix 4 — `binomialCoef(int,int)` con producto incremental estable (commit `439c243`)

Calculaba `factorial(n)/factorial(k)/factorial(n-k)`, formando hasta tres números enormes de forma independiente (`169!≈4.27e304`, cerca del techo de `double`, ya que `zeta_havil` llama a este método con `n` hasta 169) cada uno acumulando hasta ~n errores de redondeo propios antes de la división final. Fix: producto incremental de razones `C(n,k)=Π_{i=1}^{k}(n-k+i)/i` (la forma estándar estable — el resultado parcial nunca crece más allá del propio valor final), eligiendo el menor de `k`/`n-k` para minimizar multiplicaciones.

Verificado exhaustivamente contra el triángulo de Pascal exacto para `n=0..30` (todos los `k`): 0 discrepancias. Simetría exacta verificada en el rango relevante para `zeta_havil`: `binomialCoef(169,84)==binomialCoef(169,85)` bit a bit. Comparado contra el build anterior: idéntico para `n` pequeño, difiere en el último par de dígitos para `n` grande (169, 100) — ambos valores ya al límite de lo que un `double` puede representar para esa magnitud, ninguno es "el" valor exacto representable, pero el nuevo evita el camino con más ruido acumulado por construcción. Al alimentar `zeta_havil` (que ya corta con igualdad exacta), se propagan cambios adicionales de último dígito — esperado, mismo mecanismo que en el Fix 3. Batería de regresión exit 0 en las 4; `TestComplex07` (el único que ejercita `binomialCoef(int,int)` directamente, con `n`/`k` pequeños) idéntico salvo `VERSION` y ruido de caja ya documentado.

## Fix 5 — `gamma_weiertrass`/`gamma_euler`: bug de `switch` + convergencia adaptativa (commit `649ae1d`)

**Parte 1 (el bug reportado por el fork)**: mismo `switch` en ambos métodos para elegir iteraciones según `Complex.getMaxDecimals()` tenía los casos 0-3 sin `break` real (el valor iba comentado junto al `break`: `case 1: //iterations = 50000; break;`), cayendo en cascada hasta el caso 4 (1M iteraciones) sin importar la precisión pedida. Además la línea previa al switch era código muerto (el switch, exhaustivo, siempre la sobreescribía) que **dividía por cero para `getMaxDecimals()==0`** — confirmado con test: crash real (`ArithmeticException`) en el build original para ese valor, no solo ineficiencia. Fix: restaurar los `break` que faltaban y eliminar la línea muerta (con ella, el riesgo de división por cero). Ningún test usa `getMaxDecimals()` en 0..3 con estos métodos, así que no cambia ningún resultado existente.

**Parte 2 (pedida explícitamente por el usuario al revisar el fix, priorizando rendimiento)**: ambos productos convergen como `O(1/k²)` por término (mucho más lento que el decaimiento geométrico de `zeta_havil`), así que alcanzar precisión de `double` completa seguiría necesitando ~10⁸ iteraciones — de ahí la tabla ya llegaba a 50 millones. Pero para `getMaxDecimals()` bajo/medio, el producto se estabiliza a la precisión REALMENTE pedida mucho antes del límite fijo de la tabla (que solo era una estimación sin medir convergencia real). Primer intento (descartado antes de comitear, con el usuario): usar `equals()` (tolerancia ligada a la PRECISION global) como criterio de parada — se descartó porque desacopla la convergencia de los decimales pedidos (`getMaxDecimals()` en 6/7/10 convergían todos al mismo umbral global, colapsando el "mando" de precisión-por-decimales). Fix definitivo: umbral de convergencia ligado directamente a `getMaxDecimals()` (`10^-(decimals+2)`, margen de 2 dígitos), conservando el significado original de `decimals` mientras gana la salida temprana adaptativa. La tabla de iteraciones se mantiene como techo de seguridad sin cambios.

Efecto medido (mismo `z`): `decimals=6` 4300ms→20ms (~215x), `decimals=7` 7112ms→44ms (~160x), `decimals=10` 7124ms→1275ms (~5.6x). Cambio de resultado **esperado y aceptado explícitamente**: a diferencia del Fix 3 (`zeta_havil`, igualdad exacta para no cambiar nada), aquí SÍ cambia el resultado mostrado de `TestGamma01` (usa `decimals=5`, ya funcionaba bien, no era parte del bug) — el mecanismo de parada cambia de "siempre 5M iteraciones exactas" a "converger hasta ~1e-7 y parar", y ambos caminos llegan a la misma precisión aproximada pero no al mismo valor exacto. Verificado: precisión creciente con `decimals` (3→"1.270", 6→"1.271255", coincidiendo con más dígitos del valor convergido). Batería de regresión (incluyendo `TestGamma02-04`, que llaman a estos métodos directamente) exit 0 en las 7; `TestGamma02` (el más lento) pasó de no terminar en 180s a completarse en 55s.

## Fix 6 — `zeta_reflex` eliminado (commit `b4003db`)

Sesión pausada aquí para hibernar el ordenador (marca de pausa ya retirada tras retomar) y retomada en el mismo hilo. Antes de eliminarlo sin más, el usuario preguntó explícitamente si terminarlo de programar aportaría algo o si ya estaba cubierto — análisis hecho antes de decidir (a diferencia de `zeta_riemann_siegel`/`zeta_analytic_continuation`, eliminados sin este paso intermedio): la aproximación de Stirling que `zeta_reflex` intenta usar para `Γ(1-s)` solo es precisa para `|1-s|` grande (`Re(s)` muy negativo) — pero justo ahí `zeta_ext` ya converge rápido por su cuenta (su llamada recursiva a `zeta_re(1-s)` converge en pocos términos cuando `Re(1-s)` es grande). El único punto débil real de `zeta_ext` (cerca de su propio límite de dominio, `Re(s)` justo por debajo de -1 — ya anotado como hallazgo de riesgo medio pendiente) es precisamente donde `|1-s|` es pequeño, y ahí Stirling es *menos* precisa, no más. Conclusión: no llenaría ningún hueco real aunque se completara, y exigiría el mismo tipo de trabajo de validación serio que se descartó para `zeta_riemann_siegel`. Confirmado con test: da valores completamente distintos al `zeta()` correcto (ni el orden de magnitud coincide en varios casos), solo coincide por casualidad en el cero trivial `s=-2`.

Sin otras referencias colgantes en Javadocs de otros métodos (a diferencia de `zeta_riemann_siegel`, citado como ejemplo en dos `@apiNote` distintos) — solo se tocó el delegador público y la implementación. Verificado: compila limpio, batería de regresión exit 0 en las 4, sin diferencias numéricas.

## Fix 7 — `tan`/`tanh` con identidad de ángulo doble; `cot`/`coth` deliberadamente sin tocar (commit `8fb014e`)

`tan(z)=sin(z).divides(cos(z))` y `tanh(z)=sinh(z).divides(cosh(z))` recalculaban, cada uno vía sus dos mitades por separado, los mismos 4 valores reales (`sin(x)`, `cos(x)`, `sinh(y)`, `cosh(y)` para `z=x+iy`) — 8 llamadas trascendentales para lo que solo necesita 4, más una división compleja completa encima. Fix: identidad de ángulo doble, **demostrada algebraicamente antes de implementar** (multiplicando por el conjugado del denominador y usando `cos²+sin²=1`/`cosh²-sinh²=1`): `tan(x+iy)=(sin(2x)+i·sinh(2y))/(cos(2x)+cosh(2y))`, análoga para `tanh`. Solo 4 llamadas reales, denominador real (división real simple, no compleja).

**`cot`/`coth` deliberadamente NO recibieron la misma optimización.** Primer intento (`cot(z)=tan(z).inverse()`) verificado y descartado: introducía (1) pérdida de pureza para `z` puramente real/imaginario (el paso por forma polar dentro de `inverse()` calcula `cos`/`sin` de `±π/2`, no exactamente 0 en `double`, dejando un residuo espurio ~1e-16 donde la forma rectangular da 0 exacto), y (2) en el polo `z=0` esa vía daría `NaN` en vez del `Infinity` que ya da la forma actual (vía la lógica de división por cero ya establecida en sesiones anteriores). Una fórmula cerrada directa análoga a la de `tan`/`tanh` evitaría el problema de pureza pero seguiría cambiando el caso `z=0`. Decidido con el usuario: no asumir ese riesgo para una función probablemente bastante menos usada que `tan`/`tanh` — `cot`/`coth` se dejan exactamente como estaban.

Verificado: rejilla de 10×10 puntos (4 cuadrantes + ejes puros + ángulos notables como `π/4` + valores grandes/pequeños) comparada contra un build de referencia fresco — `tan`/`tanh` idénticos salvo ruido de últimos 1-2 dígitos (con una mejora incidental: `tan(π/4)` da exactamente `1.0` en vez de `0.9999999999999998`); `cot`/`coth` bit a bit **idénticos** en las 100 combinaciones (confirma que revertir el primer intento no dejó rastro). Batería de regresión exit 0 en las 4, sin diferencias numéricas.

## Fix 8 — `normalizePhase_0`/`normalizePhase_2` eliminados (commit `1465e7f`)

`normalizePhase(double)` era un dispatcher privado sobre 3 variantes de normalización de fase ([-π,π] / (-π,π] / [0,2π)). Confirmado con grep en las 7 clases del split: `normalizePhase_0` y `normalizePhase_2` tenían **cero llamadores** en todo el proyecto — solo `normalizePhase_1` ((-π,π]) se seleccionaba nunca. A diferencia de la familia `*Red__`/`sqrroot__` (documentada como muerta sin eliminar en sesiones anteriores porque entonces era código **público**, con riesgo de romper API), estas dos son **privadas**: cero riesgo al eliminarlas, así que se quitan directamente — mismo criterio que `zeta_riemann_siegel`/`zeta_analytic_continuation`/`zeta_reflex` esta sesión. Se aprovechó para fusionar el dispatcher con la única implementación superviviente (`normalizePhase_1`), eliminando una capa de indirección ya sin sentido. Se corrigió también un comentario de clase en `ComplexFormat.java` (de la Fase 2.4) que aún mencionaba el trío `normalizePhase_0/1/2`.

Verificado: test ejercitando la normalización de fase a través de operaciones aritméticas reales (`times`/`divides` que cruzan `±π`, el caso frontera fase=`π` exacto) comparado contra un build de referencia fresco — idéntico byte a byte en los 4 casos. Batería de regresión exit 0 en las 4, sin diferencias numéricas.

**Con este commit se completan los 8 hallazgos de bajo riesgo/alto valor de la auditoría matemática.**

## Fix 9 — `divides`/`dividesEq`: algoritmo de Smith + `dividesEq` gana la guarda de división por cero (commit `e81d8f9`)

## Fix 10 — `zeta_re` usa sumación de Euler-Maclaurin en vez de serie de Dirichlet directa (commit `683c917`)

`zeta_re(s)` (ruta de producción de `zeta()` para `Re(s)>2`) sumaba `k^-s` directamente, cortando cuando el último término añadido ya no cambiaba el acumulador (`equals()` con tolerancia `PRECISION=1E-13`, el mismo patrón usado en `zeta_havil` antes del Fix 3). Ese criterio solo es válido cuando los términos decaen **geométricamente**: aquí decaen **polinómicamente** (`k^-s`), así que la cola real restante (aprox. `N^(1-s)/(s-1)` por el test integral) puede ser del orden de `N` veces **mayor** que el último término sumado — el criterio de parada la subestimaba silenciosamente, sin señal de error.

**Confirmado y cuantificado** con una referencia Euler-Maclaurin independiente (validada: reproduce `ζ(2)=π²/6` a 15 dígitos): cerca de `Re(s)=2` el código original solo daba **~5-6 dígitos correctos** en vez de los ~13 que `PRECISION` promete, con el error **estabilizándose en ~3.16e-6** en vez de desaparecer al acercarse más al borde. El problema no era exclusivo del borde: `zeta(3)` (Apéry) ya tenía error `~2.3e-8`, `zeta(4)` (`π⁴/90`) `~1.9e-9` — silenciosamente peor de lo que `PRECISION` sugiere en todo el dominio, cada vez peor cuanto más cerca de `Re(s)=2`.

**Fix**: sumar los primeros `N-1=19` términos directos más la corrección analítica de la cola (fórmula de Euler-Maclaurin: `N^(1-s)/(s-1) + N^-s/2 +` 5 términos de corrección ponderados por los números de Bernoulli `B_2..B_10`). A diferencia de la serie directa, esta suma tiene tamaño **fijo** (`N=20` más 5 correcciones, ~25 potencias complejas) y su error decae como `N^(-s-2M-1)` — mejora con `N` regardless de lo cerca que esté `s` del borde, sin depender de un criterio de parada frágil.

Verificado: `N=20` comparado contra `N=100` (misma fórmula) — coincide a precisión de `double` en todo el rango probado (`Re(s)` de `2.000001` a `100`, real y complejo, incluyendo `Im(s)` hasta 50). Bonus de rendimiento no buscado: al ser tamaño fijo en vez de iterar hasta converger, deja de depender de la lentitud de convergencia cerca del borde — `zeta(2.001+5i)` pasó de ~34ms a ~85µs por llamada (~400x), y la nueva versión es simultáneamente más precisa. Batería de regresión (`TestComplex01/07`, `TestGamma01`, `TestZeta01`) exit 0 en las 4 contra un build de referencia fresco desde `HEAD`; único ruido son las cajas ASCII aleatorias ya documentadas y los valores de `s` aleatorios de `TestZeta01` (usa `setComplexRandomRec`, por diseño distintos cada ejecución).

## Cierre — `arctan`/`arctanh`/`acotan`/`acoth`: sin cambio, la sospecha de overflow era falsa alarma (sin commit de código)

Hallazgo de riesgo medio pendiente desde el catálogo inicial: posible overflow análogo al de `arcsin`/`arccos`, vía `divides()`, revisar si seguía aplicando tras el Fix 9. **Verificado que no aplicaba ni antes ni después del Fix 9** — no fue el Fix 9 quien lo resolvió, es estructural.

Las cuatro funciones son todas `log(cociente)`, y `log(z)` (`ComplexFunctions.java`) es `new Complex('C', Math.log(z.mod()), z.pha())` — solo lee `z.mod()`/`z.pha()`, nunca `z.rep()`/`z.imp()`. El `divides()` **anterior** al Fix 9 (el que calculaba `denom=that.mod*that.mod`, con el overflow ya documentado) sí producía `NaN` en `newRep`/`newImp` para divisores de módulo extremo — pero `newMod` (`this.mod/that.mod`, vía `Math.hypot` en ambos operandos) y `newPha` (resta de fases, normalizada) siempre se calculaban bien, independientemente del `NaN` rectangular. Ese `NaN` quedaba sin usar: estas cuatro funciones nunca lo leen.

Verificado empíricamente: test con `|z|` de `1e-200` a `1e300` (eje real, más un punto en `1e200+1e200i` y un punto pegado al polo de `arctanh` en `z=1-1e-15`) ejecutado contra dos builds — el actual (con el Fix 9) y uno reconstruido desde el commit anterior (`1465e7f`, `divides()` sin el algoritmo de Smith). **Resultado idéntico byte a byte en los 10+ casos**, incluyendo los puntos donde el `divides()` viejo sí generaba el `NaN` interno. No se toca ningún código; queda cerrado como no-bug.

**Parte 1 (el hallazgo original)**: `divides(Complex)`/`dividesEq(Complex)` calculaban `denom=that.mod*that.mod` para reutilizar el módulo ya calculado de forma segura vía `Math.hypot` — pero elevarlo al cuadrado reintroduce el riesgo de overflow que `hypot` evita. Confirmado: `1/(1e200+1e200i)` daba `rep=0.0,imp=-0.0` (silenciosamente incorrecto) mientras `mod` seguía siendo correcto de forma independiente — objeto internamente contradictorio. **Bonus no buscado**: el mismo problema afectaba también a divisores de módulo muy **pequeño** (`1/(1e-200+1e-200i)` daba `rep=Infinity,imp=-Infinity` en el original, por underflow de `that.mod*that.mod` a `0.0`).

Fix: **algoritmo de Smith** (el método estándar y numéricamente robusto para división compleja, nunca forma `c²+d²` directamente — elige el mayor en magnitud de `c`/`d` como pivote y usa la razón del otro sobre él, siempre `≤1` en magnitud). Verificado matemáticamente equivalente a la fórmula estándar en el rango seguro antes de implementar. Bonus: en varios casos normales resulta incluso **más preciso** que la fórmula anterior (`(3+4i)/(1-2i)` da `-1.0+2.0i` exacto en vez de `-0.9999999999999998+1.9999999999999996i`).

**Parte 2 (hallazgo adicional, encontrado al revisar el código exacto antes de implementar la Parte 1, incluido a petición del usuario)**: `dividesEq(Complex)` carecía de la guarda de división por cero que `divides(Complex)` ya tenía desde una sesión anterior. Confirmado: `nonzero.dividesEq(Complex.ZERO)` daba `pha=0.927...` (un valor finito sin sentido, el mismo `this.pha` sin cambiar) en vez del `NaN` consistente que ya daba `divides(Complex)`. Fix: `dividesEq` ahora comparte el mismo manejo explícito.

Verificado exhaustivamente contra un build de referencia fresco: ambos bugs reproducidos exactamente como se describen en el build original; en el corregido, módulos extremos dan valores consistentes, división por cero da el mismo resultado en ambos métodos, casos normales idénticos o más precisos, `Complex.ONE` intacto. Batería de regresión exit 0 en las 4, **cero diferencias numéricas** (ni siquiera ruido de FP — ningún test de la suite ejercita módulos extremos ni división por cero directamente).

## Fix 11 — `derivative` usa paso `h` relativo a la magnitud del punto (commit `5e0a2eb`)

`derivative(point, func, precision)` usaba un paso absoluto `h=10^-precision` para la diferencia central `(f(point+h)-f(point-h))/(2h)`, sin relación con la magnitud de `point`. Una vez `h` cae por debajo del ULP de `point`, `point+h` y `point-h` colapsan al mismo `double` — cancelación catastrófica silenciosa.

**Confirmado y cuantificado** con `f(z)=log(z)` (derivada exacta conocida, `1/z`) barriendo `|point|` de 1 a 1e15 y `precision` de 3 a 12: para `|point|>=1e9` con precisiones ordinarias el resultado tenía **~70% de error relativo** (un patrón `0.707...` reconocible: la resta colapsaba a puro ruido de redondeo en la dirección diagonal del paso), y para `|point|>=1e12` la función devolvía directamente **`0.0`**, sin ninguna señal de error.

**Fix**: `h=10^-precision*max(1,|point|)` — sin cambio para `|point|<=1`, escalado para puntos grandes de modo que `h` se mantenga muy por encima de la resolución de `double` independientemente de la magnitud del punto.

Verificado: el mismo barrido de magnitudes/precisiones ahora da un error relativo consistente con la precisión pedida en todo el rango (hasta `1e15`), sin el colapso a `0.7`/`0.0`. Queda un límite inherente (no un bug nuevo): combinar precisión muy alta (12) con magnitud extrema (`1e12`+) sigue degradando, porque `precision+log10(|point|)` puede superar los ~15-17 dígitos que un `double` puede representar simultáneamente — un techo de la aritmética de coma flotante, no del algoritmo. El único caller real (`TestIntegral01.java`, `point=2+2i`, `|point|~2.83>1`) cambia en los últimos dígitos del resultado impreso (paso más grande → más error de truncamiento, `~1.67e-7` en vez de `~2.08e-8`), ambos muy por debajo de los 3 decimales que pide el test — cambio esperado y aceptado. Batería de regresión (`TestComplex01/07`, `TestGamma01`, `TestZeta01`, `TestIntegral01`) exit 0 en las 5 contra un build de referencia fresco desde `HEAD`; único ruido son las cajas ASCII aleatorias y los `s` aleatorios de `TestZeta01` ya documentados.

**Con este commit se completan los 3 hallazgos de riesgo medio de la auditoría matemática.**

## Cierre — `gamma_weiertrass`/`gamma_euler`: decisión de alcance, sin cambio de comportamiento (commit `c9413c1`)

Primera de las 2 decisiones de alcance de riesgo alto, hablada explícitamente con el usuario antes de tocar código. Ambos métodos ya son correctos desde el Fix 5 (el bug de `switch` real); la pregunta era si merecía la pena acelerarlos ahora que dejaron de estar rotos.

**Análisis**: `Complex.gamma()` (la ruta de producción, la que usa el resto de la librería — `MatrixComplex`, `Eigenspace`, `Polynom`, etc.) llama siempre a `gamma_fast` (Lanczos); `gamma_weiertrass`/`gamma_euler` no los alcanza ningún caller de producción, solo `TestGamma01`-`04` directamente (y `gamma_euler` también indirectamente vía `gamma_zones`, a su vez solo usado por `TestGamma01`/`TestGamma02`). Son la implementación literal de dos fórmulas clásicas (producto de Weierstrass, límite de Euler); su convergencia `O(1/k²)` por término es la naturaleza matemática de esas fórmulas, no un defecto de implementación. Acelerarlas de verdad equivaldría a sustituirlas por algo tipo Lanczos, lo que les quitaría su valor como referencia para comparar contra la ruta rápida — a diferencia de `zeta_re` (Fix 10), aquí no hay una aceleración analítica (tipo Euler-Maclaurin) que preserve la identidad de la fórmula mientras la acelera.

**Decisión (confirmada por el usuario)**: dejarlas exactamente como están, sin más cambios de código. Se documenta el porqué directamente en el Javadoc de ambos métodos en `ComplexFunctions.java` (nota "SCOPE DECISION"), para que quede constancia junto al propio código y no solo aquí.

Sin verificación de regresión necesaria (cambio puramente de comentarios, `git diff --stat` confirma que solo se tocan líneas de Javadoc).

## Fix 12 — `integrate`/`gamma_integral`/`gamma_integral2` usan cuadratura de Simpson compuesta (commit `f91fbba`)

Segunda y última decisión de alcance de riesgo alto. A diferencia de `gamma_weiertrass`/`gamma_euler`, esta familia **sí** es la única forma de integrar de la librería (no hay un "integrate_fast" alternativo), así que la pregunta no era "¿referencia vs producción?" sino "¿merece la pena el riesgo de cambiar el algoritmo cuando nadie hoy lo necesita?". Se habló con el usuario el abanico completo: (A) cerrar sin cambio, (B) Simpson compuesto, (C) cuadratura adaptativa completa con subdivisión recursiva. Mi recomendación fue (B) — Simpson es tan "de manual" como la adaptativa, pero sin el riesgo de la subdivisión recursiva/estimación de error/límite de profundidad, y sin necesitar cambiar el método de verificación de "byte a byte" a "converge al valor analítico". El usuario, tras preguntar dos veces por la opción (C) ("es la más profesional"), confirmó ir con **Simpson compuesto** una vez expuesto el trade-off riesgo/esfuerzo.

**Cambio**: sustituye `integrateRE`/`integrateIM` (dos métodos casi duplicados que proyectaban el paso fijo sobre el eje real o el imaginario según el ángulo del segmento) por un único camino que parametriza el segmento como `punto(t)=origen+t·(destino-origen)`, `t∈[0,1]` — matemáticamente equivalente a cualquiera de las dos proyecciones para un segmento recto, maneja límites descendentes/negativos de forma nativa, y deja un solo código que verificar en vez de dos. El número de subdivisiones empieza en 10 y se dobla hasta que dos estimaciones sucesivas coinciden dentro de `10^-(numDec+2)` — al estilo Richardson: el error de Simpson es `O(h⁴)`, así que la diferencia entre una estimación y la de resolución doble es una aproximación fiable del error restante (a diferencia de comprobar si el último término de una suma de convergencia lenta cambió el acumulador, la trampa ya documentada en el Fix 10 de `zeta_re` — aquí se comparan dos estimaciones completas e independientes de la misma integral, no una suma parcial contra su siguiente término). `SIMPSON_MAX_SUBDIVISIONS` (`2^20`) actúa de red de seguridad para integrandos cuyo error no decrece con suavidad, no como camino de salida normal.

Verificado contra 6 integrales de forma cerrada conocida (real y compleja, límites ascendentes/descendentes/negativos): error a nivel de precisión de `double`, órdenes de magnitud más rápido que antes para la misma precisión nominal (`integral(sin(x))dx` en `0..π` con `numDec=12` en 4.4ms, antes habría exigido `10^14` iteraciones, inviable).

**Regresión real encontrada al verificar contra la batería completa (no un caso límite teórico)**: `TestIntegral01` integra `log(x)` en `(-1,1)`, cuyo punto medio es exactamente `x=0` (singularidad integrable, el valor real de la integral es finito, `-2+πi`). La suma de Riemann antigua nunca caía justo en `x=0` por casualidad de la deriva de redondeo al acumular el paso — no por diseño. Simpson, al parametrizar cada punto de forma independiente, cae **exactamente** en el punto medio para cualquier `n` par que se pruebe; subdividir más no lo evita nunca (`log(0)=-Infinity` contamina toda la suma). Mismo problema, más benigno, en `gamma_integral2` (en su límite superior, para `z` fuera de su dominio documentado `[1,4)`) — pasó de dar un valor finito (ya impreciso) a `Infinity`. **Fix, confirmado con el usuario antes de aplicarlo**: `evalNearOrAt()` detecta una evaluación no finita (`NaN`/`Infinity`) en un nodo de la malla y la sustituye por un vecino finito a una fracción minúscula de paso de distancia — coste cero para integrandos normales (la comprobación solo actúa si la evaluación directa no es finita). Resultado: `TestIntegral01` pasa de `-Infinity` a `-2.000011+3.141591i` (~300x más preciso que el valor antiguo `-2.003766+3.141907i`); `gamma_integral2` deja de dar `Infinity` fuera de su dominio documentado.

**Hallazgo adicional, no un defecto nuevo**: dentro de su propio dominio documentado, `gamma_integral2` converge genuinamente despacio (satura en `SIMPSON_MAX_SUBDIVISIONS` sin mejorar aunque se pida más precisión) por una singularidad logarítmica en su límite inferior (`s→0`, integrando `(-ln s)^(z-1)`) — confirmado que esto **ya pasaba** con la suma de Riemann anterior (~10⁸ iteraciones fijas y aun así solo 3-4 dígitos correctos): una limitación inherente a esa fórmula concreta con cuadratura de rejilla uniforme (Simpson o Riemann, cualquiera), no algo introducido por este cambio — la resolvería una sustitución de variable propia de esa fórmula (que la convertiría en `gamma_integral`) o cuadratura adaptativa con refinamiento local, ambas fuera del alcance decidido.

Verificado: `TestComplex01`/`07` (ruido de caja aleatoria ya documentado), `TestGamma01` (idéntico byte a byte), `TestGamma02`/`03` (`gamma_integral`/`gamma_integral2` mejoran donde antes daban `NaN` por la misma razón estructural, sin `NaN`/`Infinity` nuevos — los `-Infinity` que quedan son polos reales de Gamma en enteros negativos, ya presentes en el build anterior), `TestZeta01` (aleatorio por diseño), `TestIntegral01`/`02`/`03` exit 0 en las 9, sin `NaN`/`Infinity` nuevos, todo contra un build de referencia fresco desde `HEAD`.

**Con este commit se completan las 2 decisiones de alcance de riesgo alto. Queda cerrada toda la auditoría matemática de la Sexta sesión.**

## Próximos pasos

No queda ningún hallazgo pendiente de la auditoría matemática (8 de bajo riesgo, 3 de riesgo medio, 2 decisiones de alcance — todos resueltos o cerrados con decisión explícita del usuario). **Lección de proceso acumulada** (Fix 3, 5, 7, 9 y 12): (a) al usar un criterio de convergencia, verificar SIEMPRE si debe ser igualdad exacta o si el umbral debe ligarse al parámetro de precisión que el método ya expone (no a un ajuste global); (b) antes de reusar una operación "de alto nivel" (`inverse()`, `divides()`, etc.) como atajo de optimización, verificar que no reintroduzca pasos (conversión polar↔rectangular) que rompan la pureza exacta o cambien la representación de casos frontera (polos, ejes); (c) al revisar el código exacto antes de implementar un fix acordado, si aparece un hallazgo adicional relacionado (como la guarda que le faltaba a `dividesEq`), preguntar si incluirlo en vez de ignorarlo o aplazarlo sin más — suele ser barato de incluir en el mismo commit; (d) al rediseñar cómo se muestrea una función (nuevo esquema de cuadratura, nueva parametrización de puntos, etc.), verificar contra la batería de regresión COMPLETA antes de dar el cambio por bueno solo con las pruebas de forma cerrada preparadas de antemano — un esquema de muestreo "más limpio" (independiente en vez de acumulativo) puede exponer singularidades que el esquema anterior evitaba por pura casualidad de redondeo, no por diseño (Fix 12, `log(x)` en `(-1,1)`).

---

# CIERRE DE LA SEXTA SESIÓN — RESUMEN FINAL (30-31 julio 2026)

La Sexta sesión cubrió tres bloques de trabajo grandes, en el orden acordado al retomarla (ver "Decisión del usuario para la Sexta sesión" más arriba), con 46 commits en total (`1474c56`..`687b26a`), todos con mensaje largo en español y `Co-Authored-By: Claude Sonnet 5`, cada uno documentado aquí con su propio commit de doc inmediatamente después.

**1. Paso 1 — bugs/limpieza puntuales pendientes de la Quinta sesión** (4 fixes): reentrada de `_BCK` (single slot → pila `ArrayDeque`) en `storePrecision`/`setRepres`/`storeFormatStatus`; cuelgue real (no solo falta de cota) en `limit_inf` cuando `func` devuelve `NaN`; eliminación de `zeta_riemann_siegel`/`zeta_analytic_continuation` (sin callers reales, sin aportar nada sobre `zeta_havil`); 3 bugs de alineación en `boxTitle*`/`boxText*` (nunca revisado hasta entonces). De propina, un falso positivo propio (comentario mal interpretado en `zeta()`) verificado y descartado antes de "arreglar" algo que no estaba roto.

**2. Paso 2 — reestructuración arquitectónica de `Complex.java`** (6 fases, un commit de código + uno de doc por fase, la Fase 2.5 delegada a un fork en segundo plano): split de un fichero de ~4236 líneas en el núcleo (`Complex.java`: campos, constructores, getters, aritmética core, booleanos, `normalizePhase`) más 6 clases *package-private* nuevas en el mismo paquete — `ComplexBoxArt` (cajas ASCII, acoplamiento cero), `ComplexState` (config/precisión vía `ThreadLocal`), `ComplexParser` (parseo de `setComplex(String)`), `ComplexFormat` (presentación/`toString*`), `ComplexFunctions` (funciones especiales + trigonometría, la fase más grande), `ComplexCalculus` (integración/derivación/límites). **API pública 100% intacta**: cada método movido dejó un delegador público de una línea en `Complex.java` con la firma exacta anterior — verificado en cada fase que ningún fichero fuera de `com/ipserc/arith/complex/` (ni `MatrixComplex`, ni los ~200 test files) necesitó cambios.

**3. Auditoría matemática** (pedida explícitamente por el usuario al cerrar el paso 2): 13 hallazgos catalogados por riesgo, los 13 resueltos o cerrados con decisión explícita:
- **8 de bajo riesgo/alto valor** (Fix 1-8): aliasing en `integrateRE`/`integrateIM` (el más grave — corrompía `Complex.ONE` compartido); `round(double,int)` con el gotcha clásico `BigDecimal(double)` vs `BigDecimal(String)`; `zeta_havil` sin criterio de parada; `binomialCoef` inestable; bug de `switch` en `gamma_weiertrass`/`gamma_euler` + convergencia adaptativa; `zeta_reflex` eliminado (analizado antes de decidir, a diferencia de las eliminaciones del paso 1); `tan`/`tanh` con identidad de ángulo doble (`cot`/`coth` revertidos tras detectar pérdida de pureza y cambio de representación en el polo); `normalizePhase_0`/`normalizePhase_2` (código muerto confirmado).
- **3 de riesgo medio** (Fix 9-11, más un cierre sin cambio): `divides`/`dividesEq` con algoritmo de Smith (arregla overflow/underflow con módulos extremos, más la guarda de división por cero que le faltaba a `dividesEq`); `arctan`/`arctanh`/`acotan`/`acoth` cerrado sin tocar código (la sospecha de overflow nunca se materializó, por diseño estructural: pasan por `log()`, que no lee las partes rectangulares); `zeta_re` con sumación de Euler-Maclaurin (el hallazgo más sutil: no era "lenta", era silenciosamente imprecisa — solo 5-6 dígitos correctos en vez de 13 cerca de `Re(s)=2`); `derivative` con paso `h` relativo a la magnitud del punto (el paso absoluto colapsaba a ~70% de error o a `0.0` para `|point|>=1e9`).
- **2 decisiones de alcance de riesgo alto** (habladas explícitamente con el usuario antes de tocar código, ninguna aplicada sin confirmación previa): `gamma_weiertrass`/`gamma_euler` cerrados sin cambio (formulas clásicas, su lentitud es su naturaleza matemática, ningún caller de producción las alcanza); `integrate`/`gamma_integral`/`gamma_integral2` con cuadratura de Simpson compuesta (Fix 12 — se sopesaron 3 opciones, el usuario preguntó dos veces por la adaptativa completa antes de decidirse por Simpson compuesto tras exponer el trade-off riesgo/esfuerzo; al verificar contra la batería completa apareció una regresión real no anticipada, `log(x)` cayendo exactamente en su punto medio singular, resuelta con un fallback a un vecino finito).

**Estado final**: `VERSION` en `1.30 (2026_0731_0007)` (empezó a rastrearse a mitad de sesión, commit `5475774`, regla de bump-por-commit adoptada a partir de ahí). Batería de regresión estándar (`TestComplex01/07`, `TestGamma01/02/03`, `TestZeta01`, `TestIntegral01/02/03`) exit 0 en todas, sin diferencias más allá de las ya documentadas (ruido de caja ASCII aleatoria, `s`/valores aleatorios por diseño en algunos tests) — verificado en cada commit contra un build de referencia fresco desde `HEAD`, nunca reutilizando un build antiguo de la sesión.

**Qué queda genuinamente abierto, sin tocar esta sesión** (candidatos para la próxima):
- Trabajo de layout `double[]`/Vector API (`jdk.incubator.vector`) — no iniciado, mencionado desde sesiones anteriores.
- `MatrixComplex.java`/`VectorComplex.java` — no revisados (el "paso 3" que el usuario mencionó al principio de esta sesión: extender la revisión más allá de `Complex.java`).
- Limpieza de los 88 ficheros con line-endings+contenido mezclados (sesión de mantenimiento de repositorio, 29 julio) — sigue pendiente, sin relación con el trabajo de `Complex.java`.

**Lecciones de proceso acumuladas esta sesión** (ver también el párrafo "Lección de proceso acumulada" en "Próximos pasos" arriba, con el detalle de (a)-(d)): verificar experimentalmente antes de reportar un hallazgo como bug real (el falso positivo de `zeta()`); un criterio de convergencia por tolerancia solo es válido si los términos decaen geométricamente, nunca si decaen polinómicamente o si el remanente puede ser mucho mayor que el último término añadido; reutilizar una operación de "alto nivel" como atajo de optimización puede reintroducir pasos que rompen la pureza exacta; un rediseño del muestreo de una función puede exponer singularidades que el esquema anterior evitaba por pura casualidad de redondeo, no por diseño — verificar SIEMPRE contra la batería completa, no solo contra los casos de prueba preparados de antemano.

---

# SÉPTIMA SESIÓN — EN CURSO (31 julio 2026), pausada a mitad de trabajo

**Punto de partida**: al retomar "paso 3" (mencionado como pendiente en el cierre de la Sexta sesión: revisar `MatrixComplex.java`/`VectorComplex.java`), el árbol de trabajo tenía ~157 ficheros sin commitear que nadie había documentado. Investigación antes de tocar nada:

- **No era solo el ruido de line-endings pendiente** (los "88 ficheros" mencionados en el cierre de la Sexta sesión) — con `git diff -w` (ignora espacios) seguía habiendo cambios de contenido reales: borrado completo de `Vector.java` (789 líneas), cambios reales en `MatrixComplex.java` (1301 líneas con `-w`), `Eigenspace.java` (226), `SVDfactor.java` (747), etc.
- **Era una migración real a medias**: `Vector` (paquete `com.ipserc.arith.vector`) → `VectorComplex` (paquete nuevo `com.ipserc.arith.vectorcomplex`), con features nuevas de propina en `MatrixComplex`/`Eigenspace`/`SVDfactor`. Los ficheros tenían `mtime` del 29 de julio — **anterior** a toda la Sexta sesión (30-31 julio), que nunca la tocó.
- **Confirmado con el usuario**: hubo una interrupción de ejecución el día anterior (30 julio) que dejó `VectorComplex.java` con código roto: (1) un fragmento de código de `TestVector07.java` pegado dentro del Javadoc de `oppsite()` (basura inerte, no rompía compilación); (2) `rotationD()`/`rotationC()` a medio escribir, con un `;` que faltaba — esto sí rompía la compilación (los únicos 3 errores de `javac` en todo el árbol estaban ahí).
- **Al listar también los ficheros sin trackear** (`git status --short`, no solo `M`/`D`) apareció una pila mucho mayor y no relacionada, **dejada fuera de esta sesión por decisión explícita del usuario**: 14 archivos `.7z` (snapshots desde 2019 hasta 2025), ficheros de IDE (`.classpath`, `.project`, `.vscode/`), directorios enteros (`bin/`, `data/`, `doc/`, `Cartas/`, `Results/`, `CombinationCalculate-master/`), notas sueltas (`README.txt`, `LEEME.txt`, etc.), una migración paralela distinta también a medias (`SchurCalc.java` borrado ↔ `Schurfactor.java`+`TestSchur00/01.java` sin trackear, tema Schur, sin relación con Vector), y un `Eigenspace.java.(copia)` (backup manual, probablemente del propio usuario). **Nada de esto se ha tocado.**

## Trabajo completado y comiteado esta sesión (4 commits, `15af1f2`..`6d0aaa5`)

1. **`15af1f2`** — Migración completa `Vector`→`VectorComplex`. Arregla la corrupción de la interrupción de ayer (limpia el Javadoc de `oppsite()`, completa `rotationD()`/`rotationC()`). Implementación elegida para `rotationD`/`rotationC`: generalización estándar de `rotation2D` a n dimensiones — cadena de `dim()-1` rotaciones de Givens en planos consecutivos `(0,1),(1,2),...,(n-2,n-1)`, una por ángulo de la lista (real para `rotationD`, complejo para `rotationC`), vía un helper privado `rotatePlane(i,j,angle)`. De propina, arregla un bug real en `rotation2D` (matriz de rotación no se inicializaba como identidad → para `dim()>2` las coordenadas fuera del plano de rotación se ponían a cero en vez de conservarse; ya había una línea `initMatrixDiag(1,0)` comentada, solo hacía falta descomentarla). Verificado: compila limpio, norma preservada exactamente (`diff=0.0`) rotando un vector 4D con 3 ángulos, `rotationD`/`rotationC` con ángulos reales dan resultado idéntico, caso de control manual exacto. Incluye 16 ficheros: `Vector.java`(borrado)/`VectorComplex.java`(nuevo)/`SchurCalc.java`(borrado, dependía de la API vieja `eigenA.vector(0)`)/`TestVector01-07.java`/`TestNorm01.java`/`matesJosete.java`/`FR_2014_0629...java`/`geom/Line,Plane,Point.java`. `VectorComplex.VERSION` → `1.4 (2026_0731_1200)`.
2. **`796825c`** — `MatrixComplex`: métodos nuevos (`power`/`ppower`/`power_` con `int`/`double`/`Complex`, `exp_()`, trig elemento-a-elemento `ssin`/`ccos`/`ttan`/`ssinh`/`ccosh`/`ttanh` con variante estática cada una, `llog`/`llog10`/`llogbase`/`logbase`, `plusMat`/`minusMat` con escalar, `minor(row,col)`, `majorIL()`, `orthogonalize()`/`orthonormalize()`, `kroneckerprod`, `quicksortdown`, helper `trace(...)`), más el rename `initMatrixRandomInteger`→`initMatrixRandomInt` (53 ficheros, incluye ~50 tests que solo actualizan la llamada). `VERSION` → `1.16 (2025_0131_2358)`.
3. **`d6e038e`** — `Eigenspace`: `order` pasa a estático con setters explícitos (`setOrderDOWN`/`setOrderUP`, antes fijo a `DOWN` dentro de `calculate()`), `normalizeVectors` estático con `setNormalize`/`getNormalice` (antes se normalizaba siempre que el determinante no fuera cero, sin forma de desactivarlo), métodos nuevos `eigenvector(int)`, `getOrder()`, `check()` (batería de diagnóstico). `VERSION` → `1.5 (2025_0319_2345)`.
4. **`6d0aaa5`** — `SVDfactor`: consolida `SVDmethod` de `{NONE,FULL,REDUCED,IDENTITY,IDENTMIX,IMAGINARY}` a `{NONE,SVD,REDUCED}`; `factorizeIDENTITY()`→`factorizeSVD()` pasa a ser el método primario; elimina `factorizeFULL`/`factorizeIDENTMIX`/`factorizeIMAGINARY` (sin uso tras la consolidación). Añade `orientMatrixLE/GT/GE`. `VERSION` → `1.2 (2025_0417_1630)`.

Cada commit verificado por separado con `javac` limpio (excluyendo los 4 ficheros de la nota de abajo) antes de comitear.

**Fuera de alcance, no tocado, pre-existente en el mismo WIP (sin relación con el trabajo de esta sesión):**
- `Jordan.java`/`solveV4.java`/`TestJordan01-02.java`: llaman a `values()`/`vectors()`, ya no existen en `Eigenspace`.
- `matesJosete.java`: llama a `base.base(String)` como método de instancia (nunca existió así) — el resto del fichero sí se migró a `VectorComplex` en el commit 1.
- `Testproducts01.java`: espera `tensorprod` en `MatrixComplex` (solo existe en `VectorComplex`) — el resto (rename `initMatrixRandomInt`) sí se comiteó en el commit 2.
- `TestVector01.java`: llama a `.determinant()` sobre el resultado de `kroneckerprod` (no cuadrado) → falla en tiempo de ejecución (no es fallo de compilación). Ya estaba así antes de esta sesión.
- `Z.java` (paquete `signal`): no compila ya en `HEAD` de antes de esta sesión, sin relación.

## Los 19 ficheros sueltos — revisados y cerrados (commits `1499cc2` y descarte de `.gitignore`)

Al retomar, se revisó cada uno de los 19 ficheros sueltos uno a uno. Resultado: 18 eran arreglos legítimos, sin relación entre sí pero cada uno con causa identificada, comiteados juntos en **`1499cc2`**:

- **Errores de compilación preexistentes en `HEAD`** (anteriores a todo este WIP, no causados por nada de esta sesión): `TestInterpolation04.java` (`Complex.PI` es un `Complex`, no un `double` — `Complex.PI/(2*numPoints)` no compila en Java — fix: `Math.PI`); `dnrPolynom.java` (`myPolynom.plot(loLimit,upLimit)` no tiene ese overload — fix: `plotExpression(double,double)`, que sí existe); `Jordan.java` (`cMatrix.solve(true)` no tiene ese overload — fix: `solve()`; el fichero sigue sin compilar por el motivo ya documentado, `values()`/`vectors()`, sin relación); `Laplace.java` (migración `com.ipserc.duration.Duration`→`com.ipserc.chronometer.Chronometer`, el mismo patrón que `Vector`→`VectorComplex` — explica por qué `Z.java` seguía roto, a él no le llegó este mismo arreglo).
- **Fix real de datos obsoletos** (no de compilación): `TestGram05.java` había perdido la línea `gnMatrix = gMatrix.normalize();` en el bloque "Gram-Schmidt Gauss", así que reutilizaba el `gnMatrix` del bloque anterior (Gram-Schmidt Modified Full) para el cálculo de determinante/unitariedad. Restaurada, igual que en los otros 3 bloques del mismo fichero.
- **Limpieza inocua, sin efecto funcional**: imports sin usar eliminados (`Polynom.java`, `Diagfactor.java`, `plotFunc01/04/06/07/09.java`), typos de comentarios con acentos corregidos (`TestTaylorSeries03/07.java`), rutas de comentario `complexarith`→`complexarith_github` (`TestZeta04.java`, coherente con el mismo rename visto en `TestEigenV18.java` en el commit 3), y ampliación de casos de prueba en `TestTaylorSeries07.java` (variables renombradas para claridad, más matrices de prueba, sin romper nada).

El 19º, **`.gitignore`** (comentaba `*.class`), se descartó con `git checkout -- .gitignore` a petición del usuario tras preguntarle — sin contexto que lo explicara, aislado del resto, y con riesgo real de empezar a trackear sin querer los `.class` de `bin/` (que ya existen sin trackear en la pila descubierta esta sesión). Vuelve a estar como en `HEAD`.

**Verificado**: compila limpio (`javac`, 0 errores) excluyendo los mismos 4 ficheros ya documentados como rotos por motivos no relacionados (`Jordan.java`, `matesJosete.java`, `Testproducts01.java`, `Z.java`).

**Con esto, el árbol trackeado queda completamente limpio** (`git status --short` sin ninguna `M`/`D`/`A` restante) — solo queda la pila de contenido sin trackear, dejada fuera de alcance por decisión explícita del usuario (ver más abajo). **Con esto se cierra la Séptima sesión.**

**Trabajo aún sin empezar** (heredado de sesiones anteriores, sigue abierto):
- Limpieza de los ficheros con line-endings mezclados (nota de esta sesión: **todos** los ficheros trackeados que tenían diferencias de EOL también tenían cambios de contenido reales — no quedó ningún fichero de "solo EOL" suelto entre los ya comiteados; sigue sin explorarse si queda algo de esto en la pila de sin-trackear o en ficheros aún no tocados).
- Trabajo de layout `double[]`/Vector API (`jdk.incubator.vector`).
- La pila grande de contenido sin trackear (archivos `.7z` desde 2019 hasta 2025, ficheros de IDE — `.classpath`/`.project`/`.vscode`—, directorios `bin/`/`data/`/`doc/`/`Cartas/`/`Results/`/`CombinationCalculate-master/`, notas sueltas, una migración paralela distinta para Schur — `SchurCalc.java` borrado ↔ `Schurfactor.java`+`TestSchur00/01.java` sin trackear —, y un `Eigenspace.java.(copia)`) — decisión explícita del usuario de dejarla fuera por ahora, sin inventariar, pendiente si se retoma en el futuro.
- `Jordan.java`/`solveV4.java`/`TestJordan01-02.java`, `matesJosete.java` (el `base.base(String)`), `Testproducts01.java` (el `tensorprod` en `MatrixComplex`), `TestVector01.java` (el `.determinant()` sobre `kroneckerprod` no cuadrado), `Z.java` — los 4+1 ficheros con errores preexistentes documentados, ninguno arreglado esta sesión, todos sin relación entre sí.

---

# OCTAVA SESIÓN — AUDITORÍA MATEMÁTICA DE `MatrixComplex.java` (31 julio 2026), EN CURSO

> Arranca el "paso 3" propiamente dicho: la revisión matemática rigurosa (no solo migración/features) que todas las sesiones anteriores dejaron pendiente para `MatrixComplex.java`/`VectorComplex.java`. Mismo proceso que en las fases grandes de `Complex.java`: fork de exploración primero (para priorizar con datos reales), luego decidir el orden con el usuario, ejecutar hallazgo a hallazgo con el workflow ligero (resumen→confirmación implícita al elegir el hallazgo→`Edit`→compilar→verificar contra build de referencia→batería de regresión→bump `VERSION`→commit de un único fichero→reportar).

## Exploración inicial (fork en segundo plano, antes de tocar nada)

Mapeó `MatrixComplex.java` (6526 líneas) en bloques temáticos (constructores/inicializadores en 1-745, aritmética 1298-1836, funciones matriciales por Taylor 1836-3129 —el bloque más grande, incluye las funciones nuevas de la Séptima sesión, sin cubrir en detalle en esta pasada—, normas/orden 3129-3296, operadores unarios/determinante/inversa 3296-4172, sistemas de ecuaciones 4172-4616, rango/`majorIL` 4616-5830, polinomio característico 5830-6254, transformaciones elementales/Gram-Schmidt 6254-6498) y priorizó hallazgos:

- **Alto valor, confirmado**: 25 puntos con `System.err.println(...); System.exit(1);` — mismo antipatrón que `Complex.java` (Cuarta sesión, `bd1b3fd`), con 60 call-sites externos expuestos (`Eigenspace`, `SVDfactor`, `Diagfactor`, `Jordan`, `VectorComplex`, ~30 tests).
- **Alto valor, reproducido**: `rank2()` puede matar la JVM vía `Polynom.solve()` (`NaN` en Durand-Kerner → `System.exit(10)` en `Polynom.java`) — fix real fuera de este fichero, `rank2()` no es el default.
- **Riesgo medio**: pivoteo parcial en `inverse()`/`triangleUp/Lo` solo se activa si el pivote es EXACTAMENTE cero, no si es simplemente pequeño — probable causa raíz de la imprecisión ya reconocida por el propio código en matrices mal condicionadas (`TestIllConditioned01.java`).
- **Verificado y descartado**: el bloque `base(String)`/`base()` "código muerto" es el mismo patrón de falso positivo que `zeta()` en `Complex.java` (Sexta sesión, `1474c56`) — un Javadoc mal cerrado, intencionadamente inerte, no un bug. Sin aliasing peligroso de arrays (a diferencia del bug más grave de `Complex.java`). `determinant()` ya usa Gauss O(n³), no cofactores. El comentario "TEST FAILED" en `rank1()` es un log histórico ya resuelto.
- **Sin cubrir en esta pasada**: el bloque TAYLOR'S SERIES completo y EQUATION SYSTEMS/CHARACTERISTIC POLYNOMIAL en detalle línea a línea — candidatos para la siguiente pasada.

El usuario eligió empezar por el hallazgo de `System.exit()`.

## Hallazgo 1 — `System.exit()` → `IllegalArgumentException` en `MatrixComplex.java` (commit `cd49ced`)

Los 25 puntos (`plus`/`minus` con dimensiones incompatibles, `power(MatrixComplex)` no cuadrada/distinta dimensión, `exp`/`trigonTaylor`/`trigonHyperbolycTaylor`/`logTaylor`/`logMercator`/`logHat` sobre matriz no cuadrada, `p_norm` con orden≤0, `trace`/`cotrace` no cuadrada, `minor`/`cofactors` con índice de pivote fuera de rango —2 sitios cada uno—, `determinantGauss`/`determinant3`/`determinantAdj` no cuadrada, `subMatrix`/`subMatrixAug` con rango fuera de la matriz —2 sitios cada uno—, `charactPoly`/`cofactor` no cuadrada) sustituidos por `throw new IllegalArgumentException(msg)`, eliminando el `System.err.println` redundante. Mismo cambio de contrato que `Complex.setComplex()` (Cuarta sesión): antes mataba el proceso, ahora lanza una excepción capturable.

Verificado: camino válido (los 12 métodos con caso normal) idéntico byte a byte contra un build de referencia (`HEAD`, antes del fix). Camino inválido: 22 casos probados (cubren los 25 puntos), los 22 lanzan `IllegalArgumentException` con el mensaje esperado, proceso vivo después. Batería de regresión (`TestComplex01/07`, `TestGamma01`, `TestZeta01`, `TestMatrixComplex01`, `TestMatrixOperations01`, `TestVector02/03/05/06/07`, `TestEigenV18`, `TestSVD03`) exit 0 en las 13.

**Hallazgo adicional durante la verificación** (hablado con el usuario antes de tocar código): al probar `sin()`/`cos()` sobre matriz no cuadrada, el proceso moría igual — no por `MatrixComplex`, sino porque esos métodos (y `tan`/`sinh`/`cosh`/`tanh`) intentan diagonalizar primero vía `new Diagfactor(this)`, y `Diagfactor.diagonalize()` tenía su propio `System.exit(-1)` que se dispara ANTES de llegar al guard ya arreglado de `trigonTaylor`/`trigonHyperbolycTaylor` (que sí es alcanzable, y ya funciona, llamando directamente a `sinTaylor()`/`sinhTaylor()`). Mismo patrón confirmado con grep, sin tocar, en `Jordan.java` (3 sitios), `Polynom.java` (el de `rank2()`), `geom/Plane.java` y `VectorComplex.java`.

Bump `VERSION` de `MatrixComplex.java` a `1.17 (2026_0731_1900)`.

## Hallazgo 1 (continuación) — `Diagfactor.diagonalize()` → `IllegalArgumentException` (commit `83e396d`)

El usuario confirmó ampliar el alcance solo a este fichero (el que bloqueaba `sin()`/`cos()`), dejando `Jordan.java`/`Polynom.java`/`geom/Plane.java`/`VectorComplex.java` fuera por ahora. Mismo fix: `System.out.println(...); System.exit(-1);` → `throw new IllegalArgumentException(...)`. Como `diagonalize()` se llama también desde 2 de los 3 constructores, la excepción se propaga con normalidad fuera del constructor (sin problema de construcción parcial, `complexMatrix` ya estaba asignado antes de la llamada).

Verificado: `Diagfactor(nonSquare)` y `nonSquare.sin()`/`cos()` (las 2 entradas públicas afectadas) lanzan ahora la excepción, capturable, proceso vivo después en los 3 casos. Camino válido (factorización de una matriz diagonalizable 2×2 + `sin()`/`cos()` sobre ella) idéntico byte a byte contra build de referencia. Batería de regresión (`TestComplex01/07`, `TestGamma01`, `TestZeta01`, `TestMatrixComplex01`, `TestEigenV18`) exit 0 en las 5; `TestDiag`/`TestDiag01` exit 10 en **ambos** builds (el `System.exit(10)` preexistente de `Polynom.java`, ya documentado arriba, sin relación — no es una regresión).

Bump `VERSION` de `Diagfactor.java` a `1.3 (2026_0731_1930)`.

## Hallazgo 2 — pivoteo parcial proactivo en `inverse()`/`triangleUp()`/`triangleLo()` (commit `db4c912`)

Los 3 métodos base de eliminación gaussiana solo pivotaban cuando el pivote actual era EXACTAMENTE cero (`equals(0,0)`); un pivote simplemente pequeño pero no nulo (p.ej. `1e-9`, fuera de la tolerancia `~1e-11` de `Complex.equals()`) nunca disparaba el swap. **Confirmado y cuantificado**: `A=[[1e-9,1],[1,1]]` daba `A.inverse()` con error relativo `~8.17e-8` frente al valor analítico exacto (`A·A⁻¹` se alejaba de la identidad en esa magnitud) — muy por encima del ruido de `double` (`~1e-15`) esperable. Además, `triangleUp()`/`triangleLo()` ni siquiera usaban `partialPivot()` (máximo módulo) cuando sí disparaban el swap — usaban `locateSwapRowUp/Down` (primera fila no nula), no la de mayor magnitud. `triangleUp()`/`triangleLo()` alimentan `determinant()`/`determinantGauss()` y **`rank1()`** (el método de rango por defecto) — causa raíz probable de la imprecisión que el propio código ya reconocía ahí.

**Fix** (alcance acordado con el usuario: los 3 sitios de una vez): en los 3 métodos, se pivota SIEMPRE a la fila de mayor módulo de la columna actual, no solo cuando el pivote es exactamente cero. `inverse()` ya usaba `partialPivot()` (correcto) pero solo bajo la guarda "pivote==0" — se quita la guarda en el paso hacia adelante de Gauss-Jordan (el paso hacia atrás se deja igual: en ese punto la matriz ya es triangular superior, así que `partialPivot()` ahí solo podría devolver la propia fila `k` o `-1`, nunca una fila real distinta que intercambiar). `triangleUp()` sustituye `locateSwapRowUp()` por `partialPivot()`, sin guarda. `triangleLo()` mismo cambio pero con un helper nuevo, `partialPivotUp(int)` (privado, espejo de `partialPivot()` buscando desde la fila 0 hasta `rowEnd`, ya que `triangleLo()` itera/elimina en la dirección opuesta).

Verificado: el caso cuantificado pasa a dar `A·A⁻¹` idéntico a la identidad (error relativo `0.0`). Batería de 12 matrices fijas (reales/complejas, 2×2 a 4×4, bien condicionadas) comparando `determinant()`/`rank()`/`inverse()` contra build de referencia: idénticos salvo diferencias de signo de cero negativo (`-0.0` vs `0.0`) en la comprobación `A·A⁻¹`, artefacto esperado del distinto orden aritmético con un pivote distinto (igualmente válido), no una discrepancia real. `triangleUp()`/`triangleLo()` SÍ cambian su representación intermedia exacta (distinto orden de filas) para las mismas matrices — esperado y correcto, ambas son triangularizaciones válidas; `determinant()`/`rank()`/`inverse()` (invariantes a la permutación de filas, corrigen el signo vía `mSign`) no cambian. Batería de regresión (29 tests, con timeout individual) exit 0 en todos — `TestDeterminant05` cuelga en AMBOS builds (preexistente, sin relación), `TestRank01-04` exit 10 en ambos (el `System.exit(10)` ya documentado de `Polynom.java`, tampoco relacionado).

Bump `VERSION` de `MatrixComplex.java` a `1.18 (2026_0731_2030)`.

## Exploración del bloque TAYLOR'S SERIES (fork en segundo plano)

Mapeó en detalle el bloque de funciones matriciales por Taylor (`exp`/`log*`/trig/hiperbólicas). Hallazgos:

- **Crítico, confirmado**: `normalize2PI()` (usada por `sin()`/`cos()`/`tan()`/`euler()`/`sinEuler()`) reduce la matriz por su **norma euclídea global**, cuando la periodicidad de `sin`/`cos` es por autovalor, no por la norma conjunta — da resultados silenciosamente incorrectos para matrices no diagonales/no diagonalizables con norma grande. Confirmado con Jordan `[[50,1],[0,50]]`: `J.sin()` da `[0.906,0.0096;0,0.906]` frente al valor exacto `[-0.262,0.965;0,-0.262]`. `sinh`/`cosh` NO tienen este bug (correctamente no usan `normalize2PI`). **Sin empezar, candidato para retomar.**
- **Crítico, confirmado y ya arreglado (parcialmente, ver hallazgo 3 abajo)**: `log()` puede devolver `Infinity`/`NaN` en silencio para matrices defectuosas — mismo patrón de fondo que el que más problemas le ha dado al usuario (serie de Mercator/Taylor con cambio de variable de convergencia limitada).
- **Riesgo medio**: `trigonTaylor`/`trigonHyperbolycTaylor`/`exp_()` sin ningún detector de divergencia (hasta 100 millones de iteraciones posibles sin parada anticipada), a diferencia de la familia `log*` que sí tiene un detector (aunque antes fallaba en silencio).
- **Verificado y descartado**: `exp()`/`exp_()` sí escala correctamente (scaling-and-squaring, confirmado exacto contra Jordan defectuoso); la familia elemento-a-elemento (`ssin`/`ccos`/etc.) correcta, sin aliasing.
- Sin cubrir: `power_`/`ppower` (ruta Taylor de `power()` para matrices defectuosas), rendimiento de `power(cNorma)` en `exp_()`.

## Hallazgo 3 — `logTaylor()`/`logMercator()`/`logHat()` lanzan excepción al divergir en vez de `Infinity`/`NaN` en silencio (commit `2617010`)

Diagnóstico exacto del problema que el usuario confirmó que más le ha costado: `logTaylor()`/`logMercator()` reducen la matriz por `factor=||A||` (norma euclídea, escalar real positivo) y expanden `log(1∓x)` con `x=I-A/||A||` (o `x=A/||A||-I`). Esa serie solo converge si el autovalor de `x` tiene módulo<1 — solo ocurre si el autovalor dominante de `A` está cerca de `+||A||` en el plano complejo. Para autovalores negativos, complejos, o de fase distinta, diverge: no es un problema de magnitud, es de signo/fase relativo a un escalar siempre positivo.

**Confirmado y cuantificado**: `A=[[-50,1],[0,-50]]` (autovalor -50, defectuosa) da autovalor de `x`=**1.707** (fuera del disco unidad); el mismo Jordan con autovalor +50 da **0.293** (converge). El detector de divergencia ya existente (heurística `accumulator>500`) al dispararse devolvía `this.divides(Complex.ZERO)` — confirmado con el mismo Jordan defectuoso: `J.log()` daba `[-Infinity,Infinity;NaN,-Infinity]` frente al valor exacto `[3.9120+3.1416i,-0.02;0,3.9120+3.1416i]`, sin ninguna señal de error.

**Decisión de alcance hablada con el usuario** (2 opciones expuestas): (1) dejar de mentir en silencio — acotado, bajo riesgo; (2) arreglar la convergencia de verdad vía scaling-and-squaring inverso (MATLAB `logm`/Higham: raíces cuadradas sucesivas para acercar autovalores a 1, sumar ahí, deshacer la escala) — **sustancial, con riesgos propios documentados en memoria** (necesita raíz de matriz que no existe, requiere `Schurfactor.java` que está sin terminar, elección de rama consistente en raíz Y logaritmo, amplificación de error vía `2^s`, verificación mucho más débil sin oráculo analítico para matrices defectuosas genéricas). **El usuario eligió la opción 1 ahora y pidió explícitamente recordar la opción 2 para cuando se retome la auditoría matemática** — guardado en memoria persistente (`complexarith_matrixcomplex_notas_usuario.md`), no solo aquí.

**Fix**: los 3 detectores de divergencia lanzan `IllegalArgumentException` en vez de `this.divides(Complex.ZERO)`. No arregla la convergencia — `log()` sigue sin funcionar para matrices defectuosas con autovalor mal orientado — pero deja de devolver basura sin avisar.

Verificado: caso divergente (Jordan autovalor -50) lanza la excepción esperada vía `log()` y vía `logTaylor()` directo, capturable, proceso vivo después. Caso convergente (mismo Jordan, autovalor +50) idéntico al valor analítico exacto, antes y después del fix. Caso diagonalizable (vía `Diagfactor`, no pasa por `logTaylor`) inafectado. Batería de regresión mayormente exit 0; **2 tests cambian de comportamiento pero no son regresiones**: `TestTaylorSeries07.java` tenía una matriz compleja fija cuyo `log()` ya daba resultado incorrecto sin comprobar (ahora lanza la excepción, exactamente el bug diagnosticado); `TestTaylorLogExp01.java` usa matrices aleatorias — la ejecución nueva topó con un caso divergente de `log()`, la original (otra matriz aleatoria) ya fallaba por el `Arithmetic Overflow` preexistente de `Polynom.java` — ambas ya estaban rotas antes de este fix, solo cambia cuál falla se manifiesta primero.

Bump `VERSION` de `MatrixComplex.java` a `1.19 (2026_0731_2130)`.

## Hallazgo 4 — `normalize2PI()` eliminado, corrompía `sin()`/`cos()`/`tan()`/`euler()` para matrices defectuosas (commit `f681881`)

`normalize2PI()` reducía la matriz completa "módulo 2π" usando su norma euclídea GLOBAL (escalar real positivo) y reescalaba toda la matriz por ese factor. Matemáticamente inválido: la periodicidad de `sin`/`cos` es **por autovalor** (`sin(λ+2πk)=sin(λ)`), no por la norma conjunta — reescalar toda la matriz por un factor basado en la norma global no preserva esa periodicidad salvo casos triviales. Confirmado que llegaba a producción con Jordan defectuoso `[[50,1],[0,50]]` (único camino que alcanza este código, ya que `sin()`/`cos()` tienen atajos para diagonal/diagonalizable antes): `J.sin()` daba `[0.906,0.0096;0,0.906]` frente al exacto `[-0.262,0.965;0,-0.262]`. `sinh`/`cosh` no tenían este bug (no lo usan, correctamente).

**Fix**: el propio fichero ya tenía `sinEuler()`/`cosEuler()`/`euler()` — vía la fórmula de Euler (`sin(A)=(exp(iA)-exp(-iA))/2i`), matemáticamente válida para cualquier matriz sin reducción alguna, porque `exp()` ya está verificado correcto (hallazgo 3 de esta misma auditoría). El problema era que estos métodos **también** llamaban a `normalize2PI()` antes de exponenciar. Quitada esa llamada en los 4 sitios; también de `trigonTaylor()` (la serie cruda de sin/cos converge para cualquier matriz, son funciones enteras). `tan()` ya usaba `tanEuler()` como vía preferida — por eso también estaba corrompido, y queda arreglado automáticamente por el mismo cambio. Además, `sin()`/`cos()` pasan de usar `sinTaylor()`/`cosTaylor()` como fallback a usar `sinEuler()`/`cosEuler()`, igual que ya hacía `tan()` — más robusto al apoyarse en `exp()`. `normalize2PI()` se elimina del todo (sin llamadores tras el fix).

Verificado: caso defectuoso (autovalor 50 y -50) da ahora el valor exacto (contra `Math.sin`/`Math.cos`, identidad `sin²+cos²=I`). 5 matrices bien condicionadas (diagonal, diagonalizable, triangular, diagonal compleja, simétrica) idénticas byte a byte entre build nuevo y anterior — cero impacto en lo que ya funcionaba. Batería de regresión (28 tests) exit 0 salvo `TestTaylorSeries01`/`TestDeterminant03`, confirmado que ya daban resultados distintos entre ejecuciones sucesivas del build **anterior** a este fix (aleatoriedad preexistente de los datos de test, sin relación).

Bump `VERSION` de `MatrixComplex.java` a `1.20 (2026_0731_2230)`.

## Hallazgo 5 — detectores de divergencia en `trigonTaylor()`/`trigonHyperbolycTaylor()`/`exp_()` (commit `43d26c0`)

Mismo patrón ya usado en `logTaylor`/`logMercator`/`logHat` (hallazgo 3): `accumulator>500` tras `k>100` → `IllegalArgumentException`, en vez de iterar en silencio hasta `maxIter=Complex.digits()` (~10⁸ por defecto). `exp_()` además convierte el `if (errMatrix.isNaN()) break;` ya existente (silencioso) en excepción explícita. Verificado sin cambio de comportamiento en casos bien condicionados (Jordan defectuoso autovalor 50, matriz pequeña), batería de regresión exit 0. Bump `VERSION` a `1.21 (2026_0731_2330)`.

## Hallazgo 6 — cancelación numérica catastrófica detectada en `trigonTaylor()` (commit `d67e5aa`)

Al verificar el hallazgo 5 con normas intermedias/grandes, se descubrió que **`sinTaylor()`/`cosTaylor()` (llamados directamente) pueden dar un resultado catastróficamente incorrecto para matrices de norma moderada-grande, por cancelación numérica** — y el detector de divergencia recién añadido en el hallazgo 5 **no lo detecta**.

**Diagnóstico**: con el mismo Jordan defectuoso `[[50,1],[0,50]]` usado en hallazgos anteriores: `J.sinTaylor()` da `-31194.8074395081` frente al valor exacto `sin(50)=-0.2623748537`. No es divergencia en el sentido de "el error deja de reducirse" — es **cancelación catastrófica**: los términos de la serie de `sin`/`cos` alternan de signo y crecen a magnitudes enormes (~10²¹) antes de empezar a decrecer, y sumar en `double` términos de esa magnitud que deben cancelarse hasta un resultado de orden 1 pierde toda la precisión disponible. El "error entre iteraciones sucesivas" (lo que compara el detector del hallazgo 5) sigue reduciéndose con normalidad durante ese proceso — parece que converge, pero converge a basura numérica, así que el detector no lo atrapa.

**Por qué `sinh()`/`cosh()` NO tienen este problema**: verificado que `J.sinh()`/`J.cosh()` (mismo Jordan, norma 50) dan el valor correcto — sus términos son todos del mismo signo para un autovalor real positivo (sin cancelación), a diferencia de la serie alternante de `sin`/`cos`.

**Exposición real, ya acotada**: `sin()`/`cos()` (la API pública, el camino de producción) **no están expuestos** a este problema — desde el hallazgo 4 usan `sinEuler()`/`cosEuler()` (vía `exp()`, robusto) como fallback, no `sinTaylor()`/`cosTaylor()`. Solo queda expuesto quien llame directamente a los métodos `sinTaylor()`/`cosTaylor()` (públicos, pero no la vía preferida).

**Decisión del usuario**: opción 1 (detectar y lanzar excepción), sin llegar a comentar lo que quería aclarar antes de la pausa de la sesión anterior — al retomar, se preguntó directamente y el usuario confirmó proceder con la opción 1 sin más matices.

**Fix**: al final de cada llamada a `trigonTaylor()` (compartida por `sinTaylor()`/`cosTaylor()`), se aplica un **test de suelo de ruido** (`noise floor`). Cada una de las `k` sumas parciales acarrea un error de redondeo relativo de aproximadamente 1 ULP, así que una suma que alcanzó un pico `maxPartialNorm` acumula un suelo de error absoluto de aproximadamente `maxPartialNorm·k·eps` (con `eps=Math.ulp(1.0)`); se aplica un cushion ×10 por ser una estimación, no una cota exacta. Si el resultado final cae por debajo de ese suelo, se lanza `IllegalArgumentException` — el resultado ya no tiene ningún dígito fiable.

**Por qué NO bastaba un umbral fijo de ratio pico/final** (mi primer intento, descartado tras verificar): con el mismo Jordan `[[50,1],[0,50]]`, `sinTaylor()` alcanza un ratio pico/final de `5.66e15` (detectado con umbral fijo `4.5e15`, el límite de precisión de `double`), pero `cosTaylor()` alcanza solo `2.45e15` con el mismo Jordan — **por debajo** del umbral fijo, aun siendo igual de incorrecto (`1929.6` frente al exacto `cos(50)=0.9650`). La diferencia es que `cosTaylor()` converge (mal) en menos iteraciones que `sinTaylor()` para este caso concreto. Incorporar `k` (el número de iteraciones) al suelo de ruido separa correctamente ambos casos catastróficos del caso bien condicionado (verificado con una matriz pequeña, ratio pico/final de solo `1.2`, `k=15`, sin lanzar excepción).

**Confirmación independiente, no anticipada**: al verificar contra la batería completa, se descubrió que el propio test preexistente `TestTaylorSeries02/03/04.java` (matriz fija, no aleatoria) ya exhibía exactamente este bug en producción, sin relación con el Jordan sintético usado para diagnosticarlo. Para el caso escalar `aMatrix=[32.0]`: `Sin Taylor=0.5527334` frente a `Sin Euler=0.5514267` (exacto, coincide con `Math.sin(32)`) — el propio test ya imprimía `Sin²+Cos²=1.003602` en vez de `1.0`, una violación flagrante de la identidad trigonométrica ya visible en la salida de antes de este fix, simplemente nunca comprobada automáticamente. Con el fix, estos 3 tests ahora lanzan la excepción en ese punto exacto (antes seguían corriendo con datos silenciosamente corruptos hasta tropezar, en 2 de los 3, con el `Arithmetic Overflow` no relacionado de `Polynom.java` ya documentado). Mismo patrón que el hallazgo 3 con `TestTaylorSeries07.java`: no es una regresión, es el bug diagnosticado haciéndose visible donde antes se ocultaba.

**Verificado**: barrido de autovalores `1..100` (Jordan `[[λ,1],[0,λ]]`) confirma la transición gradual esperada — error relativo creciente desde `λ=20` (`7.7e-9`) hasta `λ=30` (`1.6e-4`, aún sin lanzar) y excepción a partir de `λ≈35`, sin falsos positivos para `λ≤20`. `sin()`/`cos()` públicos (vía Euler) dan el valor exacto en el mismo Jordan catastrófico, sin excepción — confirmado que no están expuestos. `sinh()`/`cosh()` (mismo Jordan) dan el valor exacto sin cambio de comportamiento. Batería de regresión estándar (13 tests: `TestComplex01/07`, `TestGamma01`, `TestZeta01`, `TestMatrixComplex01`, `TestMatrixOperations01`, `TestVector02/03/05/06/07`, `TestEigenV18`, `TestSVD03`) idéntica a antes del fix (`TestEigenV18` exit 10 en ambos builds, el `System.exit(10)` preexistente de `Polynom.java`, ya documentado, sin relación). `TestTaylorSeries02/03/04.java` cambian de comportamiento por la razón ya explicada arriba (no regresión). `TestTaylorSeries01.java` sigue siendo no determinista entre ejecuciones (matrices aleatorias, ya documentado), sin relación con este fix.

Bump `VERSION` de `MatrixComplex.java` a `1.22 (2026_0731_2400)`.

**Con esto se resuelven los 6 hallazgos de la auditoría matemática de `MatrixComplex.java` iniciada en esta sesión** (quedan fuera de alcance por decisión explícita los puntos ya listados en "Resto de pendientes" abajo).

## Hallazgo colateral del hallazgo 6 — trampa de `NaN`/`Infinity` en `trigonTaylor()` (commit `2b20c68`)

Investigando el cuelgue de `sinTaylor()` con Jordan `[[80,1],[0,80]]` (detectado al verificar el hallazgo 6, no confirmado si terminaba alguna vez): con `jstack` se confirmó que **no era un cuelgue real** — el hilo seguía `RUNNABLE`, computando activamente (`cpu≈98%`), no bloqueado. Dejándolo correr con timeout largo, termina en **83 segundos** tras agotar cerca de `10⁷` iteraciones (`maxIter=Complex.digits()=10000000`, no `10⁸` como se asumía) — pero devuelve **`NaN+NaNi` sin lanzar ninguna excepción**, ni la del detector de divergencia (hallazgo 5) ni la del test de suelo de ruido (hallazgo 6).

**Diagnóstico**: instrumentado temporalmente, se confirmó que `powMatrix.norm()` ya es `NaN` en la iteración `k=163` (antes de que `fact`, el factorial acumulado en `double`, desborde a `Infinity` en `k=171`) — el crecimiento sin escalar de `powMatrix` para un autovalor de 80 desborda el rango de `double` mucho antes de que la serie converja. **Una vez aparece `NaN`, ambos detectores existentes quedan ciegos**: toda comparación numérica contra `NaN` es falsa en IEEE754 (`deviation>1` es falso, así que el acumulador del hallazgo 5 deja de crecer; `finalNorm<noiseFloor` también es falso, así que el test del hallazgo 6 tampoco dispara) — el `NaN` se propaga en silencio hasta el valor de retorno.

**Fix**: tras cada actualización de `trigonMatrix` dentro del bucle, se comprueba explícitamente `Double.isNaN()`/`Double.isInfinite()` sobre su norma y se lanza `IllegalArgumentException` de inmediato si aparece, en vez de esperar a que los detectores existentes (ciegos ante `NaN`) lo capturen indirectamente al final.

Verificado: `sinTaylor()` en el Jordan de autovalor 80 pasa de 83s devolviendo `NaN+NaNi` en silencio a lanzar excepción en 13ms, en el punto exacto donde aparece el `NaN` (`k=163`). Barrido de autovalores `1..100` repetido tras el fix: sin excepción hasta `≈20`, cancelación catastrófica (hallazgo 6) entre `35-60`, desbordamiento (este fix) a partir de `≈80` — sin cuelgues en ningún punto del rango. `sin()`/`cos()` públicos (vía `sinEuler()`/`cosEuler()`→`exp()`, que sí escala) siguen dando el resultado exacto en el mismo Jordan, sin tocar este código — no están expuestos, igual que el hallazgo 6. Batería de regresión estándar (16 tests) sin diferencias nuevas — se investigó un caso aparente (`TestEigenV18` cambiaba entre `exit=0`/`exit=10` entre ejecuciones) y se confirmó que es aleatoriedad preexistente de `Polynom.java` (semillas de Durand-Kerner vía `Math.random()`, línea 634-637), sin relación con este fix ni con la matriz fija que usa ese test.

Bump `VERSION` de `MatrixComplex.java` a `1.23 (2026_0801_0100)`.

## Resto de pendientes (actualizado 1 agosto 2026, cierre de sesión)

- **Scaling-and-squaring inverso para `log()`** — aplazado explícitamente por decisión del usuario, retomar solo cuando él lo pida explícitamente (ver hallazgo 3 arriba y memoria persistente para los riesgos ya documentados).
- `rank2()`/`Polynom.solve()` (`System.exit(10)`) — fix real vive en `Polynom.java`, fuera del fichero de esta auditoría; decidir si se amplía el alcance cuando se llegue a él.
- `Jordan.java` (además del `System.exit`, está en fase de desarrollo muy temprana según el usuario — no tratar como prioridad de la auditoría), `Polynom.java`/`geom/Plane.java` — mismo patrón `System.exit`, confirmado con grep, sin tocar, fuera de alcance por ahora.
- ~~`TestDeterminant05.java` cuelga indefinidamente~~ — **INVESTIGADO, no es un bug** (1 agosto 2026): `determinantAdj()` es un desarrollo por cofactores recursivo, O(n!) (a diferencia de `determinantGauss()`, O(n³)). El test lo ejercita a propósito hasta 12×12 para verificar que ambos métodos coinciden. Confirmado el patrón factorial (`n=10→365ms`, `n=11→3.7s`); dejándolo correr con timeout largo, el test completo termina en ~3-4 minutos (12×12 tarda 83.6s por pasada, hay 2 pasadas) y `detGauss`/`detAdj` coinciden exactamente en el caso 12×12 complejo. Solo es lento por diseño, sin necesidad de fix.
- `TestTaylorSeries01.java`/`TestDeterminant03.java` dan resultados no deterministas entre ejecuciones — **causa raíz confirmada**: `Polynom.java` línea 634-637 usa `Math.random()` para las semillas iniciales de Durand-Kerner, así que cualquier test cuyo camino de ejecución llegue a `Polynom.solve()` puede variar entre ejecuciones **aunque la matriz de entrada sea fija** (confirmado con `TestEigenV18`, matriz fija, exit code no determinista entre ejecuciones). No es un bug nuevo, es aleatoriedad de diseño en el buscador de raíces.
- ~~`sinTaylor()` con Jordan `[[80,1],[0,80]]` cuelga indefinidamente~~ — **RESUELTO**, ver "Hallazgo colateral del hallazgo 6" arriba (commit `2b20c68`). No era un cuelgue real (confirmado con `jstack`), sino un `NaN` silencioso tras desbordar `double` en la iteración 163, invisible para los detectores existentes.

---

# CONTINUACIÓN DE LA OCTAVA SESIÓN — 1 agosto 2026, PAUSADA A PETICIÓN DEL USUARIO ("continuaremos mañana")

Tras cerrar los 6 hallazgos de `MatrixComplex.java` (ver arriba), el usuario pidió seguir con el bloque **EQUATION SYSTEMS**. Antes de auditar, se investigó la premisa de la nota de memoria original ("obsoleto, ya sacado a `Syseq`") y **resultó ser incorrecta**: `Syseq extends MatrixComplex` y su método `solveq()` llama directamente a `this.completeEqSys().solve()`, `this.typeEqSys()`, `this.isHomogeneous()`, `this.coefMatrix()`, `this.kernel()` — es decir, `Syseq` **depende** de ese código de `MatrixComplex`, no lo duplica ni compite con él. Además el comentario "EQUATION SYSTEMS" en el código (líneas 4298-5951, ~1650 líneas) cubre mucho más que resolver sistemas: incluye `rank()`/`triangleUp()`/`triangleLo()` (ya auditados, hallazgo 2)/Gram-Schmidt/`kernel()`/`kroneckerprod()`, todo núcleo activo, no obsoleto. **Decisión del usuario**: auditar ahora solo el subconjunto genuinamente "resolver un sistema de ecuaciones" (~630 líneas, `coefMatrix`/`typeEqSys`/`solve`/`solveGauss`/`solveCramer`/etc., líneas ~4302-4927) buscando bugs, sin tocar arquitectura; **mover esos métodos para que vivan solo en `Syseq`** (no en `MatrixComplex` genérico) queda **aplazado explícitamente para una futura fase de refactorización**, no para esta auditoría matemática. Todo esto está también en la memoria persistente `complexarith_matrixcomplex_notas_usuario.md`.

## Hallazgos EQUATION SYSTEMS (subconjunto "resolver sistema"), fork de exploración — SIN FIXES APLICADOS TODAVÍA

Un fork en segundo plano auditó líneas ~4302-4927 de `MatrixComplex.java`. Ningún fix se ha aplicado aún — quedan pendientes de decidir orden/alcance con el usuario. Hallazgos, priorizados:

1. **ALTO — `nbrOfSolutions()` devuelve 0 (mal) para sistemas genuinamente rectangulares (menos ecuaciones que incógnitas), y `solve()`/`solveGauss()` devuelven matriz VACÍA en silencio.** Confirmado: `new MatrixComplex("1,1,0").solve()` → `[]` en vez de la familia paramétrica correcta. Causa: la guarda `if (this.rows()+1 != this.cols()) return 0;` asume matriz de coeficientes cuadrada. Existe el workaround `completeEqSys()` (rellena con filas cero) y **`Syseq.solveq()` ya lo usa internamente** — `Syseq` no está expuesto, pero `MatrixComplex.solve()`/`solveGauss()` públicos sí, sin documentar la precondición. Ningún `TestSolveXX.java` (14 ficheros) usa entrada realmente rectangular. Fix sugerido: que `solve()`/`solveGauss()` llamen a `completeEqSys()` internamente cuando `rows()+1 != cols()`.
2. **MEDIO — `solveCramer()`/`solveGauss()` no lanzan excepción ante entrada inválida** (a diferencia de los 25 puntos ya arreglados en el hallazgo 1 de esta sesión) — `solveCramer()` sigue tras el `System.err.println()` sin `return`/`throw`; `solveGauss()` con matriz 3×2 da `[NaN+NaNi]` sin diagnóstico. Fix: `throw new IllegalArgumentException(...)` en ambos.
3. **MEDIO — la rama INCONSISTENT devuelve `NaN`/`Infinity` como "marcador" en silencio** (comentario explícito en el código: "required to mark the Inconsistent solution"), mismo patrón que los hallazgos 3/6 ya eliminaron en `logTaylor`/`sinTaylor`. Sin confirmar si algún caller real depende de inspeccionar ese `NaN` (`Syseq` comprueba `typeEqSys()==INCONSISTENT` directamente, no el resultado) — menos confianza que 1/2, revisar antes de tocar.
4. **BAJO — `typeEqSys()` clasifica mal un sistema homogéneo de rango completo como INDETERMINATE en vez de DETERMINATE.** Confirmado con `"1,0,0;0,1,0"`. El valor de `solve()` sigue siendo correcto por coincidencia, pero `nbrOfSolutionsText()`/`printTypeEqSys()` imprimen mensaje engañoso.
5. **BAJO — `System.out.println` de depuración sin gatear en `removeDuplicateRows()`** (~línea 4581), ensucia stdout en operación normal.

Verificado y descartado por el fork: `coefMatrix()`/`indMatrix()`/`constMatrix()`/`homogeneous()`/`completeEqSys()`/`eqEval()`/`checkSingleSol()`/`removeNullRows()`/`getCoef()` (sin aliasing ni off-by-one); la sustitución hacia atrás de `solveGauss()` con entrada válida, verificada correcta con 3 casos manuales.

## Mientras el fork de EQUATION SYSTEMS trabajaba: "los 4 puntos" pedidos por el usuario en paralelo

El usuario pidió avanzar 4 puntos mientras esperaba el informe del fork, en este orden:

1. ~~`TestDeterminant05.java` cuelga~~ — **investigado, no es un bug** (ver "Resto de pendientes" arriba).
2. ~~`sinTaylor()` con autovalor 80 cuelga~~ — **resuelto y commiteado** (commit `2b20c68`, trampa de `NaN`/`Infinity`, ver "Hallazgo colateral del hallazgo 6" arriba).
3. **Auditoría de `VectorComplex.java`** — otro fork de exploración, terminó al final de la sesión, **SIN FIXES APLICADOS TODAVÍA**. Hallazgos (líneas aproximadas, verificar exactas al retomar):
   - **ALTO — aliasing de arrays en el constructor `VectorComplex(MatrixComplex row)`** (línea ~109): `row.complexMatrix.clone()` es un clone superficial — comparte la fila interna (`Complex[]`) con el objeto `row` original. Confirmado: mutar `row` después de construir el vector corrompe el vector ya construido en silencio. Mismo tipo de bug que el más grave de `Complex.java` (Sexta sesión). No afecta a `getVector()` (usa `getRow()`, que sí clona bien). Fix: clonar también la fila interna, ej. `this.complexMatrix[0] = row.complexMatrix[0].clone();` tras el clone superficial.
   - **ALTO — 2 `System.exit(1)` sin excepción**, en `plus()` (línea ~376) y `minus()` (línea ~398) ante vectores de tamaño distinto. Mismo antipatrón ya arreglado 25+ veces en `MatrixComplex.java` (hallazgo 1), sin tocar aquí.
   - **MEDIO — `innerprod()`/`dotprod()` (líneas ~454-459) y `crossprod()` (líneas ~662-666) avisan por stderr pero no detienen la ejecución** — confirmado que acaban en `ArrayIndexOutOfBoundsException` confuso, lejos de la causa real (viene de dentro de `MatrixComplex.times()`).
   - **MEDIO — división por cero sin proteger** en `normalize()`, `angle()`, `angleps()`, `projectionScalar()`, `projection()` — todas dividen por `norm()`/`mod()` sin comprobar cero. Confirmado: `normalize()` de vector nulo da `NaN+NaNi` en silencio; `angle()` de vector nulo da `NaN`.
   - **MEDIO — constructores que dejan `complexMatrix=null` en silencio** ante entrada inválida (dimensión `<1`, cadena/matriz con más de una fila — líneas ~77-80, ~91-94, ~104-107): imprimen aviso pero no lanzan excepción. Confirmado: `new VectorComplex(0)` seguido de `getCoord(0)` da `NullPointerException` genérico, sin relación aparente con la causa real.
   - **BAJO — `vectorprod()` (Levi-Civita, línea ~505) solo es correcto en 3 dimensiones**, sin documentarlo. Codificado con `coef[3]` fijo. Confirmado: en 2D da `(0,0)` (basura silenciosa); en 3D coincide con `crossprod()`. `crossprod()` ya es la versión generalizada correcta (hasta 7D vía Beno Eckmann) — `vectorprod()` parece remanente sin generalizar, redundante y potencialmente engañoso.
   - Verificado y descartado: la familia `rotationD()`/`rotatePlane()` (Séptima sesión) preserva la norma exactamente (`diff=0.0`) en 2 casos probados (4D/3 ángulos, 5D/4 ángulos) — sin regresión.
4. **Inventario de la pila de contenido sin trackear** (heredada de la Séptima sesión) — **PARCIALMENTE HECHO**. Categorizado y decidido con el usuario vía preguntas explícitas:
   - **Commiteado** (`.gitignore`, commit `e3fdd82`): ficheros de IDE (`.classpath`/`.project`/`.project.sublime-workspace`/`.settings/`/`.vscode/`) + `bin/` (build output) → ignorados. `data/` (457MB, dominado por `primes.txt`/`primes_n.txt` de 229MB cada uno, contenido generado no código) → ignorado. `doc/`/`Cartas/`/`Results/` (documentos personales, capturas, salidas de test) → ignorados.
   - **Revisados, SIN DECISIÓN FINAL todavía** (confirmado contenido legítimo, pendiente decidir si se trackean): `LEEME.txt`/`README.txt` son el README real del proyecto (ES/EN) pero **desactualizado** — siguen mencionando el paquete `vector`/`Vector`, ya migrado a `vectorcomplex`/`VectorComplex` en la Séptima sesión. `LICENSE.md` es el texto estándar de AGPLv3, legítimo.
   - **SIN REVISAR TODAVÍA, retomar exactamente aquí**: `Agradecimientos.txt`, `Autovalores.txt`, `Autovectores.txt`, `fallo.calculo.raices.txt`, `"Matrices Logaritmizables.txt"` (5.5M), `TestTaylorLogExp03a.txt` (1.1M), `Prompts/` (17K), `CombinationCalculate-master/` (proyecto ajeno embebido, un solo fichero `combinations.java`), `fourier_2020_1012_0350.7z` (snapshot antiguo, mismo patrón que los 15 `.7z` ya borrados en la Séptima sesión pero con nombre distinto, nunca preguntado), `complexarith.gpj` (44K, fichero de IDE no cubierto por el `.gitignore` de esta sesión), `javadoc.xml` (config de build, ¿trackear?), `Claude/ClaudeRevisionComplexJava.txt` (228K) y `Claude/Revisiones/` (44K, un `.odt`) — revisiones antiguas de Claude, ¿supersedidas por `ComplexArithRev.md`?
   - **Del inventario original de la Séptima sesión, aún sin decisión**: los 18 ficheros de test nuevos sin trackear (`TestBase01/02`, `TestEigenV20-23`, `TestGram06`, `TestMatrixLogFinder`, `TestMatrixLogbaseLoop01`, `TestMatrixOperators01-04`, `TestMatrixPower01`, `TestSVD05`, `TestSchur00/01`, `TestTaylorLogExp03`, `TestTaylorSeries08`, `TestZeta06` — ya confirmados que compilan limpio), la migración Schur (`Schurfactor.java` + `TestSchur00/01.java`, confirmada completa y funcional pero nunca commiteada), y `Eigenspace.java.(copia)` (backup manual, probablemente del propio usuario).

## Punto 4 — CERRADO (1 agosto 2026, commit `599ca5b`)

Revisados uno a uno todos los ficheros sueltos pendientes de la lista "SIN REVISAR TODAVÍA". Decisiones tomadas con el usuario vía `AskUserQuestion`:

- **Trackeados** (contenido legítimo, un único commit `599ca5b`): `Agradecimientos.txt`/`Autovalores.txt`/`Autovectores.txt`/`fallo.calculo.raices.txt` (notas/datos de test pequeños), `Prompts/*` (los prompts originales del usuario, origen de la sección ROL Y CONTEXTO de este documento), `javadoc.xml` (config de build Ant), `Claude/ClaudeRevisionComplexJava.txt` + `Claude/Revisiones/*.odt` (registro histórico de la primera sesión, previo a que existiera este documento), `LICENSE.md` (AGPLv3), los 18 tests nuevos y la migración Schur (`Schurfactor.java`) de la Séptima sesión (recompilados en esta sesión para confirmar: sin errores propios, solo dependencias externas ausentes en el entorno — `com.panayotis.gnuplot`/`JavaPlot`, ya documentado, y `com.ipserc.chronometer`, mismo patrón que la migración `Duration`→`Chronometer` de la Séptima sesión). `README.txt`/`LEEME.txt` actualizados en el mismo commit (referencia al paquete `com.ipserc.arith.vector`/`Vector` → `com.ipserc.arith.vectorcomplex`/`VectorComplex`) antes de trackearlos.
- **Ignorados vía `.gitignore`** (ruido, no código del proyecto): `"Matrices Logaritmizables.txt"` (5.5MB) y `TestTaylorLogExp03a.txt` (1.1MB) — volcados de salida de test/debug, mismo criterio que `data/`; `CombinationCalculate-master/` — mini-proyecto ajeno de 2015 sin relación con complexarith; `complexarith.gpj` — fichero de IDE, mismo patrón que `.classpath`/`.project`; `fourier_2020_1012_0350.7z` — snapshot antiguo, mismo patrón que los 15 `.7z` ya descartados en la Séptima sesión.
- **Borrado** (no ignorado, sin valor): `Eigenspace.java.(copia)` — backup manual confirmado obsoleto (importa `com.ipserc.arith.vector`, paquete eliminado en la migración Vector→VectorComplex; el `Eigenspace.java` activo ya lo supera por completo).

Árbol trackeado queda completamente limpio tras el commit (`git status --short` sin salida).

## Auditoría de `VectorComplex.java` — CERRADA (1 agosto 2026, commits `af54b98`, `2181bff`, `a06ec96`, `5c35ab7`)

Los 6 hallazgos confirmados por el fork de exploración de la Octava sesión (ver "CONTINUACIÓN DE LA OCTAVA SESIÓN" arriba) se arreglaron en 4 fases, un commit por fase, de mayor a menor severidad, acordado con el usuario vía `AskUserQuestion` antes de tocar código:

- **Fase A (`af54b98`)** — aliasing de array en `VectorComplex(MatrixComplex row)`: `row.complexMatrix.clone()` solo clonaba el array externo; como `row` tiene una única fila, `this.complexMatrix[0]` quedaba siendo la MISMA instancia que `row.complexMatrix[0]` — una reasignación de celda posterior sobre `row` (p.ej. `row.setItem(0,col,unComplex)`) corrompía en silencio el vector ya construido. Fix: clonar también la fila interna, mismo patrón que ya usa `MatrixComplex.getRow()`. Verificado con test dirigido: 3 escenarios (reasignación de celda — corregido; reasignación de fila completa — ya funcionaba; mutación in-place vía `setItem(int,int,double)` — limitación sistémica preexistente confirmada también en `getRow()`, fuera de alcance de este fix puntual).
- **Fase B (`2181bff`)** — `System.exit(1)`/avisos-sin-parar/constructores-que-dejan-`null`-en-silencio → `IllegalArgumentException`, mismo antipatrón ya arreglado 25+ veces en `MatrixComplex.java` (Hallazgo 1 de esta misma sesión): `plus()`/`minus()` (tenían `System.exit(1)`), `innerprod()`/`dotprod()`/`crossprod()` (avisaban por stderr pero seguían con datos inválidos), los 3 constructores `VectorComplex(int)`/`VectorComplex(String)`/`VectorComplex(MatrixComplex)` (dejaban `complexMatrix=null` en silencio).
- **Fase C (`a06ec96`)** — división por cero sin proteger en `normalize()`/`projectionScalar()`/`projection()`/`angleps()`/`angle()`: todas dividían por `norm()`/`mod()` de un vector potencialmente nulo, dando `NaN` en silencio. Fix: guarda explícita antes de dividir en los 5 métodos, lanzando `IllegalArgumentException`.
- **Fase D (`5c35ab7`)** — `vectorprod()` (Levi-Civita de 3 índices fijo) solo es matemáticamente correcto en 3D; fuera de esa dimensión da basura silenciosa (confirmado: `(0,0)` en 2D). Decisión de alcance (mismo criterio que `gamma_weiertrass`/`gamma_euler` en `Complex.java`, Sexta sesión): solo documentar en el Javadoc, sin guarda ni cambio de comportamiento. **El usuario pidió explícitamente dejar constancia de que generalizar la fórmula en sí misma a más dimensiones (símbolo de Levi-Civita de n índices) queda pendiente para una futura fase de consultoría/auditoría matemática** — anotado en el propio Javadoc del método y aquí.

Nuevo test de regresión persistente `src/TestComplex/TestVectorAudit01.java` (28 casos, cubre las fases A-C; creado con permiso explícito del usuario para añadir ficheros `TestXXXXXXXXXX.java` nuevos en `TestComplex/` como parte del propio trabajo de verificación, no solo en el scratchpad). Verificado en cada fase contra la batería estándar más `TestVector01/02/03/05/06/07`, `TestNorm01`, `TestMatrixComplex01`, `TestMatrixOperations01`, `TestEigenV18`, `TestSVD03` — sin regresiones; el único exit code distinto visto (`TestMatrixComplex01` dando `exit=10` en una ejecución) se confirmó como la aleatoriedad preexistente de `Polynom.java`/Durand-Kerner (`Math.random()`), reproducida también contra el build original sin ningún cambio de esta sesión.

`VectorComplex.VERSION` pasó de `1.4` a `1.8` a lo largo de las 4 fases (una subida por commit, regla ya establecida).

## Bloque EQUATION SYSTEMS de `MatrixComplex.java` — CERRADO (1 agosto 2026, commits `2b1bb18`, `063e1dd`, `d806520`, `4902f05`, `b1f53de`)

Los 5 hallazgos confirmados por el fork de exploración (ver "CONTINUACIÓN DE LA OCTAVA SESIÓN" arriba) se arreglaron uno a uno, de mayor a menor severidad, con permiso explícito del usuario para crear ficheros `TestXXXXXXXXXX.java` nuevos en `TestComplex/` como parte de la verificación (no solo en scratchpad):

- **Hallazgo 1, ALTO (`2b1bb18`)** — `nbrOfSolutions()`/`solve()`/`solveGauss()` devolvían matriz vacía en silencio para sistemas rectangulares (menos ecuaciones que incógnitas, p.ej. `"1,1,0"`). Fix: `solveGauss(Complex)` se completa a sí mismo (`this.completeEqSys().solveGauss(lambda)`) cuando `this.rows()+1 < this.cols()` — deliberadamente `<`, no `!=` como el guardado original: `completeEqSys()` solo rellena hasta `colLen-1` filas, así que aplicarlo a un sistema SOBREdeterminado lo truncaría en vez de completarlo. Mismo guardado en `nbrOfSolutions()`.
- **Hallazgo 2, MEDIO (`063e1dd`)** — `solveGauss()`/`solveCramer()` no lanzaban excepción ante forma inválida (el guardado de `solveGauss()` para sistemas sobredeterminados era un no-op real, `trace()` gateado tras `__DEBUG__=false`; `solveCramer()` avisaba por stderr pero seguía). Fix: `throw IllegalArgumentException` en ambos. Asimetría deliberada: `solveGauss()` solo lanza para SOBREdeterminado (el hallazgo 1 ya le enseñó a completar el caso SUBdeterminado); `solveCramer()` lanza para CUALQUIER forma no cuadrada (la regla de Cramer no tiene generalización válida para coeficientes rectangulares).
- **Hallazgo 3, MEDIO (`d806520`, primero cerrado SIN cambio de código, luego resuelto del todo)** — investigado antes de tocar nada (el fork ya avisó de menos confianza aquí): `Syseq.solveq()` llamaba a `this.completeEqSys().solve(lambda)` **antes** de comprobar `typeEqSys()`, así que el marcador `NaN`/`Infinity` de la rama INCONSISTENT de `solveGauss()` era un contrato interno real, no un descuido aislado — convertirlo en excepción habría roto `Syseq.solveq()`/`printSol()` para cualquier sistema inconsistente. Primera decisión del usuario: cerrar solo documentando en el Javadoc, dejando anotado como riesgo residual que `Syseq.solution(n)` propagaba el marcador sin avisar.

  **Riesgo residual resuelto del todo la misma sesión (commits `c662ead` y `0743c90`)**, a petición explícita del usuario ("empecemos por VectorComplex.solution() y el riesgo de Syseq" — se aclaró que se refería a `Syseq.solution()`). Investigados TODOS los callers reales de `solve()`/`solveGauss()` antes de tocar nada: los 21 `TestSyseqXX.java` y `Eigenspace.eigensolve()` ya comprobaban `typeEqSys()` antes de llamar; `Spline.java` no comprobaba pero es matemáticamente imposible que sea INCONSISTENT (tridiagonal diagonalmente dominante); y 4 callers directos de `MatrixComplex.solve()`/`solveGauss()` que NO pasan por `Syseq` en absoluto (`MatrixComplex.kernel()`, `Jordan.java` — homogéneos, siempre consistentes; `geom/Plane.java` — intersección de planos no paralelos, geométricamente garantizado consistente; `Polynom.java` Vandermonde — siempre DETERMINATE con puntos distintos), todos verificados con test dirigido sin cambio de comportamiento.
  - **`c662ead`** — `Syseq.solveq()` comprueba `typeEqSys()` ANTES de llamar a `solve()`; para INCONSISTENT ya no llama a `solve()` en absoluto (`partsol`/`homosol` quedan `null`). `solution()`/`partSol()`/`partSol(int)` lanzan `IllegalArgumentException` para INCONSISTENT en vez de devolver/propagar el marcador. `Syseq.VERSION` → `1.6`.
  - **`0743c90`** — con `Syseq` ya no dependiendo del marcador, `solveGauss()`'s rama INCONSISTENT pasa de `return solMatrix.divides(0).transpose()` a `throw new IllegalArgumentException(...)`.

  Batería completa (31 ficheros `TestSolve`/`TestSyseq`/`TestSyseqnum`) sin cambios de comportamiento en ninguno de los dos commits — ningún test de la suite alcanzaba este camino sin guardia previa.
- **Hallazgo 4, BAJO (`4902f05`)** — `typeEqSys()` clasificaba un sistema homogéneo de rango completo como INDETERMINATE en vez de DETERMINATE. Fix: `if (coefRank == numUnk) return DETERMINATE;` sin consultar `isHomogeneous()`. **Efecto colateral positivo no anticipado**: `TestSolve00.java` tiene una matriz fija homogénea de rango completo sobre la que llama a `solveCramer()` incondicionalmente — con la clasificación vieja, `solveCramer()` se negaba (marcador `NaN`) a un sistema que en realidad sí es DETERMINATE; con el fix, calcula la solución trivial real (`[0,0,0]`). Explica la caída de 100→88 apariciones de "NaN" en la salida de ese test, investigada y confirmada como mejora, no regresión.
- **Hallazgo 5, BAJO (`b1f53de`)** — `System.out.println` de depuración sin gatear en `removeDuplicateRows()`. Fix: sustituido por `trace()` (gateado tras `__DEBUG__`), mismo patrón que el resto del fichero.

Nuevo test de regresión persistente `src/TestComplex/TestEqSysAudit01.java` (14 casos, cubre los hallazgos 1/2/4). Verificado en cada hallazgo contra la batería completa `TestSolve00-14`/`TestSyseq01-15`/`TestSyseqnum01-02` (31 ficheros) — exit code idéntico al build de referencia en los 31, recuento de `NaN`/`Infinity`/`Exception` idéntico salvo la mejora explicada en el hallazgo 4.

`MatrixComplex.VERSION` pasó de `1.23` a `1.29` a lo largo de los 5 hallazgos más el cierre del riesgo residual del Hallazgo 3 (una subida por commit). `Syseq.VERSION` pasó de `1.5` a `1.6` (commit `c662ead`).

## `Jordan.java` — compilación y 2 bugs reales arreglados y verificados (1 agosto 2026, commits `0f4d047`, `ded5582`)

Retomado a petición del usuario ("empecemos con Jordan.java"), fuera ya del catálogo de hallazgos de la Octava sesión — es trabajo propio del usuario, documentado desde la Séptima sesión como "fase de desarrollo muy temprana", con 4 errores de compilación preexistentes (`this.values()`/`this.vectors()`, ya no existen en `Eigenspace`). El usuario pidió explícitamente un arreglo completo y verificado, no solo hacerlo compilar — se investigó primero, sin comprometerse a un enfoque, porque el renombrado no era trivial (ver detalle abajo).

- **Fix 1 (compilación)** — `values()`/`vectors()` → `roots()`/`solutions()`, **no** `eigenvalues()`/`eigenvectors()` (que parecía el renombrado obvio pero tiene una fila por autovalor *distinto*, no por repetición — habría desalineado toda la indexación `i`/`i+=arithMult` que la clase ya usaba). `roots()` devuelve el campo interno en vivo, sin copia defensiva — se clona antes de ordenarlo in-place para no corromper el estado de `Eigenspace` como efecto secundario de `factorize()`.
- **Fix 2 (bug real, no relacionado con la compilación)** — `MatrixComplex.appendRows()` devuelve una matriz **nueva**, no muta el receptor; 4 puntos de `Jordan.java` lo llamaban como sentencia suelta descartando el resultado, así que `eigenVect`/`cP` nunca crecían — confirmado con reproducción directa: `ArrayIndexOutOfBoundsException` en cualquier autovalor defectuoso. Arreglado reasignando en los 4 sitios.
- **Fix 3 (bug real, descubierto al verificar)** — `block()`'s condición para la superdiagonal comprobaba límites *globales* de la matriz en vez de si seguía dentro de la *misma cadena* del autovalor (`i+1 < arithMult`, no `row+1 < this.cols()-1`). El primer caso de verificación "funcionaba" solo por coincidencia de posición (el autovalor simple quedaba al final); con un caso donde el autovalor simple se procesa primero, el bug se manifestaba dando una reconstrucción `P·J·P⁻¹` silenciosamente incorrecta — ni siquiera `NaN`, un resultado con pinta de válido pero matemáticamente equivocado.

Verificado con reconstrucción `P·J·P⁻¹` = matriz original exacta en 3 casos (nuevo test persistente `src/TestComplex/TestJordanAudit01.java`, 3/3 OK). De propina, corregido un bug independiente en el propio `TestJordan01.java` (orden de multiplicación equivocado en su "PROOF", `P⁻¹·J·P` en vez de `P·J·P⁻¹` — confirmado comparando con `TestJordan02.java`, que ya usaba el orden correcto).

**KNOWN LIMITATION documentada, NO arreglada** (decisión explícita del usuario tras exponer el hallazgo, mismo criterio que `log()`/`vectorprod()` aplazados esta sesión): `jordanForm()`/`block()` no tienen ninguna noción de multiplicidad geométrica — cualquier autovalor con multiplicidad geométrica > 1 (desde el caso diagonalizable `geomMult==arithMult` hasta varios bloques de tamaños distintos) se construye mal, con `P` resultante singular. Documentado en el propio Javadoc de `factorize()`/`factorize2()`.

**Hallazgo colateral, sin arreglar, guardado para la fase de consultoría matemática** (a petición explícita del usuario): el buscador de raíces del polinomio característico (`Polynom`/Durand-Kerner) no es robusto para autovalores de multiplicidad alta — una raíz genuinamente quíntuple se reparte numéricamente en 3-4 valores distintos cercanos pero no exactamente iguales (`-1.999-0.004i`, `-1.997+0.010i`, `-2.000`...), un problema clásico de mal-condicionamiento de raíces repetidas, no específico de `Jordan.java`. Ver `complexarith_matrixcomplex_notas_usuario.md`.

`Jordan.VERSION` pasó de `1.0` a `1.1`.

## `System.exit()` en `Polynom.java`/`geom/Plane.java` — CERRADO (1 agosto 2026, commits `a09075b`, `0537f42`)

Últimos puntos del antipatrón `System.exit()` en el proyecto, mismo patrón ya arreglado 25+ veces esta sesión.

- **`Polynom.java` (`a09075b`)** — 6 puntos: 5 guardas de forma ("la matriz debe representar un polinomio/ecuación") en `evalHorner()`/`evalFact()`/`evalNorm()`/`solveWeierstrass()`/`solve2d()`; y el más importante, `System.exit(10)` dentro de la iteración Durand-Kerner de `solveWeierstrass()` (la ruta de producción de `Polynom.solve()`) — **este es exactamente el ítem ya apuntado como "`rank2()`/`Polynom.solve()` (`System.exit(10)`), fix real fuera de este fichero" en el cierre de la Octava sesión**. Confirmado con grep que ningún caller comprueba ese código de salida específico. `TestRank01-05.java`/`TestPolynom01/02.java`/`TestRoots01.java` (los únicos que ya ejercitaban esta ruta) pasan de `exit=10` a `exit=1` — cambio esperado, antes mataba la JVM, ahora es una excepción capturable con traza clara en el mismo punto exacto de fallo.
- **`geom/Plane.java` (`0537f42`)** — el último `System.exit()` del proyecto. `distance()` reseteaba estado interno y llamaba `System.exit(0)` ante discrepancia de dimensión plano/punto — descubierto que este bloque **ya estaba roto** por un efecto colateral no buscado de la Fase B de `VectorComplex.java` de esta misma sesión (`new VectorComplex(0)` ahora lanza excepción antes de llegar al `System.exit(0)`), pero con un mensaje confuso sin relación con el problema real. Fix: `throw` directo con mensaje claro.

Nuevos tests persistentes `src/TestComplex/TestPolynomAudit01.java` (5 casos) y `TestPlaneAudit01.java` (2 casos). **Hallazgo colateral sin arreglar, fuera de alcance de esta tarea**: `TestPlane01.java`/`TestLine01.java` ya fallaban (`exit=1`) en el build de referencia por bugs reales expuestos por fixes *anteriores* de esta sesión (`solveGauss()` INCONSISTENT y `VectorComplex.innerprod()` tamaño distinto) — confirmado idéntico en ambos builds, sin relación con estos 2 commits, no investigado más a fondo.

`Polynom.VERSION` pasó de `1.5` a `1.6`. `Plane.VERSION` pasó de `1.0` a `1.1`.

## EXACTO PUNTO DE RETOMADA (leer esto primero al empezar la próxima sesión)

No queda ningún `System.exit()` documentado sin arreglar en el proyecto, ni ningún hallazgo catalogado pendiente de la Octava sesión. Candidatos para la próxima, sin decisión tomada todavía (ver secciones "Resto de pendientes"/memoria persistente para el detalle):
- Scaling-and-squaring inverso para `log()` (aplazado a petición explícita del usuario).
- Generalizar `vectorprod()` a más de 3 dimensiones (aplazado a petición explícita del usuario, ver Hallazgo BAJO de la auditoría de `VectorComplex.java`).
- Multiplicidad geométrica > 1 en `Jordan.java` (varios bloques de Jordan por autovalor) — aplazado a petición explícita del usuario, ver sección "Jordan.java" arriba.
- Robustez del buscador de raíces (`Polynom`/Durand-Kerner) ante autovalores/raíces de multiplicidad alta — aplazado a petición explícita del usuario, ver sección "Jordan.java" arriba.
- **Nuevo**: `TestPlane01.java`/`TestLine01.java` fallan (`exit=1`) por bugs reales expuestos por fixes de sesiones anteriores — sin investigar, ver sección "`System.exit()`..." arriba.
- Trabajo de layout `double[]`/Vector API (`jdk.incubator.vector`) — no iniciado desde el prompt original.
- Limpieza de la pila grande de contenido sin trackear (archivos `.7z`, migración Schur, etc. — ver "Punto 4 — CERRADO" arriba para lo que sí se resolvió).

## SESIÓN PAUSADA — 1 agosto 2026, a petición del usuario ("paramos por ahora")

Todo el trabajo de esta sesión (desde "Punto 4 — CERRADO" hasta "`System.exit()` en `Polynom.java`/`geom/Plane.java`" arriba) está commiteado y pusheado a `origin/master`, hasta el commit `53a9ff1e` inclusive.

**Nota sobre `Claude/ClaudeRevisionComplexJava.txt` → `Claude/ClaudeRevisionComplexArith.txt`** (aparente incidente al cerrar la sesión, investigado y resuelto): el fichero apareció renombrado y con 255 líneas nuevas sin que Claude lo hubiera tocado — al preguntar, el usuario confirmó que era él mismo trabajando en Eclipse en paralelo (renombró el fichero y tiene sus propias notas de sesión ahí). No es ningún mecanismo externo desconocido, a diferencia del "Incidente sin explicación" de la Sexta sesión (que sigue sin explicación). Commiteado a petición del usuario.

---

# NOVENA SESIÓN — 1 agosto 2026, EN CURSO

Retoma dos candidatos abiertos de la lista "EXACTO PUNTO DE RETOMADA" de la Octava sesión: (1) scaling-and-squaring inverso para `log()`, (5) `TestPlane01.java`/`TestLine01.java` sin investigar. Arrancada lanzando dos forks de exploración en paralelo (sin tocar el repo) antes de escribir código, mismo proceso que en fases anteriores de tamaño grande.

## Punto 5 — `TestPlane01.java`/`TestLine01.java` — CERRADO (commit `de610f8`)

Diagnóstico por fork de exploración (compiló con un stub local de `com.panayotis.gnuplot.JavaPlot` para sortear la dependencia externa ausente, sin tocar el repo) + fix aplicado directamente en el hilo principal, mismo workflow ligero de siempre.

- **`Plane.intersection(Plane)` (Plane.java 1.1→1.2)**: la guarda de paralelismo estaba invertida — `Math.cos(angle)!=0.0` detecta normales PERPENDICULARES, no paralelas; nunca detectaba planos paralelos, así que para un par paralelo-y-distinto (el propio par de `TestPlane01.java`) llegaba a `solveGauss()` con un sistema genuinamente inconsistente, que antes daba `NaN` en silencio y ahora lanza `IllegalArgumentException` (fix de la Octava sesión) — exponía este bug preexistente y no relacionado. Fix: `Math.abs(Math.cos(angle))!=1.0`, mismo patrón ya usado correctamente 2 veces en el propio fichero (`distance(Line)`/`distance(Plane)`). Al arreglar la detección, apareció un segundo bug en la misma rama (mismo patrón exacto que `distance(Point)`, ya documentado en el `VERSION` 1.1 del fichero): el camino "no hay intersección" construía un `Line(0)` centinela que ahora lanza excepción (`VectorComplex(0)` inválido, fix de sesión anterior) con mensaje confuso — cambiado a `throw IllegalArgumentException` directo. Limpieza incidental: `println` de depuración sin gatear, eliminado. `TestPlane01.java` se actualizó para envolver esa llamada en `try/catch` y demostrar el nuevo comportamiento en vez de abortar.
- **`Line.distance(Line)`/`intersection(Line)` (Line.java 1.0→1.1)**: la detección de paralelismo comparaba un ángulo derivado de `acos` (`VectorComplex.angle()`) con 0 exacto — para direcciones genuinamente paralelas, el redondeo independiente de las dos normas puede empujar el ratio pasado a `acos()` 1 ULP por encima de 1.0 (`sqrt(13)*sqrt(52)=1.0000000000000002`), `acos()` da `NaN`, y `NaN!=0` es `true` en IEEE754 — desvía la llamada en silencio a la rama "no paralelas". Confirmado con el primer par de `TestLine01.java` (rectas 2D paralelas). Fix: detección vía la norma del producto vectorial de las direcciones, escalada por sus magnitudes (`PARALLEL_TOLERANCE=1e-9`), sin pasar nunca por `acos()`. Bug adicional arreglado en la misma pasada: la rama "paralelas" de `distance(Line)` devolvía `0` incondicionalmente (solo es `0` si las rectas coinciden) — ahora delega en `distance(Point)`, ya existente y correcto. Añadido caso especial `dim==2` en la rama "no paralelas" (en el plano, dos rectas no paralelas siempre se cortan, distancia trivialmente 0).
- **KNOWN LIMITATION documentada, sin resolver (decisión de alcance acordada con el usuario)**: la fórmula del producto triple (`mixedprod`) en la rama "no paralelas" de `distance(Line)` solo es válida en 3D. Dimensión>3 sigue usando la misma fórmula por falta de una implementación general (proyección ortogonal sobre el complemento ortogonal de ambas direcciones) — confirmado que `TestLine01.java` sigue fallando en su primer par 4D, **idéntico antes y después de este fix** (mismo stack trace exacto en ambos builds), así que no es una regresión, es el gap ya conocido manifestándose sin más disfraces.

Verificado: `TestPlaneAudit01`/`TestLine02`/`TestLineW01`/`TestPoint01` exit 0, idénticos al build de referencia salvo ruido de caja ASCII aleatoria ya documentado (confirmado filtrando solo contenido numérico). `TestPlane01` pasa de `exit=1` a `exit=0`. `TestLine01` sigue en `exit=1`, mismo punto exacto que el build de referencia (gap dim>3 documentado). Batería estándar (`TestComplex01/07`, `TestGamma01`, `TestZeta01`, `TestVector02/05`) exit 0 sin diferencias.

## Punto 1 — scaling-and-squaring inverso para `log()` — EXPLORACIÓN COMPLETA, sin implementar todavía

Fork de exploración (sin tocar el repo) para verificar si `Schurfactor.java` (nunca antes verificado matemáticamente, solo se sabía que compilaba — el propio usuario advirtió al retomar que no confiaba en su estado) es una base fiable para construir `logm` vía scaling-and-squaring (raíces cuadradas sucesivas hasta que los autovalores de la forma de Schur estén cerca de 1, sumar ahí la serie de log que converge siempre, deshacer la escala). Contexto completo de los riesgos ya identificados en la sesión anterior: memoria persistente `complexarith_matrixcomplex_notas_usuario.md`.

**Hallazgo 1 — causa raíz real de que `Schurfactor` pareciera roto, bug de una línea en `MatrixComplex.orthonormalize()`** (línea ~5910-5912):
```java
public MatrixComplex orthonormalize() {
    return this.orthogonalize().normalizeByCols();  // debería ser normalizeByRows()
}
```
`orthogonalize()` (Gram-Schmidt) deja los vectores ortogonales en las **filas**; normalizar por **columnas** normaliza la magnitud equivocada. Solo 2 llamadores en todo el proyecto: `Schurfactor.java` (roto por esto) y `TestGram06.java` (nunca comprobó unitariedad, por eso nunca se detectó). Con el fix parcheado en una copia de scratchpad: 9 matrices de prueba, incluyendo el caso que de verdad importa para `logm` — un bloque de Jordan defectuoso `[[50,1],[0,50]]` conjugado por una `P` NO ortogonal (`A=P·J·P⁻¹`, no ya triangular) — factoriza correctamente, `U` unitaria (error `3e-16`), reconstrucción exacta a `2e-14`.

**Hallazgo 2 — problema distinto, en `Polynom.solveWeierstrass()`/modo `EXACT`, no en `Schurfactor` en sí**: una matriz 3×3 densa sin relación con el Hallazgo 1 (`[[4,1,2],[0,3,1],[1,0,5]]`) seguía fallando incluso con el fix — `Eigenspace.eigenvectors()` quedaba con 0 filas. Causa confirmada: Durand-Kerner converge en solo 9 iteraciones a precisión cercana a `double`, pero con `Complex.exact()=true` (el valor por defecto de la librería) `solveWeierstrass()` **redondea deliberadamente** cada raíz a `numOfDecs` decimales (`numOfDecs=5` para la `PRECISION` por defecto), tirando la precisión ya alcanzada — `det(A-λI)` con la raíz redondeada da solo `~3.5e-5`, no lo bastante cerca de cero para que `rank()` reconozca `(A-λI)` como singular, así que no se encuentra ningún autovector. **Confirmado con `Complex.exact(false)`**: `det(A-λI)` cae a `~1e-13`/`1e-15`, `Schurfactor` factoriza esta misma matriz con error `2.2e-16`/`2.7e-15`. Nota: esto es un problema general de `Polynom.solveWeierstrass()`/`Eigenspace` bajo el modo `EXACT=true` por defecto para cualquier matriz no trivial — no estaba documentado así hasta ahora (distinto del problema ya conocido de multiplicidad alta).

**Piezas que faltan para `logm` completo** (evaluadas, no implementadas):
- **Raíz cuadrada de matriz triangular superior** (Parlett/Björck-Hammarling): no existe en el proyecto. Implementable de forma directa con lo ya existente — diagonal `S_ii=Complex.sqrt(T_ii)` (ya en rama principal, la convención que exige el método), fuera de diagonal una recurrencia cerrada `S_ij=(T_ij-Σ S_ik·S_kj)/(S_ii+S_jj)`. Método nuevo autocontenido de ~40-50 líneas.
- **Criterio de parada**: trivial — como `T` ya es triangular tras Schur, sus autovalores son literalmente `T_ii`, sin recálculo. `max_i|T_ii-1|` por iteración.
- **Motor de la serie de log cerca de `I`**: reutilizable de `logMercator()` (líneas 2918-3009) quitando su propio preprocesado (`factor=||A||`, líneas 2933-2937, y la compensación final `+Math.log(factor)`, ya no hace falta una vez `S` está cerca de `I` gracias al scaling-and-squaring) — no hace falta matemática nueva.

**Estimación de alcance**: más parecido al Paso 2 (reestructuración de `Complex.java`, Sexta sesión) que a un fix puntual — varias piezas nuevas que se apoyan unas en otras, con verificación end-to-end genuinamente más débil (sin oráculo analítico limpio para matrices defectuosas genéricas con varios bloques de Jordan). Candidato a workflow pesado: plan escrito + `EnterPlanMode`, fases por commit, probablemente delegar la implementación mecánica a un fork.

**4 riesgos/decisiones a resolver con el usuario antes de escribir código** (por orden de importancia):
1. El Hallazgo 2 es un prerrequisito, no un detalle — decidir si se arregla `solveWeierstrass()` en general (afecta a más cosas que `logm`) o si `Schurfactor`/`logm` se blindan localmente forzando `Complex.exact(false)` durante su propio cálculo (patrón store/restore ya establecido en el fichero).
2. `Schurfactor` recalcula `Eigenspace`/Durand-Kerner en cada paso de su recursión — `logm` heredaría la fragilidad ya conocida ante autovalores próximos/de multiplicidad alta (aplazada en la Octava sesión). El Hallazgo 2 mejora esto mucho, no lo elimina.
3. `Schurfactor.factorize()` traga cualquier excepción interna en silencio (`catch(Exception){println(...)}`, sin relanzar) — decidir si se convierte en excepción propagada, mismo criterio que los ~30 `System.exit()`/silencios ya arreglados en sesiones anteriores, antes de construir `logm` encima.
4. Rama del logaritmo a través de las raíces sucesivas (multivaluado, `+2πik`) — con `Complex.sqrt()` confirmado en rama principal el riesgo baja, pero sigue sin verificarse para el caso multi-bloque de Jordan genérico.

**Sin decisión tomada todavía sobre cómo proceder** — pendiente de hablarlo con el usuario (workflow pesado: plan formal antes de tocar código).

## Ambos prerrequisitos de `Schurfactor`/`logm` — APLICADOS Y VERIFICADOS (mismo día, tras la exploración)

El usuario pidió aplicar ya los dos fixes de Schur como arreglos puntuales de bajo riesgo, workflow ligero (no el plan formal pesado — eso queda para cuando se aborde `logm` en sí).

**Hallazgo 1 — `MatrixComplex.orthonormalize()` (commit `759a503`, `VERSION` 1.29→1.30)**: `normalizeByCols()` → `normalizeByRows()`, tal cual se diagnosticó. Confirmado con el propio `TestSchur01.java` del proyecto (matriz aleatoria, `Schurfactor` real): build original `U is unitary:false` con residuo de reconstrucción hasta `~4.4`; build corregido `U is unitary:true`, residuo exactamente `0`. `TestGram06.java` confirma la misma mejora (`|Det(GN)|` de una matriz que debería ser ortonormal pasa de `0.377`/`0.233` a `1.0` exacto).

**Hallazgo 2 — `Polynom.solveWeierstrass()` (commit `f360be2`, `VERSION` 1.6→1.7)**: más delicado de lo que parecía. Primer intento (ligar `numOfDecs` a la tolerancia de convergencia del propio bucle, `zero_treshold()*CORRECTION_FACTOR≈1e-11`) se descartó tras calibrar empíricamente — 11-12 decimales resultaban intermitentemente insuficientes (sin margen real una vez descontada la propia tolerancia que se intenta superar, dependiente del condicionamiento de cada autovalor). Antes de decidir el fix definitivo se le preguntó al usuario cómo acotar el alcance; su respuesta aclaró el origen del diseño original: el redondeo agresivo a 5 decimales era una salvaguarda de una época en la que el resto de la librería no manejaba bien la precisión ("el camino más sencillo para no tener nada afectado"), y confirmó que con el cálculo ya correcto lo suyo es aprovechar la precisión real en vez de seguir descartándola — confirmando la opción de recalibrar `numOfDecs` en general (no un blindaje local solo para `Eigenspace`). Fix definitivo: `numOfDecs` deriva directamente de `Complex.precision()` (13 decimales por defecto, sin resta de margen) — verificado 1-2 órdenes de magnitud por debajo del umbral de singularidad en todos los casos de calibración.

**Verificación del Hallazgo 2** (la más extensa de las dos, por el alcance — afecta a ~30 ficheros que llaman a `Polynom.solve()` directa o indirectamente): la matriz exacta del fork pasa de `eigenvectors().rows()=0` a `=3`; batería de 60 matrices aleatorias 3×3 end-to-end contra `Eigenspace` con `EXACT=true` (el modo antes roto): **56/60 fallaban en el build de referencia (ya con el fix de `orthonormalize` aplicado), 0/60 fallan con este commit**; polinomio de raíces bien separadas sigue dando salida limpia sin ruido; polinomio con raíz doble exacta revela (no introduce) la limitación YA CONOCIDA de Durand-Kerner ante multiplicidad alta, antes oculta por el propio redondeo agresivo; 17 ficheros de test relacionados con exit code idéntico al build de referencia (los que fallan lo hacen por el `Arithmetic Overflow` de Durand-Kerner ya documentado, sin relación); `TestJordanAudit01` (el único con aserciones automáticas reales sobre resultados derivados de `Eigenspace`) sigue en 3/3 OK.

**Con esto, los 2 primeros riesgos/decisiones de la lista de 4 de arriba quedan resueltos** (Hallazgo 2 arreglado en general, no localmente; la fragilidad de Durand-Kerner ante multiplicidad alta sigue ahí pero mejor caracterizada). Quedan 2 pendientes antes de abordar `logm` en sí: si `Schurfactor.factorize()` debe dejar de tragar excepciones en silencio, y la verificación de rama del logaritmo a través de las raíces sucesivas para el caso multi-bloque de Jordan genérico. **`logm` en sí sigue sin implementar** — el siguiente paso, cuando se retome, es el workflow pesado (plan formal) ya anticipado.

## Extra — semillas de Durand-Kerner vía cota de Cauchy (commit `0ad61fb`)

El usuario preguntó, exploratoriamente, si había alternativa a la fragilidad de `Arithmetic Overflow (NaN)` ya documentada del buscador de raíces (Durand-Kerner), y qué costaría. Diagnóstico rápido: el problema no era el método en sí, sino que `cCoef.initMatrixRandomRec()` + `*Math.random()` arrancaba las semillas cerca del origen (módulo <1) sin relación con la magnitud real de las raíces — para un polinomio característico de una matriz 3×3 con entradas de una cifra, con autovalores de módulo hasta ~20-30, eso es la receta clásica para que Durand-Kerner desborde en las primeras iteraciones. El usuario pidió implementarlo ya como fix puntual, sin plan formal.

**Fix**: semillas en un círculo de radio = cota de Cauchy (`R=1+max|a_i|` sobre los coeficientes ya normalizados en `polyNorm`), repartidas en `n` ángulos equiespaciados con desfase `π/(2n)` (evita el eje real, relevante para polinomios de coeficientes reales cuyas raíces vienen en pares conjugados). No toca la fórmula de iteración, solo el punto de partida. Efecto colateral bueno: elimina el propio `Math.random()` de `solveWeierstrass()`, una de las dos fuentes ya documentadas de salida no determinista.

**Verificado**: batería de 100 matrices aleatorias 3×3 con `EXACT=true` (el modo por defecto): `Arithmetic Overflow` pasa de una fracción significativa a **0/100**. Con `EXACT=false` mejora (de ~65% a 42% en pruebas informales) pero no desaparece del todo — no investigado más, `EXACT=false` no es el modo por defecto. Determinismo confirmado (misma matriz, 5 ejecuciones, autovalores idénticos bit a bit). Casos de respuesta conocida (`(x-1)(x-2)(x-3)(x-4)(x-5)`, `(x²+1)(x²+4)`) dan raíces exactas y limpias. Los ficheros que ya fallaban antes de CUALQUIER fix de la sesión (`TestRank01-03`/`TestPolynom01-02`/`TestRoots01`/`TestPolynomFromRoots01`/`TestJordan02`, polinomios de grado 16-17 con coeficientes de magnitud muy dispar) siguen fallando igual — casos genuinamente duros donde la mejora de semillas sola no basta (candidato a Aberth-Ehrlich si se quiere resolver del todo, coste bastante mayor, mencionado como alternativa al usuario pero no implementado).

**Hallazgo colateral, documentado pero NO investigado a petición explícita del usuario** (ver más abajo, sesión pausada aquí): al hacer las semillas deterministas, `TestJordanAudit01.java` reveló ser flaky — con las semillas aleatorias de antes, el caso "defective 3x3, simple eigenvalue processed first" a veces pasaba y a veces fallaba según la suerte del seed (confirmado ejecutando el MISMO build sin cambios dos veces seguidas con resultados distintos, antes de este commit). Con las semillas ya deterministas, ahora falla siempre, con un residuo de reconstrucción `P·J·P⁻¹` de exactamente `2⁻²⁴` (`~5.96e-8`) — por encima de la tolerancia de `isNull()` (`~1e-11`) pero un valor binario sospechosamente "redondo", no ruido genérico de coma flotante, lo que sugiere un paso concreto de `Jordan.java` (probablemente `P.inverse()` o normalización de autovectores) en vez de acumulación aleatoria. Documentado en el Javadoc de `TestJordanAudit01.java` con el detalle completo.

## Punto 1 de "EXACTO PUNTO DE RETOMADA" — `TestJordanAudit01` root-caused y resuelto (misma sesión, tras retomar, commits `c5dcb66`, `34a709c`, `c5b918d`)

Retomado el hilo que quedó documentado como "residuo `2⁻²⁴`, huele a un paso concreto de rounding en `P.inverse()` o normalización de autovectores, sin investigar". Esa teoría **era incorrecta**. Diagnóstico real, con un stub local de `com.panayotis.gnuplot.JavaPlot` para compilar `TestJordanAudit01`/`Jordan`/`Polynom` de forma aislada (mismo truco que sesiones anteriores) más un fork... no, esta vez investigación directa en el hilo principal con diagnósticos ad-hoc en el scratchpad:

- **Bug 1 (`Eigenspace.eigenval()`, commit `c5dcb66`)**: agrupaba raíces consecutivas en "el mismo autovalor" con `Complex.equals()` (tolerancia fija ~1e-11). Para el autovalor doble `-2` de `"0,3,1;2,-1,-1;-2,-1,-1"`, Durand-Kerner converge a dos raíces separadas ~5.3e-9 (más que la tolerancia) — se partía silenciosamente en dos "autovalores" de multiplicidad 1 en vez de uno de multiplicidad 2. Fix: agrupar con el mismo criterio ya usado por `arithmeticMultiplicity()` (redondeo a `bestNumDecs()`), y almacenar el **promedio** de las raíces agrupadas como representante (más preciso que una raíz cruda arbitraria: ~5e-12 de error frente a ~2.6e-9).
- **Bug 2 (`Jordan.factorize()`/`factorize2()`, commit `34a709c`)**: aun con el autovalor agrupado correctamente, el bucle seguía tomando la raíz cruda de `this.roots().clone()` (no el valor corregido) para alimentar `eigenvectors(Complex,int)` — construir `(A-eigenval*I)²` con ese eigenval desviado colapsaba el autovector generalizado a la solución trivial (P singular, `P.inverse()`→NaN). Fix: nuevo helper `expandedEigenValues()` que expande el array ya corregido/promediado de `eigenvalues()` de vuelta a "una fila por repetición", preservando el `i += arithMult` existente.
- **Resultado y decisión de alcance (commit `c5b918d`)**: con ambos fixes, el residuo de reconstrucción pasó de `NaN` a un máximo de `~3.4e-7` — real, pero 5 órdenes de magnitud por encima de `isNull()` (~1e-11). Ese residuo restante **no es un bug más**: construir el autovector generalizado vía `(A-λI)²` es intrínsecamente mal condicionado en cuanto `λ` solo se conoce de forma aproximada (siempre, viniendo de Durand-Kerner) — el error de ~5e-12 en el autovalor se amplifica ~5 órdenes de magnitud a través de un pivote casi singular. Misma familia de limitación ya documentada sobre robustez de Durand-Kerner ante raíces repetidas, no una nueva. Arreglarlo de verdad (autovector generalizado sin pasar por una matriz casi singular al cuadrado) es trabajo de álgebra lineal numérica real, fuera de alcance. **Decisión del usuario, tras exponerle 3 opciones vía `AskUserQuestion`**: commitear los 2 fixes y relajar la tolerancia del test solo para este caso (`checkReconstruction()` gana un parámetro de tolerancia opcional, `1e-6` para este caso, `isNull()` exacto sin cambios para los otros 2). Javadoc de la clase de test actualizado con el diagnóstico completo, reemplazando la teoría del "2⁻²⁴" que resultó errónea.

Verificado en cada uno de los 3 commits contra un build de referencia fresco desde `HEAD` (usando el stub local de `JavaPlot` para compilar de forma aislada): batería (`TestComplex01/07`, `TestGamma01`, `TestZeta01`, `TestEigenV18`, `TestGram06`, `TestDiag`/`TestDiag01`, `TestSVD03`) idéntica — `TestDiag`/`01` fallan igual en ambos builds (preexistente, sin relación), `TestSVD03` confirmado ya no-determinista entre ejecuciones del propio build de referencia (subespacios de valores singulares repetidos para valores singulares con multiplicidad), sin relación con estos fixes. `TestJordanAudit01`: `pass=3 fail=0` (antes `pass=2 fail=1`).

`Eigenspace.VERSION` 1.5→1.6. `Jordan.VERSION` 1.1→1.2.

**Modo auto activado esta sesión** (el usuario lo pidió explícitamente al retomar, "puedes poner manual mode off?" interpretado y confirmado como activar modo auto) — vigente para el resto de esta sesión, no asumir en una sesión nueva.

## Punto 2 de "EXACTO PUNTO DE RETOMADA" — `logm()` implementado y verificado (misma sesión, commits `27e4ef4`, `10c4040`, `3e46569`)

Retomado con plan formal (`EnterPlanMode`/`ExitPlanMode`, plan guardado en `C:\Users\josel\.claude\plans\mutable-rolling-stardust.md`), precedido de un fork de exploración que mapeó la superficie de API exacta de `MatrixComplex` a reutilizar (confirmó, entre otras cosas, que `plusMat`/`minusMat` suman/restan escalar·I solo en la diagonal, que no existía ninguna raíz cuadrada de matriz previa, y la plantilla estructural de `Diagfactor`/`Schurfactor`). El usuario confirmó 3 decisiones de diseño vía `AskUserQuestion`: `logm()` vive como método nuevo en `MatrixComplex.java` (hermano de `log()`/`logTaylor()`/`logMercator()`, no una clase nueva), `Schurfactor.java` no se toca (si `factorize()` falla, `logm()` lo detecta vía `factorized()` y lanza su propia excepción), implementación directa en el hilo principal fase a fase.

**Fase 1 (`27e4ef4`)** — `sqrtTriangular()`: raíz cuadrada de matriz triangular superior vía la recurrencia de Parlett (Björck-Hammarling). Diagonal con `Complex.sqrt()` (rama principal); fuera de diagonal resuelto diagonal-a-diagonal a partir de `S·S=T`. Verificado con 7 casos (2×2 a 5×5, autovalores reales/complejos/repetidos, incluyendo negativo genuino). **Hallazgo durante la verificación**: la hipótesis inicial del Javadoc ("degenera cuando dos autovalores son opuestos") resultó **incorrecta** bajo la convención de rama principal de este proyecto (`Re≥0` siempre) — corregido antes de comitear tras confirmar empíricamente que `T=diag(4,-4)` da `S_00+S_11=2+2i`, lejos de cero. El caso degenerado real, confirmado, es un autovalor CERO repetido dentro de la misma cadena de Jordan (bloque nilpotente no trivial, que genuinamente no tiene raíz cuadrada triangular).

**Fase 2 (`10c4040`)** — `logm()`: `A=U·T·U*` (Schur) → raíces cuadradas sucesivas de `T` hasta diagonal cerca de 1 → serie de Mercator (reutilizado el cuerpo de `logMercator()`, sin su reducción por norma) → deshacer escalado (`2^s`) y semejanza de Schur (`U·log(T)·U*`, con `adjoint()` no `inverse()`, mismo patrón que `Schurfactor.factorize()`). Verificado con 14 casos (ver Fase 3, mismo contenido persistido). **Hallazgo importante, no causado por este cambio**: `Eigenspace.eigenvectors3()` (el solver genérico de autovectores que usa `Schurfactor` internamente, distinto de `Jordan.eigenvectors()` ya arreglado hoy) sufre el MISMO problema que acabamos de diagnosticar en `Jordan.java` — autovalor impreciso de Durand-Kerner deja `(A-autovalor·I)` no del todo singular, el sistema homogéneo colapsa a la solución trivial — para autovalores REPETIDOS en tamaños de bloque mayores. Confirmado con un barrido sistemático: bloques 2×2 funcionan siempre (cualquier signo/magnitud/complejo); 3×3 funciona para la mayoría de autovalores reales pero no `λ=50`; 4×4 falla para casi todos los autovalores reales probados (`3,-3,-1,50,-50`), solo funciona `λ=1`; autovalores complejos fallan a partir de 3×3. Autovalores DISTINTOS (caso diagonalizable) no se ven afectados en ningún tamaño probado. `logm()` detecta esto correctamente vía `schur.factorized()` y lanza excepción clara, no produce basura — pero limita el dominio práctico de `logm()` para matrices genuinamente defectuosas de bloque único grande o con autovalor complejo repetido, hasta que `Eigenspace.eigenvectors3()` reciba un arreglo análogo al de `Jordan.java`.

**Fase 3 (`3e46569`)** — `TestLogmAudit01.java` (nuevo, persistente): convierte la verificación ad-hoc en regresión permanente. 15 casos: oráculo de forma cerrada para un único bloque de Jordan (`log(λI+N)=log(λ)I+Σ(-1)^(k+1)(N/λ)^k/k`, suma finita por `N` nilpotente — **oráculo nuevo, no contemplado en la nota de memoria original**, mejor cobertura de la que se pensaba disponible) en 8 combinaciones de autovalor; regresión contra `log()` en 4 matrices diagonales/diagonalizables; autoconsistencia `exp(logm(A))≈A` en 2 casos multi-bloque/bloque-único con `P` no ortogonal; 1 caso degenerado (matriz nilpotente genuinamente singular) que falla limpio. `TOTAL pass=15 fail=0`.

`logm()` **no se ha conectado** al dispatcher `log()` — decisión de alcance deliberada del plan, pendiente para una fase separada si se decide que `logm()` es lo bastante sólido (y tras decidir qué hacer con la limitación de `Eigenspace.eigenvectors3()` recién descubierta).

Batería de regresión estándar (`TestComplex01/07`, `TestGamma01`, `TestZeta01`, `TestEigenV18`, `TestGram06`, `TestSVD03`, `TestDiag`/`TestDiag01`) idéntica a un build de referencia fresco desde `HEAD` en las 3 fases — `TestDiag`/`01` fallan igual en ambos builds (preexistente).

`MatrixComplex.VERSION`: `1.30` → `1.31` (Fase 1) → `1.32` (Fase 2).

## Punto adicional (misma sesión, 2 agosto 2026) — Aberth-Ehrlich + `solveRobust()`, commits `02a0e92`/`672f5e3`/`5afec11`

Investigando por qué `Eigenspace.eigenvectors3()` falla para autovalores repetidos en bloques de Jordan grandes (el hallazgo que quedó documentado al cerrar `logm()`), se exploraron y **descartaron con evidencia empírica** varios diseños de "tolerancia adaptativa" en `rank()` antes de identificar la causa raíz real:

- `bestNumDecs()`/`cond()`: falla porque `cond()` sobre `(A-λI)` (casi singular) da `NaN` vía `inverse()`, y sobre la matriz original da `bestNumDecs()=0` justo en los casos que fallan.
- Tolerancia relativa estilo LAPACK (`norma·precisión_máquina·n`): da `~6.9e-13`, muy por debajo del residuo real (`~1.66e-6`) — el ruido no es de redondeo de máquina, es la imprecisión propia de Durand-Kerner.
- **Verificado con una batería de 1200 matrices aleatorias contra fuerza bruta (`rank0()`)**: `rank1()` (el `rank()` actual, Gauss) es correcto en el 100% de los casos — el algoritmo de rango NO es el problema. El método roto es `rank2()` (vía autovalores de `AᵀA`, o sea vía `Polynom.solveWeierstrass()`): revienta con `ArithmeticException` (NaN) en el 92-100% de los casos para matrices 5×5+.

**Aberth-Ehrlich** (`solveAberth()`, commit `02a0e92`): implementado como alternativa a Durand-Kerner, reutilizando la semilla de Cauchy ya existente. Verificado: 0 excepciones en la batería de 1200 matrices (frente a 888/1200 de Durand-Kerner), correcto en polinomios de raíces conocidas incluido un caso tipo Wilkinson (grado 8) donde Durand-Kerner revienta. **Límite documentado, no oculto**: para raíces genuinamente repetidas, Aberth NO mejora de forma fiable la precisión sobre Durand-Kerner (a veces peor) — confirmado que cablear `Eigenspace` directamente a Aberth **regresiona** 2 casos que funcionaban con Durand-Kerner puro (`n=3,λ=1` y `n=4,λ=1` en el barrido de `Schurfactor`).

**Dos intentos adicionales de "criterio de parada más listo" investigados y descartados, con hallazgos genuinamente interesantes**:
1. *Rastrear la mejor iterada vista* (menor paso de corrección `|z_nuevo-z_viejo|`, en vez de confiar en la última iteración): teoría sólida (confirmado que el error decrece hasta un mínimo hacia la iteración 50-80 y luego oscila indefinidamente sin volver a mejorar — el criterio de parada actual, igualdad exacta, nunca se cumple para una raíz repetida y el bucle corre las 5000 iteraciones completas sin necesidad), pero el proxy (`|z_nuevo-z_viejo|` mínimo) resultó **no fiable**: causó una regresión real (`n=3,λ=3` pasó de funcionar a romper `Schurfactor`) porque un paso pequeño puede ser coincidencia con otras raíces del denominador, no cercanía real a la raíz. Revertido tras confirmarlo.
2. *Estimar la multiplicidad vía la razón de convergencia sucesiva* (`|Δz_nuevo|/|Δz_viejo|` → teóricamente `(m-1)/m` para una raíz de multiplicidad `m`): confirmado que la razón se estabiliza exactamente en el valor teórico (`0.75` para `m=4`, `0.6667` para `m=3`) de forma muy precisa — pero también confirmado que una raíz **genuinamente simple** puede mostrar una razón estable (`0.875`, mimetizando una raíz múltiple) durante **80+ iteraciones** en Durand-Kerner (por la interacción con las demás raíces aún sin separar) antes de resolver a convergencia cuadrática real. Habría cortado la iteración antes de tiempo. Descartado sin implementar.

**`solveRobust()`** (commit `02a0e92`): la solución finalmente adoptada — prueba `solveWeierstrass()` primero, cae a `solveAberth()` solo si lanza excepción. Sin heurística de por medio, sin el riesgo de los dos intentos anteriores: para todo caso donde Durand-Kerner ya funciona, comportamiento idéntico bit a bit (Aberth nunca se invoca); solo cambian los casos que ya reventaban. Verificado: 0 excepciones en la batería de 1200, idéntico a Durand-Kerner puro en el barrido completo de `Schurfactor`/bloques de Jordan (cero regresiones).

Conectado en dos sitios:
- **`MatrixComplex.rank2()`** (commit `672f5e3`): arregla su fragilidad ya documentada ("Fail prone due to lack precision", comentario ahora eliminado). 0 excepciones, idéntico a `rank1()`/`rank0()` en 1200 casos.
- **`Eigenspace.eigenval()`** (commit `5afec11`): mismo fix. **Confirmado con una reproducción real del propio proyecto, no solo sintética**: `TestDiag.java`/`TestDiag01.java` reventaban directamente (`IllegalArgumentException` sin capturar desde `solveWeierstrass()`, no un fallo de aserción) vía `Diagfactor`→el constructor de `Eigenspace` — ambos completan ahora limpio (655/631 líneas de salida, exit 0). **No arregla** la limitación de precisión ya documentada para autovalores repetidos en bloques de Jordan grandes (`Jordan.java`/`TestJordanAudit01`, `MatrixComplex.logm()`) — eso es condicionamiento inherente, no desbordamiento.

Batería de regresión estándar completa (`TestComplex01/07`, `TestGamma01`, `TestZeta01`, `TestEigenV18`, `TestGram06`, `TestSVD03`, `TestJordanAudit01`, `TestLogmAudit01`) idéntica a la referencia en las 3 fases — con la mejora real de `TestDiag`/`TestDiag01` pasando de `exit=1` (excepción no capturada) a `exit=0`.

`Polynom.VERSION`: `1.8`→`1.9`. `MatrixComplex.VERSION`: `1.32`→`1.33`. `Eigenspace.VERSION`: `1.6`→`1.7`.

## SESIÓN PAUSADA — 1 agosto 2026 (Novena sesión), a petición del usuario ("tengo que salir")

**Todo commiteado** hasta el commit `0ad61fb` inclusive (no verificado si está pusheado a `origin/master` — confirmar al retomar). Orden de los commits de hoy: `de610f8` (Plane/Line, punto 5) → `1f6970d` (doc) → `759a503` (`orthonormalize`) → `f360be2` (`solveWeierstrass` precisión) → `0e63af3` (doc) → `0ad61fb` (semillas Cauchy + hallazgo Jordan).

**EXACTO PUNTO DE RETOMADA — leer esto primero:**

1. ~~`TestJordanAudit01.java` tiene un fallo real y reproducible sin investigar~~ → **RESUELTO, misma sesión tras retomar** (ver sección "Punto 1 de EXACTO PUNTO DE RETOMADA... — TestJordanAudit01 root-caused y resuelto" arriba, commits `c5dcb66`/`34a709c`/`c5b918d`). La teoría del "2⁻²⁴, rounding en `P.inverse()`" era incorrecta — causa real: 2 bugs en `Eigenspace.eigenval()`/`Jordan.factorize()`, ambos corregidos; el residuo restante (`~3.4e-7`) es amplificación numérica inherente, no un bug, y se relajó la tolerancia del test para ese caso con acuerdo explícito del usuario. `pass=3 fail=0`.
2. ~~`logm`/scaling-and-squaring sigue sin implementar~~ → **RESUELTO, misma sesión tras retomar** (ver sección "Punto 2 de EXACTO PUNTO DE RETOMADA... — logm() implementado y verificado" arriba, commits `27e4ef4`/`10c4040`/`3e46569`, plan formal completo). `sqrtTriangular()` + `logm()` implementados y verificados con 15 casos (`TestLogmAudit01`), incluyendo un oráculo de forma cerrada nuevo para bloque de Jordan único no contemplado en la nota de memoria original. **No conectado** al dispatcher `log()` (decisión de alcance deliberada). **Hallazgo derivado, parcialmente resuelto**: `Eigenspace.eigenvectors3()` (el solver genérico, usado por `Schurfactor`) tenía el mismo tipo de fragilidad ante autovalores repetidos que `Jordan.java` tenía antes de hoy. Investigado a fondo (ver sección "Punto adicional... Aberth-Ehrlich + solveRobust()" más abajo): la parte de DESBORDAMIENTO ARITMÉTICO está resuelta (`Eigenspace.eigenval()` ahora usa `Polynom.solveRobust()`, commit `5afec11`) — pero queda una limitación de PRECISIÓN distinta y más profunda (el "techo" `~precisión^(1/m)` para una raíz de multiplicidad `m`, inherente a cualquier método tipo Newton) que sigue limitando `logm()` para bloques únicos grandes. Dos intentos de arreglarla con criterios de parada más listos se probaron y se descartaron por causar regresiones reales (documentado en detalle en esa sección) — el arreglo de fondo es la hoja de ruta QR-con-desplazamientos (Parte 2 del plan guardado en `C:\Users\josel\.claude\plans\mutable-rolling-stardust.md`), no un parche más sobre Durand-Kerner/Aberth.
3. **Modo auto está ACTIVADO** (el usuario lo pidió explícitamente esta sesión, ver memoria `feedback_modo_auto.md`) — recordar que es un interruptor de sesión, no asumir que sigue activo en una sesión nueva salvo que el usuario lo confirme de nuevo.
4. Candidatos ya antiguos, sin tocar esta sesión: generalizar `vectorprod()` más allá de 3D, multiplicidad geométrica >1 en `Jordan.java` (relacionado con el punto 1 de arriba, pero es una limitación de diseño distinta y ya documentada, no el bug de reconstrucción nuevo), robustez de Durand-Kerner ante multiplicidad alta (parcialmente tocado hoy vía las semillas de Cauchy, pero la raíz repartida en varios valores cercanos sigue sin resolver), trabajo de layout `double[]`/Vector API, limpieza de la pila grande de contenido sin trackear.

---

---

# SESIÓN PAUSADA — 2 agosto 2026, a petición del usuario ("Cerramos por ahora")

Continuación de la Novena sesión (retomada tras la pausa del 1 agosto). Todo commiteado hasta `dc1d8cd` inclusive (no verificado si está pusheado a `origin/master` — confirmar al retomar). Commits de esta continuación, en orden: `c5dcb66`/`34a709c`/`c5b918d`/`8c131e8` (`TestJordanAudit01`) → `27e4ef4`/`10c4040`/`3e46569`/`ba3721c` (`logm()`) → `02a0e92`/`672f5e3`/`5afec11`/`dc1d8cd` (Aberth-Ehrlich/`solveRobust()`).

## Lecciones metodológicas de esta continuación (para no re-derivarlas)

Esta sesión fue inusualmente rica en "ideas que sonaban bien y no funcionaron" — vale la pena dejar el patrón general, no solo el resultado:

1. **Antes de suponer que un algoritmo está roto, medirlo contra fuerza bruta.** Se sospechó que `rank()` (eliminación gaussiana) era la causa raíz de la fragilidad de `Eigenspace`. No lo era: verificado con 1200 matrices aleatorias contra `rank0()` (fuerza bruta), `rank()` acertó el 100% de las veces. El método realmente roto (`rank2()`, vía autovalores de `AᵀA`) estaba a un salto de distancia del sospechoso original.
2. **Una tolerancia de "cero" no puede ser mejor que la información que tiene disponible.** Se probaron dos diseños razonables (`bestNumDecs()`/`cond()`; una fórmula relativa estilo LAPACK) para hacer `rank()` tolerante a autovalores imprecisos, y los dos fallaron — no por error de implementación, sino porque el ruido a absorber (imprecisión de Durand-Kerner, `~1e-6`) es de una escala completamente distinta al ruido de redondeo de máquina (`~1e-13`) para el que esas fórmulas están pensadas. Ninguna fórmula derivada solo de la matriz `(A-λI)` puede adivinar cuánto error arrastra el escalar `λ` con el que se construyó.
3. **Un criterio de parada "más listo" necesita un proxy que no pueda engañarse a sí mismo con coincidencias.** Dos heurísticas para decidir cuándo parar Durand-Kerner/Aberth (rastrear el menor paso de corrección visto; estimar la multiplicidad vía la razón de convergencia sucesiva) parecían sólidas en aislamiento — la segunda incluso tenía respaldo teórico exacto (`ratio→(m-1)/m`) — pero las dos causaron regresiones reales al verificarlas contra la batería completa: un paso pequeño puede ser coincidencia con OTRAS raíces del denominador, no cercanía a la propia; y en un método SIMULTÁNEO (a diferencia de un Newton aislado), una raíz genuinamente simple puede mostrar una razón de convergencia estable que imita a una raíz múltiple durante 80+ iteraciones, por la interacción con las demás raíces aún sin separar, antes de resolver a convergencia cuadrática real. **Verificar cualquier heurística de parada contra la batería de regresión COMPLETA antes de confiar en ella, no solo contra los casos sintéticos que la motivaron.**
4. **El patrón más seguro para combinar dos algoritmos con distintas garantías: "prueba el barato/conocido primero, cae al robusto solo si el primero falla explícitamente" — sin heurística de por medio.** `solveRobust()` (Durand-Kerner con respaldo en Aberth-Ehrlich solo ante excepción) no necesitó ninguna de las heurísticas descartadas en el punto 3: es idéntico bit a bit al método original en todo caso que ya funcionaba, y solo cambia los casos que ya estaban rotos. Cuando exista una vía "conocida buena" y una vía "más robusta pero no siempre mejor", este patrón (probar-y-recurrir sobre una excepción explícita, nunca sobre una heurística de calidad) es preferible a intentar adivinar cuál es mejor de antemano.
5. **Verificar con reproducciones reales del propio proyecto, no solo con baterías sintéticas.** El fix de `Eigenspace.eigenval()` se confirmó de forma mucho más convincente al descubrir que `TestDiag.java`/`TestDiag01.java` (tests preexistentes del proyecto, no escritos para este fix) literalmente reventaban por este bug — la batería sintética de 1200 matrices ya daba confianza, pero la reproducción real fue la prueba definitiva.

## Estado de las piezas grandes tocadas hoy

- **`TestJordanAudit01`**: resuelto del todo (`pass=3 fail=0`), con tolerancia relajada solo para el caso de residuo numérico inherente (documentado, no oculto).
- **`logm()`**: implementado, verificado con 15 casos, **no conectado** a `log()` (decisión de alcance aparte). Su dominio práctico para autovalores repetidos en bloques grandes sigue limitado por el punto siguiente.
- **Desbordamiento de Durand-Kerner**: resuelto en general vía `solveRobust()`, conectado en `rank2()` y `Eigenspace.eigenval()`. `rank()` en sí mismo se dejó **intacto a propósito** (validado como correcto, sin necesidad de cambio — decisión explícita del usuario tras exponerle el análisis).
- **Techo de precisión para autovalores repetidos** (`~precisión_máquina^(1/m)`): sigue sin resolver, es inherente a cualquier método de Newton/Aberth/Durand-Kerner sobre el polinomio característico. El arreglo de fondo es la Parte 2 del plan (QR-con-desplazamientos, ver abajo) — **no** un parche más sobre la iteración actual.

## Hoja de ruta guardada para retomar: QR-con-desplazamientos

Plan completo (contexto, algoritmo, 5 etapas por sesión, riesgos ya identificados) guardado en `C:\Users\josel\.claude\plans\mutable-rolling-stardust.md`. Resumen de una línea: sustituir el motor de autovalores de `Eigenspace`/`Schurfactor` (hoy: polinomio característico + Durand-Kerner/Aberth) por reducción a Hessenberg + iteración QR con desplazamientos — el método estándar de LAPACK/MATLAB, que nunca forma el polinomio característico explícitamente (formar ese polinomio ya es, en sí mismo, numéricamente traicionero — resultado de Wilkinson). Arreglaría de raíz la fragilidad de `Jordan.java`, `Diagfactor`, `Schurfactor`, `logm()` y `rank2()` a la vez, en vez de parchear cada síntoma por separado. Etapas: (1) reducción a Hessenberg, verificable de forma aislada; (2) iteración QR sin desplazamiento + deflación; (3) desplazamientos de Wilkinson (la parte más delicada); (4) integración como vía alternativa en `Eigenspace`, comparada contra la actual; (5) decisión de conectar como motor por defecto. Cada etapa es candidata a su propia sesión — no intentar varias de golpe.

## Candidatos abiertos, sin tocar, de cara a la próxima sesión

- QR-con-desplazamientos (arriba) — el más grande y con más payoff.
- Conectar `logm()` al dispatcher `log()` — decisión de alcance aparte, pendiente desde que se implementó `logm()`.
- Multiplicidad geométrica >1 en `Jordan.java` — límite de diseño ya documentado, no abordado.
- Generalizar `vectorprod()` más allá de 3D — aplazado a petición del usuario desde la Octava sesión.
- Trabajo de layout `double[]`/Vector API (`jdk.incubator.vector`) — no iniciado desde el prompt original del proyecto.
- Limpieza de la pila grande de contenido sin trackear — sin avances desde la Séptima/Octava sesión.

---

# DÉCIMA SESIÓN — 2 agosto 2026, QR-con-desplazamientos (Etapa 1: Hessenberg), EN CURSO

> Retoma el candidato de mayor payoff de la lista de arriba, siguiendo la hoja de ruta de 5 etapas guardada en `C:\Users\josel\.claude\plans\mutable-rolling-stardust.md`. Modo auto sigue activo (ahora confirmado como preferencia **permanente** del usuario para este proyecto, no un interruptor de sesión — ver memoria `feedback_modo_auto.md`, corregida hoy).

## Aclaración de memoria (antes de tocar código)

El usuario corrigió hoy la memoria persistente `feedback_modo_auto.md`: lo que se había registrado como "interruptor de sesión, hay que reconfirmar cada vez" era una mala interpretación. El usuario confirmó que quiere modo auto **activo siempre** en `complexarith_github` — un fork puede commitear tras su propia verificación sin revisión manual previa, por defecto, sin que haga falta pedirlo.

## Etapa 1 — `Hessenbergfactor` (commit `f1a0743`)

Antes de escribir código, un fork de exploración (solo lectura) inventarió las piezas reutilizables de `MatrixComplex.java`/`QRfactor.java`/`Schurfactor.java` para no reinventar nada:

- **`QRfactor.qrHouseholder()`** (línea 146) ya tiene el reflector de Householder complejo exacto que hace falta (`q[k] = I − 2·u·uᴴ`, línea 178) y el helper de convención de signo `signHH()` (línea 109, antes `private`).
- **`Schurfactor.Schur()`** (línea 130) ya tiene el patrón de insertar un bloque más pequeño en una identidad ampliada vía `setItem()` en bucle (líneas 176-179) — no existe un `setSubMatrix` genérico en `MatrixComplex.java`.
- `adjoint()`, `times(MatrixComplex/Complex/double)`, `divides(double)`, `norm()` (Frobenius, válido como norma euclídea sobre una columna), `eye(int)` — todos ya existen con las firmas necesarias.
- No existía ningún `TestHessenberg*`/`TestHouseholder*` previo.

**Diseño**: clase nueva `src/com/ipserc/arith/factorization/Hessenbergfactor.java`, mismo patrón estructural que `QRfactor`/`Schurfactor` (constructores `(String)`/`(MatrixComplex)`, `factorize()`, `getQ()`/`getH()`, `factorized()`). Para `k=0..n-3`, construye un reflector de Householder sobre la subcolumna por debajo de la subdiagonal de la columna `k` (mismo patrón que `qrHouseholder()` pero empezando en `k+1`, no en `k`) y lo aplica por **semejanza unitaria por ambos lados** (`H := Qk·H·Qk`, aprovechando que cada `Qk` es hermítica y unitaria — a diferencia de QR, que solo multiplica por la izquierda) — al final `A = Q·H·Qᴴ` con `Q = Q0·Q1·...·Q(n-3)`. Si una subcolumna ya tiene ceros por debajo de la subdiagonal, ese paso se omite (reflector≈identidad, detectado por `‖v‖<Complex.zero()`). Sin autovalores todavía — eso es la Etapa 2.

**Reutilización sin duplicar**: `signHH()` de `QRfactor` se amplió de `private` a `static` package-private (mismo cuerpo, mismo único call site existente) en vez de copiar el helper a la clase nueva.

**Verificación**: `TestHessenberg01.java` (nuevo, persistente) — reconstrucción `Q·H·Qᴴ=A` a precisión de máquina, unitariedad de `Q` (`Q·Qᴴ=I`), forma Hessenberg genuina de `H` (ceros por debajo de la subdiagonal), en matrices densas reales/complejas 2×2-4×4, en los mismos bloques de Jordan defectuosos conjugados por `P` no ortogonal ya usados para verificar `logm()` en la Novena sesión (`n=2,λ=-50` y el multi-bloque `n=3` con `λ∈{5,5,-2}`), en una matriz ya-Hessenberg (confirma que el reflector se omite sin romper nada) y en el caso trivial 1×1; más el rechazo explícito (`IllegalArgumentException`) de una matriz no cuadrada. `TOTAL pass=9 fail=0`, todos los residuos a precisión de máquina (`~1e-14` a `0.0`).

Batería de regresión estándar completa (`TestComplex01/07`, `TestGamma01`, `TestZeta01`, `TestEigenV18`, `TestGram06`, `TestSVD03`, `TestDiag`/`TestDiag01`, `TestJordanAudit01`, `TestLogmAudit01`) más `TestQRfactor01/02/03`/`TestSchur01` (para confirmar que ampliar la visibilidad de `signHH` no afecta a sus llamadores existentes) — 16 pruebas, exit 0 en todas. Diferencias de texto contra un build de referencia fresco desde `HEAD` en `TestQRfactor01`/`TestSchur01` son solo el ruido no determinista ya documentado (matrices aleatorias + estilo de caja ASCII aleatorio en cada ejecución), no una regresión — confirmado revisando que las comprobaciones matemáticas (`|Determinant(Q)|≈1`, reconstrucción `Q·R`) se mantienen en ambos builds.

`QRfactor.VERSION`: `1.1`→`1.2`. `Hessenbergfactor.VERSION`: nuevo, `1.0`.

## Etapa 2 — `QRSchurfactor` (commit `d760dcc`)

Iteración QR sin desplazamiento + deflación sobre la matriz de Hessenberg de la Etapa 1. Clase nueva `src/com/ipserc/arith/factorization/QRSchurfactor.java`: reduce a Hessenberg (`Hessenbergfactor`), itera `H := Qk^H·H·Qk` sobre la ventana activa `[0..hi]` hasta que la subdiagonal en `(hi,hi-1)` se anula (deflación), reduce `hi` en 1 y repite hasta `hi=0`. Cota de 1000 iteraciones por autovalor, con excepción explícita si se supera. `A = Q·T·Qᴴ` (`T` triangular superior) sin formar nunca el polinomio característico.

**Bug real encontrado y corregido en el camino — cancelación catastrófica en el reflector de Householder bajo reaplicación iterativa.** La convención de signo heredada de `QRfactor.qrHouseholder()` (`v = +sign(x₀)·‖x‖·e₁ − x`) resta dos cantidades casi iguales cuando la columna a reflejar ya está casi alineada con `e₁` — exactamente lo que pasa en todos los pasos de esta iteración salvo el primero, a medida que la ventana activa converge. Confirmado empíricamente con la matriz 2×2 `"4,1;2,3"` (autovalores 5,2): con la convención vieja, la subdiagonal se estanca en un residuo de `~1e-8` en vez de seguir bajando hacia la precisión de máquina. **Fix**: convención numéricamente estable `v = -sign(x₀)·‖x‖·e₁ − x` (suma magnitudes del mismo signo, patrón estándar de Golub & Van Loan) — converge a `~1e-15`. Aplicado en dos sitios: un helper nuevo `stableHouseholderQ()` privado en `QRSchurfactor` (no se reutiliza `QRfactor.qrHouseholder()` para el paso iterativo, a propósito, para no importar la misma cancelación) y **retroactivamente en `Hessenbergfactor.factorize()`** (mismo patrón, mismo riesgo latente aunque no se manifestaba en su uso actual de una sola pasada — `Hessenbergfactor.VERSION` 1.0→1.1). **Lección**: un patrón que es seguro en un uso "de una pasada" (Etapa 1) puede dejar de serlo bajo reaplicación iterativa repetida cerca de la convergencia (Etapa 2) — vale la pena revisar cualquier pieza reutilizada bajo ese lente antes de asumir que "ya está verificada".

**Verificación**: `TestQRSchur01.java` (nuevo, persistente) — reconstrucción `Q·T·Qᴴ=A` a precisión de máquina, unitariedad de `Q`, forma triangular superior genuina de `T`, y coincidencia del conjunto de autovalores de la diagonal con un oráculo conocido (`P·diag(...)·P⁻¹`, `P` no ortogonal), en casos reales 2×2/3×3/4×4 y complejos de módulo distinto. Incluye la verificación explícita, no oculta, de la limitación conocida de esta etapa: autovalores de módulo EXACTAMENTE igual (matriz de rotación, autovalores `±i`) no convergen sin desplazar y deben lanzar excepción limpia, no colgarse. `TOTAL pass=7 fail=0`.

Batería de regresión estándar completa (`TestComplex01/07`, `TestGamma01`, `TestZeta01`, `TestEigenV18`, `TestGram06`, `TestSVD03`, `TestDiag`/`TestDiag01`, `TestJordanAudit01`, `TestLogmAudit01`) más `TestQRfactor01/02/03`, `TestSchur01` y `TestHessenberg01` (9/9, sin regresión tras el fix de signo) — 17 pruebas, exit 0 en todas.

## Etapa 3 — desplazamiento de Wilkinson (commit `7cce96d`)

La parte numéricamente más delicada del plan, según el propio plan. En cada paso de la iteración (Etapa 2), en vez de factorizar la ventana activa `H` directamente, se factoriza `(H-μI)`, con `μ` = el autovalor del bloque 2×2 final de la ventana activa más cercano a la esquina inferior derecha (fórmula estándar de Golub & Van Loan, generalizada a complejos de forma directa con `Complex.sqrt()` — sin necesitar el caso aparte para discriminante negativo que haría falta en aritmética real). La actualización por semejanza sigue siendo `H:=Qk^H·H·Qk` sobre la `H` sin desplazar (el desplazamiento cancela algebraicamente); el cambio real es solo el argumento que se le pasa al paso QR. `MAX_ITERS_PER_EIGENVALUE` `1000→300` (convergencia mucho más rápida, generalmente cúbica).

**Efecto**: al ser el desplazamiento puramente LOCAL al bloque 2×2 final (no depende de la separación GLOBAL de módulos del espectro, a diferencia de la Etapa 2), **resuelve el caso de autovalores de módulo exactamente igual** que la Etapa 2 dejaba como limitación conocida (lanzaba excepción tras la cota de iteraciones) — confirmado con la matriz de rotación (autovalores `±i`): ahora converge limpio, residuo a precisión de máquina. También mejora la precisión general en TODOS los casos ya verificados en la Etapa 2 (residuos que antes rondaban `~1e-11/1e-12` ahora caen a `~1e-15/1e-16`).

**Probado además, sin haberlo prometido de antemano**, con los mismos bloques de Jordan defectuosos (autovalor REPETIDO, no solo módulo igual) conjugados por `P` no ortogonal usados para verificar `logm()` en la Novena sesión: **convergen también**, con el "techo de precisión para autovalores repetidos" ya documentado en esa sesión (residuo `~1.2e-6` a `2.4e-6` en el caso multi-bloque, medido y usado para calibrar la tolerancia del test, no asumido de antemano).

**Verificación**: `TestQRSchur01.java` actualizado — el caso de módulo igual (`±i`) pasa de "debe lanzar excepción" a "debe converger" (documentado el por qué en el Javadoc de la clase); añadidos los 2 casos de bloques de Jordan defectuosos; tolerancias de los casos ya existentes endurecidas de `1e-5`/`1e-6` a `1e-9` (la precisión real conseguida con el desplazamiento lo permite). `TOTAL pass=9 fail=0`. Batería de regresión estándar completa más `TestQRfactor01/02/03`, `TestSchur01` y `TestHessenberg01` — 17 pruebas, exit 0 en todas, sin regresión.

## Etapa 4 — `Eigenspace.eigenvaluesQR()`, comparación (commit `ad5d247`)

Cambio puramente **aditivo** en `Eigenspace.java`: nuevo método `eigenvaluesQR()` que calcula los autovalores vía `QRSchurfactor` en vez del motor por defecto (`eigenval()`/`eigenvalues()`, polinomio característico + Durand-Kerner/Aberth-Ehrlich). No toca ningún método existente — cero riesgo para los ~30 ficheros que dependen de la clase, y no sustituye el motor por defecto, tal y como pedía el plan para esta etapa.

**`TestEigenspaceQRCompare01.java`, dos partes:**
1. **Batería aleatoria** (semilla fija, 300 matrices, `n=3..5`, enteras): ambos motores coinciden como conjunto de autovalores en el 100% de los casos, sin excepciones en ninguno — confirma que la vía nueva no introduce discrepancias en el caso común.
2. **Casos adversarios** (bloque de Jordan ÚNICO con autovalor REPETIDO `n` veces, conjugado por `P` no ortogonal — el patrón exacto que motivó toda esta hoja de ruta desde la Novena sesión): mide, sin asumir el resultado de antemano, el error de cada motor frente al `λ` verdadero conocido.

**Resultado: MIXTO, no una victoria sistemática de un motor sobre el otro.** `QRSchurfactor` es `~10×` más preciso en el caso `3×3/λ=50` (`3.1e-5` vs `3.0e-4`), pero `~60×` MENOS preciso en `4×4/λ=3` (`1.67e-4` vs `2.84e-6`) y `~4.5×` menos preciso en `4×4/λ=-50` (`3.7e-4` vs `8.3e-5`). Ambos motores comparten el mismo orden de magnitud de techo de precisión para autovalores repetidos (`1e-6` a `1e-4` según el caso), con constantes distintas, no una diferencia sistemática — consistente con que el techo es inherente a cualquier método tipo Newton/QR sobre un autovalor de multiplicidad alta, no un defecto evitable de ninguno de los dos.

**Conclusión de esta etapa: NO se sustituye el motor por defecto de `Eigenspace`.** La evidencia no respalda una ganancia sistemática, y el plan pedía explícitamente no cambiarlo todavía. La vía QR queda disponible como alternativa vía `eigenvaluesQR()` para quien quiera compararla caso a caso. `TOTAL pass=4 fail=0`. Batería de regresión estándar completa más `TestQRfactor01/02/03`, `TestSchur01`, `TestHessenberg01` y `TestQRSchur01` — 18 pruebas, exit 0 en todas.

**Alcance no cubierto**: no se ejecutaron individualmente los ~31 ficheros de `EQUATION SYSTEMS` mencionados en el plan — decisión de alcance de esta sesión, justificada porque el cambio es puramente aditivo (no toca `Syseq` ni ningún camino existente) y la batería aleatoria + los casos adversarios ya cubren la pregunta sustantiva de la etapa (¿aporta algo real la vía nueva?). Si se retoma esta etapa con la intención de cambiar el motor por defecto, sí valdría la pena correr esa batería completa entonces.

## Fallback de `eigenval()` a `QRSchurfactor` ante excepción explícita (commit `81b55c4`)

Surgió justo la razón concreta que la Etapa 4 dejaba como condición para dar cualquier paso más: el usuario preguntó si se podía probar el motor por defecto primero y caer a QR-con-desplazamientos solo si falla explícitamente — mismo patrón ya validado con `solveRobust()` mismo ("prueba lo conocido, cae a lo robusto solo ante excepción explícita").

**Antes de cablearlo, se comprobó si hay algún caso real con dientes.** Los ficheros documentados como "duros" en la Novena sesión (`TestRank01-03`/`TestPolynom01-02`/`TestRoots01`/`TestPolynomFromRoots01`/`TestJordan02`) ya no sirven de evidencia — se re-ejecutaron contra el `HEAD` actual y: `TestRank01-03` se arreglaron por el propio trabajo de `solveRobust()` de esa sesión (la nota de memoria estaba desactualizada); `TestPolynom01` falla solo por falta de `gnuplot` en este entorno; `TestPolynom02`/`TestRoots01`/`TestPolynomFromRoots01` llaman a `Polynom.solve()` directamente (nunca recableado a `solveRobust()`, y de todos modos operan sobre un polinomio suelto sin matriz detrás, fuera del alcance de `QRSchurfactor` sin la vía de matriz compañía de la Etapa 5); `TestJordan02` falla en un paso de sistema de ecuaciones lineales no relacionado (limitación de multiplicidad geométrica ya documentada).

**Búsqueda acotada** (108 matrices aleatorias 8×8-16×16, enteras, entradas hasta `±1000`): **5 matrices 10×10-12×12 donde `eigenval()` (vía `solveRobust()`) SÍ lanza `Arithmetic Overflow`** — Durand-Kerner Y Aberth-Ehrlich exhaustos sobre el polinomio característico de grado alto con coeficientes muy dispares. `QRSchurfactor` tuvo éxito en las 5, verificado en una de ellas con reconstrucción genuina (`Q·T·Qᴴ=A`, residuo `~8e-12`), no solo "no lanzó excepción".

**Fix**: `eigenval()` envuelve `charactPoly.solveRobust()` en `try/catch`, cayendo a `new QRSchurfactor(this).getEigenvalues()` solo si lanza `IllegalArgumentException`. El resto del método (orden, agrupación por multiplicidad) no cambia. **No sustituye el motor por defecto en el caso común** — mismo patrón sin heurística que `solveRobust()` mismo.

**Verificación**: `TestEigenspaceFallback01.java` (nuevo) — las 3 matrices REALES encontradas en la búsqueda (no sintéticas), verificadas con traza(A)=suma de autovalores con multiplicidad (residuo `~1e-11/1e-12` en las 3). Batería estándar completa más `TestQRfactor01/02/03`, `TestSchur01`, `TestHessenberg01`, `TestQRSchur01`, `TestEigenspaceQRCompare01` y `TestRank01/02/03` — 22 pruebas, exit 0 en todas.

## `Polynom.solve()` recableado a `solveRobust()` (commit `a8aff61`)

El candidato aparte anotado justo arriba, cerrado el mismo día. `solveRobust()` existía desde antes de esta sesión, pero nada lo usaba salvo `MatrixComplex.rank2()` y `Eigenspace.eigenval()` — el punto de entrada REAL de `Polynom` para quien busca raíces de un polinomio suelto, `solve()`/`solve(double)`, seguía llamando a `solveWeierstrass()` directamente, golpeando su `Arithmetic Overflow` sin pasar nunca por el respaldo ya existente.

**Fix**: `solve(double)`/`solve()` delegan a `solveRobust(double)`/`solveRobust()`. Sin tocar `solveWeierstrass()`/`solveAberth()`/`solveRobust()` en sí — solo el dispatcher. Comportamiento idéntico bit a bit en todo caso donde `solveWeierstrass()` ya funcionaba.

**Arregla `TestPolynom02`, `TestRoots01` y `TestPolynomFromRoots01`** (polinomios de grado ≥6 con coeficientes de magnitud muy dispar, documentados como "duros" desde la Novena sesión) — confirmado exit 0 en los 3, antes exit 1. Batería de regresión amplia (35 ficheros: la estándar de 11 + `TestQRfactor01/02/03`, `TestSchur01`, `TestHessenberg01`, `TestQRSchur01`, `TestEigenspaceQRCompare01`, `TestEigenspaceFallback01`, `TestRank01-05`, `TestRankCheck01`, `TestPolynom02-05`, `TestPolynomAudit01`, `TestRoots01`, `TestPolynomFromRoots01`, `TestCoef01`, `TestSolve00/02/03`) — exit 0 en todos salvo `TestPolynom03` (falta de `gnuplot` en este entorno, sin relación, confirmado idéntico antes del cambio) y `TestJordan02` (limitación de multiplicidad geométrica ya documentada, sin relación). `Polynom.VERSION`: `1.9→1.10`.

## Siguiente paso

Con esto, las 4 etapas planificadas de la hoja de ruta QR-con-desplazamientos están completas, más los dos hallazgos derivados de hoy (fallback de `eigenval()`, dispatcher de `Polynom.solve()`) aplicados y verificados. **Etapa 5** (conectar como motor por defecto de `Eigenspace`/`Schurfactor`, o dar a `Polynom.solve()` una vía de matriz compañera) sigue sin base concreta para darse — candidato aplazado, no descartado, a la espera de una razón real (un caso que el motor actual falle y el nuevo resuelva, o al revés) en vez de cambiarlo por mérito abstracto.

---

## Multiplicidad geométrica >1 en `Jordan.java` (commit `86dd494`)

Retomado el candidato "2" de la lista de candidatos abiertos: el límite de diseño ya documentado en `Jordan.factorize()` — `block()`/`eigenvectors()` siempre construían UNA única cadena de Jordan de longitud `arithMult` por autovalor, dando `P` singular (`NaN`) para cualquier autovalor con geometría >1. Retoma la primitiva `nullspaceBasis()` (Fase A, commit `9fc138d`, misma sesión) con 3 fases más:

- **Fase B — `blockSizePartition(Complex,int)`**: determina la partición en bloques de un autovalor vía la fórmula estándar de rangos de potencias sucesivas de `N=A-eigenval*I` (Golub & Van Loan / Horn & Johnson). Verificada con 5 casos EXACTOS, incluida la propia matriz de `TestJordan02` (partición `[3,2]`, confirmando a mano que su autovalor `-2` tiene multiplicidad algebraica 5 y geométrica 2).
- **Fase C — construcción de cadenas** (`multiChainEigenvectors`, privado): en cada nivel `k` (de mayor a menor tamaño de bloque), extiende una base de `Null(N^{k-1})` (más lo heredado de cadenas más largas) dentro de una base de `Null(N^k)` (`nullspaceBasis()`) — los generadores nuevos necesarios (`extendBasis()`, nuevo helper, independencia vía `rank()`). Cada cadena se completa por multiplicación directa por `N` (sin resolver ningún sistema, más simple y transparente que la maquinaria antigua). Verificada con 6 casos exactos.
- **Fase D — cableado** en `block()`/`jordanForm()`/`eigenvectors(Complex,int)`/`factorize()`/`factorize2()`.

**Regresión real encontrada y corregida en el camino**: `blockSizePartition()` (basado en `rank()` de potencias de `N`) resultó ser MUCHO más sensible a la imprecisión del autovalor que el método antiguo (basado en sistemas de ecuaciones) — confirmado con `TestJordanAudit01` (autovalor promediado, error `~5e-12`, ya el mejor valor disponible en todo el proyecto): elevar al cuadrado `N` ya basta para que `rank(N²)` dé un valor incorrecto bajo la tolerancia de `rank()`, rompiendo un caso que ya funcionaba (residuo `~3.4e-7`). Forzar la partición NO es un fallback seguro (el mismo `nullspaceBasis()` corrupto produce una base degenerada). **Fix**: `eigenvectors(Complex,int)` intenta el método nuevo primero y cae al método ANTIGUO (`singleChainEigenvectors`, reintroducido verbatim) solo si `blockSizePartition` lanza excepción explícita — mismo patrón sin heurística ya validado con `solveRobust()`. `jordanForm()` usa el mismo fallback para mantener `J` consistente con lo que `eigenvectors()` usó de verdad. Añadido además un chequeo de `NaN` en `eigenvectors()`: si NI el método nuevo NI el antiguo dan un resultado usable, lanza excepción explícita en vez de dejar propagar basura silenciosa (confirmado real con `arithMult=4`).

**Hallazgo adicional, documentado, no arreglado**: incluso con autovalores bien separados de otros autovalores del espectro (`λ=50`, ningún otro autovalor cerca), un autovalor defectuoso de multiplicidad algebraica 3+ puede producir una `P` casi singular (SIN `NaN` literal) vía el propio "punto ciego" de tolerancia de `extendBasis()` — confirmado con `λ=3` en una matriz 4×4. El comportamiento end-to-end con autovalores REALES (no exactos) sigue siendo fundamentalmente impredecible para multiplicidad alta — mismo problema de fondo ya documentado en todo el proyecto (la forma de Jordan no es función continua de las entradas de la matriz), no arreglable sin mejorar la precisión del propio buscador de raíces (fuera de alcance).

**Verificación**: `TestJordanGeomMult01.java` (nuevo) — 6 casos con autovalores EXACTOS (deliberadamente, no vía root-finding real — el propio Javadoc de la clase explica por qué probar contra el pipeline real no tiene sentido aquí), incluida la matriz real de `TestJordan02`. `TOTAL pass=6 fail=0`. `TestJordan02` (el fichero de test original) sigue en `exit=1`, exactamente como antes de este fix — su causa (agrupamiento de autovalores de multiplicidad 5 por Durand-Kerner/Aberth-Ehrlich) queda fuera de alcance, documentada explícitamente, no oculta. Batería de regresión completa: 20/21 exit 0 (`TestJordan02` exit 1, esperado) — **dos regresiones reales detectadas y corregidas durante la propia verificación** (`TestJordanAudit01`, `TestJordan01`) antes de comitear. `Jordan.VERSION`: `1.2→1.3`.

**Candidato anotado, sin tocar**: el usuario preguntó si reescalar `N` (dividir por su norma) antes de elevarlo a potencias sucesivas podría ayudar con la fragilidad de `blockSizePartition()`/`rank()` de arriba. Diagnóstico dado, sin implementar: el problema no es desbordamiento aritmético, es que `rank()` usa un umbral de cero **absoluto** (no relativo a la escala de la matriz) — reescalar desplazaría DÓNDE cae ese umbral respecto a los datos, pudiendo arreglar un caso concreto mientras rompe otro (mismo tipo de ajuste de tolerancia ad-hoc ya probado y descartado dos veces hoy para `rank2()`, por fallar contra la batería completa sin medirlo antes). No resolvería el problema de fondo (el autovalor sigue impreciso), solo movería el punto donde la imprecisión se hace visible. Candidato real pero que exigiría medir contra una batería amplia antes de confiar en él — no iniciado.

## `VectorComplex.vectorprodN()` — generalización n-dimensional (commit `15c6b68`)

Retomado el candidato "generalizar `vectorprod()` más allá de 3D", aplazado desde la Octava sesión. Antes de implementar, se aclaró una restricción matemática real: un producto vectorial **binario** (2 operandos, ortogonal a ambos) solo existe con las propiedades clásicas en 3 y 7 dimensiones (teorema de Hurwitz) — por eso `crossprod()` ya usa una construcción distinta (tablas de Beno Eckmann) limitada a 7D, y por eso `vectorprod()` (2 argumentos) no puede generalizarse él mismo como método binario. Lo que sí generaliza a **cualquier** dimensión `n` es el producto vectorial generalizado **(n-1)-ario**: `n-1` vectores de entrada, un vector de salida ortogonal a todos ellos, vía un símbolo de Levi-Civita de `n` índices — exactamente la fórmula ya usada por `vectorprod()`, con el array de coeficientes ampliado de 3 a `n` índices y los 2 operandos fijos ampliados a `n-1`.

**Decisión del usuario**: dejar `vectorprod(VectorComplex)` (el binario) totalmente INTACTO, sin tocar sus ~20 call-sites en 3D ni su limitación ya documentada — añadir un método nuevo aparte en vez de modificarlo.

**`vectorprodN(VectorComplex... vectors)`**: toma `this` + `n-2` vectores adicionales (`n-1` operandos en total) vía varargs; valida explícitamente número de argumentos y dimensión compartida, lanzando `IllegalArgumentException` si no. Reutiliza `leviCivita(int[])` tal cual (ya genérico para cualquier tamaño de array) con un helper recursivo nuevo que generaliza el triple bucle anidado fijo de `vectorprod()` a `n-1` niveles.

**Verificación** (`TestVectorAudit02.java`, nuevo): coincide bit a bit con `vectorprod()` en 3D (20 pares aleatorios); vectores base estándar en 4D/5D/6D dan `±e_n` exacto; ortogonalidad **bilineal** (sin conjugar — `dotprod()`/`innerprod()` usan `adjoint()`, la relación equivocada para este producto antisimétrico complejo) contra los `n-1` operandos, residuo exactamente `0`; validación explícita. `TOTAL pass=9 fail=0`. Batería de regresión completa — exit 0 en todas salvo `TestVector01`, que ya fallaba idéntico en `HEAD` antes de este cambio (bug preexistente sin relación en `determinant()`/`kroneckerprod`, confirmado contra build de referencia). `VectorComplex.VERSION`: `1.8→1.9`.

## `log()` conectado a `logm()` para el caso defectuoso (commit `5e6f5c6`)

Cierra la decisión de alcance aplazada desde la Novena sesión — `logm()` se dejó deliberadamente sin conectar hasta verificarlo sólido por su cuenta; ya lo está tras las Fases 1-3 de esa sesión.

**Fix**: la rama defectuosa de `log()` (no diagonal, no diagonalizable vía `Diagfactor`) prueba `logm()` (Schur + escalado-cuadrado inverso, converge para cualquier orientación de autovalor) primero, cayendo a `logTaylor()` (rango de convergencia estrecho, cerca de `+‖A‖`) solo si `logm()` lanza excepción explícita — mismo patrón sin heurística ya usado hoy varias veces.

**Confirmado con un caso real**: `[[-52,4],[-1,-48]]` (bloque defectuoso 2×2, `λ=-50`, conjugado por `P` no ortogonal) hacía que `log()` lanzara excepción directamente (Taylor divergente) antes de este cambio; ahora se resuelve limpio vía `logm()` (`exp(log(A))` coincide con `A` a `~1.5e-9`).

**Hallazgo colateral, documentado, NO arreglado (fuera de alcance)**: `logTaylor()` se cuelga (no lanza excepción ni termina en tiempo razonable, >15s en una matriz 2×2) para una matriz nilpotente (`"0,1;0,0"`) — confirmado **preexistente**, llamando a `logTaylor()` directamente sobre un build de `HEAD` anterior a este cambio, mismo colgado. `log()` ya llegaba a `logTaylor()` para ese input antes de este commit (ni diagonal ni diagonalizable), así que la exposición no cambia — solo se descubrió al escribir el test nuevo. No se incluyó ese caso en el test persistente (colgaría la batería para quien la ejecute). Candidato aparte para otro día: auditar por qué `logTaylor()` no detecta divergencia/singularidad para este tipo de entrada.

**Verificación**: `TestLogDispatch01.java` (nuevo) — diagonal/diagonalizable sin cambios (residuo a precisión de máquina), dos casos defectuosos con autovalor dominante lejos de `+‖A‖` (el punto ciego de `logTaylor()`) que ahora reconstruyen correctamente vía `logm()`. `TOTAL pass=6 fail=0`. Batería de 27 ficheros exit 0 en todos. `MatrixComplex.VERSION`: `1.34→1.35`.

## `logTaylor()` — colgado en matrices nilpotentes/defectuosas en el límite, arreglado (commits `b139eb4`/`84c6dc5`)

Retoma el hallazgo colateral anotado al conectar `logm()` a `log()`. Causa exacta: `logTaylor()` usaba `maxIter=Complex.digits()` — no son "dígitos de precisión" sino `10^precisión` (astronómico), pensado como una cota que nunca debería alcanzarse porque la salida real esperada era la convergencia o la detección de divergencia (un acumulador de `deviation>1`). Para una matriz nilpotente (`"0,1;0,0"`), la matriz interna de la serie (`I-A/‖A‖`) es un bloque de Jordan defectuoso con autovalor **exactamente 1** — el borde mismo del radio de convergencia: sus potencias crecen **linealmente**, no exponencialmente, así que el error nunca decae (nunca converge) Y el cociente de desviación se queda estancado en `~1.0` (ni claramente `>1` ni `<1`), haciendo que el acumulador tarde una eternidad en superar 500. Confirmado colgado durante minutos en una matriz 2×2 antes de este fix.

**Fix**: nueva constante `LOG_TAYLOR_MAX_ITER=10000` (coherente con las cotas ya usadas hoy en `logm()`/`QRSchurfactor`), `maxIter = min(Complex.digits(), LOG_TAYLOR_MAX_ITER)`. Añadido además un chequeo explícito tras el bucle: si se agotan las iteraciones sin que ninguna condición de salida existente se disparase, lanza `IllegalArgumentException` con mensaje diagnóstico claro, en vez de devolver en silencio un resultado no convergido (un bug latente separado, preexistente, solo nunca expuesto porque el bucle nunca llegaba a agotarse con la cota anterior).

**Verificación**: `TestLogTaylorAudit01.java` (nuevo) — el caso nilpotente pasa de colgarse (minutos) a lanzar en `~50-170ms`; un caso convergente normal da el mismo resultado sin cambios; un caso genuinamente divergente (exponencial) sigue capturado por el chequeo ya existente, confirmando que ese camino no se tocó. `TestLogDispatch01` recupera el caso nilpotente (ahora seguro de ejecutar vía `log()`). Batería de 28 ficheros exit 0 en todos. `MatrixComplex.VERSION`: `1.35→1.36`.

## Reestructuración de `Polynom.java` — completa (commits `3f8bc68`/`bc240f0`)

Retoma el candidato anotado antes ("¿merece la pena reestructurar los módulos tocados hoy?") — mismo patrón que el Paso 2 de `Complex.java` (Sexta sesión): separar presentación/plotting del núcleo de resolución/aritmética, API pública 100% intacta vía delegadores de una línea.

- **Fase 1 — `PolynomFormat`** (`3f8bc68`): sección PRINTING completa (`toString`, `toMaxima_poly/roots`, `toWolfram_poly/roots`, `toOctave_poly/roots`, `toGNUPlot_poly`, `toCoefs`, `toPolynom`). `reverse()` ampliado de `private` a paquete (mismo cuerpo, mismo único call site) para que `PolynomFormat` lo reutilice. Verificado idéntico byte a byte contra build de referencia (17 métodos × 5 polinomios).
- **Fase 2 — `PolynomPlot`** (`bc240f0`): sección PLOTTING completa (`plotExpression*`, `plot*`, `plotRe/Im/Mod/Pha`, `walkInterval(Complex,Complex)`) — aísla ahí toda la dependencia de `com.panayotis.gnuplot.JavaPlot` (import eliminado de `Polynom.java`, ya sin uso). Verificado: `walkInterval()` (el único método de la sección sin dependencia de `gnuplot`, se ejecuta de verdad) idéntico contra referencia; los métodos de plotting lanzan la misma excepción en el mismo punto en ambos builds.
- **Bug preexistente encontrado, documentado, NO arreglado** (mecánica pura, no bugfix): `plotRe(double[][])` tiene una indexación fuera de rango (`points[points.length][0]`, debería ser `points.length-1`) — heredado tal cual en la extracción, señalado en el Javadoc/VERSION.

**Resultado**: `Polynom.java` pasa de ~2128 a ~1560 líneas, ya no importa `JavaPlot` directamente. Ninguno de los 34 ficheros que usan `Polynom` necesitó cambios. Batería de regresión completa en ambas fases, exit 0 en todos salvo los fallos preexistentes ya documentados por falta de `gnuplot` en este entorno.

## `ncPolynom.java` borrado + bug de `plotRe(double[][])` arreglado (commit `7473671`)

Dos limpiezas pedidas explícitamente por el usuario tras cerrar la reestructuración de `Polynom.java`, con análisis previo en ambos casos (a petición del usuario: "primero análisis, efectos colaterales y luego decidir si resolver o no").

- **`ncPolynom.java` borrado**: esqueleto sin terminar desde 2019 (confirmado con `git log`) — extendía `MatrixComplex` directamente (no `Polynom`), solo 2 constructores + un campo `dOffset` (parece un intento temprano de polinomios con grado inicial distinto de 0), sin `eval`/`toString`/aritmética/nada más. Cero referencias en todo el proyecto. `Polynom.java` es y ha sido siempre la clase completa.
- **Bug arreglado**: `PolynomPlot.plotRe(Polynom,double[][])` — `points[points.length][0]` → `points[points.length-1][0]`. Análisis antes de arreglar: cero callers en todo el proyecto (nadie usa esta sobrecarga de 1 argumento), y el método revertaba con `ArrayIndexOutOfBoundsException` el 100% de las veces que se llamaba, así que el arreglo no tenía ningún efecto colateral posible. Verificado: ahora llega correctamente hasta la llamada a `gnuplot` (que falla solo por no estar instalado en este entorno).

Batería de regresión completa (35 ficheros) exit 0 en todos salvo los fallos preexistentes ya documentados por falta de `gnuplot`. `Polynom.VERSION`: `1.12→1.13`.

## Reestructuración arquitectónica de los módulos tocados hoy — diagnóstico y estado

El usuario preguntó si merece la pena reestructurar `Hessenbergfactor`/`QRSchurfactor`/`Eigenspace`/`Polynom` (los módulos tocados en la Décima sesión) igual que se hizo con `Complex.java` en el Paso 2 (Sexta sesión: split en clases *package-private* por responsabilidad, API pública 100% intacta vía delegadores de una línea, ver esa sección arriba para el patrón completo). Diagnóstico dado en su momento:

- **`Hessenbergfactor`/`QRSchurfactor`**: nacieron ya pequeños (190/290 líneas) y de responsabilidad única — **no son candidatos**, dividirlos sería abstracción prematura.
- **`Eigenspace`** (~950 líneas): razonablemente cohesionado; tiene exportación a Maxima/Octave/Wolfram mezclada con el cálculo, pero el pago por separarla es modesto — **candidato de baja prioridad, sin tocar**.
- **`Polynom.java`**: mismo patrón de problema que tenía `Complex.java` — mezcla búsqueda de raíces con impresión/exportación y plotting vía `gnuplot`. **Candidato real, acotado — completado hoy mismo, ver sección "Reestructuración de Polynom.java — completa" arriba.**
- **`MatrixComplex.java`**: el mayor payoff con diferencia (con mucho el fichero más grande y enredado del proyecto) pero también, de largo, el trabajo más grande — más que el propio Paso 2, dado que prácticamente todo el proyecto depende de él. **Candidato real, sigue sin empezar — su propio proyecto multi-sesión aparte**, no colarlo al final de una sesión ya larga; arrancarlo fresco, con plan formal (`EnterPlanMode`), fase por sesión, mismo espíritu que la hoja de ruta QR-con-desplazamientos.

---

## Reestructuración de `MatrixComplex.java` — Etapas 1 y 2 completas (commits `626af10`, `c102ae5`, `cd355e1`)

Undécima sesión. Arranque formal (`EnterPlanMode`, plan guardado en `dapper-singing-sky.md`) del candidato dejado abierto arriba. Dos exploraciones previas dieron el mapa completo: 7144 líneas, 20 secciones, 220 ficheros dependientes (197 tests, 23 de librería), 17 subclases directas. Hoja de ruta multi-sesión, misma disciplina que QR-con-desplazamientos: una etapa concreta por sesión, el resto anotado a nivel de "qué sección + qué riesgos", detalle fino solo justo antes de empezarla.

**Hallazgo colateral, fuera de alcance por decisión explícita del usuario**: la sección `ALGEBRAIC BASIS (REMOVED)` (líneas 877-934) tiene comentarios Javadoc deliberadamente mal cerrados (`* /` con espacio en vez de `*/`), dejando 3 métodos (`base(String)`, `base()`, `newBase(String)`) inertes. El usuario confirmó que es una convención propia suya — una forma de "aparcar" código sin borrarlo (típicamente tras portar algo a otra clase, por si el port fallaba) — no un bug. Ver `[[complexarith_codigo_aparcado_convencion]]` en memoria. No se toca.

**Etapa 1 — `MatrixComplexFormat`**: extrae la sección PRINTING (líneas 1080-1287, 208 líneas, 13 métodos: `print()`/`println()`/`print(String)`/`println(String)`/`println(int,String)`, `toString()`, `printCM()` privado, `toMaxima()`, `toWolfram()`, `toMatlab()`, `toOctave()`, `preMatrixComplex()`, `toMatrixComplex()`) a una clase nueva package-private, mismo patrón que `PolynomFormat` (Décima sesión). Sin necesidad de ensanchar ninguna visibilidad — `isEmpty()` (la única dependencia cruzada real, hacia `UNARY OPERATORS`) ya era público.

**Verificación**: comparación byte a byte contra build de referencia desde `HEAD` sobre 6 matrices (reales/complejas/decimales/vector fila/vector columna) y matriz vacía, cubriendo los 13 métodos — salida idéntica. Batería de regresión (22 ficheros: `TestMatrixComplex01`, `TestRank01-05`/`TestRankCheck01`, `TestGram01-06`, `TestJordan01`/`TestJordanAudit01`/`TestJordanGeomMult01`, `TestHessenberg01`, `TestQRSchur01`, `TestEigenspaceFallback01`, `TestNullspace01`, `TestVectorAudit02`, `TestLogDispatch01`, `TestLogTaylorAudit01`) — todos exit 0, 0 fallos declarados. El `NaN` que imprime `TestJordan01` en su matriz PROOF es preexistente (confirmado idéntico contra `HEAD`), sin relación con este cambio. `MatrixComplex.VERSION`: `1.36→1.37`.

**Etapa 2 — `MatrixComplexFunctions`**: extrae la sección TAYLOR'S SERIES (exp/exp_, familias sin/cos/tan con variantes Taylor/Euler/ítem-a-ítem, `euler`, familias sinh/cosh/tanh, `logTaylor`/`logMercator`/`logHat`/`logm`/`log`, familia `llog`/`log10`/`llog10`/`logbase`) a `MatrixComplexFunctions`. `trace(String/MatrixComplex/Complex)` y `__log10__` ensanchados de `private` a paquete (usados por todo el código movido); `doPlot(String,double[][],int)` (privado, sección `GENERAL PORPOUSE METHODS`, sus 8 call-sites estaban todos aquí) movido entero en vez de solo ensanchado, usando los getters ya públicos `doPlot()`/`debug()` para sus comprobaciones de flag. Decisión de diseño real encontrada a mitad de la extracción: los "gemelos" estáticos ítem-a-ítem (`ssin(MatrixComplex)`, `ccos(MatrixComplex)`, etc.) y las 3 sobrecargas de `power(...)` NO se movieron — no dependen de nada movido, y moverlos habría colisionado en firma con su propia versión derivada-de-instancia dentro de la nueva clase (mismo nombre, mismo único parámetro `MatrixComplex`). Quedan intactos en `MatrixComplex.java`.

**2 bugs preexistentes encontrados de paso — el usuario pidió arreglarlos ambos de inmediato (commit `cd355e1`), en vez de aplazarlos**: (1) `MatrixComplexFunctions.logMercator()` no tenía cota de iteraciones — mismo tipo de colgado que tenía `logTaylor()` antes del fix de la versión `1.36`; arreglado con el mismo patrón exacto (`LOG_MERCATOR_MAX_ITER=10000`, excepción explícita de "no convergió" si se agota). Confirmado colgado antes del fix con la matriz nilpotente `"0,1;0,0"`; ahora lanza en ~40ms. Verificado además que un caso convergente normal sigue dando el mismo resultado que `log()` (`diff=0.0`). (2) el estático `ccos(MatrixComplex)` calculaba `Complex.sin()` en vez de `Complex.cos()` para cada elemento — cambiado a `Complex.cos()`, ahora coincide exactamente con la versión de instancia `ccos()` (`diff=0.0`).

**Verificación**: comparación byte a byte contra build de referencia (post-Etapa 1) sobre ~65 llamadas × 7 matrices (diagonal, diagonalizable real/compleja, defectuosa con `λ` real y con `P` no ortogonal, norma pequeña) cubriendo todos los métodos movidos, estáticos y de instancia — salida idéntica. Batería de regresión: los 238 ficheros de test compilan (excepto los 2 ya documentados como rotos desde antes, `matesJosete.java`/`Testproducts01.java`); ejecutados `TestSchur00/01`, `TestDiag`/`TestDiag01/02`, `TestDiagonal01-05`, `TestTaylorLogExp01-06`, `TestTaylorSeries02-08`, `TestLogDispatch01`, `TestLogTaylorAudit01`, `TestEigenspaceFallback01`, más la batería completa de la Etapa 1 (22 ficheros) y una muestra de `TestEigenV*` — mismo `exit code` que en la referencia en todos los casos; las diferencias de salida en los `TestTaylorSeries0{2,3,4,6,7}` que fallan (preexistente, igual en `HEAD`) son solo bordes ASCII aleatorios (`Math.random()` decorativo, sin relación) y un frame extra de pila (`MatrixComplexFunctions.xxx` antes de `MatrixComplex.xxx`, exactamente el efecto esperado de la delegación). `MatrixComplex.VERSION`: `1.37→1.38`.

**Los 2 bugs arreglados a continuación (commit `cd355e1`, mismo `VERSION`→`1.39`)**: batería completa re-ejecutada tras el fix, mismos `exit code` que antes de los fixes en todos los casos (las diferencias de contenido en los `TestTaylorSeries0X`/`TestTaylorLogExp0X` confirmadas como el mismo ruido preexistente de `Math.random()` — verificado ejecutando el MISMO binario dos veces seguidas y viendo que también difiere entre sí, sin relación con el fix).

**Hoja de ruta para próximas sesiones** (detalle completo en el plan guardado): Etapa 3 candidata EQUATION SYSTEMS (1750 líneas, la sección más grande, con 5 subgrupos — máxima cautela en el núcleo de resolución de sistemas del que depende `Syseq`); Etapa 4 candidata UNARY OPERATORS (867 líneas, 8 subgrupos). `COLS & ROWS OPERATIONS` (hub de helpers usados por varias secciones) y `ARITHMETIC OPERATIONS` (535 líneas, núcleo algebraico) se quedan en el núcleo, no son candidatos a extracción.

## SESIÓN PAUSADA — Undécima sesión (2/3 agosto 2026)

A petición del usuario ("Paramos por ahora"). Todo commiteado y pusheado hasta `c4cde6f` inclusive. Árbol trackeado limpio salvo dos ficheros modificados que NO son de esta sesión (`Claude/ClaudeRevisionComplexArith.txt` y `src/TestComplex/TestEigenV22.java`, cambios propios del usuario en paralelo, presentes ya al empezar hoy — no tocar, no son míos).

**EXACTO PUNTO DE RETOMADA**: la reestructuración de `MatrixComplex.java` (plan formal guardado en `C:\Users\josel\.claude\plans\dapper-singing-sky.md`) tiene **Etapa 1 (`MatrixComplexFormat`, PRINTING) y Etapa 2 (`MatrixComplexFunctions`, TAYLOR'S SERIES) completas**, más 2 bugs incidentales de la Etapa 2 ya arreglados (`cd355e1`). Siguiente paso natural: **Etapa 3 — EQUATION SYSTEMS** (líneas ~4700-6449 de la versión pre-reestructuración, 1750 líneas, la sección más grande del fichero, 5 subgrupos: A+B clasificación/resolución+Gauss/Cramer ~813 líneas —cuidado, `Syseq` depende de este núcleo—, C rango/nulidad/triangularización ~569 líneas, D Gram-Schmidt ~219 líneas, E producto escalar/Kronecker/kernel ~148 líneas). El plan guardado recomienda tratar cada subgrupo como una sub-fase independiente en vez de una sola clase, dada la heterogeneidad — decidir el desglose exacto justo al empezar, no antes.

Nada queda a medias: ambas etapas completas y verificadas (comparación byte a byte + batería de regresión completa), documentadas en la sección de arriba, sin deuda oculta.

---

## Reestructuración de `MatrixComplex.java` — Etapa 3, sub-fase A+B completa (commit `2fdb0f6`)

Duodécima sesión. Retomada la hoja de ruta justo donde quedó pausada. Antes de tocar código, se leyeron `Claude/ComplexArithRev.md` y el plan guardado (`dapper-singing-sky.md`) al completo para recuperar el contexto.

**Desglose exacto de las 4 sub-fases de la Etapa 3**, decidido al empezar (tal y como recomendaba el plan), localizando las fronteras REALES de cada subgrupo por número de línea contra los propios encabezados de sección del fichero (no solo la estimación del plan) y contra un mapeo completo método-a-método de las ~5900 líneas de `MatrixComplex.java` en su estado post-Etapa 2:

- **A+B → `MatrixComplexEquationSystems`** (líneas 3679-4486 pre-extracción, ~808 líneas): clasificación (`typeEqSys`/`isHomogeneous`/`homogeneous`/`completeEqSys`), resolución (`solve`/`solveGauss`/`solveCramer`/`rowReduce`), accesores de fila/columna (`getRow`/`getCol`/`setRow`/`setCol`) y submatrices (`subMatrixAug`/`subMatrix`×3/`reduce`/`isNullRow`/`isNullCol`). Confirmado por `grep` que `Syseq.java` solo llama a métodos públicos de este núcleo (`typeEqSys`, `solveGauss`, `isHomogeneous`, `completeEqSys`, `solve`, `coefMatrix`, `indMatrix`, `constMatrix`, `kernel`) — la extracción es transparente.
- **C → `MatrixComplexRank`** (líneas 4487-5055, ~569 líneas): `rank`/`rank0`/`rank1`/`rank2`/`nullity`/`triangleUp`/`triangleUpPerfect`/`triangleLo`/`isSquare` y compañía.
- **D → `MatrixComplexOrtho`** (líneas 5056-5298 tras el ajuste de abajo, ~243 líneas): familia Gram-Schmidt/ortogonalización.
- **E → `MatrixComplexKernel`** (líneas 5299-5424, ~126 líneas): `kroneckerprod`/`kernel`/`ker`/`nullspaceBasis`.

**Ajuste real sobre el desglose del plan original**: `dotprod()` (privado) vive físicamente al principio del subgrupo E en el fichero, pero sus 4 únicas llamadas (confirmado por `grep` en todo el fichero) están todas dentro de la familia Gram-Schmidt del subgrupo D. Se mueve con D en la sub-fase correspondiente para que siga siendo `private` dentro de una sola clase nueva, en vez de tener que ensancharlo a package-private innecesariamente entre D y E.

**Sub-fase A+B ejecutada esta sesión** (la más delicada, por la dependencia de `Syseq`): extracción mecánica método a método (`this`→parámetro explícito `m`, llamadas directas entre hermanos del mismo grupo, `m.xxx()` para lo que se queda en el núcleo). Dos visibilidades ensanchadas de `private` a package-private (mismo patrón que `trace()`/`__log10__` en la Etapa 2): `HEADINFO` (usado en los mensajes de excepción de `solveGauss`/`solveCramer`), `intSplit(String,String)` y `copyCol(MatrixComplex,int)` (ambos en `COLS & ROWS OPERATIONS`, que se queda en el núcleo). Las constantes públicas `INCONSISTENT`/`INDETERMINATE`/`DETERMINATE` se quedan declaradas en `MatrixComplex.java` (son API pública), referenciadas cualificadas desde la clase nueva. `isNullSolution(int,int)` (privado, confirmado sin llamadores en todo el proyecto, código muerto preexistente ya documentado en el plan) se movió tal cual.

**Verificación**: comparación byte a byte contra `HEAD` con un driver dedicado (`VerifyEqSysAB.java`, ~35 llamadas a método sobre 6 matrices representativas — determinada/indeterminada/rectangular/inconsistente/homogénea/compleja, incluidos los casos límite de excepción) — 0 diferencias. Más batería de regresión de 73 ficheros (los 39 específicos de sistemas de ecuaciones — `TestSyseq01-15`, `TestSyseqnum01-02`, `TestSolve00-14`, `TestRank01-05`, `TestRankCheck01`, `TestEqSysAudit01` — más 34 de la batería estándar) — **0 discrepancias de exit code** en los 73. Las diferencias de contenido de `stdout` que sí aparecen en varios ficheros se confirmaron ruido preexistente sin relación (decoración `Math.random()` de `boxTitleRandom`/`boxTextRandom`, líneas `Tiempo:` de reloj de pared, y varias matrices de entrada generadas aleatoriamente sin semilla fija en cada ejecución de `TestSolve*`/`TestSyseq*`/`TestGram*`/`TestSchur01`/`TestZeta01`) — confirmado ejecutando el mismo binario de referencia dos veces seguidas y viendo el mismo tipo/volumen de diferencia contra sí mismo. `MatrixComplex.VERSION`: `1.39→1.40`.

**Hallazgo de entorno, documentado para sesiones futuras (no es un bug del proyecto)**: en esta máquina/entorno, `javac` trunca **silenciosamente** (sin error, exit 0 o exit por errores no relacionados) la compilación de lotes grandes (~100+ ficheros) pasados por línea de comandos o por `@argfile` — de 276 ficheros fuente solo emitía 58 `.class`, parando justo tras el paquete `complex`, sin ningún mensaje de diagnóstico. Reproducido de forma determinista varias veces. **Workaround fiable, usado el resto de la sesión**: compilar con `-sourcepath <src>` pasando solo los ficheros "raíz" que realmente se necesitan ejecutar (p.ej. los ficheros de test), dejando que el propio `javac` descubra y compile transitivamente sus dependencias en una sola invocación — confirmado sin truncar con 73+35 ficheros reales. Evitar pasar cientos de ficheros explícitos de golpe (ni por argumento directo ni por `@argfile`) sin `-sourcepath`.

## SESIÓN PAUSADA — Duodécima sesión (3 agosto 2026)

A petición del usuario ("Paramos por ahora"). Commit `2fdb0f6` (Etapa 3 sub-fase A+B) pusheado a `origin/master`. Árbol trackeado limpio salvo los dos mismos ficheros ajenos a esta hoja de ruta (`Claude/ClaudeRevisionComplexArith.txt` y `src/TestComplex/TestEigenV22.java`, cambios propios del usuario en paralelo — no tocados).

**EXACTO PUNTO DE RETOMADA**: Etapa 3 de la reestructuración de `MatrixComplex.java` tiene la **sub-fase A+B (`MatrixComplexEquationSystems`) completa**. El desglose de las 4 sub-fases con sus fronteras exactas de línea ya está decidido (ver sección de arriba) — no hace falta redecidirlo. Siguiente paso natural: **sub-fase C — `MatrixComplexRank`** (rank/nullity/triangularización, líneas 4487-5055 de la versión post-A+B, ~569 líneas), después D (`MatrixComplexOrtho`, Gram-Schmidt + `dotprod`) y E (`MatrixComplexKernel`, Kronecker/kernel/nullspaceBasis) — mismo patrón mecánico ya aplicado en A+B (método a método, `this`→`m` explícito, delegadores de una línea, verificación byte a byte + batería de regresión de exit codes).

Nada queda a medias: la sub-fase A+B está completa y verificada, documentada arriba, sin deuda oculta.

---

## Reestructuración de `MatrixComplex.java` — Etapa 3 CERRADA (sub-fases C, D, E) — Decimotercera sesión, 2 agosto 2026

Retomada la hoja de ruta justo donde quedó pausada al cerrar la Duodécima sesión (sub-fase A+B completa). Al empezar se leyó `Claude/ComplexArithRev.md` completo para recuperar el contexto, confirmando contra el repo real que el árbol seguía exactamente como se dejó (commit `bc05708` como último, los mismos dos ficheros ajenos al usuario —`Claude/ClaudeRevisionComplexArith.txt` y `src/TestComplex/TestEigenV22.java`— modificados en paralelo, sin tocar). Mismo patrón mecánico de las sub-fases anteriores en las tres: localizar las fronteras exactas por número de línea contra el fichero real (no solo la estimación del plan), extraer método a método (`this`→parámetro explícito `m`), delegadores públicos de una línea en `MatrixComplex.java`, verificar con un driver dedicado byte a byte contra un build de referencia fresco desde el commit anterior más una batería de regresión de exit codes, bump de `VERSION`, commit por sub-fase.

### Sub-fase C — `MatrixComplexRank` (commits `031817e`, `a236024`)

Extraído el bloque RANK completo (569 líneas): `rank`/`rank0`/`rank1`/`rank2`, `majorIL`, `nullity`, `isTriangleUp`/`isTriangleLo`, `hollow`/`heap`, `triangleUp`/`triangleUpPerfect`/`triangleUpPerfect_DEPRECATED`, `triangleLo`/`triangleLo1`, `isSquare`, y los helpers privados `rank11`/`rank12`/`rowsAreLC`/`locateSwapRow` (este último, código muerto confirmado, trasladado tal cual). Única visibilidad ensanchada: `partialPivotUp` (`private`→package-private). Verificado con un driver de 11 matrices representativas (determinada/singular/compleja/rectangular/cero/identidad/ya-triangular/mal-condicionada) idéntico byte a byte, más batería de 35 ficheros sin discrepancias de exit code (commit `031817e`).

**Hallazgo colateral reportado al usuario y eliminado a petición explícita** (commit `a236024`): `triangleUpPerfect_DEPRECATED()` tenía un **bucle infinito genuino** para cualquier matriz N×N con N≤3 (el bucle interior nunca ejecuta ninguna iteración cuando `cols()-2 <= fila_inicial`, así que el contador de fila externo, que solo avanza dentro del cuerpo del bucle interior, nunca avanza) — confirmado reproducible idéntico contra un build de `HEAD` sin modificar, por tanto preexistente, no introducido por la extracción. `triangleLo1()` no colgaba pero era un no-op silencioso por una guarda de bucle invertida (`k < 0` en vez de `k >= 0`). Ambos sin llamadores en todo el proyecto — eliminados por completo (delegadores e implementaciones), no solo documentados.

### Sub-fase D — `MatrixComplexOrtho` (commit `13975af`) + fix de `gramSchmidtGauss()` (commit `2926149`)

Extraídas las 4 variantes Gram-Schmidt (`gramSchmidt`/`gramSchmidtGauss`/`gramSchmidtFull`/`gramSchmidtMFull`/`gramSchmidtM`), `orthogonalize`/`orthonormalize`, `normalize`/`normalizeByRows`/`normalizeByCols`, y el helper privado `dotprod(MatrixComplex,MatrixComplex)` (movido con D, no con E, pese a vivir físicamente al principio de esa sección en el fichero original, porque sus 4 únicas llamadas están todas dentro de esta familia — tal y como preveía el plan). Sin visibilidad nueva que ensanchar. Verificado con un driver de 6 matrices (cuadrada real/compleja, rectangular alta/ancha, identidad, fila de ceros) idéntico byte a byte, más batería de 26 ficheros — incluyendo confirmación de que `TestGram06` (el que expuso el bug de `orthonormalize()` en la Novena sesión) sigue dando `Is GN Unitary?:Yes` en ambos builds (commit `13975af`).

**Hallazgo colateral reportado al cerrar la sub-fase D, investigado y arreglado a fondo a petición explícita del usuario** (commit `2926149`) — resultó ser mucho más profundo de lo que parecía al principio:

- **Capa 1 (forma/offset)**: el bloque de lectura final usaba `col+m.cols()` en vez de `col+m.rows()` para leer el bloque `m` de la matriz aumentada `[G|m]` (`G=m·m*`, siempre `m.rows()×m.rows()`), más un `.transpose()` final espurio. Para matrices cuadradas ambos bugs se cancelaban en la FORMA (mismo `n×n`) pero no en el CONTENIDO — el resultado devuelto siempre ha sido la transpuesta de lo que devuelven `gramSchmidt()`/`gramSchmidtM()` (confirmado comparando ambos resultados para la misma matriz). Para matrices rectangulares angostas (`cols>rows`) esto además causaba `ArrayIndexOutOfBoundsException`.
- **Capa 2 (algorítmica, encontrada al verificar la Capa 1 con un barrido más amplio)**: incluso corrigiendo la Capa 1, un barrido de 200 matrices cuadradas aleatorias mostró que el resultado seguía sin ser ortogonal en ~43% de los casos — ni patológicos, el primer caso real probado (`[[2,1],[1,4]]`) ya lo dispara. Causa: el método reutilizaba `augmentedMatrix.triangle()` (`triangleUp()`) para la eliminación gaussiana sobre `[G|m]`, pero `triangleUp()` hace pivoteo parcial proactivo desde la Octava sesión (commit `db4c912`, una mejora numérica deliberada para `rank()`/`determinant()`/`inverse()`) — intercambia siempre a la fila de mayor módulo. Este método en particular depende de que la eliminación siga el orden ORIGINAL de filas (calcula, en esencia, `L⁻¹·m` vía eliminación hacia adelante, la versión "a mano" de la factorización `L·D·L*` de `G`) — cualquier intercambio de filas rompe la correspondencia fila-a-fila entre `G` y `m` de la que depende toda la idea.
- **Fix definitivo**: sustituido `augmentedMatrix.triangle()` por un bucle de eliminación propio, sin ningún intercambio de filas (vía `Ftransf`, ya público), deliberadamente distinto de `triangleUp()`. Fila con pivote ~cero se salta (ya es combinación lineal de las anteriores, coherente con el caso degenerado ya verificado). Combinado con el fix de la Capa 1.

Verificado con un barrido de 394 matrices aleatorias (200 reales + 194 complejas, 2×2 a 5×5): 0/394 no-ortogonales (antes ~43% con solo la Capa 1). Driver dedicado (6 matrices, incluida una alta 5×2 con rango deficiente) confirma en todos los casos: forma correcta, `G×G*` diagonal a precisión de máquina, mismo espacio de filas que `gramSchmidt()` (verificado por rango de la matriz apilada). Batería de 26 ficheros sin discrepancias de exit code; confirmado el caso concreto `[[2,1],[1,4]]` de `TestGram01.java` (antes `GGFN×GGFN*` con `0.180` fuera de la diagonal, ahora identidad exacta).

### Sub-fase E — `MatrixComplexKernel` (commit `4b31458`) — CIERRA LA ETAPA 3

Extraído `kroneckerprod(MatrixComplex)`, el par `kernel(Complex)`/`kernel()` (y sus atajos `ker`), y `nullspaceBasis()`. Sin visibilidad nueva que ensanchar. Verificado con un driver dedicado (matrices singulares reales 3×3/4×4 con nulidad 1 y 2, una compleja 2×2, una no singular con núcleo trivial, una no cuadrada por el camino de error; `kroneckerprod` sobre pares real/real y complejo/real) idéntico byte a byte, más batería de 28 ficheros (la misma de sub-fase D más `TestSolve00/01`/`TestSyseq01`, que dependen indirectamente de `kernel()` vía `Syseq`) sin discrepancias.

**Con este commit se completa la Etapa 3 entera** (EQUATION SYSTEMS, 1750 líneas originales, 5 subgrupos: A+B clasificación/resolución vía Gauss/Cramer, C rango/triangularización, D Gram-Schmidt/ortogonalización, E Kronecker/kernel/nullspace) — arrancada en la Duodécima sesión, cerrada en esta.

**Estado final**: `MatrixComplex.VERSION` `1.40`→`1.45` a lo largo de las 5 sub-fases + el fix de `gramSchmidtGauss()` (una subida por commit). Batería de regresión estándar sin discrepancias de exit code en ningún commit de la sesión.

**Candidatos abiertos, sin tocar esta sesión**: Etapa 4 candidata **UNARY OPERATORS** (867 líneas, 8 subgrupos: predicados booleanos, dimensión/número de condición, transformaciones unarias básicas, menores/cofactores/adjunta, inversa+triangularización, determinante, simetría/hermiticidad, identidad/definición) — siguiente paso natural de la hoja de ruta guardada en `dapper-singing-sky.md`. `COLS & ROWS OPERATIONS` y `ARITHMETIC OPERATIONS` se quedan en el núcleo, no son candidatos a extracción (ya decidido en sesiones anteriores). Resto de candidatos heredados de sesiones anteriores (limpieza de la pila sin trackear, layout `double[]`/Vector API, generalización de `vectorprod()`, multiplicidad geométrica en `Jordan.java`, robustez de Durand-Kerner) siguen sin tocar, sin cambios respecto a como se dejaron.

## SESIÓN PAUSADA — Decimotercera sesión (2 agosto 2026), a petición del usuario ("Paramos por ahora")

Todo commiteado hasta `4f401ca` inclusive (este mismo commit de documentación). Pendiente `git push` al cerrar esta sesión — confirmar en la sección de arriba de esta memoria/documento si ya se hizo. Árbol trackeado limpio salvo los dos mismos ficheros ajenos a esta hoja de ruta (`Claude/ClaudeRevisionComplexArith.txt` y `src/TestComplex/TestEigenV22.java`, cambios propios del usuario en paralelo, presentes ya al empezar la sesión — no tocados).

**EXACTO PUNTO DE RETOMADA**: la **Etapa 3 de la reestructuración de `MatrixComplex.java` está completa del todo** (las 5 sub-fases A+B/C/D/E, más el fix de `gramSchmidtGauss()`). Nada queda a medias — cada sub-fase está commiteada, verificada (driver dedicado byte a byte + batería de regresión de exit codes) y documentada arriba, sin deuda oculta. Siguiente paso natural, sin empezar: **Etapa 4 — `UNARY OPERATORS`** (~867 líneas pre-Etapa-3, 8 subgrupos: predicados booleanos, dimensión/número de condición, transformaciones unarias básicas, menores/cofactores/adjunta, inversa+triangularización, determinante, simetría/hermiticidad, identidad/definición). **Localizar las fronteras exactas de línea contra el fichero real antes de empezar** (las líneas se han desplazado tras cada sub-fase de la Etapa 3) — mismo criterio ya aplicado en cada etapa/sub-fase anterior. Plan actualizado en `C:\Users\josel\.claude\plans\dapper-singing-sky.md`.

**Candidatos grandes heredados, sin tocar, mismo estado que en sesiones anteriores** (por orden de mención más reciente, no de prioridad):
- Etapa 4 (arriba) — el más inmediato dentro de esta hoja de ruta.
- QR-con-desplazamientos como motor por defecto de `Eigenspace` (Etapa 5, plan en `mutable-rolling-stardust.md`) — aplazado, sin base concreta para darse (ver "Siguiente paso" de la Décima sesión).
- Techo de precisión inherente para autovalores repetidos (`~precisión_máquina^(1/m)`) — limita `Jordan.java`/`Schurfactor`/`logm()` para bloques grandes, no arreglable con mejores criterios de parada (dos intentos descartados, ver Novena sesión).
- Generalizar `vectorprod()` más allá del caso binario 3D (símbolo de Levi-Civita de `n` índices, cambia la aridad) — aplazado a petición del usuario, ver `[[complexarith_matrixcomplex_notas_usuario]]`.
- Multiplicidad geométrica >1 en `Jordan.java` — resuelto para autovalores exactos (Undécima sesión), sigue siendo impredecible con autovalores reales imprecisos (mismo problema de fondo que el techo de precisión).
- Trabajo de layout `double[]`/Vector API (`jdk.incubator.vector`) — no iniciado desde el prompt original del proyecto.
- Limpieza de la pila grande de contenido sin trackear (`.7z` antiguos, notas sueltas ya inventariadas parcialmente) — sin avances desde la Séptima/Octava sesión.

---

## Reestructuración de `MatrixComplex.java` — Etapa 4 completa (commit `4f4acef`) — Decimocuarta sesión, 3 agosto 2026

Retomada la hoja de ruta justo donde quedó pausada al cerrar la Decimotercera sesión (Etapa 3 completa del todo). Al empezar se leyó `Claude/ComplexArithRev.md` completo para recuperar el contexto, y se confirmó contra el repo real que el árbol seguía exactamente como se dejó (commit `7e65369` como último, los mismos dos ficheros ajenos al usuario sin tocar). Localizadas las fronteras exactas de la sección `UNARY OPERATORS` contra el fichero real (líneas 2829-3695 post-Etapa-3, 867 líneas — coincide exactamente con la estimación del plan) antes de tocar nada.

**A diferencia de la Etapa 3** (que se dividió en 4 sub-fases/clases por la baja cohesión entre sus subgrupos — clasificación de sistemas, rango, Gram-Schmidt y Kronecker/kernel apenas se llaman entre sí), los 8 subgrupos de `UNARY OPERATORS` (predicados booleanos, dimensión/condición, transformaciones básicas, menores/cofactores/adjunta, inversa/triangularización, determinante, simetría/hermiticidad, identidad/definición) están fuertemente acoplados entre sí (`isOrthogonal()` llama a `determinant()`+`inverse()`+`adjoint()`; `inverse()` llama a `determinant()`; `isPostiveDefinite()` llama a `isHermitian()`; `determinantGauss()` llama a `triangle()`; etc.) — mismo patrón que la Etapa 2 (`TAYLOR'S SERIES`, también con familias muy entrelazadas). Se extrajo TODO en una única clase `MatrixComplexUnary` y un único commit, en vez de forzar una partición artificial.

**Dependencia cruzada real encontrada**: `adjugate()`/`adjunct()` (sin argumentos) llaman a `cofactor()` (sin argumentos), que vive en la sección `CHARACTERISTIC POLYNOMIAL` (más adelante en el fichero, fuera del alcance de esta etapa) — se queda en el núcleo, llamada como `m.cofactor()`. Un único campo ensanchado de visibilidad: `mSign` (`private`→package-private), leído por `determinantGauss()` desde otra instancia (`auxMatrix.mSign`, el resultado de `triangle()`) — confirmado por `grep` que no tiene ningún lector/escritor fuera de `MatrixComplex.java`, por lo que ensancharlo a package-private (no `protected`) es seguro.

**Bug preexistente real encontrado por el propio driver de verificación, arreglado a petición explícita del usuario en el mismo commit**: `adjunct(int[] includedRows)` se llamaba a sí mismo (`return this.adjunct(includedRows);`) en vez de delegar a `adjugate(int[])` como las otras 3 sobrecargas de `adjunct(...)` — recursión infinita, `StackOverflowError` garantizado en toda invocación. Confirmado por `grep` que tiene **cero llamadores en todo el proyecto** — nunca lo había ejercitado ningún test ni código real; lo disparó por primera vez el driver de esta sesión al exigir sistemáticamente cada método de la sección. Fix de una línea (`this.adjunct`→`this.adjugate`), aplicado tanto en el delegador de `MatrixComplex.java` como en `MatrixComplexUnary.adjunct(MatrixComplex,int[])`.

**Verificación**: `VerifyUnary01.java` (driver temporal, no persistente, borrado tras la verificación) — ejercita los 55 métodos movidos sobre 11 matrices representativas (real/compleja/singular/hermitiana definida positiva/hermitiana indefinida/simétrica/antisimétrica/identidad/rectangular/definida negativa/diagonal nula), capturando también `Throwable` (no solo `Exception`) para poder seguir tras el `StackOverflowError` del bug de arriba. Comparado byte a byte contra un build de referencia compilado desde `HEAD` (vía `git archive`) — **0 diferencias en 54 de los 55 métodos**; el único método que difiere es `adjunct(int[])`, que pasa de `StackOverflowError` a un resultado idéntico al de `adjugate(int[])`, exactamente el efecto esperado del fix. Más batería de regresión de 75 ficheros (la práctica totalidad de los tests que ejercitan determinante/inversa/simetría/hermiticidad/triangularización, más la batería estándar heredada de etapas anteriores) compilados y ejecutados contra ambos builds — **0 discrepancias de exit code** salvo `TestSyseqnum01`, confirmada no determinista (genera matrices sin semilla fija; reproducido el mismo tipo de fallo en 9 de 10 ejecuciones del propio build de referencia sin tocar nada, mismo patrón de aleatoriedad sin semilla ya documentado en sesiones anteriores para `TestSolve*`/`TestSyseq*`/`TestGram*`). Tres ficheros (`TestRank04`, `TestDeterminant03`, `TestDeterminant05`) superan un timeout de 30s de forma idéntica en ambos builds (cómputo genuinamente lento, sin relación con esta extracción, sin uso de `gnuplot` ni de `stdin`). `MatrixComplex.VERSION`: `1.45→1.46`.

**Con este commit se completa la Etapa 4** (`UNARY OPERATORS`, 867 líneas, único commit — sin sub-fases, a diferencia de la Etapa 3).

## SESIÓN PAUSADA — Decimocuarta sesión (3 agosto 2026)

Etapa 4 completa y commiteada (`4f4acef`). Pendiente `git push` al cerrar la sesión si aún no se ha hecho — confirmar antes de la próxima sesión. Árbol trackeado limpio salvo los dos mismos ficheros ajenos a esta hoja de ruta (`Claude/ClaudeRevisionComplexArith.txt` y `src/TestComplex/TestEigenV22.java`).

**EXACTO PUNTO DE RETOMADA**: con la Etapa 4 cerrada, **las 4 etapas completadas de la reestructuración de `MatrixComplex.java` son**: Etapa 1 (`MatrixComplexFormat`, PRINTING), Etapa 2 (`MatrixComplexFunctions`, TAYLOR'S SERIES), Etapa 3 (`MatrixComplexEquationSystems`/`MatrixComplexRank`/`MatrixComplexOrtho`/`MatrixComplexKernel`, EQUATION SYSTEMS en 4 sub-fases), Etapa 4 (`MatrixComplexUnary`, UNARY OPERATORS, un único commit). El plan guardado (`dapper-singing-sky.md`) no tenía una Etapa 5 detallada más allá de la nota "`COLS & ROWS OPERATIONS` y `ARITHMETIC OPERATIONS` se quedan en el núcleo, no son candidatos a extracción" — **antes de arrancar cualquier etapa nueva, revisar qué secciones quedan sin extraer en el fichero real** (candidatos previsibles: `CHARACTERISTIC POLYNOMIAL`, incluyendo `cofactor()`/`cofactors(int[])`/`cofactors(String)` de los que depende `MatrixComplexUnary` — mismo tipo de dependencia cruzada que ya se dio con `Syseq`; y cualquier sección restante no mencionada aún en el plan) y decidir el desglose exacto justo al empezar, como en cada etapa anterior.

**Candidatos grandes heredados, sin tocar, mismo estado que en sesiones anteriores** (por orden de mención más reciente, no de prioridad):
- Siguiente etapa de la reestructuración de `MatrixComplex.java` (arriba) — revisar qué queda por extraer antes de empezar.
- QR-con-desplazamientos como motor por defecto de `Eigenspace` (Etapa 5 de esa hoja de ruta, plan en `mutable-rolling-stardust.md`) — aplazado, sin base concreta para darse.
- Techo de precisión inherente para autovalores repetidos (`~precisión_máquina^(1/m)`) — limita `Jordan.java`/`Schurfactor`/`logm()` para bloques grandes, no arreglable con mejores criterios de parada.
- Generalizar `vectorprod()` más allá del caso binario 3D — aplazado a petición del usuario.
- Multiplicidad geométrica >1 en `Jordan.java` — resuelto para autovalores exactos, sigue siendo impredecible con autovalores reales imprecisos.
- Trabajo de layout `double[]`/Vector API (`jdk.incubator.vector`) — no iniciado.
- Limpieza de la pila grande de contenido sin trackear — sin avances.
- Sustituir GnuPlot/JavaPlot por una librería multiplataforma (Windows/Linux) — investigado esta sesión (fork de investigación, sin implementar): recomendación **Jzy3D** (2D+3D con una sola librería, JOGL con jars nativos Windows+Linux) como opción preferida, **XChart** como respaldo más simple solo para los plots 2D de `PolynomPlot`. Migración exige muestrear las funciones en Java (reutilizando `walkInterval()` donde ya existe) en vez de generar expresiones en sintaxis gnuplot, y traer los jars a mano a `classes/` al no haber Maven/Gradle. 31 ficheros afectados. Candidato real, no iniciado.

---

## Reestructuración de `MatrixComplex.java` — Etapa 5 completa (commit `1078c9a`) — Decimoquinta sesión, 5 agosto 2026

Retomada la hoja de ruta justo donde quedó pausada al cerrar la Decimocuarta sesión (Etapa 4 completa, `4f4acef`/`c558086` ya pusheados). Al empezar se leyó `Claude/ComplexArithRev.md` completo para recuperar el contexto y se confirmó contra el repo real que el árbol seguía exactamente como se dejó (`c558086` como último commit, los mismos dos ficheros ajenos al usuario sin tocar). Antes de decidir el alcance de la Etapa 5 se localizaron por número de línea real **las 8 secciones de `MatrixComplex.java` sin decisión todavía**: `CHARACTERISTIC POLYNOMIAL` (~422 líneas, 24 métodos), y 7 secciones pequeñas (`ALGEBRAIC BASIS` ~58, `COPY & REPLICATION` ~30, `ORDER RELATIONSHIPS IN MATRICES` ~73, `NORMS` ~93, `LINE EQUATION` ~62, `ELEMENTARY ROW TRANSFORMATIONS` ~182, `GENERAL PURPOSE METHODS` ~7, vacía). Presentado el desglose al usuario, confirmó extraer solo `CHARACTERISTIC POLYNOMIAL` como Etapa 5, dejando las 7 secciones pequeñas sin decisión (mismo criterio que `COLS & ROWS OPERATIONS`/`ARITHMETIC OPERATIONS`, que se quedaron en el núcleo por tamaño insuficiente).

**Contenido movido a la nueva clase `MatrixComplexCharPoly`** (patrón idéntico a la Etapa 4: una única clase, sin sub-fases, pese a que los subgrupos internos —polinomio característico/augment, cofactores/menores, `coefCP`, quicksort, Hermitian/conmutador— tienen poco acoplamiento entre sí, porque el tamaño total (422 líneas, muy por debajo de las 867 de la Etapa 4) no justificaba partir la clase): `charactPoly()`, la familia `augment()`/`augment(int)`/`augment(MatrixComplex)`/`augment1()`/`augment2()`, `unkMatrix()`, `cofactor()`/`cofactors(int[])`/`cofactors(String)`/`minor(int[])`, `coefCP(int)`, la familia `quicksort`/`quicksortdown`/`quicksortup` (más las constantes privadas `DECREASING`/`INCREASING` y el helper `compare()`), y `hermitian()`/`skewHermitian()`/`commutator()`/`anticommutator()`. Los helpers privados sin llamadores fuera de la sección (`foundItem`, `notFoundItem`, `bubbleSort`, `includedRows(int,int[])`) se movieron verbatim sin necesitar delegador. **Ningún campo ni método necesitó ensanchar visibilidad**: la dependencia cruzada anticipada al cerrar la Etapa 4 (`MatrixComplexUnary.adjugate()` llama a `cofactor()`) se resuelve limpiamente a través del delegador público `m.cofactor()`/`m.cofactors(...)` que se queda en `MatrixComplex.java`, misma dirección que todas las dependencias cruzadas anteriores.

**Verificación**: driver temporal `VerifyCharPoly01.java` (no persistente, borrado tras la verificación) — ejercita los 19 métodos/sobrecargas movidos sobre 7 matrices representativas (real 3×3, compleja 3×3, singular 3×3, hermitiana 3×3, real 2×2, real 4×4, rectangular 3×2), incluyendo caminos de excepción (`cofactor()` sobre no cuadrada, `augment(MatrixComplex)`/`commutator()` con dimensiones incompatibles, `coefCP(order)` fuera de rango). Comparado byte a byte contra un build de referencia compilado desde `HEAD` (vía `git archive`) — **370 líneas de salida idénticas, 0 diferencias**. Más una batería de regresión de 56 ficheros (todos los `TestComplex/*.java` que referencian cualquiera de los métodos movidos, localizados por `grep`) compilados y ejecutados contra ambos builds — **0 discrepancias de exit code** (4 ficheros con exit code 1 en ambos builds de forma idéntica — `TestEigenV16`, `TestSyseqnum01`/`TestSyseqnum02`, `TestTaylorSeries01` — ya documentados en sesiones anteriores como no deterministas/pre-existentes, no causados por esta extracción). `MatrixComplex.VERSION`: `1.46→1.47`.

**Con este commit se completa la Etapa 5** (`CHARACTERISTIC POLYNOMIAL`, 422 líneas, único commit — mismo patrón que la Etapa 4).

## SESIÓN PAUSADA — Decimoquinta sesión (5 agosto 2026)

Etapa 5 completa y commiteada (`1078c9a`), **pendiente `git push`** — confirmar/hacerlo al cerrar la sesión. Árbol trackeado limpio salvo los dos mismos ficheros ajenos a esta hoja de ruta (`Claude/ClaudeRevisionComplexArith.txt` y `src/TestComplex/TestEigenV22.java`).

## Cierre de la hoja de ruta de reestructuración de `MatrixComplex.java` (misma Decimoquinta sesión, 5 agosto 2026)

Presentadas al usuario las 7 secciones pequeñas restantes (tabla con líneas/métodos/cohesión: `ELEMENTARY ROW TRANSFORMATIONS` ~182/14, `NORMS` ~93/6, `ORDER RELATIONSHIPS IN MATRICES` ~73/5, `LINE EQUATION` ~62/4, `ALGEBRAIC BASIS` ~58/3, `COPY & REPLICATION` ~30/2, `GENERAL PURPOSE METHODS` vacía) junto con 3 opciones (quedarse todas en el núcleo / extraer solo `ELEMENTARY ROW TRANSFORMATIONS` como Etapa 6 / extraer las 6 con contenido en clases separadas). **Decisión explícita del usuario: las 7 se quedan en el núcleo.** Ninguna se acerca al tamaño de una etapa anterior (la más pequeña ya extraída, PRINTING, rondaba ~100 líneas pero con 9 métodos cohesivos entre sí) y fusionarlas habría sido la primera vez que se agrupa código por "no cabe en otro sitio" en vez de por cohesión real, contradiciendo el criterio seguido en cada etapa anterior. Sin cambios de código — decisión de alcance únicamente.

**Con esto se da por CERRADA del todo la hoja de ruta multi-sesión de reestructuración de `MatrixComplex.java`** (Undécima a Decimoquinta sesión, 30 julio-5 agosto 2026): 5 etapas completadas (`MatrixComplexFormat`/`MatrixComplexFunctions`/`MatrixComplexEquationSystems`+`MatrixComplexRank`+`MatrixComplexOrtho`+`MatrixComplexKernel`/`MatrixComplexUnary`/`MatrixComplexCharPoly`), el resto (`MATH & PROGRAM CONSTANTS`, `INTERNAL FLAGS`, `VERSION`, `CONSTRUCTORS`, `INITIALIZERS`, `INTERNAL FUNCTIONS`, `COLS & ROWS OPERATIONS`, `ARITHMETIC OPERATIONS`, y las 7 secciones pequeñas de esta sesión) se queda en el núcleo por decisión explícita. Plan guardado `C:\Users\josel\.claude\plans\dapper-singing-sky.md` puede considerarse completo; no hay Etapa 6 planificada.

**EXACTO PUNTO DE RETOMADA**: con la hoja de ruta de `MatrixComplex.java` cerrada, no queda ningún trabajo a medias en esta sesión. Los candidatos grandes que siguen abiertos son los heredados de sesiones anteriores (lista abajo) — ninguno tiene base concreta para arrancar sin antes decidir con el usuario cuál abordar.

**Candidatos grandes heredados, sin tocar, mismo estado que en sesiones anteriores** (por orden de mención más reciente, no de prioridad):
- QR-con-desplazamientos como motor por defecto de `Eigenspace` (Etapa 5 de esa hoja de ruta, plan en `mutable-rolling-stardust.md`) — aplazado, sin base concreta para darse.
- Techo de precisión inherente para autovalores repetidos (`~precisión_máquina^(1/m)`) — limita `Jordan.java`/`Schurfactor`/`logm()` para bloques grandes, no arreglable con mejores criterios de parada. El arreglo real es QR-con-desplazamientos (punto anterior); `Jordan.java` ahora al menos falla alto en vez de devolver basura silenciosa (ver "Jordan.java — factorize()/factorize2() fallan alto..." arriba).
- Generalizar `vectorprod()` más allá del caso binario 3D — aplazado a petición del usuario.
- Trabajo de layout `double[]`/Vector API (`jdk.incubator.vector`) — no iniciado.
- Sustituir GnuPlot/JavaPlot por Jzy3D (preferida)/XChart (respaldo 2D) — investigado, no implementado. 31 ficheros afectados.

## CORRECCIÓN — "Limpieza de la pila sin trackear" NO es un candidato abierto (misma Decimoquinta sesión, 5 agosto 2026)

Las listas de "candidatos heredados" de las últimas sesiones (Décimo-tercera en adelante) venían repitiendo "limpieza de la pila grande de contenido sin trackear — sin avances" como pendiente, sin volver a verificarlo. **Es una nota obsoleta: el Punto 4 se cerró del todo el 1 de agosto (commit `599ca5b`, ver sección "Punto 4 — CERRADO" arriba)**, y las sesiones siguientes lo siguieron arrastrando en la lista por copiar el bloque de un cierre a otro sin re-chequear. Re-verificado a fondo esta sesión antes de darlo por bueno: `git status --short` limpio (solo los dos ficheros ajenos de siempre), `git status --ignored` muestra que todo el contenido no trackeado cae bajo reglas de `.gitignore` ya existentes y decididas, los ficheros de raíz que no salían en el inventario original (`LICENSE`, `README.md`, `doc.7z`, `isNull.txt`, `revisar.clones.txt`) están **todos ya trackeados** (contenido legítimo, no pila suelta), las 6 carpetas ignoradas (`Cartas/`, `Results/`, `doc/`, `data/`, `CombinationCalculate-master/`, `bin/`+`classes/`) contienen exactamente lo ya documentado (notas/capturas personales, resultados de test antiguos, javadoc generado, datos generados, mini-proyecto ajeno, build output) sin sorpresas, y no hay backups/copias sueltas (`*copia*`/`*.bak`/`*_old*`) en ningún punto de `src/`. **Eliminado definitivamente de la lista de candidatos** — no volver a incluirlo salvo que aparezca contenido nuevo sin trackear en el futuro.

## `Jordan.java` — `factorize()`/`factorize2()` fallan alto ante reconstrucción rota (commit `4ef6d72`, misma Decimoquinta sesión)

Retomado el candidato "Multiplicidad geométrica >1 en `Jordan.java`, sigue siendo impredecible con autovalores reales imprecisos". Antes de tocar código, reproducción con el pipeline real (root-finding vía `factorize()`, no autovalores sintéticos exactos) usando los propios casos ya documentados en `TestJordanGeomMult01`/`TestJordanAudit01`: el caso `lambda=3`, matriz 4×4 con dos cadenas 2×2 (mencionado desde la Undécima sesión como "P casi singular, sin `NaN` literal, nada lo detecta") resultó, reproducido 5/5 veces, en algo **peor** de lo documentado — `factorize()` reporta **éxito** con `|det(P)|~7.7e-28` y reconstrucción `P·J·P⁻¹` literalmente `NaN`.

**Causa exacta**: `eigenvectors(Complex,int)` (VERSION 1.3) ya comprueba `NaN` en las filas que construye, pero ese `NaN` solo aparece MÁS TARDE, al invertir `P` dentro de `factorize()` — fuera de esa comprobación. `factorize()` nunca verificaba su propio resultado final antes de devolverlo.

**Fix, acotado a petición explícita del usuario tras presentar el hallazgo** (mismo patrón "fallar alto, no basura silenciosa" usado en todo el proyecto, no un intento de arreglar el techo de precisión de fondo): nuevo método privado `checkReconstruction()`, llamado al final de `factorize()`/`factorize2()` — comprueba que `P` sea cuadrada y que `P·J·P⁻¹` reconstruya la matriz original dentro de `RECONSTRUCTION_TOLERANCE=1e-4` (deliberadamente laxa, no la tolerancia estrecha de `equals()` — ver más abajo por qué), lanzando `IllegalArgumentException` explícita si no.

**Ajuste de tolerancia necesario tras el primer intento**: la primera versión usaba `MatrixComplex.equals()` (tolerancia estándar del proyecto, muy estrecha) y rompía el caso YA DOCUMENTADO Y ACEPTADO desde la Undécima sesión (`TestJordanAudit01`, "autovalor simple procesado primero", residuo `~3.4e-7`, aceptado allí con tolerancia `1e-6` porque es amplificación numérica inherente, no un bug). Corregido a una comprobación manual de residuo máximo con `RECONSTRUCTION_TOLERANCE=1e-4` — dos órdenes de magnitud por encima del peor caso ya aceptado, y aun así muchísimo más estricta que cualquier fallo real (que da `NaN` o formas de matriz completamente equivocadas, nunca "casi bien").

**Segundo hallazgo real, genuinamente nuevo, encontrado por la propia batería de verificación**: la matriz del propio `TestJordan01.java` (`2,2,-3,4;-2,2,1,0;3,3,-5,7;4,2,-6,7`) produce una `P` **no cuadrada** (4 filas, 2 columnas) — confirmado que `eigenvalues()` (con su agrupamiento) y `arithmeticMultiplicity()` (recalculada aparte dentro del bucle de `factorize()`) no son consistentes entre sí para esta matriz (ambos pares de autovalores, cerca de 2 y cerca de 1, están separados solo `~1e-7` por Durand-Kerner). Antes, esto llegaba silencioso hasta el propio `println("PROOF")` de `TestJordan01.java`, que golpeaba el viejo camino de error de `inverse()` (imprime y sigue) y corrompía su propia impresión con `NaN`. **No es un bug nuevo de la construcción de multiplicidad geométrica** — es el mismo techo de precisión ya documentado, manifestándose de una forma distinta (recuento de autovectores incorrecto, no solo imprecisión numérica).

**Consecuencia esperada, no una regresión**: `TestJordan01.java` (script de diagnóstico puro, sin ninguna aserción propia, nunca llamó `System.exit`, su exit code nunca fue una señal significativa) ahora termina con una excepción no capturada en su segundo caso, en vez de imprimir una matriz `PROOF` de `NaN` y seguir. Confirmado explícitamente que no hace falta "arreglar" el test — su exit code nunca verificó nada.

**Verificación**: batería de 12 ficheros (`TestJordan01/02`, `TestJordanAudit01`, `TestJordanGeomMult01`, `TestEigenspaceQRCompare01`, `TestHessenberg01`, `TestLogTaylorAudit01`, `TestLogmAudit01`, `TestNullspace01`, `TestQRSchur01`, `solveV4`, `TestLU01` — todo lo que toca `Jordan`/`factorize` en el proyecto) contra un build de referencia desde `HEAD`: 0 discrepancias de exit code salvo `TestJordan01` (esperado, explicado arriba); `TestJordanAudit01` sigue en `pass=3 fail=0` tras el ajuste de tolerancia. `Jordan.VERSION`: `1.3→1.4`.

**No arregla el problema de fondo** (techo de precisión `~precisión_máquina^(1/m)` de Durand-Kerner/Aberth-Ehrlich para autovalores repetidos, ya documentado y aplazado en múltiples sesiones, arreglo real solo vía la hoja de ruta QR-con-desplazamientos) — solo deja de reportar éxito cuando el resultado es basura.

## `MatrixComplex.bestNumDecs()` — techo bajado de 8 a 5 decimales (commit `179bb56`, misma Decimoquinta sesión)

El usuario, al ver el hallazgo de arriba (autovalores cerca de 2 y cerca de 1 tratados como 4 autovalores distintos de multiplicidad 1), recordó que él mismo había forzado en el pasado la precisión de las raíces a `1e-5` precisamente para evitar este síntoma, y pidió revisarlo con vistas a reaplicar esa restricción.

**Causa exacta localizada**: `MatrixComplex.bestNumDecs()` (usado por `Eigenspace.eigenval()` para agrupar raíces consecutivas en "el mismo autovalor", por `arithmeticMultiplicity()`, y por `Diagfactor` para comparar autovalores) calcula `cond()/2` pero lo limita a `Complex.getSignificative()` (8 decimales, un tope de precisión GENERAL de la librería, no específico de agrupar raíces de un buscador numérico). Confirmado con la matriz de `TestJordan01`: `cond()=95`, `bestNumDecs()=8` — con matrices moderadamente condicionadas casi siempre se toca ese techo de 8, que es demasiado optimista frente a lo que Durand-Kerner/Aberth-Ehrlich logran de verdad en una raíz repetida (`~precisión_máquina^(1/m)`, muy por debajo de 8 decimales incluso para `m=2`).

**Medido antes de decidir el valor** (mismo criterio "verificar heurísticas contra fuerza bruta" de sesiones anteriores): barrido sintético de 75 casos (multiplicidades conocidas 2-4, `P` aleatoria bien condicionada, pipeline real de root-finding, semilla fija) — con el tope antiguo (8), agrupa mal **43/75 casos (57%)**, mucho más extendido de lo que sugerían los dos hallazgos puntuales de arriba. Con el tope bajado a `5` (el valor original del usuario): sube a 43 aciertos, **arreglando el 100% de los casos de multiplicidad 2** (0 fallos restantes ahí), con **0 falsos positivos nuevos** en un barrido compañero de 63 casos con autovalores genuinamente distintos (ninguno se fusiona erróneamente). Probado también un tope de 6: resultado idéntico a 5 — sin motivo para relajar más, se mantuvo el valor original del usuario.

**Multiplicidad 3+ sigue fallando de forma parecida** con el nuevo tope — investigado para confirmar que NO es el mismo bug: construido un caso de multiplicidad geométrica exactamente 1 (una única cadena de Jordan) que ahora agrupa CORRECTAMENTE (`[7.0,mult 1],[2.999999983984,mult 2],[-2.0,mult 1]` — antes se habría partido en 4 autovalores de multiplicidad 1) pero cuya construcción del autovector generalizado sigue colapsando a un vector casi nulo (residuo `~1.6e-8`) por la imprecisión residual del propio autovalor agrupado — una capa DISTINTA y más profunda del pipeline (construcción del autovector, no agrupamiento/recuento), ya documentada repetidas veces como el mismo techo de precisión sin arreglo salvo vía QR-con-desplazamientos.

**Los dos casos concretos de `Jordan.checkReconstruction()` de arriba siguen fallando alto** (no se "arreglan" del todo con este cambio) — ambos tienen ADEMÁS multiplicidad geométrica >1 (varios bloques de Jordan para el mismo autovalor), la combinación más difícil: confirmado que tras este fix agrupan bien (`multiplicity:4` correcto para el caso `λ=3`, en vez de 4 autovalores fantasma) pero `blockSizePartition()`/`multiChainEigenvectors()` sigue sin poder construir la partición `[2,2]` correcta con la precisión residual disponible, cae al método antiguo (`singleChainEigenvectors`, asume geométrica 1) y `checkReconstruction()` lo atrapa correctamente — comportamiento esperado, no una regresión de este fix.

**Verificación**: batería de 57 ficheros (todo lo que en el proyecto toca `Diagfactor`/`Jordan`/`Eigenspace`/`Schurfactor`/`logm`/`QRSchur`, excluyendo `matesJosete.java`, roto de forma preexistente y no relacionada) contra un build de referencia desde `HEAD`: 0 discrepancias de exit code. `MatrixComplex.VERSION`: `1.47→1.48`.

**Resumen honesto del alcance**: este fix arregla el AGRUPAMIENTO de raíces (qué roots son "el mismo autovalor" y con qué multiplicidad) — un problema real, medido, y ahora resuelto para multiplicidad 2. No arregla la construcción de autovectores generalizados en sí, ni la multiplicidad 3+, ni la multiplicidad geométrica >1 combinada con imprecisión — esas capas siguen exactamente donde estaban, documentadas, aplazadas, con el mismo arreglo de fondo pendiente (QR-con-desplazamientos).

## Candidato anotado, sin empezar — deflación de `Polynom` para agrupar raíces repetidas (misma Decimoquinta sesión)

El usuario recordó haber investigado en el pasado una vía distinta: cada vez que el buscador de raíces encuentra una, dividir el polinomio por el monomio de esa raíz (división sintética/deflación) y seguir buscando sobre el polinomio resultante de grado menor — el resto de esa división, en aritmética exacta, es cero. Preguntó si es una aproximación correcta para el problema de agrupamiento/multiplicidad que ocupó el resto de la sesión.

**Valoración dada (rol Doctor en Matemáticas Aplicadas), sin implementar nada**:
- Es una técnica clásica y legítima (Laguerre, Jenkins-Traub la usan), pero **no escapa el techo `~precisión_máquina^(1/m)`** — esa cota es una propiedad del propio polinomio cerca de una raíz múltiple (`p(x)≈c·(x-λ)^m`), no un artefacto de Durand-Kerner/Aberth-Ehrlich; deflacionar no la cambia.
- Tiene su **propio problema de estabilidad, bien documentado en la literatura**: en coma flotante el resto no es exactamente cero (la raíz encontrada es solo una aproximación), y ese error se cuela en los coeficientes del cociente, pudiendo amplificarse en raíces sucesivas — por eso los solvers serios que deflacionan siempre "pulen" cada raíz contra el polinomio ORIGINAL (unas pocas iteraciones de Newton) antes de aceptarla, en vez de fiarse del resultado deflacionado directamente.
- **Donde sí podría aportar algo genuinamente distinto**: como señal de AGRUPAMIENTO/RECUENTO, no de precisión bruta — en vez de "¿están estas dos raíces sueltas a menos de X de distancia?" (lo que hace `bestNumDecs()` hoy tras el fix de arriba), preguntar "¿sigue siendo `r₁` aproximadamente una raíz del polinomio ya deflacionado?", usando la estructura del propio polinomio como evidencia en vez de una tolerancia arbitraria entre dos estimaciones sueltas.

**Decisión del usuario**: anotarlo como candidato para investigar con el mismo criterio de barrido medido ya aplicado esta sesión (75+ casos sintéticos con multiplicidad conocida, antes de comprometerse a implementar nada) — **al retomar la sesión**, no ahora. Mismo nivel de cautela que las dos heurísticas ya descartadas en la Novena sesión (`02a0e92`) si no se mide con el mismo rigor: tocaría el motor central de `Polynom.java` (`solveWeierstrass()`/`solveAberth()`/`solveRobust()`), usado por casi todo (`rank2()`, `Eigenspace`, `Jordan`, `logm()`...).

## SESIÓN PAUSADA — Decimoquinta sesión (5 agosto 2026), a petición del usuario ("Paramos por ahora")

Todo commiteado y pusheado a `origin/master` (confirmar el hash exacto del último commit de esta sesión con `git log -1` al retomar — el commit de este mismo párrafo de cierre será el último). Árbol trackeado limpio salvo los dos mismos ficheros ajenos a esta hoja de ruta (`Claude/ClaudeRevisionComplexArith.txt` y `src/TestComplex/TestEigenV22.java`), presentes ya al empezar la sesión, no tocados.

**Resumen completo de la Decimoquinta sesión** (una sola sesión larga, sin pausas intermedias, varios temas encadenados):
1. Aclarada la sustitución de GnuPlot/Panayotis: confirmado que funciona pero es limitado, sigue como candidato abierto sin fecha (memoria `complexarith_gnuplot_replacement`).
2. **Etapa 5 de la reestructuración de `MatrixComplex.java`**: extraído `CHARACTERISTIC POLYNOMIAL` a `MatrixComplexCharPoly` (commit `1078c9a`).
3. **Cierre de la hoja de ruta de reestructuración de `MatrixComplex.java`**: decisión explícita del usuario de dejar las 7 secciones pequeñas restantes en el núcleo — la hoja de ruta multi-sesión (Undécima a Decimoquinta, 5 etapas) queda CERRADA del todo.
4. **Aclaración de secuenciación de los 3 roles de `MODO DE TRABAJO`** (Performance Engineer / Matemáticas Aplicadas / Física-Mecánica Cuántica) — documentada junto al propio bloque, arriba del todo del documento.
5. **Corrección de nota obsoleta**: "limpieza de la pila sin trackear" llevaba sesiones repitiéndose como pendiente sin re-verificar; confirmado CERRADO desde el 1 de agosto, eliminado de la lista.
6. **`Jordan.java` VERSION 1.4** (commit `4ef6d72`): `factorize()`/`factorize2()` fallan alto ante `P`/`J` que no reconstruyen la matriz original, en vez de reportar éxito con basura silenciosa.
7. **`MatrixComplex.bestNumDecs()` VERSION 1.48** (commit `179bb56`): techo bajado de 8 a 5 decimales para agrupar autovalores repetidos — arregla el 100% de multiplicidad 2 en un barrido de 75 casos, medido antes de aplicar.
8. **Candidato anotado, sin empezar**: deflación de `Polynom` (dividir por el monomio de cada raíz encontrada) como posible señal de agrupamiento/recuento — valorado (rol Matemáticas Aplicadas: no escapa el techo de precisión, tiene su propio riesgo de estabilidad, pero podría aportar como señal de recuento distinta de la tolerancia actual) — **a investigar con el mismo barrido medido, al retomar la sesión, sin implementar todavía**.

**EXACTO PUNTO DE RETOMADA**: no queda ningún trabajo a medias. El siguiente paso explícitamente acordado es investigar la idea de deflación del punto 8 (mismo rigor de barrido medido que los puntos 6-7 de esta sesión) antes de decidir si se implementa — no empezar por ningún otro candidato sin comprobar primero si el usuario quiere continuar por ahí. Candidatos grandes heredados, sin cambios: QR-con-desplazamientos como motor por defecto de `Eigenspace` (aplazado, sin base concreta); `vectorprod()` n-dimensional (aplazado a petición del usuario); layout `double[]`/Vector API (no iniciado); sustitución de GnuPlot (Jzy3D preferido, XChart de respaldo, no implementado); la pasada dedicada de Matemáticas Aplicadas y la revisión de Física/Mecánica Cuántica siguen para el final de la revisión completa (ver la nota de secuenciación de roles).

---

## Candidato de deflación de `Polynom` — investigado y medido, DESCARTADO (Decimosexta sesión, 5 agosto 2026)

Retomado el punto 8 dejado anotado al cerrar la Decimoquinta sesión. Diseñado y ejecutado el barrido medido acordado, con el mismo rigor que el de `bestNumDecs()` (Decimoquinta sesión).

**Alcance decidido antes de medir**: solo se mide la deflación como **señal de recuento/agrupamiento** sobre las raíces ya encontradas por `solveRobust()`, sin tocar el buscador. La otra lectura posible del candidato (deflación como *estrategia de búsqueda* — encontrar raíz, deflacionar, buscar en el polinomio menor, repetir) se descartó de medir por razón matemática, no por pereza: `solveWeierstrass()`/`solveAberth()` ya son métodos *simultáneos* (encuentran las n raíces a la vez contra el polinomio ORIGINAL), precisamente el diseño que evita la acumulación de error de la deflación secuencial clásica — sustituirlo sería un downgrade de estabilidad sin motivo, y tampoco escapa el techo `~precisión_máquina^(1/m)`.

**Método candidato medido**: para cada raíz cruda `r`, deflacionar el polinomio ORIGINAL repetidamente por `(x-r)` (vía `Polynom.divides()`/`getRemainder()`, sin usar nunca `bestNumDecs()`/redondeo entre raíces), contando cuántas divisiones sucesivas dejan un resto pequeño **relativo a la escala de coeficientes del propio cociente**. Ese recuento es la multiplicidad candidata; consume del pool de raíces crudas las `mult` más cercanas a `r` (no una tolerancia nueva — la propia cuenta de deflaciones limpias fija cuántas se consumen).

**Generación de casos**: mismo patrón que el barrido de `bestNumDecs()` — `A=P·J·P⁻¹` con `J` diagonal por bloques de multiplicidad conocida (`jordanBlock`/`blockDiag`, mismo helper que `TestJordanGeomMult01`), `P` aleatoria bien condicionada, semilla fija, raíces vía `A.charactPoly().solveRobust()` (pipeline real). Barrido "debe agrupar": 298 grupos evaluados sobre casos de multiplicidad 2/3/4 (25 matrices por nivel, dimensiones 4-6, escalas de autovalor 2/10/50). Barrido compañero "NO debe agrupar": 295 grupos evaluados sobre autovalores genuinamente distintos con gaps de `1e-1` a `1e-7`. Driver temporal `SweepDeflation01.java` (no persistente, borrado tras medir).

**Hallazgo central, confirmado empíricamente (no solo en la literatura)**: la curva de resto relativo tras deflaciones sucesivas **no tiene ningún salto limpio** en la multiplicidad real — crece de forma prácticamente continua (caso real de multiplicidad 4 trazado: `9.5e-16 → 1.6e-11 → 1.0e-7 → 3.1e-4 → 0.336 → 0.743` en pasos sucesivos). No existe un umbral relativo que separe "sigue siendo la misma raíz" de "ya no lo es" — cualquier valor fijo recorta esa curva en un punto arbitrario.

**Resultados medidos** (baseline = `bestNumDecs()` en producción, techo 5; candidato barrido en 5 umbrales relativos de 1e-2 a 1e-6):
- Multiplicidad 2: ambos 100% (99/99).
- Multiplicidad 3: baseline 49% (55/112) — candidato en su mejor umbral (1e-4) **100% (74/74)**, mejora real.
- Multiplicidad 4: baseline 41% (36/87) — candidato en su mejor umbral 58% (36/62), mejora moderada.
- **Falsos positivos** (autovalores genuinamente distintos fusionados): baseline 6.8% (20/295), empieza a fallar solo en gaps `1e-5`/`1e-6`. Candidato en su mejor umbral (el mismo 1e-4) **16.7% (45/270)** — más del doble — y empieza a fusionar ya en gaps `1e-3`, dos-tres órdenes de magnitud más grosero que el baseline. Ningún umbral de los 5 probados gana en ambas métricas a la vez: bajar el umbral reduce falsos positivos pero destruye la mejora en mult 3/4.

**Decisión**: el candidato queda **DESCARTADO tal cual** — la ganancia real en multiplicidad 3 no compensa un problema de falsos positivos peor y más grosero que el actual, sin ningún umbral libre de ese trade-off. Confirma, con números de este proyecto, el riesgo de estabilidad ya anotado en la literatura (Laguerre/Jenkins-Traub) al valorar el candidato.

**Variante "doble señal" — medida en la continuación de la misma sesión (ver más abajo), también DESCARTADA**: exigir bestNumDecs() Y deflación de acuerdo para fusionar no reduce los falsos positivos (idénticos al baseline, `20/295`, en los 5 umbrales probados) y en umbrales estrictos empeora el acierto de multiplicidad 4 (`36/87`→`25/98`) porque la deflación trunca fusiones que `bestNumDecs()` ya permitía bien. Causa identificada: los falsos positivos del baseline ocurren en los gaps mínimos (`1e-5`/`1e-6`) donde **ambas heurísticas fallan a la vez** por la misma razón de fondo (cercanía numérica real de las raíces) — no son señales independientes, así que exigir su acuerdo no aporta robustez extra. Con esto la investigación de deflación (sola y en combinación) queda **cerrada del todo**.

## Continuación de la Decimosexta sesión (5 agosto 2026) — cierre de la deflación, arranque de QR-con-desplazamientos

Sesión retomada tras un "modo reposo" breve (no una pausa completa — mismo día, misma numeración de sesión). Medida la variante "doble señal" con el mismo patrón de driver temporal (`SweepDeflation02.java`, no persistente, borrado tras medir) sobre los mismos casos (misma semilla) que el barrido anterior, para comparación directa. Resultado y conclusión documentados arriba. Commit `2362d1c` (documentación del cierre parcial) pusheado a `origin/master` al reanudar.

**Con esto, el candidato de deflación de `Polynom` (sola y doble señal) queda cerrado del todo — no queda ninguna sub-variante pendiente.** Siguiente candidato, a petición explícita del usuario: **QR-con-desplazamientos como motor por defecto de `Eigenspace`** (plan guardado en `C:\Users\josel\.claude\plans\mutable-rolling-stardust.md`) — retomado a continuación en esta misma sesión.

## QR-con-desplazamientos: precisión bruta vs. agrupamiento — la "razón real" que faltaba, con un matiz (misma sesión)

Las 4 etapas de la hoja de ruta ya estaban completas desde la Décima sesión (`Hessenbergfactor`, `QRSchurfactor` sin desplazar, desplazamientos de Wilkinson, `Eigenspace.eigenvaluesQR()` comparado sin ganancia sistemática). Solo quedaba la Etapa 5 (motor por defecto), aplazada "a la espera de una razón real". Se midió esa razón reutilizando los mismos generadores de casos (misma semilla) del barrido de deflación: mismo agrupamiento `bestNumDecs()` en producción, cambiando solo la FUENTE de raíces crudas (`Polynom.solveRobust()` vs `QRSchurfactor.getEigenvalues()`). Driver temporal `SweepQR01.java`, borrado tras medir.

**Autovalor repetido REAL (298+295 grupos, igual que antes)**: `QRSchurfactor` gana en las tres métricas a la vez, sin trade-off — precisión bruta ~35-47× mejor (error medio mult=3: `8.07e-4`→`2.33e-5`; mult=4: `0.012`→`2.57e-4`), acierto de agrupamiento mult=3 `49%→55%`, mult=4 `41%→53%`, falsos positivos `20/295→18/297` (empieza a fallar en gap `1e-6` en vez de `1e-5`, discrimina un orden de magnitud más fino). Cero excepciones de factorización en ~600 casos.

**Autovalor repetido COMPLEJO (75 casos, mismo patrón)**: la precisión bruta mejora igual de bien (~10× mejor, error medio mult=3 `2.15e-4→2.14e-5`, mult=4 `3.59e-3→3.07e-4`) **pero el acierto de agrupamiento EMPATA exacto** (mult=3: `76/145` vs `77/143`; mult=4: `53/137` vs `53/137`, idéntico) — la mejora de precisión no se traduce en más aciertos. (Corrección de una afirmación hecha en caliente durante la sesión: al inspeccionar solo 2 casos concretos se dijo que el complejo colapsaba a fallo total (0%) — el agregado real de 75 casos es un EMPATE del ~52%/39%, parecido al caso real, no un colapso; los 2 casos inspeccionados solo ilustraban el mecanismo, no la magnitud típica.)

**Causa del empate, diagnosticada caso a caso**: `bestNumDecs()`/`arithmeticMultiplicity()` agrupan por **redondeo por componente** (`Complex.round(a,digits).equals(Complex.round(b,digits))`), no por distancia. Un caso real (mult=3, `λ=10+3i`) mostró raíces de `QRSchurfactor` con spread de solo `1.9e-5` entre sí (mucho mejor que Durand-Kerner) pero que aun así redondean a valores DISTINTOS a 5 decimales (`10.0+2.99999i` / `10.00001+3.00001i` / `9.99999+3.00001i`) — un corte binario que un spread pequeño puede seguir cruzando. Para autovalores complejos esto penaliza el doble: parte real Y parte imaginaria deben caer las dos del mismo lado del cubo de redondeo para que el redondeo coincida, dos oportunidades independientes de fallar en vez de una — de ahí que la mejora de precisión de QR no rescate el caso complejo mientras el real y el complejo comparten la misma probabilidad de corte por componente individual.

## Candidato real: agrupamiento por DISTANCIA en vez de redondeo por componente — medido, con punto dulce identificado (misma sesión)

A petición explícita del usuario, investigado el fix natural que sugiere el diagnóstico de arriba: sustituir la igualdad de redondeo por una comparación de distancia (`|a-b|≤tol`) entre raíces adyacentes (mismo orden por parte real que usa hoy `quicksortdown()`, sin cambiar eso). `tol = tolFactor · 10^(-bestNumDecs())`, barrido de `tolFactor∈{0.5,1,2,5,10}` × 2 motores (`solveRobust()`/`QRSchurfactor`) × 3 bancos de casos (real, complejo, distinct-companion), mismas semillas de siempre. Driver temporal `SweepDistance01.java`, borrado tras medir.

**Resultado**: con `tolFactor≈0.5-1` (misma resolución nominal que hoy) y `QRSchurfactor` como fuente: mejora o empata en TODAS las métricas a la vez frente al baseline actual — real mult=3 `49%→51-55%`, mult=4 `41%→46-53%`, **complejo mult=3 `52%→54%`, mult=4 `39%(empate)→39%`** (el hueco real/complejo se cierra: ya no hay penalización doble), falsos positivos `6.8%→6.1%` (`tolFactor=0.5`) o `7.9%` (`tolFactor=1.0`), sin empeorar el punto de corte de gap (sigue fallando solo en `1e-6`/`1e-5`). Con tolerancias más sueltas (`tolFactor=5-10`) se llega a mult=3 casi perfecto (96-100%, real Y complejo) pero al precio de más falsos positivos (9-11%) y un límite de gap más grosero (`1e-4`/`1e-5`) — mismo tipo de trade-off precisión/falsos-positivos de siempre, pero mucho más suave que el de la deflación: aquí SÍ hay una zona (`tolFactor≈0.5-1`) donde no hay que sacrificar nada.

**Decisión del usuario**: candidato real, con `tolFactor≈0.5-1` como punto dulce identificado. Retomado en la misma sesión (ver siguiente sección) — **implementado**.

## Implementación: `Eigenspace.eigenval()` — QRSchurfactor por defecto + agrupamiento por distancia (commit pendiente, VERSION 1.10, misma sesión)

A petición explícita del usuario ("implementa esto"), aclarado el alcance con una pregunta directa: el punto dulce medido combina DOS cambios (agrupamiento por distancia Y `QRSchurfactor` como fuente) — solo el agrupamiento por distancia manteniendo `solveRobust()` no aporta mejora real (confirmado en el propio barrido). El usuario confirmó implementar **ambos** juntos.

**Cambios en `Eigenspace.java`** (único fichero de producción tocado):
- `eigenval()`: orden `try`/`catch` invertido — `QRSchurfactor` se prueba primero, `solveRobust()` queda como fallback solo ante excepción explícita (mismo patrón "prueba lo conocido, cae a lo robusto" ya usado en todo el proyecto, solo con los dos motores intercambiados).
- Agrupamiento de raíces consecutivas: de `Complex.round(a,digits).equals(Complex.round(b,digits))` a `|a-b|≤tolFactor·10^-digits` con `tolFactor=0.5` (constante nueva `GROUPING_TOL_FACTOR`, helper `groupingTolerance(int)`) — el valor medido que mejora o empata TODAS las métricas a la vez.
- **Detalle de corrección encontrado al implementar, no solo copiar el criterio**: el bucle de agrupamiento original comparaba cada raíz contra un "ancla" fija (el primer miembro del grupo en curso, `prevRoot` solo se actualizaba al abrir un grupo nuevo) — válido para igualdad de redondeo (transitiva por construcción: `round(a)==round(b)` y `round(b)==round(c)` implican `round(a)==round(c)`) pero **no** para distancia (`|a-b|≤tol` y `|b-c|≤tol` NO implican `|a-c|≤tol`). Cambiado a comparación en CADENA (contra el elemento inmediatamente anterior, actualizado en cada paso) — el criterio que de verdad se midió en los barridos de la sesión; implementarlo con el ancla original habría sido una desviación silenciosa de lo medido.
- `arithmeticMultiplicity(Complex,int)` actualizado al mismo criterio de distancia, para mantenerse consistente con `eigenval()`.
- `Diagfactor.java` (línea ~203) usa una comparación equivalente (`Complex.equals(Complex,int)`, también redondeo por componente) — **NO tocada**, fuera de alcance de este cambio, mismo tipo de candidato aparte si hiciera falta en el futuro.

**Verificación**: primero, contra la API real (no la reimplementación paralela de los drivers de medición) — driver temporal `VerifyEigenspaceDistance01.java`, reproduciendo el mismo orden exacto de generación de casos (merge real 75, distinct-companion 63, merge complejo 75) contra un build de referencia compilado desde `HEAD` (`git archive`) y el build modificado, ambos con classpath limpio (solo las librerías precompiladas `panayotis`/`chronometer`, sin contaminar con clases del proyecto ya compiladas — una trampa real encontrada en el camino: compilar solo el driver con `-cp classes` reutilizaba silenciosamente el `Eigenspace.class` YA MODIFICADO del `classes/` persistente del proyecto en vez de recompilar el de referencia, dando el mismo resultado en "ambos" builds hasta que se aisló el classpath). Confirmados los mismos números medidos en los barridos: real `190/294→191/289`, falsos positivos `20/295→18/297`, complejo `253/406→251/407` (diferencias menores de denominador explicadas por una excepción preexistente de `eigensolve()` — ver abajo — que los drivers de medición nunca ejercitaban, al no pasar por `eigensolve()`).

**Batería de regresión completa** (55 ficheros: todo lo que en el proyecto toca `Diagfactor`/`Jordan`/`Eigenspace`/`Schurfactor`/`QRSchur`/`logm`/`rank2`, mismo criterio que la batería de `bestNumDecs()`) contra el mismo build de referencia: **0 regresiones** (ningún fichero que pasara antes falla ahora) y **2 mejoras genuinas confirmadas**:
- `TestJordan02` (autovalor `λ=-2`, multiplicidad algebraica 5 — **roto y documentado como "expected fail" desde hace muchísimas sesiones**, Durand-Kerner lo partía en 5 valores `~1e-3` distintos): ahora agrupa correctamente `multiplicity:5`, construye una `P` no singular, y `P·J·P⁻¹` reconstruye la matriz original exactamente. Primera vez que este test pasa en la historia del proyecto.
- `TestEigenV04`: antes crasheaba con `ArrayIndexOutOfBoundsException` en `setEigenvectors()`/`eigenvectors3()` (desajuste de tamaño causado por un agrupamiento incorrecto aguas arriba); ahora completa limpio, incluida la reconstrucción `P·D·P⁻¹`.

`TestJordan01`/`TestEigenV16`/`TestRank04` siguen fallando (o tardando, `TestRank04` supera el timeout de 30s) exactamente igual en ambos builds — mismas excepciones, mismo tipo, confirmado preexistente y sin relación (documentado en sesiones anteriores). Un hallazgo colateral, preexistente, NO arreglado (fuera de alcance): un `ArrayIndexOutOfBoundsException` real en `eigensolve()` para un caso de multiplicidad 4 real, idéntico en ambos builds — no investigado a fondo, no es una regresión de este cambio.

`Eigenspace.VERSION`: `1.9→1.10`.

## `Diagfactor.isDiagonalizable__()` borrado — código muerto, no un candidato de mejora (commit pendiente, VERSION 1.4, misma sesión)

A petición del usuario, revisada la comparación por redondeo por componente de `Diagfactor.java` (línea ~203, señalada como fuera de alcance al cerrar el cambio de arriba) para "mejorarla". **Hallazgo**: no había nada que mejorar — esa comparación vive dentro de `isDiagonalizable__(Eigenspace)`, un método marcado en su PROPIO Javadoc como `"DEPRECATED. USELESS it needs an Eigenspace and then can use Eigenspace isDiagonaizable() method"`, con **cero llamadores confirmados por `grep` en todo el proyecto**. El camino que sí se ejecuta de verdad (`diagonalize()` → `eigenspace.isDiagonaizable()` → `arithmeticMultiplicity(Complex)`) ya usa el criterio de distancia corregido en el cambio de arriba (VERSION 1.10 de `Eigenspace`) — el redondeo por componente solo sobrevivía en la rama muerta. Confirmado también por `grep` que no queda ninguna otra comparación de este tipo (agrupamiento por redondeo) en el resto del proyecto.

**Acción**: borrado `isDiagonalizable__(Eigenspace)` entero (mismo patrón ya aplicado varias veces en el proyecto con código muerto confirmado — `ncPolynom.java`, `triangleUpPerfect_DEPRECATED`, `isNullSolution`). Verificado con una batería de 33 ficheros (todo lo que en el proyecto toca `Diagfactor`/`Eigenspace` para diagonalización) contra un build de referencia desde `HEAD` — **0 discrepancias de exit code**, confirmando que era código verdaderamente inerte. `Diagfactor.VERSION`: `1.3→1.4`.

## `Eigenspace.setEigenvectors()` — falla alto ante sobreestimación de grados de libertad (commit pendiente, VERSION 1.11, misma sesión)

Investigado a petición del usuario el hallazgo colateral de la batería de regresión de VERSION 1.10 (`ArrayIndexOutOfBoundsException` en un caso real de multiplicidad 4). Reproducido con un bloque de Jordan 4×4 puro (autovalor defectuoso, multiplicidad algebraica 4, geométrica real 1).

**Causa raíz, diagnosticada paso a paso**:
1. `MatrixComplexEquationSystems.solveGauss()` (rama INDETERMINATE) calcula `nbrOfSols = auxMatrix.nbrOfSolutions()` — cuenta cuántas entradas de la diagonal de `triangleUpPerfect()` salen "cero" dentro de su propia tolerancia, para determinar los grados de libertad del sistema homogéneo `(A-λI)x=0`.
2. Para un autovalor defectuoso **impreciso** (nunca exactamente el valor real, viene de una estimación numérica), `A-λI` puede quedar tan cerca de singular en más de una posición de la diagonal que `nbrOfSolutions()` **sobreestima** la multiplicidad geométrica real (aquí: cuenta 4 en vez de 1).
3. `Eigenspace.eigenvectors3()` copia literalmente `eigensolve.rows()` (=`nbrOfSols`) filas a `solutions`, asumiendo que todas son autovectores genuinos.
4. `Eigenspace.setEigenvectors()` dimensiona su array de salida con `solutions.rank()` (un cálculo de rango independiente, aquí 3) y asumía que el número de filas no nulas siempre coincide con ese rango — al no coincidir, `setRow()` revienta con un `ArrayIndexOutOfBoundsException` opaco.

**Confirmado preexistente**: el mismo caso revienta idéntico contra un build de referencia desde antes de VERSION 1.10 — el cambio de motor/agrupamiento de esta sesión solo cambió qué matrices concretas exponen el hueco, no lo creó.

**Decisión, tras valorar dos vías**: arreglo acotado en vez del arreglo de fondo. Tocar `nbrOfSolutions()`/`triangleUpPerfect()` para que no sobreestime grados de libertad ante un sistema casi-singular afectaría al núcleo de `EQUATION SYSTEMS` del que depende `Syseq` entero — mismo tipo de riesgo de tolerancia ad-hoc ya evitado dos veces en sesiones anteriores. En su lugar, mismo patrón "fallar alto con mensaje claro" ya usado en `Jordan.checkReconstruction()`/`logTaylor()`/`logMercator()`: `setEigenvectors()` ahora lanza `IllegalArgumentException` diagnóstica en cuanto detecta una fila no nula más allá de `solutions.rank()`, en vez de propagar el `ArrayIndexOutOfBoundsException` opaco. No arregla el techo de precisión de fondo — solo deja de devolver/crashear en críptico.

**Verificación**: caso reproducido confirma el nuevo mensaje claro (`solutions.rank()=3` frente a 4 filas no nulas encontradas). Batería de regresión de 55 ficheros contra un build de referencia — 54/55 sin discrepancias; el único caso con diferencia (`TestEigenV22`) se descartó como ruido: es un fichero de trabajo en curso del usuario (no tocado, cambio de dimensión 3→7 sin commitear) con un bucle `do-while(!found)` que nunca regenera la matriz aleatoria — repetido 5-8 veces en ambos builds (antes y después de este fix), **ambos cuelgan alguna vez al azar** según si el único sorteo de matriz aleatoria resulta no diagonalizable, sin relación con este cambio.

`Eigenspace.VERSION`: `1.10→1.11`.

## Techo de precisión para autovalores repetidos — bonus confirmado + candidato nuevo anotado (misma sesión)

A petición del usuario, retomado el candidato heredado "techo de precisión inherente para autovalores repetidos". Antes de diseñar nada nuevo, se re-ejecutó la batería `Jordan` existente para ver el efecto real de los cambios de hoy (`Eigenspace` 1.9→1.11).

**Bonus confirmado, no anticipado durante la verificación de hoy**: `TestJordan01.java` — documentado desde la Decimoquinta sesión como "crashea en su 2º caso" (la matriz `2,2,-3,4;-2,2,1,0;3,3,-5,7;4,2,-6,7`, con autovalores cerca de 2 y cerca de 1 confundidos por Durand-Kerner) — **ahora pasa 4 de sus 5 casos**, incluida exactamente esa matriz documentada como rota (reconstruye `P·J·P⁻¹=A` exacto). `TestJordanAudit01` (pass=3/3) y `TestJordanGeomMult01` (pass=5/5, autovalores exactos) sin cambios, ya pasaban.

**Candidato nuevo, anotado para retomar, NO investigado a fondo todavía**: el 5º caso de `TestJordan01.java` (`1,0,0,0;-1,2,1,0;-1,0,2,0;-1,0,1,1`, autovalores `2.0` mult=2 y `1.0` mult=2) sigue fallando, pero por un motivo **distinto** a los ya documentados (no es multiplicidad 3+, no es multi-bloque — es un único bloque de Jordan de multiplicidad 2, el caso más simple posible). La estructura de Jordan se detecta bien (`[2,1;0,2]` para λ=2), pero el autovector BASE de esa cadena sale el **vector cero literal** (`[0,0,0,0]`), dejando una columna entera de `P` a cero → `P` singular → falla la reconstrucción. Huele más a un problema puntual en la construcción del autovector (`Jordan.eigenvectors()`/`extendBasis()`/`nullspaceBasis()`) que al techo de precisión de fondo en sí — pero no investigado más allá de esta observación. **Siguiente paso al retomar este candidato**: reproducir de forma aislada (autovalor exacto 2.0, no vía root-finding) para ver si el vector cero es un bug de construcción genuino o solo se manifiesta con la imprecisión del autovalor real.

## Autovector cero en el 5º caso de `TestJordan01` — investigado, NO es un bug nuevo, candidato CERRADO (Decimoséptima sesión, 5 agosto 2026)

Retomado el candidato anotado al cerrar la Decimosexta sesión. Aislada la construcción con el autovalor EXACTO 2.0 (sin pasar por root-finding, driver temporal `ScratchJordanZero01.java`, borrado tras medir): `eigenvectors(Complex(2,0), 2)` funciona perfectamente — autovector `[0,1,0,0]`, generalizado `[0,0,1,1]`, reconstrucción exacta. El problema solo aparece con el autovalor real que entrega el pipeline (`QRSchurfactor` + agrupamiento por distancia, VERSION 1.10-1.11 de la sesión anterior): `λ≈1.9999999999999998`.

**Causa exacta, verificada a mano, no solo sospechada**: la diferencia entre ese valor y `2.0` es `~2.22e-16` — literalmente medio ULP, el error de redondeo más pequeño posible representable en `double` cerca de 2. Con `λ=2` exacto, `N=A-λI` tiene fila 0 y fila 2 idénticas (`[-1,0,0,0]`), dando `rank(N)=3` (correcto, coherente con multiplicidad geométrica 1). Con `λ≈1.9999999999999998`, esas dos filas dejan de ser bit-idénticas por esa diferencia de medio ULP, y **matemáticamente** (no por tolerancia de `MatrixComplex.rank()` — comprobado analizando las filas a mano, no es un artefacto de la implementación) `N` pasa a ser de **rango completo (4), genuinamente no singular** para ese `λ` concreto. No es un fallo de `rank()`: para ese valor exacto de `λ`, `N` de verdad es invertible.

**Conclusión (rol Doctor en Matemáticas Aplicadas)**: esto es el mismo techo de precisión ya documentado en el Javadoc de `factorize()` ("la forma de Jordan es un problema mal condicionado — un autovalor exactamente repetido es una condición de igualdad estricta, discontinua frente a perturbaciones arbitrariamente pequeñas"), llevado a su caso límite: antes se documentaba con imprecisiones de `~1e-6`/`~1e-8` (Durand-Kerner); esto confirma que **ni siquiera precisión a nivel de épsilon de máquina basta**, porque el problema no es la magnitud del error sino que ninguna estimación numérica finita puede alcanzar una igualdad exacta salvo coincidencia exacta de bits. No es alcanzable con "más precisión de root-finding" — es inherente a que la propiedad que se busca (autovalor exactamente repetido) no es continua.

**Verificado que el mecanismo de seguridad ya existente funciona correctamente para este caso** (driver temporal `ScratchJordanCase5.java`, reproduciendo `factorize()` completo, borrado tras medir): `blockSizePartition()` detecta la inconsistencia (`nu` computado no encaja con `arithMult=2`) y lanza excepción → `eigenvectors()` cae a `singleChainEigenvectors()` (fallback) → produce un "autovector" casi nulo (`[0, 2.22e-16, 0, 0]`, que con el `setFixedON(3)` de `TestJordan01` se ve como `[0,0,0,0]` literal, de ahí la descripción original del candidato) → `checkReconstruction()` (VERSION 1.4, sesión Decimoquinta) lo atrapa al final y **falla alto con mensaje diagnóstico claro** (`"P*J*P^-1 does not reconstruct the original matrix..."`), no devuelve nada silenciosamente corrupto. El comportamiento actual del 5º caso de `TestJordan01` es correcto tal cual está, no un bug pendiente.

**Decisión del usuario**: cerrar solo con documentación, sin tocar código — el comportamiento actual ya es el correcto (fallar alto), no hay nada que arreglar. Candidato **CERRADO**.

## SESIÓN PAUSADA — Decimosexta sesión (5 agosto 2026), a petición del usuario ("Paramos por ahora")

Sesión larga, un solo día, varios temas encadenados sin pausas intermedias hasta ahora. Todo commiteado; pendiente confirmar el `git push` final de este mismo párrafo al cerrar (los commits anteriores de la sesión ya están todos pusheados a `origin/master`, confirmado con `git log`/`git status` en cada paso). Árbol trackeado limpio salvo los dos mismos ficheros ajenos de siempre (`Claude/ClaudeRevisionComplexArith.txt`, `src/TestComplex/TestEigenV22.java`), presentes ya al empezar la sesión, no tocados.

**Resumen completo de la Decimosexta sesión**:
1. **Candidato de deflación de `Polynom`** (recuento por deflación repetida) — diseñado y medido con un barrido de 298+295 grupos: mejora real en multiplicidad 3 pero falsos positivos peores y más groseros que el baseline en todo el rango de umbrales — **DESCARTADO**.
2. **Variante "doble señal"** (bestNumDecs Y deflación de acuerdo) — medida a continuación: empata o empeora al baseline, no reduce falsos positivos (ambas heurísticas fallan a la vez en los mismos gaps mínimos) — **DESCARTADA**. Investigación de deflación cerrada del todo (commits `2362d1c`/`3b903bf`).
3. **QR-con-desplazamientos (Etapa 5 de esa hoja de ruta)** — medido contra los mismos casos: gana limpio en autovalor repetido real (precisión ~35-47× mejor, agrupamiento y falsos positivos también mejoran), empata en complejo pese a la misma mejora de precisión. Diagnosticado el porqué: `bestNumDecs()` agrupaba por redondeo por componente, que penaliza lo complejo el doble.
4. **Candidato de agrupamiento por DISTANCIA** en vez de redondeo por componente — medido, punto dulce `tolFactor≈0.5-1` (mejora o empata en TODAS las métricas a la vez) — **implementado** junto con QR-con-desplazamientos: `Eigenspace.VERSION` `1.9→1.10` (commit `e077d9d`). Verificado contra la API real y una batería de 55 ficheros: 0 regresiones, 2 mejoras genuinas (`TestJordan02`, multiplicidad algebraica 5, pasa por primera vez en la historia del proyecto; `TestEigenV04` deja de crashear).
5. **`Diagfactor.isDiagonalizable__()` borrado** — a petición del usuario, revisada la comparación por redondeo equivalente que quedó fuera de alcance del punto 4; resultó ser código muerto (cero llamadores, ya marcado deprecated en su Javadoc) — borrado, no arreglado. `Diagfactor.VERSION` `1.3→1.4` (commit `fd72a1c`).
6. **`Eigenspace.setEigenvectors()` — falla alto** ante el `ArrayIndexOutOfBoundsException` colateral encontrado en la batería del punto 4. Causa raíz: `nbrOfSolutions()` (vía `triangleUpPerfect()`) sobreestima grados de libertad para un autovalor defectuoso impreciso. Arreglo acotado (mismo patrón que `Jordan.checkReconstruction()`), no el arreglo de fondo en el núcleo de `EQUATION SYSTEMS`. `Eigenspace.VERSION` `1.10→1.11` (commit `975a928`).
7. **`vectorprod()` n-dimensional** — el usuario pidió retomarlo; confirmado que **ya estaba hecho** en una sesión anterior (`vectorprodN()`, VERSION 1.9) — nota obsoleta de la memoria de continuidad corregida, sin cambios de código.
8. **Techo de precisión para autovalores repetidos** — retomado; confirmado un bonus no anticipado (`TestJordan01` pasa 4/5 casos, antes 1/5, gracias a los puntos 3-4) y anotado un candidato nuevo, distinto de lo ya documentado (ver sección de arriba: autovector base degenerado en un bloque de Jordan simple de multiplicidad 2) — **sin investigar más, anotado para retomar**.

**Lección de proceso de esta sesión, para no repetir**: al diagnosticar el caso complejo del punto 3, se generalizó en caliente desde solo 2 casos concretos inspeccionados ("el complejo colapsa a 0%") sin comprobar el agregado — el agregado real de 75 casos era un empate del ~52%/39%, no un colapso. Corregido en la propia documentación antes de cerrar el punto, pero como recordatorio: **antes de afirmar una magnitud o severidad, comprobar el agregado, no solo los casos sueltos que motivaron la inspección** — mismo espíritu que `[[feedback_verificar_heuristicas_numericas]]`, aplicado esta vez a la severidad de un hallazgo, no solo a si un algoritmo funciona.

**EXACTO PUNTO DE RETOMADA**: no queda ningún trabajo a medias de lo commiteado — cada punto de la lista de arriba está cerrado, verificado (batería de regresión + build de referencia en cada cambio de producción) y documentado. Lo único explícitamente anotado para continuar es el **punto 8** (autovector cero en el 5º caso de `TestJordan01.java`, ver sección de arriba para el detalle y el siguiente paso sugerido) — el usuario pidió explícitamente anotarlo y parar aquí, no seguir investigándolo ahora.

**Candidatos grandes heredados, sin cambios**: sustitución de GnuPlot/JavaPlot por Jzy3D (preferido)/XChart — investigado, no implementado, 31 ficheros afectados; layout `double[]`/Vector API (`jdk.incubator.vector`) — no iniciado; multiplicidad geométrica >1 en `Jordan.java` con autovalores imprecisos — mismo problema de fondo que el punto 8, mejorado pero no resuelto del todo por los puntos 3-4; la pasada dedicada de Matemáticas Aplicadas y la revisión de Física/Mecánica Cuántica siguen reservadas para el final de la revisión completa (ver la nota de secuenciación de roles, al principio de este documento).

## SESIÓN PAUSADA — Decimoséptima sesión (5 agosto 2026)

Sesión corta: retomado y cerrado el único candidato anotado al pausar la Decimosexta sesión (autovector cero en el 5º caso de `TestJordan01`, ver sección "Autovector cero en el 5º caso de `TestJordan01`... CERRADO" arriba). **Sin cambios de código ni de VERSION** — la investigación concluyó que el comportamiento actual ya es correcto (falla alto con mensaje claro vía `checkReconstruction()`), decisión del usuario de cerrar solo con documentación. Un único commit de documentación.

**EXACTO PUNTO DE RETOMADA**: no queda ningún candidato concreto abierto con base para arrancar sin decidir primero con el usuario. **Candidatos grandes heredados, sin cambios**: sustitución de GnuPlot/JavaPlot por Jzy3D (preferido)/XChart — investigado, no implementado, 31 ficheros afectados; layout `double[]`/Vector API (`jdk.incubator.vector`) — no iniciado; multiplicidad geométrica >1 en `Jordan.java` con autovalores imprecisos — confirmado techo de precisión inherente (no arreglable con más precisión de root-finding, ver sección de arriba), el mecanismo de "fallar alto" ya cubre el caso; la pasada dedicada de Matemáticas Aplicadas y la revisión de Física/Mecánica Cuántica siguen reservadas para el final de la revisión completa (ver la nota de secuenciación de roles, al principio de este documento).

## Layout `double[]`/Vector API — reconocimiento inicial y primer paso (Decimoséptima sesión, continuación, 5 agosto 2026)

Retomado a petición del usuario el candidato heredado "layout `double[]`/Vector API (`jdk.incubator.vector`)", nunca antes empezado. Antes de proponer nada, reconocimiento con un agente `Explore` (solo lectura) sobre `Complex.java`/`MatrixComplex.java`/`VectorComplex.java`.

**Hallazgos que cambian el tamaño real del candidato**:
- `Complex` no son 2 `double`: son 5 campos (`rep`,`imp`,`mod`,`pha`,`cre`), sincronizados vía `setPolCoord()`/`setRecCoord()` en cada mutación — un `double[]` Re/Im plano no basta sin rediseñar esa sincronización.
- Ya existe una familia `plusEq`/`minusEq`/`timesEq`/`dividesEq` (mutadores in-place, sin alocar) añadida en una sesión anterior explícitamente para hot loops tipo acumulador — usada ya en `ComplexFunctions.java` (`acc.plusEq(a.times(b))`), pero **el hot path canónico `MatrixComplex.times(MatrixComplex)` (triple bucle O(n³)) todavía no la usaba**.
- **Bloqueador de infraestructura**: el proyecto compila con compliance Java **1.8** (`.settings/org.eclipse.jdt.core.prefs`). `jdk.incubator.vector` exige JDK 16+ y `--add-modules jdk.incubator.vector` — decisión de infraestructura previa a cualquier código vectorizado real, no tocada esta sesión.
- No hay JMH, solo una clase `Chronometer` casera (sin fuente en el repo, solo `.class`) usada en 45+ ficheros — única herramienta de medición disponible.
- `VectorComplex extends MatrixComplex`, reutiliza el mismo `complexMatrix` como fila 1×N — cualquier cambio de layout en `MatrixComplex` se propaga automáticamente.
- Tamaño real si se migrara el layout de forma consistente: **~13.700 líneas** (`Complex`+`MatrixComplex` núcleo+extraídas+`Eigenspace`+`VectorComplex`), no solo los 3 ficheros nombrados originalmente en el candidato.

**Decisión del usuario, con estos datos por delante**: empezar por la ganancia rápida — cablear las `*Eq` ya existentes en `MatrixComplex.times(MatrixComplex)`, sin tocar layout ni JDK, antes de decidir si se sigue con algo más grande.

## `MatrixComplex.times(MatrixComplex)` — acumulación in-place vía `plusEq()` (commit pendiente, VERSION 1.49, misma sesión)

El bucle interior hacía `resultMatrix.complexMatrix[rowf][colf] = resultMatrix.complexMatrix[rowf][colf].plus(this.complexMatrix[rowf][iter].times(cMatrix.complexMatrix[iter][colf]))` — 2 allocations de `Complex` nuevas por iteración (`times()` y `plus()`) más una lectura+escritura de array redundante en cada paso. Cambiado a acumular in-place con `plusEq()` sobre la celda ya preinicializada a `0+0i` por el propio constructor de `resultMatrix` — mismo idioma acumulador que ya usa `ComplexFunctions.java` en toda la familia de funciones especiales, aplicado por primera vez al hot path propio de esta clase. Reduce a la mitad las allocations del bucle interior (solo queda el producto de `times()`) y elimina la escritura de array redundante.

**Verificación**:
- Corrección: salida byte a byte idéntica contra un build de referencia desde `HEAD` en un producto 4×4·4×4 fijo (driver temporal `ScratchTimesVerify01.java`, borrado tras medir).
- Rendimiento: driver temporal `ScratchTimesBench01.java` (borrado tras medir) con `Chronometer` (matrices cuadradas 50-300, 10 repeticiones, warmup) — mejora de **~5-15% en tiempo de pared** según el tamaño, y **menos varianza entre ejecuciones** (menos allocations → menos presión de GC), la ganancia esperada y modesta al eliminar solo las allocations, ya que el recómputo trigonométrico por suma (`setPolCoord()` dentro de `plusEq()`) sigue dominando el coste y esta sesión no lo toca.
- Regresión: batería de **143 ficheros** (todo `TestComplex/*.java` que invoca `.times(`) comparando exit codes contra un build de referencia desde `HEAD` — **0 regresiones reales**. 2 mismatches aparentes (`TestDeterminant01`/`TestLaplace01`) investigados y descartados: trazados a varianza preexistente de timeout en `determinantAdj()` (expansión de cofactores O(n!), que NO llama a este método) sobre una matriz aleatoria 11×11 no determinista — confirmado que los mismatches ocurren en AMBAS direcciones entre los dos ficheros, y que una medición aislada de `determinantAdj()` solo ya tarda ~8.6s, justo al borde del timeout de 10s usado en la batería. `matesJosete.java` falla igual en ambos builds (ya documentado como roto preexistente, sin relación).

`MatrixComplex.VERSION`: `1.48→1.49`.

## `MatrixComplexFunctions.sqrtTriangular()` — mismo patrón `plusEq()`, con una precaución extra (commit pendiente, VERSION 1.50, misma sesión)

Retomado el candidato a petición del usuario para seguir en `MatrixComplexFunctions.java`. Lectura completa del fichero (1418 líneas) antes de tocar nada: al contrario de lo que sugería el recuento inicial del reconocimiento ("64 llamadas aritméticas en 9 bucles anidados"), casi todo el fichero opera a nivel de MATRIZ completa (`someMat.plus/times/divides(...)`), no con acumuladores `Complex` sueltos — ese recuento contaba llamadas a nivel de matriz, no el patrón concreto que se arregló en `times()`. El único acumulador `Complex` genuino del fichero está en `sqrtTriangular()` (recurrencia de Parlett, raíz cuadrada de matriz triangular usada por `logm()`): `Complex sum = Complex.ZERO; ... sum = sum.plus(...)`.

Presentado el hallazgo al usuario con 3 opciones (solo este arreglo pequeño / dar el paso grande de un `*Eq` a nivel de `MatrixComplex` para acelerar de verdad los bucles de Taylor-Mercator, que son el coste real dominante del fichero / dejar el fichero y pasar a otro candidato) — **decisión: solo el arreglo pequeño**, coherente con el criterio de "ganancia rápida" ya establecido.

**El cambio no es un simple `plus()`→`plusEq()`**: el acumulador arrancaba en `Complex.ZERO`, la constante compartida de la librería — `plusEq()` muta su receptor in-place, así que aplicarlo directamente sobre `Complex.ZERO` habría corrompido esa constante para cualquier otro llamador de la JVM (el propio Javadoc de `plusEq()` avisa explícitamente de este riesgo). Cambiado el valor inicial a una instancia privada (`new Complex()`) antes de acumular con `plusEq()`.

**Verificación**:
- Corrección: salida de `logm()` byte a byte idéntica contra un build de referencia desde `HEAD` en una matriz 4×4 defectuosa fija (driver temporal `ScratchLogmVerify01.java`, borrado tras medir).
- Regresión: batería de **55 ficheros** (todo `TestComplex/*.java` que invoca la familia exp/sin/cos/tan/log/logm/sqrt) contra un build de referencia desde `HEAD` — **0 regresiones reales**. 2 mismatches aparentes investigados:
  - `TestLaplace01`: mismo tipo de varianza de timeout preexistente ya diagnosticada en la batería de `times()` (VERSION 1.49), no relacionada.
  - `TestTaylorSeries08`: **hallazgo genuinamente distinto**, un bug preexistente en el propio fichero de test (no en código de producción) — `check1()` llama `dmat.D().copy()` sin comprobar antes `dmat.isDiagonalizable()` (a diferencia de todos los demás sitios del proyecto, que sí comprueban), y con una matriz aleatoria sin semilla que resulta no diagonalizable, `dmat.D()` devuelve `null` y explota con `NullPointerException`. Medido con 20 ejecuciones por build antes de concluir nada: REF falla 1/20, MOD falla 2/20 — mismo orden de magnitud, diferencia dentro del ruido estadístico esperable para una muestra tan pequeña, confirmando que ocurre en AMBOS builds a tasa similar, sin relación con el cambio de `sqrtTriangular()`. A petición del usuario, arreglado en el momento (guard `if (!dmat.isDiagonalizable())` antes de `dmat.D()`, mismo patrón ya usado en el resto del proyecto) — verificado con 30 ejecuciones tras el fix, 0 fallos.

`MatrixComplex.VERSION`: `1.49→1.50`.

**EXACTO PUNTO DE RETOMADA**: el candidato "ganancia rápida con `*Eq`" está agotado en los dos hot paths de acumulador `Complex` identificados (`times()` y `sqrtTriangular()`) — no queda ningún otro acumulador `Complex` suelto sin tocar en el árbol revisado hasta ahora. Los dos caminos grandes que quedan abiertos, sin decidir: (1) dar el paso de diseñar un `*Eq` equivalente a nivel de `MatrixComplex` para acelerar los bucles de Taylor/Mercator (el coste real dominante de `MatrixComplexFunctions.java`, no tocado esta sesión); (2) la decisión de infraestructura (subir compliance del proyecto de 1.8 a 16+/17+ para evaluar `jdk.incubator.vector` de verdad).

## SESIÓN PAUSADA — Decimoséptima sesión, continuación (5-6 agosto 2026), a petición del usuario ("Paramos por ahora")

Todo commiteado y pusheado a `origin/master` (confirmado con `git status`/`git fetch` antes de cerrar — árbol trackeado limpio salvo los tres mismos ficheros ajenos de siempre: `Claude/ClaudeRevisionComplexArith.txt`, `src/TestComplex/TestEigenV22.java`, `src/TestComplex/TestRoots01.java`, presentes ya al empezar la sesión, no tocados).

**Resumen de esta continuación** (retomada tras el cierre del candidato "autovector cero", ver secciones de arriba):
1. Candidato heredado "layout `double[]`/Vector API" retomado a petición del usuario — reconocimiento con `Explore` reveló un candidato mucho más grande de lo asumido (`Complex` tiene 5 campos no 2; bloqueador de compliance Java 1.8 para `jdk.incubator.vector`; ~13.700 líneas si se migra el layout de forma consistente).
2. Decisión del usuario: empezar por la ganancia rápida ya disponible en la librería (la familia `*Eq` de `Complex`, sin tocar layout ni JDK) en vez de comprometerse a algo grande.
3. `MatrixComplex.times(MatrixComplex)` (VERSION 1.49, commit `1069641`): acumulación in-place vía `plusEq()`, ~5-15% más rápido, menos varianza por GC, 0 regresiones en batería de 143 ficheros.
4. `MatrixComplexFunctions.sqrtTriangular()` (VERSION 1.50, commit `d538893`): mismo patrón, con la precaución de no mutar `Complex.ZERO` (constante compartida). 0 regresiones en batería de 55 ficheros; de propina, arreglado un bug preexistente genuino en `TestTaylorSeries08.java` (NPE sin guard `isDiagonalizable()`).
5. Confirmado que el candidato "ganancia rápida con `*Eq`" está agotado: no queda ningún otro acumulador `Complex` suelto en el árbol revisado (`Complex.java`, `MatrixComplex.java` núcleo, `MatrixComplexFunctions.java`) sin tocar.

**Lección de proceso, para no repetir**: el reconocimiento inicial (recuento de "llamadas aritméticas dentro de bucles anidados" vía grep) sobreestimó cuántos acumuladores `Complex` sueltos había en `MatrixComplexFunctions.java` — casi todas esas llamadas eran a nivel de MATRIZ completa (`someMat.plus/times/divides(...)`), no el patrón concreto de `times()`. Un recuento por grep de "líneas con `.plus(`/`.times(`" no distingue "acumulador `Complex` en un bucle" de "llamada a nivel de matriz dentro de un bucle de convergencia" — hace falta leer el fichero para confirmar cuál es cuál antes de dimensionar el trabajo. Ninguna decisión se tomó mal por esto (se leyó el fichero completo antes de tocar código), pero vale la pena recordarlo para no fiarse de un recuento por grep como estimación de alcance en el futuro.

**EXACTO PUNTO DE RETOMADA**: no queda ningún trabajo a medias. El candidato "layout `double[]`/Vector API" tiene dos caminos abiertos sin decidir, ninguno con base concreta para arrancar sin antes decidir con el usuario cuál (o si seguir con otro candidato distinto de la lista heredada):
- **Camino A — más grande, mismo espíritu**: diseñar un `*Eq` equivalente a nivel de `MatrixComplex` (`plusEq(MatrixComplex)`/`timesEq(MatrixComplex)` o similar) para acelerar de verdad los bucles `do-while` de Taylor/Mercator (`exp_`, `trigonTaylor`, `trigonHyperbolycTaylor`, `logTaylor`, `logMercator`, `logm`, `logHat`) — el coste real dominante de `MatrixComplexFunctions.java`, ninguno tocado todavía. Requiere diseño nuevo (API que no existe hoy), más riesgo que lo hecho hasta ahora.
- **Camino B — decisión de infraestructura**: subir el compliance del proyecto de Java 1.8 a 16+/17+ (`.settings/org.eclipse.jdt.core.prefs`) para poder evaluar `jdk.incubator.vector` de verdad — bloqueante para cualquier vectorización SIMD real, pero es un cambio de infraestructura de todo el proyecto, no de una clase, con más superficie de riesgo.

**Candidatos grandes heredados, sin cambios**: sustitución de GnuPlot/JavaPlot por Jzy3D (preferido)/XChart — investigado, no implementado, 31 ficheros afectados; multiplicidad geométrica >1 en `Jordan.java` con autovalores imprecisos — techo de precisión inherente confirmado, mecanismo de "fallar alto" ya lo cubre; la pasada dedicada de Matemáticas Aplicadas y la revisión de Física/Mecánica Cuántica siguen reservadas para el final de la revisión completa (ver la nota de secuenciación de roles, al principio de este documento).

---

# DECIMOCTAVA SESIÓN — `*Eq` a nivel `MatrixComplex` (6 agosto 2026), EN CURSO

Retomado el candidato "Camino A" anotado al pausar la Decimoséptima sesión: diseñar un idioma `*Eq(MatrixComplex)` equivalente al ya existente a nivel `Complex`, para acelerar los bucles Taylor/Mercator de `MatrixComplexFunctions.java` (el coste real dominante del fichero, no tocado en la sesión anterior).

## Reconocimiento (agente `Explore`, solo lectura, antes de tocar código)

Antes de diseñar la API se lanzó un agente de reconocimiento sobre `MatrixComplex.java`/`MatrixComplexFunctions.java`. Hallazgos clave:
- `MatrixComplex.complexMatrix` es `Complex[][]` público, sin dimensiones cacheadas aparte. `times(MatrixComplex)` (VERSION 1.49) ya usa `Complex.plusEq()` celda a celda sobre un buffer `resultMatrix` nuevo, pero sigue devolviendo una `MatrixComplex` nueva — no existe ningún `*Eq(MatrixComplex)` hoy.
- **No hay ninguna constante compartida** tipo `MatrixComplex.ZERO`/`IDENTITY` (a diferencia de `Complex.ZERO`, que sí motivó una precaución en `sqrtTriangular()`, VERSION 1.50) — `eye()`/`diagonal()` construyen y devuelven una matriz nueva cada vez.
- **Único alias real detectado**: `normalThis = m` en `trigonTaylor` (asignación de referencia al parámetro de entrada, nunca mutado hoy) — cualquier `*Eq` nuevo debe garantizar que solo muta el receptor, nunca el argumento, igual que `Complex.*Eq`.
- `plusEq(MatrixComplex)`/`minusEq(MatrixComplex)` son triviales (elementwise, bajo riesgo). `timesEq(MatrixComplex)` NO lo es: un producto in-place genuino necesita buffer temporal (no se puede sobrescribir una celda de `this` mientras otras celdas de la misma fila/columna aún hacen falta) — decisión de diseño aplazada a una fase propia.
- 7 métodos objetivo (`exp_`, `trigonTaylor`, `trigonHyperbolycTaylor`, `logTaylor`, `logMercator`, `logm`, `logHat`), ~44 call-sites, batería de 11 ficheros de test ya existente para verificar byte a byte.

## Plan de fases acordado con el usuario

1. `plusEq(MatrixComplex)`/`minusEq(MatrixComplex)` — diseño e implementación, mismo contrato que `Complex.*Eq`.
2. Cablearlos en los 5 acumuladores `plus` de los 7 métodos Taylor/Mercator.
3. Decisión de diseño para `timesEq(MatrixComplex)` (azúcar sintáctica vs. in-place real con buffer) antes de implementar.
4. Cablear el `timesEq` elegido en los 2 acumuladores `times` de los 7 métodos.
5. Verificación final agregada + benchmark `Chronometer` antes/después.

Un commit por fase, `VERSION` de `MatrixComplex`/`MatrixComplexFunctions` incrementada en cada fase que toque código.

## Fase 1 — `plusEq(MatrixComplex)`/`minusEq(MatrixComplex)` (commit pendiente, VERSION 1.51)

Implementados en `MatrixComplex.java`, inmediatamente después de `dividesright()` (fin del bloque de aritmética básica), con el mismo formato de sección `IN-PLACE (MUTATING) ARITHMETIC OPERATIONS` que ya usa `Complex.java`. Contrato idéntico al de `Complex.plusEq`/`minusEq`: mutan `this` celda a celda delegando en `Complex.plusEq()`/`minusEq()` (nunca reasignan `this.complexMatrix`, nunca alocan una `MatrixComplex` nueva), leen sin mutar el argumento, devuelven `this` para encadenar, validan dimensiones igual que `plus()`/`minus()` (mismo mensaje de excepción).

**Verificación** (driver temporal `ScratchMatrixEqVerify01.java`, borrado tras medir): `plusEq`/`minusEq` producen resultado idéntico a `plus()`/`minus()`; el argumento pasado no se muta; encadenado `c.plusEq(b).minusEq(b)` devuelve la misma identidad de objeto y hace round-trip exacto al valor original; `plusEq` con dimensiones incompatibles lanza `IllegalArgumentException` igual que `plus()`. Todos los checks pasaron. No se ha tocado todavía ningún caller — `MatrixComplexFunctions.java` queda para la Fase 2.

`MatrixComplex.VERSION`: `1.50→1.51`.

## Fase 2 — cablear `plusEq(MatrixComplex)` en los 5 acumuladores `plus` de los 7 métodos Taylor/Mercator (commit pendiente, VERSION 1.52)

Reemplazado `acc = acc.plus(term)` por `acc.plusEq(term)` en los 7 métodos identificados por el reconocimiento: `exp_` (línea 93), `trigonTaylor` (línea 174, compartido por `sinTaylor`/`cosTaylor`), `trigonHyperbolycTaylor` (línea 469, compartido por `sinhTaylor`/`coshTaylor`), `logTaylor` (línea 793), `logMercator` (línea 949), `logm` (línea 1221), `logHat` (línea 1028). En todos los casos el acumulador era ya una instancia propia por llamada (recién construida o `.copy()`), nunca compartida ni el propio parámetro de entrada `m`/`normalThis` — no hizo falta ninguna precaución de aliasing como la de `Complex.ZERO` en VERSION 1.50.

**Verificación** (dos vías, ambos drivers/comparaciones borrados tras medir):
1. **Driver de matriz fija** (`ScratchTaylorMercatorVerify01.java`) llamando a los 9 delegadores públicos (`exp_`, `sinTaylor`, `cosTaylor`, `sinhTaylor`, `coshTaylor`, `logTaylor`, `logMercator`, `logHat`, `logm`) sobre dos matrices 3×3 fijas (una general para las funciones enteras, una cercana a la identidad para las series de logaritmo) — salida byte a byte idéntica contra un build de referencia desde `HEAD` (worktree separado en `git worktree add`).
2. **Batería de 11 ficheros** (`TestComplex/*.java` que ejercitan estos 7 métodos: `TestLogTaylorAudit01`, `TestTaylorLogExp03a/b`, `TestTaylorSeries01/02/03/04/07`, `TestLogmAudit01`, `TestMatrixComplex01`, `TestLogDispatch01`) — **0 regresiones**: exit codes idénticos en los 11 contra el mismo build de referencia. Varios ficheros mostraron diffs de contenido al inspeccionar la salida completa; investigados y descartados: matrices aleatorias sin semilla (`initMatrixRandomInt()`, confirmado en `TestTaylorLogExp03a.java:209`) y timestamps de `elapsed=Xms` en los logs, no el cambio de código — confirmado con `TestTaylorSeries01` (matriz fija, determinista): mismo stack trace exacto en ambos builds, un fallo preexistente y no relacionado (`Eigenspace.setEigenvectors()`, alcanzado vía el fallback de diagonalización de `exp()` antes de llegar siquiera a `exp_()`).

`timesEq(MatrixComplex)` para los 2 acumuladores `times` (`powMatrix` en los 7 métodos) sigue aplazado a su propia fase, según lo anotado en VERSION 1.51.

`MatrixComplex.VERSION`: `1.51→1.52`.

**EXACTO PUNTO DE RETOMADA**: Fases 1 y 2 cerradas. Queda por decidir con el usuario el diseño de `timesEq(MatrixComplex)` (Fase 3: azúcar sintáctica vs. in-place real con buffer) antes de tocar código de nuevo.

## Fase 3 — `timesEq(MatrixComplex)`, diseño "azúcar sintáctica" (commit pendiente, VERSION 1.53)

Decisión del usuario, con las dos opciones presentadas: **azúcar sintáctica primero, lo simple**. Implementado en `MatrixComplex.java`, dentro de la misma sección `IN-PLACE (MUTATING) ARITHMETIC OPERATIONS`, justo después de `minusEq(MatrixComplex)`: `this.complexMatrix = this.times(cMatrix).complexMatrix; return this;`. Ahorra al llamador la reasignación de su propia variable `MatrixComplex` y el churn del objeto envoltorio (`powMatrix.timesEq(x)` en vez de `powMatrix = powMatrix.times(x)`), pero **sigue alocando un `complexMatrix` completo internamente** vía `times()` — un producto in-place real necesitaría un buffer temporal (fila o matriz), porque no se puede sobrescribir una celda de `this` mientras otras celdas de la misma fila/columna aún hacen falta para el resto del producto. Ese paso queda como posible trabajo futuro, no esta fase. Seguro incluso cuando el argumento es `this` mismo (elevar al cuadrado in-place): `times()` calcula el producto completo a partir del `complexMatrix` original antes de que este método lo reasigne, sin riesgo de leer después de escribir.

Se actualizó también el comentario de cabecera de la sección `IN-PLACE` para dejar explícita esta distinción (`plusEq`/`minusEq` son de alocación cero de verdad; `timesEq` no, es azúcar sintáctica).

**Verificación** (driver temporal `ScratchTimesEqVerify01.java`, borrado tras medir): resultado idéntico a `times()`; devuelve `this` (misma identidad de objeto); el argumento no se muta; `timesEq(this)` (elevar al cuadrado in-place) coincide con `times(this)`; encadenado `timesEq(b).timesEq(b)` coincide con `times(b).times(b)`. Todos los checks pasaron. No cableado todavía en ningún llamador — los 2 acumuladores `times` (`powMatrix`) de los 7 métodos Taylor/Mercator quedan para la Fase 4.

`MatrixComplex.VERSION`: `1.52→1.53`.

**EXACTO PUNTO DE RETOMADA**: Fases 1, 2 y 3 cerradas. Queda la Fase 4 (cablear `timesEq` en los 2 acumuladores `times` de los 7 métodos) y la Fase 5 (verificación final agregada + benchmark) del plan original, sin empezar.

## Fase 4 — cablear `timesEq(MatrixComplex)` en los 10 sitios de acumulador `times` (commit pendiente, VERSION 1.54)

Reemplazado `powMatrix = powMatrix.times(x)` por `powMatrix.timesEq(x)` en los 10 call-sites de los 7 métodos: `exp_` (1 sitio), `trigonTaylor` (3 sitios, compartido por `sinTaylor`/`cosTaylor`), `trigonHyperbolycTaylor` (2 sitios, compartido por `sinhTaylor`/`coshTaylor`), `logTaylor` (1), `logMercator` (1), `logm` (1), `logHat` (1, el único producto doble encadenado: `powMat.timesEq(terMat).timesEq(terMat)`). Mismo hallazgo que la Fase 2: todos los acumuladores `powMatrix`/`powMat` eran ya instancias propias por llamada, nunca el parámetro de entrada del método — no hizo falta ninguna precaución de aliasing. Como ya se documentó en VERSION 1.53, esta fase **no** elimina la alocación interna por iteración (`timesEq()` sigue siendo azúcar sintáctica) — solo elimina la reasignación de variable/churn del objeto envoltorio en los 10 sitios.

**Verificación** (mismas dos vías que la Fase 2, drivers borrados tras medir): driver de matriz fija (9 delegadores públicos sobre 2 matrices 3×3) con salida byte a byte idéntica contra un build de referencia desde `HEAD`; batería de los mismos 11 ficheros con exit codes idénticos en los 11 (0 regresiones). `TestTaylorSeries01` (el único fichero cuya ruta de fallo usa una matriz fija, determinista, no aleatoria) produjo el mismo stack trace exacto en ambos builds — confirma el mismo fallo preexistente y no relacionado de `Eigenspace.setEigenvectors()` ya diagnosticado en la Fase 2, no uno nuevo introducido por este cambio.

`MatrixComplex.VERSION`: `1.53→1.54`.

**EXACTO PUNTO DE RETOMADA**: Las 4 fases del candidato "*Eq a nivel MatrixComplex" (diseño+`plusEq`/`minusEq`, cablear `plusEq`, diseño+`timesEq`, cablear `timesEq`) están cerradas. Queda la Fase 5 (verificación final agregada + benchmark `Chronometer` antes/después) del plan original, sin empezar — o decidir con el usuario si se considera el candidato suficientemente cerrado sin ella.

## Fase 5 — benchmark antes/después, cierre del candidato (sin cambios de código de producción)

**Corrección de proceso, importante**: al preparar el benchmark se descubrió que la matriz 3×3 cercana a la identidad usada en los drivers de verificación byte a byte de las Fases 2 y 4 (`ScratchTaylorMercatorVerify01`/`02`) hacía fallar `logm()` (`Schurfactor` no la factoriza) **en ambos builds por igual** — el "IDENTICAL" de esas verificaciones era, para `logm()` en concreto, dos fallos idénticos, no dos éxitos idénticos. Confirmado con dos drivers nuevos (`ScratchLogmIsolationCheck01.java`, `ScratchLogmIsolationCheck02.java`, conservados por petición del usuario, ver más abajo) que **el mismo fallo ya existe en el commit base anterior a esta sesión (`894ec62`)** — no es una regresión de las Fases 1-4, es una limitación preexistente y ya documentada de `Schurfactor` (ver la nota "KNOWN LIMITATION" en `TestLogmAudit01.java`). La conclusión de "0 regresiones" de las Fases 2 y 4 sigue siendo válida (ambos builds fallan exactamente igual, que es lo que importa para detectar una regresión), pero la redacción de esas secciones sobreclamaba "verificado" para `logm()` en ese caso concreto sin haber confirmado que el resultado fuera un éxito y no un fallo compartido. Para el benchmark se usó en su lugar la matriz "diagonalizable 3x3" ya conocida de `TestLogmAudit01.java` (`new MatrixComplex("2,0,0;0,3,4;0,4,9")`), con la que `logm()` sí converge.

**Corrección de convención de la sesión (petición explícita del usuario, ver [[feedback_no_borrar_tests_creados]])**: a partir de este punto de la sesión, los ficheros `.java` de verificación/benchmark creados **ya no se borran** — se conservan en `src/TestComplex/`. Revierte el patrón de "borrado tras medir" seguido en las Fases 1-4 de esta misma sesión y en sesiones anteriores. Ficheros conservados de esta fase: `ScratchTaylorMercatorBench01.java` (benchmark de los 9 delegadores), `ScratchLogmIsolationCheck01.java`/`02.java` (drivers que aislaron el hallazgo de `Schurfactor` de arriba).

**Benchmark**: driver `ScratchTaylorMercatorBench01.java`, matrices fijas 8×8 (generadas por fórmula determinista `sin`/`cos`, sin aleatoriedad) para las 5 funciones enteras (`exp_`, `sinTaylor`, `cosTaylor`, `sinhTaylor`, `coshTaylor`) y para `logTaylor`/`logMercator`/`logHat`; matriz 3×3 de `TestLogmAudit01` para `logm`. 3 warmup + 15 repeticiones cronometradas por función, medidas con `System.nanoTime()`, 3 corridas completas por build para comprobar estabilidad. `REF` = commit `894ec62` (base antes de esta sesión, ya incluye el `plusEq()` de `times()`/`sqrtTriangular()` de la sesión anterior); `MOD` = `HEAD` actual (`ddf5850`, Fases 1-4 de hoy).

**Resultado**: **sin diferencia medible fuera del ruido de ejecución** (~2-5% en cualquier dirección entre corridas, sin sesgo consistente) en ninguna de las 9 funciones. Esto es coherente con lo ya documentado, no una sorpresa: las Fases 1-4 de hoy optimizaron el **acumulador externo** de cada bucle (`expMatrix`/`trigonMatrix`/`logMatrix`/`sumMat` vía `plusEq`, y el churn de variable de `powMatrix` vía `timesEq`, azúcar sintáctica que sigue alocando internamente) — un coste de orden $O(n^2)$ por iteración. El coste real dominante de estos bucles es el producto matriz-matriz interno de `times()` ($O(n^3)$, con recómputo trigonométrico por celda vía `setPolCoord()` dentro de cada `Complex.plusEq()`), que esta sesión no ha tocado. Para $N=8$, el acumulador externo ya era una fracción pequeña del coste total antes de esta sesión, así que reducir su alocación no se traduce en un tiempo de pared medible a esta escala. Confirma cuantitativamente lo que ya se anotó como "camino A pendiente" en la Fase 3: la ganancia de rendimiento real, si se quiere seguir por esta vía, está en `times()` mismo (posible `*Eq` a nivel `MatrixComplex` con buffer reutilizable, o atacar el recómputo trigonométrico de `setPolCoord()`), no en el nivel de acumulador ya cableado.

**Decisión del usuario**: benchmark rápido y cerrar. Candidato "*Eq a nivel MatrixComplex" **CERRADO** con las 4 fases hechas (Fases 1-4, `MatrixComplex.VERSION` 1.50→1.54) más esta medición. Ganancia real conseguida: menos alocaciones/objetos por iteración (mejor para el GC, confirmado cualitativamente en la Fase de `times()` de la sesión anterior con "menos varianza entre ejecuciones"), sin ganancia de tiempo de pared medible en los bucles Taylor/Mercator a este tamaño de matriz. No se ha tocado código de producción en esta Fase 5, solo medición — sin cambio de `VERSION`.

**EXACTO PUNTO DE RETOMADA**: candidato cerrado del todo. Candidatos grandes heredados, sin cambios: sustitución de GnuPlot/JavaPlot por Jzy3D/XChart; multiplicidad geométrica >1 en `Jordan.java` con autovalores imprecisos (techo de precisión inherente, ya cubierto por fallo alto); un posible `*Eq(MatrixComplex)` con buffer reutilizable a nivel de `times()` (nuevo candidato, más pequeño, anotado por esta Fase 5, no decidido si perseguir); decisión de infraestructura de compliance Java 1.8→16+/17+ para `jdk.incubator.vector`; la pasada dedicada de Matemáticas Aplicadas y la revisión de Física/Mecánica Cuántica siguen reservadas para el final de la revisión completa.

---

# Investigación del bug de `Schurfactor` (Decimoctava sesión, continuación, 6 agosto 2026)

A petición del usuario ("git push e investigar el bug de Schurfactor"), tras el `git push` de los commits de la Fase 1-5, se investigó a fondo el fallo de `Schurfactor`/`logm()` descubierto durante la Fase 5 (ver arriba). El usuario, con las opciones A (fallo-alto de bajo riesgo)/B (revisar la heurística de tolerancia)/C (solo documentar) presentadas, corrigió primero un detalle personal (es Ingeniero de Telecomunicaciones, Plan 64 M2, ETSIT-UPM — el proyecto llegará a tratamiento de señal más adelante) y luego eligió explícitamente **A+B**, con una regla general para el proyecto: **"prefiero siempre arreglar para no tropezar de nuevo con esos fallos. Arreglar o marcar cómo irresoluble. Buscar siempre el punto y final, dentro de un coste razonable."**

## Cadena causal exacta (4 drivers de diagnóstico, conservados en `src/TestComplex/`: `ScratchSchurfactorDiag01-04.java`)

1. `Eigenspace.eigenval()` agrupa autovalores consecutivos por DISTANCIA (VERSION 1.10) con tolerancia `GROUPING_TOL_FACTOR(0.5) × 10^(-bestNumDecs())`.
2. `bestNumDecs() = floor(cond()/2)`, capado a 5 (VERSION del propio `MatrixComplex`). Para una matriz **bien condicionada** (`cond()` cerca de 1 — cualquier matriz cercana a la identidad, no solo la de esta investigación), esto da `bestNumDecs()=0` → tolerancia = **0.5**, muy laxa en términos absolutos.
3. Confirmado con `ScratchSchurfactorDiag02.java` (compara autovalores crudos de `QRSchurfactor` contra el resultado tras agrupar): para la matriz de prueba (3×3, entradas cercanas a `diag(1.1, 0.95, 1.05)` con perturbación compleja pequeña), `cond()=1.28` → `bestNumDecs()=0` → tolerancia `0.5`. Los 3 autovalores reales son `1.101+0.014i`, `1.059-0.009i`, `0.940+0.035i` — **correctos y distintos**, separados solo `0.05-0.13`, por debajo de la tolerancia → se agrupan erróneamente en un único autovalor con multiplicidad espuria 3.
4. Ese autovalor promedio no es un autovalor real de la matriz: su sistema homogéneo da `INCONSISTENT` para las 3 "copias" → `solutions` queda enteramente nula.
5. `Eigenspace.setEigenvectors()` construye correctamente una matriz de 0 filas (esto en sí **no** es un bug — ver más abajo).
6. `Schurfactor.Schur()` llama `aMatEigen.eigenvector(0)` incondicionalmente (lo necesita para su algoritmo recursivo) → antes del fix, `ArrayIndexOutOfBoundsException` opaco desde `MatrixComplex.getRow()`.
7. `Schurfactor.factorize()` tenía un `catch (Exception excp)` genérico que tragaba esa excepción y solo imprimía un mensaje genérico, sin ninguna pista de la causa real.

**Esto es un hallazgo más específico que la limitación ya documentada** en `TestLogmAudit01.java` (que hablaba de autovalores *genuinamente repetidos* en bloques grandes). Aquí los autovalores son **distintos de verdad**, correctamente calculados — el fallo está en la heurística de agrupamiento tratando como "repetido" cualquier par de autovalores distintos separados menos de 0.5 en una matriz bien condicionada. Como el suelo de `bestNumDecs()` es 0 para **cualquier** matriz con `cond()<2` (una banda ancha, no un caso raro), el problema no está acotado a esta matriz sintética.

## Fase A — fallo-alto acotado (commit pendiente, `Eigenspace.VERSION` 1.11→1.12)

**Primer intento, revertido antes de commitear — lección de proceso importante**: el primer intento puso el guard dentro de `setEigenvectors()` (mismo sitio exacto que el guard "demasiadas filas" de VERSION 1.11), lanzando `IllegalArgumentException` si `eigenvectors.rows()==0`. **Esto rompía un caso de uso legítimo**: `Diagfactor.isDiagonaizable()` (usado por `MatrixComplex.power()`, entre otros) lee exactamente esta misma condición (`solutions` enteramente nula → `solutions.determinant()==0`) como señal NO-excepcional de "esta matriz no es diagonalizable" y hace un fallback silencioso — **sin llamar nunca a `eigenvector(idx)`**. Confirmado con una reproducción en vivo (`ScratchSchurfactorDiag03.java`): `nearIdentity.power(2)` funcionaba perfectamente ANTES de esta investigación (fallback silencioso a multiplicación de matrices), y el primer intento del guard lo habría roto, lanzando una excepción donde antes había un resultado correcto. Detectado **antes de comitear**, gracias a probar explícitamente el caso `power(2)` además del caso que motivó la investigación (`Schurfactor`) — ver `ScratchSchurfactorDiag04.java` para la comparación lado a lado que lo confirmó.

**Fix correcto, aplicado**: el guard se movió a `Eigenspace.eigenvector(int idx)` — el punto real donde faltar un autovector es un problema (para el llamador que lo pide explícitamente, como `Schurfactor.Schur()`), no en la construcción de `Eigenspace` en sí. `setEigenvectors()` se dejó sin tocar (0 filas sigue siendo un resultado legítimo a ese nivel). Además, `Schurfactor.factorize()` ya no traga la excepción real: el mensaje impreso ahora incluye la causa (`excp.getClass().getSimpleName() + ": " + excp.getMessage()`).

**Verificación**:
- `ScratchSchurfactorDiag01.java` (llamada directa a `eigenvector(0)`, el caso que crasheaba): ahora lanza un mensaje diagnóstico claro en vez del `ArrayIndexOutOfBoundsException` opaco.
- `ScratchSchurfactorDiag03.java` (`power(2)` vía `Diagfactor`, el caso que el primer intento rompía): sigue funcionando exactamente igual, resultado byte a byte idéntico.
- `ScratchLogmIsolationCheck02.java` (secuencia completa `logTaylor`/`logMercator`/`logHat`/`logm`): mismo comportamiento que antes, salvo que el mensaje de `Schurfactor` ahora incluye la causa real.
- **Batería de 78 ficheros** (todo `TestComplex/*.java` que referencia `Eigenspace`/`Schurfactor`/`Diagfactor`/`.eigenvector(`/`.power(`, excluyendo `matesJosete.java` — roto preexistente ya documentado, sin relación) contra un build de referencia desde `HEAD` (commit `cb104b0`): **0 mismatches, exit codes idénticos en los 78** (70 éxito, 7 fallo esperado — mismo patrón que baterías anteriores de la sesión —, 1 timeout, igual en ambos builds).

`Eigenspace.VERSION`: `1.11→1.12`.

**EXACTO PUNTO DE RETOMADA**: Fase A cerrada y verificada, lista para commitear. Sigue la Fase B (barrido medido para decidir si se puede subir el suelo de `bestNumDecs()` sin reabrir falsos positivos, o marcar irresoluble).

## Fase B — suelo medido para `bestNumDecs()` (commit pendiente, `MatrixComplex.VERSION` 1.54→1.55)

El usuario, tras un momento de duda ("Me corrijo. Marcar cómo irresoluble con ese algoritmo") al ver una batería con muchos ficheros mostrando diffs de contenido (antes de confirmar que eran benignos), matizó explícitamente el alcance de "irresoluble" para el resto del proyecto: **"Se pueden intentar otros formas para arreglarlo... Irresoluble con ese algoritmo, pero no impide probar otras cosas."** — es decir, "irresoluble" nunca cierra la puerta a un enfoque distinto en el futuro, solo constata que el enfoque concreto probado no llega. Ver [[feedback_arreglar_o_marcar_irresoluble]] para la aclaración completa guardada en memoria.

**Diseño del barrido** (driver `ScratchBestNumDecsFloorSweep01.java`, conservado en `src/TestComplex/`, mismo rigor que el barrido de 75+63 casos que fijó `BEST_NUM_DECS_CAP`, ver `MatrixComplex.java`): reimplementa el agrupamiento por distancia de forma independiente (autovalores crudos de `QRSchurfactor` + el mismo algoritmo de cadena que `Eigenspace.eigenval()`) para poder medir varios candidatos de "suelo" en una sola pasada por caso, sin tener que editar `Eigenspace.java` repetidamente. Dos grupos de verdad conocida:
- **Grupo A** ("NO debería agrupar"): matrices `P·D·P*` con `P` unitaria (así `A` es normal y `cond(A)` = ratio exacto de autovalores) y `D` con 3 autovalores genuinamente **distintos** a un hueco controlado (`0.005` a `1.2`) alrededor de magnitud ~1 — 100 casos (10 huecos × 5 ensayos × 2 sabores real/complejo).
- **Grupo B** ("SÍ debería agrupar"): autovalor genuinamente repetido, tanto diagonalizable (`D` con valor repetido exacto) como defectuoso (bloque de Jordan puro), multiplicidades 2-4, magnitudes 0.5-20 — 96 casos.

**Resultado** (3 semillas distintas, resultados idénticos en las tres): con el suelo actual (0), Grupo A acierta solo **39-40%** (muchos falsos positivos — justo el bug encontrado). Subiendo el suelo:

| suelo | Grupo A (sin falso positivo) | Grupo B (recall) |
|---|---|---|
| 0 (actual) | 39-40% | 87.5% (84/96, exacto en las 3 semillas) |
| 1 | 70-73% | 87.5% (idéntico) |
| **2** | **96-97%** | **87.5% (idéntico, CERO cambio)** |
| 3 | 100% | 84.4% (81/96 — regresión real) |

**Suelo=2 es el punto medido**: mejora el Grupo A de forma masiva (39%→97%) sin tocar **en absoluto** el recall del Grupo B (exactamente 84/96 en las 3 semillas, con suelo 0 o con suelo 2 — cero diferencia). Suelo=3 llega al 100% en A pero cuesta recall en B (regresión real) — descartado por ir contra el criterio ya establecido en el proyecto ("mejorar o empatar todas las métricas a la vez", mismo criterio que fijó `tolFactor=0.5` y `BEST_NUM_DECS_CAP`). Los fallos restantes de suelo=2 en el Grupo A se concentran enteramente en el hueco más ajustado probado (`0.005`, justo en el límite de la propia tolerancia de suelo=2 — un límite inherente, no un caso representativo).

**Implementado**: nueva constante `BEST_NUM_DECS_FLOOR = 2` en `MatrixComplex.java`, junto a `BEST_NUM_DECS_CAP` (mismo formato de Javadoc con la justificación medida). `bestNumDecs()` ahora resulta de `clamp(cond()/2, FLOOR, CAP)`. Confirmado que `bestNumDecs()` solo lo usa `Eigenspace.java` (agrupamiento y `arithmeticMultiplicity()`) — sin otros llamadores en el proyecto, cambio seguro de acotar.

**Verificación**:
- La matriz original que disparó la investigación: `logm()` **ahora funciona**, resultado numéricamente coherente con `logTaylor`/`logMercator`/`logHat` (antes lanzaba excepción). `ScratchSchurfactorDiag01.java` (la reproducción directa del crash): ahora completa la primera iteración de Schur sin excepción.
- **Batería de 85 ficheros** (todo `TestComplex/*.java` que referencia `Eigenspace`/`Schurfactor`/`Diagfactor`/`.eigenvector(`/`.power(`/`Jordan`/`arithmeticMultiplicity`/`.eigenvalues(`, excluyendo `matesJosete.java`) contra un build de referencia desde `HEAD` (commit `80597d0`, Fase A): **0 mismatches de exit code en los 85**. 17 ficheros con matrices fijas (`TestJordan01/02`, `TestJordanAudit01`, `TestJordanGeomMult01`, `TestHessenberg01`, `TestQRSchur01`, `TestLogmAudit01`, `TestNullspace01`, `TestEigenspaceFallback01`, `TestEigenspaceQRCompare01`, entre otros) **byte a byte idénticos**. El resto de diffs de contenido investigados y confirmados benignos: arte ASCII aleatorio de cabeceras (`printBoxTextRandom()`, cosmético, sin relación) y matrices generadas con `initMatrixRandomInt()` sin semilla (mismo patrón de ruido ya diagnosticado en la Fase 2 de esta sesión) — ningún valor numérico de autovalor/autovector cambió en ningún fichero con matriz fija.

`MatrixComplex.VERSION`: `1.54→1.55`.

**Cierre del candidato**: la investigación del bug de `Schurfactor` queda **ARREGLADA** con Fase A (fallo-alto acotado, causa real visible) + Fase B (suelo medido que corrige el falso agrupamiento de raíz, verificado sin regresiones). No queda ningún cabo suelto de este hallazgo concreto.

## SESIÓN PAUSADA — Decimoctava sesión (6 agosto 2026), a petición del usuario ("voy a parar por ahora")

Todo commiteado y pusheado a `origin/master` (2 commits de esta última tanda: `80597d0` Fase A, `cbeb061` Fase B — confirmado con `git push` explícito a petición del usuario). Árbol trackeado limpio salvo los tres mismos ficheros ajenos de siempre (`Claude/ClaudeRevisionComplexArith.txt`, `src/TestComplex/TestEigenV22.java`, `src/TestComplex/TestRoots01.java`), presentes ya al empezar la sesión, no tocados.

**Resumen completo de la Decimoctava sesión** (una sola sesión larga, varios temas encadenados sin pausas intermedias hasta ahora):
1. Recuperación de contexto completo desde `Claude/ComplexArithRev.md` al arrancar.
2. Candidato "*Eq a nivel MatrixComplex" completado en 5 fases (commits `8087edc`/`fb440ff`/`414409d`/`ddf5850`/`cb104b0`) — ver secciones de arriba. `MatrixComplex.VERSION` 1.50→1.54. Sin ganancia de tiempo de pared medible a N=8 (las 4 fases optimizan el acumulador O(n²), no el producto O(n³) dominante), pero menos alocaciones/objetos por iteración.
3. Investigación y arreglo del bug de `Schurfactor` (Fase A commit `80597d0`, Fase B commit `cbeb061`) — falso agrupamiento de autovalores distintos-pero-próximos en matrices bien condicionadas, causa raíz en `bestNumDecs()` devolviendo 0 para `cond()<2`. Arreglado con fallo-alto acotado + suelo medido (`BEST_NUM_DECS_FLOOR=2`). `MatrixComplex.VERSION` 1.54→1.55, `Eigenspace.VERSION` 1.11→1.12.
4. Correcciones de convención de la sesión, ambas PERMANENTES para el resto del proyecto: (a) los ficheros `.java` de verificación/benchmark creados **ya no se borran** tras usarlos, se conservan en `src/TestComplex/` (ver [[feedback_no_borrar_tests_creados]]); (b) usar tildes/ñ con normalidad, el teclado del usuario es es/ES (ver [[feedback_usar_acentos_ene]]).
5. Aclaración de alcance sobre "arreglar o marcar irresoluble" (ver [[feedback_arreglar_o_marcar_irresoluble]]): "irresoluble" es siempre respecto al algoritmo/enfoque concreto probado, nunca un veredicto definitivo sobre el problema — no cierra la puerta a intentar otro enfoque en el futuro.
6. Dato de contexto del usuario: Ingeniero de Telecomunicaciones (Plan 64 M2, ETSIT-UPM) — ver [[user_telecom_engineer_background]]. Relevante para el punto 8 de abajo.

## Reconocimiento rápido (solo lectura) para la próxima sesión — 4 preguntas del usuario al cerrar

El usuario pidió explícitamente parar aquí pero dejó 4 preguntas concretas para revisar **en la próxima sesión** (no investigadas a fondo ahora, solo reconocimiento superficial para dejar la nota precisa):

1. **`Schurfactor.java` — ¿sirve para algo?** Confirmado: un único llamador en producción, `MatrixComplexFunctions.logm()` (línea ~1172). No es código muerto — es el motor real detrás del logaritmo natural de matrices (factorización de Schur + escalado-y-cuadrado inverso), justo la clase que se investigó y arregló hoy (Fase A+B de arriba). Alcance estrecho (una sola función lo usa) pero con un propósito matemático genuino, no candidato a borrado.

2. **`com.ipserc.arith.geom`** (`Line.java` 364 líneas, `Plane.java` 449 líneas, `Point.java` 120 líneas, ~933 líneas totales) — solo confirmado que existe y tiene 5 ficheros de test que lo usan (`grep` en `src/TestComplex/`). **Sin auditar el contenido** — pendiente para la próxima sesión si se quiere revisar de verdad.

3. **`com.ipserc.arith.signal`** (`Fourier.java` 1637 líneas, `Laplace.java` 977 líneas, `Sigfunc.java` 215 líneas, `Z.java` 689 líneas, ~3518 líneas totales) — 11 ficheros de test lo ejercitan (`TestFilter01-06`, `TestFourier01`, `TestLaplace01`, `TestSigfunc01`, `TestLimits01/02`). Los campos `private int N;`/`private int sampleFreq;` que citó el usuario están en `Fourier.java` (líneas 25-26), compartidos por patrón con `Laplace.java`/`Z.java` (misma plantilla de campos en las tres clases).
   - **La pregunta de la FFT, confirmada**: `Fourier.java` **no tiene ninguna FFT** (cero métodos con "fft"/"FFT" en el nombre, confirmado por grep). Solo `DFT(int)`/`DFTL(int)` — una DFT ingenua $O(n^2)$; `DFT()` tiene una optimización de simetría para señales reales (aprovecha que $X[N-k]=\overline{X[k]}$, recorta el bucle exterior a la mitad) pero sigue siendo $O(n^2)$ en el bucle interior, no $O(n \log n)$ como una FFT de Cooley-Tukey de verdad. Confirmado: no es una FFT, es una DFT directa con una optimización parcial.

4. **`Z.java` — confirmado que no está implementada de verdad**, dos problemas concretos encontrados en el reconocimiento (sin arreglar, solo detectados):
   - `DZT(int sampleFreq)` (línea 440): `Ak = Ak.plus(samples[n].times(z.power(-k)))` — el exponente depende de `k` pero **no de `n`** dentro del bucle sobre `n`, así que cada iteración interior sencillamente reescala la misma potencia fija `z^-k` por cada muestra y las suma — no es la definición de una transformada Z (que necesita `z^-n`, potencia creciente por cada muestra en el tiempo). Structuralmente no calcula lo que dice calcular.
   - `IDLT()` (línea 474): usa literalmente el núcleo exponencial de Fourier `Complex.exp(dospiN*k*n)` (`e^{i·2π·k·n/N}`), no ninguna fórmula de transformada Z inversa (que típicamente requiere integración de contorno o descomposición en fracciones parciales, matemática completamente distinta a la de Fourier).
   - **Cero cobertura de test**: ningún fichero en `src/TestComplex/` importa ni instancia `Z` (`grep` sin resultados) — a diferencia de `Fourier`/`Laplace`/`Sigfunc`, que sí tienen baterías dedicadas.
   - Todo apunta a que `Z.java` se creó copiando `Fourier.java`/`Laplace.java` como plantilla (mismos campos, misma estructura de métodos, mismos nombres de parámetro) sin adaptar nunca las matemáticas de la transformada Z real — confirma la sospecha del usuario ("no está ni mucho menos implementada").

**EXACTO PUNTO DE RETOMADA**: sin decidir aún qué hacer con estos 4 hallazgos — el usuario quiere revisarlos en la próxima sesión antes de decidir alcance/prioridad. Ninguno de los 4 se ha tocado más allá de este reconocimiento de lectura. Esto es contenido nuevo para el rol de Ingeniero de Telecomunicaciones del usuario (tratamiento de señal) — puede ser el punto de entrada natural para esa parte del proyecto, mencionada como "vendrá más adelante" en sesiones anteriores.

## Decimoctava sesión, continuación — auditoría a fondo de `Z.java`/`Laplace.java` (6 agosto 2026)

Retomado a petición del usuario: "Empecemos por Z.java, revísala a fondo ¿tiene sentido para cálculo numérico?".

### Veredicto sobre `Z.java`: NO tenía sentido para cálculo numérico, tres motivos independientes

1. **No compilaba** — confirmado compilando el fichero en aislamiento (`javac` directo, no la batería del proyecto): `z` (línea 457, `z.power(-k)`) no existe como campo/variable en ningún sitio; `duration` (líneas 465/501) es una clase que ya no existe en el proyecto — el usuario confirmó que fue sustituida por `Chronometer` hace tiempo, y `Z.java` nunca se actualizó. El fichero no se ha podido ejecutar ni una vez tal como estaba en el repo.
2. **Es una copia a medio adaptar de `Laplace.DLT()`** — confirmado por los propios `System.out.println` de `Z.java` (`"Computing Time DLT"`, nombres de método `DLT()`/`IDLT()` en vez de terminología Z) y porque justo encima del método equivalente en `Laplace.java` (línea 675-677) hay una nota del propio usuario: *"NO SE HA CONSEGUIDO OBTENER UNA APROXIMACIÓN ACEPTABLE AL CALCULO DE LA TRANSFORMADA DISCRETA DE LAPLACE SE DEJA COMENTADA"* (el código no estaba realmente comentado con `/* */`, solo documentado como intento fallido).
3. **Aunque compilara, la fórmula no era una transformada Z**: `Ak = Ak.plus(samples[n]·z^(-k))` — el exponente dependía de `k` (frecuencia), no de `n` (tiempo); la definición real necesita `z^{-n}` por muestra.

### Hallazgo adicional, más grave, al investigar `Laplace.DLT()`/`IDLT()` como referencia

`IDLT()` en `Laplace.java` (y por herencia de copia, en `Z.java`) usaba `Complex.exp(double)` para el núcleo de la transformada inversa. Esa sobrecarga (`ComplexFunctions.exp(double d)`: `new Complex(d)` con parte imaginaria CERO, luego exponencial) calcula la **exponencial real** $e^x$, no $e^{i\theta}$ — comparado con `Fourier.IDFT()` (correcto: usa `Complex.exp(Complex)` sobre un argumento puramente imaginario, `Complex.i.times(angulo)`). Pasarle un ángulo real a `Complex.exp(double)` no da un punto en la circunferencia unidad, da un valor real sin relación con la rotación deseada — la fórmula era estructuralmente incapaz de invertir nada, con independencia del problema de `sigma` fijo. Además, `IDLT()` leía `transform.getItem(0, n)` (fila 0 = índice/abscisa) en vez de `transform.getItem(1, n)` (fila 1 = valor real del coeficiente) — un tercer bug, distinto de los otros dos, alimentando la suma con los datos equivocados.

### `Laplace.java` arreglado (commit pendiente)

- `DLT(int sampleFreq, double sigma)` nuevo (con overloads `DLT(int)`/`DLT()` que preservan la firma existente, usada por `TestLaplace01.java`): evalúa $X(s_k) = \sum_n x[n]\,e^{-s_k n T}$ con $s_k = \sigma + j\cdot 2\pi k/(NT)$, $T$ = paso de muestreo. $\sigma$ pasa a ser un parámetro explícito (campo `sigma`, con getter/setter), no un `-n` fijo sin justificar — **$\sigma=0$ reduce exactamente a la DFT de las muestras**, caso de referencia verificable.
- `IDLT()` arreglado: núcleo `Complex.exp(Complex)` correcto (antes `Complex.exp(double)`), lee la fila correcta de `transform`, y añade el factor $e^{\sigma nT}$ para invertir exactamente lo que `DLT()` calcula: $x[n] = \frac{1}{N}\sum_k X(s_k)\,e^{s_k nT}$.
- Añadidos `getTransformItem(int)`/`getSampleItem(int)` (accesores públicos que no existían, necesarios para verificar) tanto en `Laplace.java` como en `Fourier.java` (esta última con su propio convenio de almacenamiento: `transform` de 1 fila, no 2 — descubierto al verificar, corregido en el propio getter).

**Verificación** (driver `ScratchLaplaceDLTVerify01.java`, conservado en `src/TestComplex/`): (1) `DLT(σ=0)` coincide con `Fourier.DFT()` sobre las mismas muestras, diferencia máxima `~2e-14` (precisión de máquina); (2) `IDLT(DLT(x, σ=0))` reconstruye la señal original con diferencia máxima `~4e-15`; (3) `IDLT(DLT(x, σ=0.7))` reconstruye igual de bien, diferencia máxima `~5e-15`. Los 3 checks pasan.

**`Z.java` — sin tocar todavía**, diseño acordado con el usuario antes de empezar la reescritura (interrumpida por la pausa de sesión):
- Reescribir desde cero con $z_k = r\cdot e^{j2\pi k/N}$, $r$ (radio) parametrizado explícitamente (campo `radius`, getter/setter, por defecto 1.0 — con $r=1$ reduce exactamente a la DFT, caso de referencia verificable igual que se hizo con `sigma` en Laplace).
- `DZT(int, double radius)`/`IDZT()` (renombrar `IDLT()`→`IDZT()`, terminología correcta — sin ningún test que dependa del nombre viejo, cero cobertura de test confirmada en el reconocimiento anterior) con la misma pareja exacta que Laplace: $X(z_k)=\sum_n x[n]z_k^{-n}$, $x[n]=\frac{1}{N}\sum_k X(z_k)z_k^{n}$.
- Añadir `calc(Complex z)`: evalúa $X(z)=\sum_n x[n]z^{-n}$ en **cualquier** punto del plano Z (no solo en la rejilla de N puntos), vía Horner — cumple lo que los propios constructores ya prometían ("ready to load Z Series Coefficients") y es la operación realmente útil para un ingeniero de Telecomunicaciones (análisis de polos/ceros, estabilidad fuera de la rejilla discreta).
- Guardas: `radius>0` (fallo alto si no), guarda de overflow/NaN en $r^{-n}$ para combinaciones extremas de radio/N.

**EXACTO PUNTO DE RETOMADA**: `Laplace.java`/`Fourier.java` arreglados y verificados, **sin commitear todavía** (ver instrucción del usuario al pausar: hacer commit+push de todo antes de cerrar). `Z.java` con el diseño completo acordado arriba, sin una sola línea escrita — empezar la reescritura desde ese diseño es el siguiente paso literal, no hace falta re-investigar nada.

## Decimoctava sesión, continuación — reescritura de `Z.java` (7 agosto 2026)

Retomado a petición del usuario ("Sí, empieza con la reescritura de Z.java"), tras confirmar al recuperar contexto que `Laplace.java`/`Fourier.java` ya estaban commiteados y pusheados (`220f58e`) desde la sesión anterior.

**Reescritura aplicada**, siguiendo el diseño ya acordado y el mismo patrón que `Laplace.DLT()`/`IDLT()` (VERSION 1.53 de esta sesión de docs, `Laplace.java` no tiene campo `VERSION`, igual que `Z.java`):
- Campo `radius` (double, por defecto 1.0) con `getRadius()`/`setRadius()` — `setRadius()` falla alto (`IllegalArgumentException`) si `radius<=0`.
- `DZT(int sampleFreq, double radius)` (con overloads `DZT(int)`→radius=1.0, `DZT()`→usa los campos): $X(z_k)=\sum_n x[n]\,z_k^{-n}$, $z_k=r\cdot e^{j2\pi k/N}$ — $r=1$ reduce exactamente a la DFT. Guarda de overflow/NaN en $r^{-n}$ (`ArithmeticException` con mensaje claro si `Math.pow(radius,-n)` desborda).
- `IDZT()` (renombrado desde `IDLT()`, sin ningún llamador que dependiera del nombre viejo — cero cobertura de test confirmada en el reconocimiento previo): $x[n]=\frac{1}{N}\sum_k X(z_k)\,z_k^{n}$, misma guarda de overflow/NaN en $r^n$.
- `calc(Complex z)` nuevo: evalúa $X(z)=\sum_n x[n]\,z^{-n}$ en **cualquier** punto del plano Z (no solo la rejilla de N puntos), vía Horner sobre $w=1/z$ — usa las muestras `samples` (fila 1) como coeficientes de la serie de Laurent. Falla alto (`IllegalArgumentException`) si `z` es cero.
- `getTransformItem(int)`/`getSampleItem(int)` añadidos (mismo patrón que `Laplace.java`/`Fourier.java`, necesarios para verificar).
- Limpieza de comentarios copiados sin adaptar de `Laplace.java` ("Laplace Series Analysis", "Laplace Transform Coefs", etc.) a la terminología correcta de `Z`.
- El resto de la clase (constructores, save/read de fichero, plotting) se dejó intacto — no formaba parte del bug, mismo patrón de reutilización de `MatrixComplex`/`Complex`/`Chronometer` que el resto de `com.ipserc.arith.signal`.
- Import de la clase inexistente `duration` sustituido por `com.ipserc.chronometer.Chronometer` (mismo cambio ya hecho en `Laplace.java`/`Fourier.java` en sesiones anteriores) — es lo que hacía que el fichero original ni siquiera compilase.

**Verificación** (driver `ScratchZDZTVerify01.java`, conservado en `src/TestComplex/`, compilado y ejecutado en aislamiento — cero otros ficheros del proyecto referencian `Z`, confirmado por grep, así que no hace falta batería de regresión más allá de esto):
1. `DZT(radius=1)` coincide con `Fourier.DFT()` sobre las mismas muestras, diferencia máxima `~2e-14`.
2. `IDZT(DZT(x, radius=1))` reconstruye la señal original, diferencia máxima `~4e-15`.
3. `IDZT(DZT(x, radius=1.3))` reconstruye igual de bien, diferencia máxima `~5e-14`.
4. `calc(z_k)` evaluado en los mismos puntos de la rejilla de `DZT(radius=1.3)` coincide con los coeficientes de `DZT`, diferencia máxima `~3e-15` (ambos calculan la misma suma $\sum x[n]z^{-n}$, por caminos de código distintos: bucle directo vs. Horner).
5. `DZT(sampleFreq, radius<=0)` lanza `IllegalArgumentException` como se espera.

Los 5 checks pasan. `Z.java` compilado en aislamiento sin errores ni warnings nuevos.

**Cierre del candidato**: `Z.java` queda **reescrito, compilando y matemáticamente correcto** — de los tres motivos de "no tiene sentido para cálculo numérico" detectados en el reconocimiento (no compilaba, era una copia a medio adaptar de un intento fallido, y la fórmula no dependía de `n`), los tres quedan resueltos. Nota para el futuro: sigue sin tener cobertura de test dedicada más allá del driver de verificación de esta sesión (a diferencia de `Fourier`/`Laplace`, que tienen baterías `TestFilter*`/`TestFourier01`/`TestLaplace01`) — no se ha creado una batería `TestZ*` porque no se pidió explícitamente; candidato natural si se retoma `com.ipserc.arith.signal` más adelante.

**EXACTO PUNTO DE RETOMADA**: los 4 hallazgos de reconocimiento de la sesión quedan así: `Schurfactor.java` (confirmado útil, sin acción), `com.ipserc.arith.geom` (sin auditar, pendiente), `Fourier` sin FFT real (documentado, sin decisión de si implementarla), `Z.java`/`Laplace.java` (ambos arreglados y verificados). Sin commitear todavía.

## Decimoctava sesión, continuación — auditoría a fondo de `com.ipserc.arith.geom` (7 agosto 2026)

Retomado a petición del usuario ("Empecemos por com.ipserc.arith.geom, audítalo a fondo"). Nota de contexto encontrada al empezar: el paquete NO estaba "sin auditar" del todo — la sesión del 1 agosto (commit `de610f8`) ya había arreglado 3 bugs de paralelismo/sentinela en `Plane.intersection(Plane)` y `Line.distance/intersection` (el hallazgo de reconocimiento de la sesión pasada no lo detectó porque solo confirmó existencia + ficheros de test, sin mirar el historial de VERSION). La auditoría de hoy cubre el resto del paquete (933 líneas: `Point.java`, `Line.java`, `Plane.java`), presentado primero como hallazgos (sin arreglar) y luego arreglado del todo a petición explícita del usuario ("Arréglalo todo").

### 6 hallazgos, los 6 confirmados en ejecución con un driver de diagnóstico antes de reportarlos

1. **`Point(int dim)` off-by-one** (`super(1, dim+1)` en vez de `super(1, dim)`): `new Point(3).dim()` daba 4, `new Point("1,2,3").dim()` (mismo punto lógico) daba 3 — dos constructores del mismo tipo, dos dimensiones distintas.
2. **Consecuencia real del #1**: `Plane(VectorComplex,VectorComplex,Point)` rompía `generalEq()` con una excepción de dimension-mismatch genuina (confirmado en ejecución).
3. **`Line.intersection(Line)` con rectas paralelas** devolvía el origen en silencio (confirmado con el propio par de datos paralelos de `TestLine01.java`) — mismo tipo de bug ya arreglado en `Plane.intersection(Plane)` el 1 de agosto, pero no aplicado aquí.
4. **`Line.intersection(Line)` sin validar el resultado en 3D+**: la fórmula resolvía solo con las componentes 0 y 1 (Cramer 2D) sin comprobar que el punto estuviera en ambas rectas — con dos rectas cruzadas (skew) devolvía con confianza un punto que no estaba en ninguna de las dos. Mismo tipo de limitación que el KNOWN LIMITATION ya documentado de `distance(Line)`, pero sin documentar aquí.
5. **`Line.line(String,String)` siempre roto**: llamaba a `new Line(0)` incondicionalmente, que ahora siempre lanza excepción (por el fix de `VectorComplex(dim<1)` de sesiones anteriores) antes de mirar los argumentos. Cero llamadores en todo el proyecto.
6. **Patrón "sentinela muerto" sin barrer del todo**: 7 constructores (`Line(VectorComplex,Point)`, `Line(String,String)`, `Line(Point,Point)`, `Plane(VectorComplex,Point)`, `Plane(String,String)`, `Plane(VectorComplex,VectorComplex,Point)`, `Plane(String,String,String)`) seguían con el mismo patrón que ya se arregló en `Plane.distance()`/`Plane.intersection(Plane)`: construían `new VectorComplex(0)` para señalizar "dimensiones incompatibles", que ahora lanza excepción antes de llegar al mensaje informativo propio del constructor, dejándolo muerto.
7. (Colateral del #1) `Plane.intersection(Line)` devolvía `new Point(0)` como sentinela de "sin intersección", pero por el bug #1 `new Point(0).dim()` daba 1, no 0 — inutilizable para cualquier caller que quisiera detectarlo comprobando la dimensión.

### Arreglos aplicados (commit pendiente)

**`Point.java`** (VERSION 1.0→1.1): `Point(int dim)` corregido a `super(1, dim)` + guarda `dim<1` (mismo patrón que `VectorComplex(int)`, ya existente).

**`Line.java`** (VERSION 1.1→1.2):
- Los 3 constructores con patrón sentinela muerto ahora lanzan `IllegalArgumentException` directamente con su propio mensaje informativo (mismo patrón que `Plane.distance()`/`Plane.intersection(Plane)`).
- `line(String,String)` eliminado (además del bug de `new Line(0)`, su propia lógica ya estaba rota de forma independiente: mutaba `this` pero devolvía un objeto `line` local sin poblar — vestigial, sustituido por `Line(Point,Point)`).
- `intersection(Line)` reescrito: guarda de dimensión, guarda de paralelismo (mismo patrón `crossNorm`/`PARALLEL_TOLERANCE` que `distance(Line)`, lanza excepción), y resolución general n-dimensional — busca el par de coordenadas con el 2×2 mejor condicionado (mayor determinante) entre las dos direcciones, sin depender de `crossprod()`/`mixedprod()` (limitados a 3D), y valida el candidato contra `distance(Point)` antes de devolverlo; si no está sobre la otra recta, lanza `IllegalArgumentException` ("skew lines") en vez de devolver un resultado incorrecto.

**`Plane.java`** (VERSION 1.2→1.3): los 4 constructores con patrón sentinela muerto arreglados igual que en `Line.java`; `intersection(Line)` lanza excepción en vez de devolver `new Point(0)`. El bug colateral del #1 en `Plane(VectorComplex,VectorComplex,Point)`/`Plane(String,String,String)` (columna extra sin copiar en `this.point`) se arregla automáticamente al corregir `Point(int dim)`, sin tocar `Plane.java` en ese punto.

### Verificación

- `ScratchGeomAudit01.java` (reescrito de driver de diagnóstico a driver de regresión permanente, conservado en `src/TestComplex/`): 10/10 checks OK, uno por cada hallazgo (más un control positivo: rectas que sí se cortan de verdad se siguen resolviendo bien).
- Batería completa contra un build de referencia en `git worktree` desde `HEAD` (commit `63b7dc1`, antes de esta auditoría): `TestPlaneAudit01`/`TestPoint01`/`TestLineW01`/`TestLine02` exit=0 en ambos builds, **cero diferencias numéricas** (diff filtrando solo contenido numérico, el resto son cabeceras de caja ASCII aleatoria ya documentadas).
- `TestPlane01`: exit=0 en ambos builds; único diff numérico esperado — la línea que antes imprimía el sentinela roto `[0.000]` (el hallazgo #7) ahora imprime el mensaje de excepción claro. Se envolvió la llamada a `intersection(Line)` del primer caso (rectas paralelas al plano) en try/catch, mismo patrón que la sesión anterior ya aplicó a `intersection(Plane)`.
- `TestLine01`: sigue en exit=1, **mismo punto exacto de fallo que el build de referencia** (confirmado con stack trace idéntico: dimension-mismatch preexistente y no relacionado entre una recta 4D y una 7D en los datos del propio test, ya presente antes de esta sesión) — se envolvió la llamada a `intersection(Line)` en `showResults(Line,Line)` en try/catch, mismo patrón, y ahora el test avanza correctamente a través de varios casos paralelos y uno cruzado (skew) que antes daban resultados incorrectos en silencio.

`Point.VERSION` 1.0→1.1, `Line.VERSION` 1.1→1.2, `Plane.VERSION` 1.2→1.3.

**EXACTO PUNTO DE RETOMADA**: los 6 hallazgos (7 contando el colateral) quedan **arreglados y verificados, sin commitear todavía**. Candidatos grandes heredados sin cambios: `com.ipserc.arith.geom` (subpaquete `geom`) queda cerrado del todo por esta auditoría; siguen pendientes `Schurfactor.java` (confirmado útil, sin acción necesaria) y la decisión sobre si implementar una FFT real en `Fourier.java` (documentado, sin decidir).

## Decimoctava sesión, continuación — FFT real en `Fourier.java` (7 agosto 2026)

Retomado a petición del usuario ("Sigamos con Schurfactor o la FFT de Fourier"). Aclarado primero que `Schurfactor.java` no tenía ninguna acción pendiente (ya confirmado útil en el reconocimiento previo, sin sospecha concreta) — el usuario eligió ir directo a la FFT. Dos decisiones de diseño acordadas explícitamente con el usuario antes de tocar código:
1. **Integración**: `DFT(int)`/`IDFT()` usan la FFT automáticamente cuando `N` es potencia de 2 exacta, cayendo al camino O(n²) existente en cualquier otro caso — mismo API público, sin añadir métodos nuevos.
2. **Alcance de N**: radix-2 puro (Cooley-Tukey clásico), sin relleno a cero (zero-padding) para N arbitrario — se presentaron ambas opciones con sus tradeoffs (el zero-padding habría cambiado el contrato de `N` en `transform`/`samples` y en todos los métodos que asumen `transform.cols()==N`, superficie de diseño mucho mayor) y el usuario confirmó la opción acotada.

**Implementado en `Fourier.java`** (VERSION 1.1→1.2):
- `fft(Complex[])`/`ifft(Complex[])` privados: Cooley-Tukey iterativo con permutación bit-reversal (`Integer.reverse`/`numberOfTrailingZeros`), sin recursión ni asignaciones por nivel. `ifft()` reutiliza el mismo `fft()` vía el truco del conjugado (`ifft(X) = conj(fft(conj(X)))/N`) en vez de escribir una segunda red de mariposas con el signo del twiddle invertido.
- `DFT(int sampleFreq)`: si `N` es potencia de 2, extrae las muestras a `Complex[]`, llama a `fft()` y escribe el resultado directo en `transform` — **sin** la optimización de simetría de señal real que usa el camino O(n²) existente (`X[N-k]=conj(X[k])`, solo válida para señales reales). Para `N` que no es potencia de 2, el código O(n²) queda intacto, sin tocar ni una línea.
- `IDFT()`: mismo patrón con `ifft()`.
- Consecuencia colateral documentada en el VERSION (no es un bug introducido, es una asimetría preexistente que ahora se hace visible): para una señal genuinamente compleja, el resultado de `DFT()` solo está garantizado correcto cuando `N` es potencia de 2 (la FFT no necesita la simetría real); para `N` que no lo es, sigue con la misma asunción de señal real de siempre — fuera de alcance de este cambio, no auditado ni decidido.
- `getSampleItem(int)` añadido (mismo patrón que `Laplace`/`Z`, necesario para verificar el round-trip `IDFT(DFT(x))`).

**Verificación** (`ScratchFourierFFTVerify01.java`, conservado en `src/TestComplex/`): `DFTL()` (la implementación O(n²) sin ninguna optimización, ya conservada en la clase explícitamente "for testing purposes") sirve de referencia honesta. 18/18 checks OK:
- `DFT(N)` vía FFT coincide con `DFTL(N)` a precisión de máquina para `N=4,8,16,32,64,128,256,1024`, con señal real y con señal genuinamente compleja (16 checks) — precisión degrada de forma esperada con N (`~7e-16` en N=4 a `~6.6e-11` en N=1024, error de redondeo acumulado típico de una FFT, dentro de tolerancia).
- `IDFT(DFT(x))` reconstruye la señal original (N=64).
- `N=100` (no potencia de 2) da resultado idéntico a `DFTL` para señal real — confirma que el camino O(n²) existente sigue intacto y sin tocar.
- De propina, tiempos medidos en el propio driver: en N=1024 la FFT tardó ~16ms frente a ~208-221ms de `DFTL` — la ganancia de O(n²)→O(n log n) ya es visible a este tamaño modesto.

Los tests existentes que ejercitan `Fourier` (`TestFilter01-06`, `TestFourier01`) usan `samplefreq` de 6000/9000/10000/12000/16000/30000 — ninguno es potencia de 2, así que **ninguno ejercita el nuevo camino FFT**: cero riesgo de regresión ahí (mismo código exacto, sin tocar), confirmado además compilando los 10 ficheros sin errores. No se han podido ejecutar de punta a punta (usan `JavaPlot`/gnuplot y rutas Linux `/home/ipserc/...` hardcodeadas, no runnable en este entorno) — igual que en sesiones anteriores, se verificó con un driver dedicado en vez de la batería de plotting.

`Fourier.VERSION`: `1.1→1.2`.

**EXACTO PUNTO DE RETOMADA**: candidato FFT **CERRADO** y verificado, sin commitear todavía. Candidatos grandes heredados, sin cambios: `Schurfactor.java` (confirmado útil, sin acción); `com.ipserc.arith.geom` cerrado (sesión anterior); sustitución de GnuPlot/JavaPlot por Jzy3D/XChart (investigado, no implementado); multiplicidad geométrica >1 en `Jordan.java` (techo de precisión inherente, ya cubierto); decisión de infraestructura Java 1.8→16+/17+ para `jdk.incubator.vector`; pasada dedicada de Matemáticas Aplicadas y revisión de Física/Mecánica Cuántica reservadas para el final de la revisión completa.

## Decimoctava sesión, continuación — análisis profundo de `Schurfactor.java` (7 agosto 2026)

Retomado a petición del usuario ("Sigamos con Schurfactor análisis profundo") — a diferencia de la primera vez que se mencionó (donde se confirmó "sirve para algo" sin auditar el contenido), esta vez se pidió explícitamente una auditoría a fondo del propio fichero (238 líneas, `com.ipserc.arith.factorization`).

**Algoritmo central verificado correcto** (`ScratchSchurfactorAudit01.java`, conservado): reconstrucción `U·Schur·U*` == matriz original y triangularidad superior de `Schur`, en 7 matrices (real/compleja, 1×1 a 4×4) — 7/7 OK a precisión de máquina (`~1e-15` a `~3e-13`). La recursión de deflación (autovector → base ortonormal → embeber en bloque diagonal → repetir sobre el minor) traza exactamente el algoritmo de libro de texto descrito en los comentarios del propio fichero, sin errores de índices ni de signo.

**Hallazgo real, confirmado en ejecución**: `Schurfactor(MatrixComplex matrix)` no copiaba de verdad la matriz de entrada.
```java
this.complexMatrix = matrix.complexMatrix.clone();
```
`Complex[][].clone()` es el `clone()` de array de Java — copia el array exterior, pero las filas (`Complex[]`) siguen siendo las mismas que las de `matrix` (a diferencia de `MatrixComplex.copy()`/`MatrixComplex.clone()`, que sí hacen copia profunda celda a celda, el idioma correcto ya usado en el resto del proyecto). Confirmado con un driver (`ScratchSchurfactorAliasCheck01.java`, conservado): mutar la instancia de `Schurfactor` construida (`setItem()`, heredado de `MatrixComplex`) corrompía en silencio la matriz original del llamador. Impacto real hoy: **latente** — el único llamador en producción (`MatrixComplexFunctions.logm()`) solo hace `new Schurfactor(m)` y lee `getU()`/`getSchur()`, nunca muta la instancia — pero era una mina real para cualquier código futuro que sí lo hiciera.

**Arreglado**: `this.complexMatrix = matrix.copy().complexMatrix;` — una línea. `Schurfactor.VERSION`: `1.0→1.1`.

**Hallazgo menor, sin arreglar (nota de diseño, no bug confirmado)**: `factorize()` captura `Exception` en general en vez de un conjunto más estrecho — cualquier bug genuino no relacionado se reportaría igual que un fallo esperado de factorización. Ya se mejoró el mensaje en la sesión anterior (incluye la causa real), el catch amplio en sí se deja como está, a criterio, sin que el usuario pidiera tocarlo.

**Verificación tras el fix**:
- `ScratchSchurfactorAliasCheck01.java`: pasa a OK (matriz original ya no se corrompe).
- `ScratchSchurfactorAudit01.java`: sigue 7/7 OK (el fix no afecta la corrección matemática, solo la propiedad/aliasing).
- Batería contra un build de referencia en `git worktree` desde `HEAD` (commit `b74b126`, antes de este fix): `TestLogmAudit01`, `TestLogDispatch01`, los 4 `ScratchSchurfactorDiag0X`, los 2 `ScratchLogmIsolationCheck0X` — **cero diferencias numéricas**. `TestSchur01` mostró diffs, investigados y confirmados ruido: usa `initMatrixRandomInt()` sin semilla (mismo patrón ya documentado varias veces en el proyecto) — confirmado ejecutándolo dos veces contra el mismo build ya arreglado, con diffs entre sí igual de grandes que contra la referencia.

**EXACTO PUNTO DE RETOMADA**: candidato `Schurfactor.java` **CERRADO**, arreglado y verificado, sin commitear todavía. Candidatos grandes heredados, sin cambios: `com.ipserc.arith.geom` cerrado; sustitución de GnuPlot/JavaPlot por Jzy3D/XChart (investigado, no implementado); multiplicidad geométrica >1 en `Jordan.java` (techo de precisión inherente, ya cubierto); decisión de infraestructura Java 1.8→16+/17+ para `jdk.incubator.vector`; pasada dedicada de Matemáticas Aplicadas y revisión de Física/Mecánica Cuántica reservadas para el final de la revisión completa.

## Decimoctava sesión, continuación — segunda pasada sobre `com.ipserc.arith.geom` (7 agosto 2026)

Retomado a petición del usuario ("Sigamos con com.ipserc.arith.geom sin auditar (Line/Plane)"). Aclarado primero que el paquete ya se había auditado y arreglado del todo en esta misma sesión (6 hallazgos, commit `dcc137f`) — el usuario quería una segunda pasada sobre los métodos de `Line.java`/`Plane.java` que NO formaron parte de esos 6 hallazgos (`projection()`, `angle()`, `distanceLine`/`distancePlane`, `generalEq()`, `normalPoint()`, etc.).

**2 hallazgos nuevos, confirmados en ejecución**:

1. **`VectorComplex.angle()` — mismo bug de fragilidad `acos` que ya se arregló el 1 de agosto en `Line.java`, pero nunca se arregló en el método compartido**. `Line.distance(Line)`/`intersection(Line)` dejaron de usar `VectorComplex.angle()` la sesión anterior precisamente por este bug, pero el método compartido en sí nunca se tocó — y `Plane.java` sigue dependiendo de él en `angle(Plane)`/`angle(Line)`/`angle(VectorComplex)`, de donde cuelgan `distance(Line)`, `distance(Plane)` **y** `intersection(Plane)` (el que sí se arregló la sesión pasada, pero solo en su lógica local). Confirmado con el mismo par de datos paralelos de `TestLine01.java`: `VectorComplex.angle()` daba `NaN`, y como consecuencia `Plane.distance(Plane)` devolvía `0.0` para dos planos paralelos y genuinamente distintos (silencioso, sin excepción).
2. **`Line.normalPoint()` usa producto bilineal (`direction[i].power(2)`) en vez del Hermitiano (`|direction[i]|²`, vía `dotprod`/`adjoint()`)** que usa consistentemente el resto del proyecto. Confirmado con un caso no degenerado: `distance(Point)` y `distance2(Point)` — documentados como dos formas de calcular la misma distancia — divergen un 33% (`1.29` vs `1.73`). `perpendicular(Point)` hereda el mismo problema. **Sin arreglar** — el usuario pidió arreglar solo el hallazgo 1 (la raíz en `VectorComplex.angle()`) en esta continuación; el hallazgo 2 queda pendiente de decisión.

**Arreglado**: `VectorComplex.angle(VectorComplex)` (VERSION 1.9→1.10) — clamp del ratio a `[-1,1]` antes de `Math.acos()`, en vez de cambiar al enfoque `crossprod`-based que usa `Line.angle(Line)` (que habría limitado `angle()` a ≤7 dimensiones por el techo de `crossprod()`, y `angle()` es un método de propósito general con llamadores fuera de geometría 3D). Mismo razonamiento que el fix original de `Line.java`: el ratio nunca puede superar 1 de verdad (Cauchy-Schwarz), así que un valor que el redondeo empuja un épsilon por encima de 1.0 debe tratarse como exactamente 1.0 (ángulo 0), no como dominio inválido.

**Verificación** (`ScratchGeomAudit02.java`, conservado, reescrito de driver de diagnóstico a regresión permanente): 6/6 checks OK — los 5 pares de vectores paralelos que antes daban `NaN` ahora dan `0.0`; `Plane.distance(Plane)` en el par de planos paralelos-y-distintos ahora da `0.973...` (antes `0.0`). Batería contra un build de referencia en `git worktree` desde `HEAD` (commit `0449f01`, antes de este fix): `TestPlane01`/`TestVectorAudit01`/`TestVector03`/`TestVector07` — cero diferencias numéricas. `TestLine01`/`TestVector01` siguen en el mismo punto exacto de fallo que la referencia (stack traces idénticos salvo números de línea, desplazados por el comentario de VERSION añadido). `TestVector02` mostró diffs, investigados y confirmados ruido: usa `initMatrixRandomInt()` sin semilla (mismo patrón ya documentado varias veces en el proyecto) — confirmado ejecutándolo dos veces contra el mismo build ya arreglado, ambas `exit=0`, con diffs entre sí.

`VectorComplex.VERSION`: `1.9→1.10`.

**EXACTO PUNTO DE RETOMADA (previo)**: hallazgo 1 (raíz en `VectorComplex.angle()`) **CERRADO**, hallazgo 2 (`Line.normalPoint()` bilineal vs. Hermitiano) pendiente de decisión.

## Decimoctava sesión, continuación — arregla el hallazgo 2 de la segunda pasada (7 agosto 2026)

A petición del usuario ("Sí, arréglalo también"), cerrado el hallazgo 2 pendiente.

**`Line.normalPoint(Point)`** (VERSION 1.2→1.3): conjugado `direction[i]` tanto en el numerador como en el denominador del cálculo de `t` — `den` pasa de `sum(direction[i]²)` (bilineal) a `sum(direction[i]·conj(direction[i]))` (Hermitiano, = `|direction[i]|²`), igual que el resto del proyecto (`dotprod`/`adjoint()`, `Plane.projection(Point)`). Cambio mínimo (2 líneas), invisible para líneas reales (`conj(real)=real`).

**Verificación** (`ScratchGeomAudit02.java`, actualizado a regresión permanente, 8/8 OK): `distance(Point)` y `distance2(Point)` ahora coinciden para el caso de dirección compleja que antes divergía un 33% (`1.2909944487358058` vs `1.2909944487358056`, diferencia de precisión de máquina); el caso real-valorado sigue coincidiendo exactamente como antes (guarda de regresión). Batería completa (`TestLine01`, `TestLineW01`, `TestLine02`, `TestPlane01`, `TestPlaneAudit01`, `TestPoint01`) contra un build de referencia en `git worktree` desde `HEAD` (commit `b5ea417`): **cero diferencias numéricas** en los 6 — el fix es un no-op para todo lo que ya se testeaba (ningún test existente construye una `Line` con dirección genuinamente compleja y llama a `normalPoint()`/`distance2()`/`perpendicular()`, por eso el bug era invisible hasta esta auditoría).

`Line.VERSION`: `1.2→1.3`.

**EXACTO PUNTO DE RETOMADA (previo)**: segunda pasada de `com.ipserc.arith.geom` **CERRADA del todo**.

## Decimoctava sesión, continuación — auditoría de `com.ipserc.arith.signal` (`Sigfunc`/filtros de `Fourier`/`Laplace`) (7 agosto 2026)

Retomado a petición del usuario. Auditados `Sigfunc.java` completo (215 líneas, función por función: derivación algebraica de cada rama, continuidad en los bordes) y los métodos de filtrado/serie de `Fourier.java`/`Laplace.java` no cubiertos por el trabajo de FFT/DLT ya cerrado esta sesión.

### Hallazgos, con verificación en ejecución antes de reportar

1. **`Sigfunc.step(Complex z, double ton, double toff)` — simetría no documentada ni pretendida, MEDIUM, sin arreglar.** Usa `Math.abs(z.rep())`, copiado aparentemente de su hermana periódica (`step(z, T, ton, toff)`, que sí documenta "simmetric respect 0"). Confirmado: `step(-4, 3, 6) = 1.0` cuando debería ser `0` según su propia documentación (pulso de un solo lado). Resto de la clase (delta, ramp, ramp0, saw, saw0, sin, cos, sinc, cosc) revisado y autoconsistente.

2. **`Fourier.slopeFilter()` (y `lowPassFilter()`/`highPassFilter()`, que la delegan) — off-by-one en el espejo de frecuencias negativas, HIGH, ARREGLADO.** Ver detalle abajo.

3. **`Fourier.bandPassFilter(gain, fIni, bandwidth, slope, samplefreq)` (5 argumentos, "con pendientes") — mismo patrón de off-by-one, HIGH, sin arreglar.** El mirror `transform.setItem(0, N-i-1, fVal)` acopla correctamente el caso límite (i=N2-1 → bin Nyquist) pero desplaza un bin todo lo demás — confirmado con la misma prueba (parte imaginaria tras `IDFT()`): **15% de contaminación** (`max|Im|=0.047` vs `max|Re|=0.3125`), incluso mayor que la de `slopeFilter()` antes de su fix. Fuera del `slopeFilter()` que se pidió arreglar hoy; el usuario decidirá si aplicar el mismo tipo de fix aquí.
4. **`bandPassFilter()`/`deltaFilter()` (sin pendiente) — CORRECTOS.** La sospecha inicial (que usaban un layout de espectro "shifted" distinto al que espera `IDFT()`) resultó ser incorrecta — verificado con un delta en frecuencia conocida, re-transformado con la propia `DFT()`: el pico cae exactamente donde debía. `filter(Fourier)` (multiplicación de espectros) también correcto.
5. **`Fourier.convolution(Fourier)` — factor `.times(2)` sin justificar, MEDIUM, sin resolver.** El propio autor original dejó el comentario `// times(2) don't know why`. No verificado matemáticamente a fondo (requeriría un caso con solución cerrada conocida); marcado como sospechoso, no confirmado.
6. **`Laplace.CLT(int nbrSamples, int decPrec)` — estructuralmente sospechosa, probablemente rota, HIGH, sin resolver.** El Javadoc ("Calculates the Fourier Series up to the coefficient number given by 'order'") no coincide con la firma del método (no existe parámetro `order`) — copiado de otro sitio sin actualizar. `cn = samples.getItem(0, n).opposite()` usa la abscisa temporal de la muestra n-ésima como si fuera el punto de evaluación `s` de la transformada de Laplace, mezclando dominio temporal y de frecuencia. Hay una alternativa comentada al lado (`//new Complex(-n, 0)`) — el mismo patrón de indecisión del autor que ya se encontró y arregló en `DLT()`/`IDLT()` esta sesión. A diferencia de `DLT()`, arreglar esto bien probablemente exija diseñar de cero qué malla de valores `s` evaluar — alcance más parecido a la reescritura completa de `Z.java` que a un parche acotado.

### Arreglado: `Fourier.slopeFilter()` (VERSION 1.2→1.3)

```java
for (int i = N2, j = N2; i < N; ++i) {
    transform.setItem(0, i, transform.getItem(0, --j));			
}
```
Derivado a mano: esto asigna `transform[N2+k] = transform[N2-1-k]`. Para una señal real, la simetría conjugada correcta es `transform[N2+k] = transform[N2-k]` (el bin `N2+k` representa la frecuencia `-(N2-k)`, que para un filtro real debe igualar el valor en `+(N2-k)` = bin `N2-k`) — el código usaba un bin de menos. Confirmado con la señal reconstruida: parte imaginaria del ~5% de la real (debería ser ~0 para un espectro genuinamente simétrico). El bin de Nyquist (`N2`) no tiene pareja especular real — se deja igual que antes (hereda el último valor de la rampa, `transform[N2-1]`), solo se corrige el resto del espejo (`k=1..N2-1`).

**Verificación** (`ScratchFourierFilterAudit02.java`, reescrito a regresión permanente, 1/1 OK): parte imaginaria de la señal reconstruida pasa de `0.0298` (≈5% de `0.594`) a `2×10⁻¹⁷` (ruido de precisión puro). `TestFilter01/02/03/05/06`/`TestFourier01` compilan limpio; ninguno ejercita `slopeFilter()`/`lowPassFilter()`/`highPassFilter()` en vivo (las únicas llamadas están comentadas) — cero riesgo de regresión ahí. El driver de verificación de la FFT (`ScratchFourierFFTVerify01.java`, 18/18) sigue pasando, confirma que `DFT()`/`IDFT()` no se han visto afectados.

`Fourier.VERSION`: `1.2→1.3`.

**EXACTO PUNTO DE RETOMADA (previo)**: `slopeFilter()` **CERRADO**. Quedaban sin resolver: `bandPassFilter()` con pendiente, `Laplace.CLT()`, `Sigfunc.step()`, `convolution()`'s `.times(2)`.

### Arreglado: `Fourier.bandPassFilter(gain,fIni,bandwidth,slope,samplefreq)` (VERSION 1.3→1.4)

A petición del usuario ("Arregla bandPassFilter con pendiente también"). Mismo patrón de bug que `slopeFilter()`, implementado de forma distinta — dentro del propio bucle de `i=0..N2-1`:
```java
transform.setItem(0, i, fVal);
transform.setItem(0, N-i-1, fVal);
```
El `N-i-1` hacía que el último tramo (`i=N2-1`) cayera exactamente en el bin de Nyquist (`N2`) — una coincidencia de frontera, no un diseño correcto — pero como efecto colateral desplazaba un bin *todo* lo demás: el valor de DC (`i=0`) acababa espejado en el bin `N-1` (frecuencia `-1`, que no es "DC negativo" — DC no tiene pareja de frecuencia negativa). Arreglado con el mismo criterio que `slopeFilter()`: DC (`i=0`) no se espeja; para `i=1..N2-1` el espejo va a `N-i` (no `N-i-1`); el bin de Nyquist se rellena aparte, fuera del bucle, con el último valor calculado (`transform[N2-1]`).

**Verificación** (`ScratchFourierFilterAudit03.java`, reescrito a regresión permanente, 1/1 OK): parte imaginaria de la señal reconstruida pasa de `0.047` (≈15% de `0.3125`) a `2×10⁻¹⁷`. `ScratchFourierFilterAudit02.java` (regresión de `slopeFilter()`, 1/1) y `ScratchFourierFFTVerify01.java` (regresión de la FFT, 18/18) siguen pasando — confirma que el fix no afectó a nada más. `TestFilter01/02/03/05/06`/`TestFourier01` compilan limpio; ninguno ejercita `bandPassFilter()` con pendiente en vivo (las llamadas activas del proyecto usan la variante sin pendiente, ya confirmada correcta) — cero riesgo de regresión ahí.

`Fourier.VERSION`: `1.3→1.4`.

**EXACTO PUNTO DE RETOMADA (previo)**: `slopeFilter()` y `bandPassFilter()` con pendiente, ambos cerrados. Quedaban sin resolver: `Laplace.CLT()`, `Sigfunc.step()`, `convolution()`'s `.times(2)`.

### Arreglado: `Sigfunc.step(Complex,double,double)` (VERSION 1.1→1.2)

A petición del usuario ("Arregla Sigfunc.step también"). Quitado el `Math.abs()` no documentado — la función rectangular de 3 argumentos vuelve a ser un pulso de un solo lado, tal como dice su propio Javadoc:
```java
public static Complex step(Complex z, double ton, double toff) {
    return (z.rep() >= ton && z.rep() <= toff) ? Complex.ONE : Complex.ZERO;
}
```

**Verificación** (`ScratchSigfuncAudit01.java`, reescrito a regresión permanente, 4/4 OK): `step(-4,3,6)=0` (antes daba `1`, por el espejo no pretendido), `step(4,3,6)=1`, `step(2,3,6)=0` (por debajo de `ton`), `step(7,3,6)=0` (por encima de `toff`). `TestSigfunc01`/`TestFourier01` compilan limpio — confirmado que ningún llamador activo del proyecto usa esta variante exacta de 3 argumentos (las llamadas de esos tests que parecían coincidir en realidad pasan un `int` extra y resuelven a la sobrecarga periódica de 4 argumentos) — cero riesgo de regresión.

`Sigfunc.VERSION`: `1.1→1.2`.

**EXACTO PUNTO DE RETOMADA (previo)**: `slopeFilter()`, `bandPassFilter()` con pendiente y `Sigfunc.step()`, cerrados. Quedaba sin resolver `Laplace.CLT()` (alcance grande, previsto) y `convolution()`'s `.times(2)` (sin confirmar).

### Arreglado: `Laplace.CLT(int nbrSamples, int decPrec)` — reescrito con el mismo diseño de `s_n` que `DLT()`

A petición del usuario ("Arregla Laplace.CLT también"). Resultó tener alcance más manejable de lo previsto: no hizo falta diseñar la malla de valores `s` desde cero, porque `DLT()` (ya arreglado esta sesión) **ya la definió y verificó** — `CLT()` solo necesitaba reutilizarla en lugar de reinventar algo distinto.

**Diagnóstico confirmado**: `cn = samples.getItem(0, n).opposite()` usaba la abscisa temporal de la muestra `n`-ésima (un valor en el dominio `[loLimit,upLimit]`) como si fuera el punto de evaluación `s` de la transformada de Laplace — mezclando dominio temporal y de frecuencia. El Javadoc ("Calculates the Fourier Series up to the coefficient number given by 'order'") tampoco coincidía con la firma del método (sin parámetro `order`) — copiado de otro sitio sin actualizar.

**Arreglado**: `CLT()` ahora evalúa `s_n = sigma + j·2π·n/T` (exactamente la misma rejilla que `DLT()`, reutilizando el campo `sigma` ya existente en la clase) vía integración numérica directa en vez de la suma discreta de `DLT()`:
```java
Complex sn = new Complex(sigma, 0).plus(Complex.i.times(Complex.DOS_PI * n).divides(period));
Complex cn = sn.opposite(); // -s_n
Function<Complex, Complex> expz = z -> Complex.exp(z.times(cn)); // e^(-s_n*z)
coef = integrate(loLimit, upLimit, func, expz, decPrec);
```
Javadoc corregido para describir lo que el método realmente calcula (Transformada de Laplace continua, no serie de Fourier). Firma pública sin cambios — `sigma` se fija con `setSigma()` (ya existente desde el fix de `DLT()`), igual que en la propia `DLT()`.

**Verificación** (`ScratchLaplaceCLTVerify01.java`, conservado en `src/TestComplex/`): comparado contra la fórmula cerrada conocida para `f(t)=1` (constante) en `[0,T]`, `X(s) = (1-e^(-sT))/s` — 4/4 puntos `s_n` (`n=0..3`, `sigma=0.3`, `T=2`, `decPrec=3`, la misma precisión que usa `TestLaplace01.java` en la práctica) coinciden con diferencia `~4.5×10⁻⁶` (dentro de lo esperable para una suma de Riemann cruda a esa precisión, no una cuadratura inteligente). `TestLaplace01.java` (único llamador del proyecto) compila limpio — no ejecutable de punta a punta aquí por `JavaPlot`/gnuplot, mismo patrón que el resto de la sesión. `ScratchLaplaceDLTVerify01.java` (regresión de `DLT()`/`IDLT()`, 3/3) sigue pasando — confirma que el fix no tocó nada de lo ya arreglado.

`Laplace.java` no tiene campo `VERSION` (ni lo tenía antes de esta sesión) — sin cambio de versión, consistente con el fix de `DLT()`/`IDLT()` anterior.

**EXACTO PUNTO DE RETOMADA (previo)**: `Laplace.CLT()` cerrado. Quedaba sin resolver `Fourier.convolution()`'s `.times(2)`.

### Investigado y arreglado: `Fourier.convolution()` — el `.times(2)` era un bug real, confirmado con prueba concluyente

A petición del usuario ("Investiga el .times(2) de convolution()"). Diseñado un caso de prueba limpio, sin ambigüedad matemática posible: convolucionar **cualquier** señal con el filtro identidad (delta de Kronecker, `h[0]=1`, resto `0`) debe devolver la señal **exactamente igual** — la suma de convolución `y[t]=Σx[n]·h[t-n]` colapsa a un único término no nulo (`x[t]·h[0]=x[t]`), sin margen para ningún factor de escala legítimo (ni `Δt`, ni normalización).

**Resultado, contundente**: con el código tal cual estaba, la señal de salida era el doble exacto de la señal de entrada en **todos** los puntos (`1.0→2.0`, `2.0→4.0`, `3.0→6.0`...) — confirma que el `.times(2)` no tenía ninguna justificación oculta, era simplemente un error de duplicación incondicional, tal como sospechaba el propio autor original en su comentario.

**Arreglado**: quitada la línea `.times(2)`, el resultado de la convolución se guarda directamente.

**Verificación** (`ScratchFourierConvolutionAudit01.java`, reescrito a regresión permanente, 8/8 OK): con el filtro identidad, la señal reconstruida coincide **exactamente** con la original en los 8 puntos probados (antes daba el doble). `ScratchFourierFilterAudit02/03.java` (regresión de `slopeFilter()`/`bandPassFilter()` con pendiente, 1/1 cada uno) y `ScratchFourierFFTVerify01.java` (regresión de la FFT, 18/18) siguen pasando. `convolution()` **sí tiene llamadores activos** en el proyecto (`TestFilter03.java:163`, `TestFilter05.java:186`) — compilan limpio; no ejecutables de punta a punta aquí (rutas Linux hardcodeadas + `JavaPlot`/gnuplot), pero se beneficiarán directamente de este fix.

`Fourier.VERSION`: `1.4→1.5`.

**EXACTO PUNTO DE RETOMADA (previo)**: con esto, todos los hallazgos de la auditoría de `com.ipserc.arith.signal` de esta sesión quedaban cerrados y arreglados.

## Decimoctava sesión, continuación — `Line.distance(Line)`, resuelto el KNOWN LIMITATION (dim>3) (7 agosto 2026)

A petición del usuario ("Sigamos con com.ipserc.arith.geom.Line KNOWN LIMITATION (dim>3)") — el usuario corrigió antes una confusión mía (seguía listando `com.ipserc.arith.geom` como "candidato heredado" en el pie de cada sección aunque ya estaba cerrado; dejo de hacerlo).

**El límite documentado desde VERSION 1.1**: la rama "no paralelas" de `distance(Line)` usaba el producto mixto (`mixedprod`, vía `crossprod`), solo válido matemáticamente en 3D — dejado sin resolver explícitamente por decisión del usuario en una sesión anterior.

**Resuelto con mínimos cuadrados Hermitianos de propósito general**, sin depender de `crossprod()`/`mixedprod()` en absoluto:
- **Paralelismo**: determinante de Gram `det(d1,d2) = <d1,d1><d2,d2> - |<d1,d2>|²` (vía `dotprod`, ya Hermitiano) — por Cauchy-Schwarz, es exactamente `0` si y solo si `d1`,`d2` son linealmente dependientes, válido en **cualquier** dimensión (a diferencia de `crossprod()`, solo bien fundado hasta 7D por el teorema de Hurwitz).
- **Distancia mínima (no paralelas)**: la norma del residuo de la aproximación más cercana `v = P1-P2+t·d1-s·d2`, con `(t,s)` solución del sistema 2×2 Hermitiano `<d1,v>=<d2,v>=0` — válido en cualquier dimensión.
- Caso especial 2D (siempre se cortan, distancia exacta `0.0`) conservado tal cual, sin pasar por el sistema general.

**Verificación exhaustiva**, comparando contra el build de referencia anterior al fix (`git worktree`) y contra soluciones derivadas a mano:
- **5 casos 3D** (reales, paralelos, dirección compleja): coinciden con la fórmula antigua a precisión de máquina.
- **Caso 2D**: sigue dando exactamente `0.0`.
- **Casos 4D/5D/10D** (antes lanzaban excepción, ninguno funcionaba): ahora dan el valor correcto, verificado resolviendo a mano el sistema real equivalente para cada caso — coinciden exactamente.
- **Caso 7D**: la fórmula antigua daba `0.577` (la propia documentación ya advertía "funciona solo por coincidencia dimensional") — confirmado ahora que ese valor era **incorrecto**; la fórmula nueva da `1.732`, verificado a mano.
- **De propina**: `TestLine01.java` pasa de `exit=1` a `exit=0` — el crash preexistente en ese test resultó deberse a que `crossprod()` tampoco funcionaba para un par genuinamente 4D-4D (sin discrepancia de dimensión entre las dos rectas; `crossprod()` delega internamente a una construcción de 7D para dims 4-7 y fallaba igualmente) — la nueva fórmula, al no depender de `crossprod()`, lo resuelve de raíz. El único caso que sigue lanzando excepción en ese test es un par auténticamente 4D-vs-7D en los propios datos del test (bug de datos preexistente, ya documentado, no relacionado) — ahora con un mensaje claro en vez del error críptico `"4 != 7"` desde dentro de `VectorComplex`. Se envolvió la llamada a `distance(Line)`/`angle(Line)` en `TestLine01.java`'s `showResults(Line,Line)` en try/catch, mismo patrón ya aplicado a `intersection()`.

`Line.VERSION`: `1.3→1.4`.

**Hallazgo colateral, NUEVO, encontrado y arreglado en la misma sesión**: `Line.distance(Point)` (y por tanto la rama "paralela" de `distance(Line)`, que delega en ella) seguía dependiendo de `crossprod()`. Para dimensión >7 (más allá incluso del propio techo de `crossprod()`), `crossprod()` cae a un vector vacío por defecto cuyo `.norm()` es `0`, así que `distance(Point)` devolvía `0.0` **en silencio** sin importar la distancia real. Confirmado con un caso 10D: distancia real `5.0`, `distance(Point)` daba `0.0`; `distance2(Point)` (vía `normalPoint()`, ya arreglado a Hermitiano, no usa `crossprod()`) daba el `5.0` correcto — el workaround ya existía en la clase, solo `distance(Point)` (el método "principal") quedaba roto para dim>7.

### Arreglado: `Line.distance(Point)` (VERSION 1.4→1.5)

A petición del usuario ("Sigamos con distance(Point)"). Reescrito para usar la misma proyección Hermitiana que ya usa `normalPoint()` (arreglada en VERSION 1.3) en vez de `crossprod()`:
```java
public double distance(Point point) {
    return this.normalPoint(point).distance(point);
}
```
`distance2(Point)` simplificado a delegar en `distance(Point)` (mismo cuerpo desde este fix, ya no hace falta la lógica duplicada) — conservado como método aparte por si algún caller lo usa por nombre.

**Verificación** (`ScratchLineDistancePointDimAudit01.java`, reescrito a regresión permanente, 5/5 OK): 3D sigue dando el mismo resultado que la fórmula `crossprod`-antigua; el caso 10D (antes `0.0` en silencio) ahora da el `5.0` correcto, tanto vía `distance(Point)` como vía `distance(Line)` en su rama paralela. Batería completa (`TestLine01`, `TestLineW01`, `TestLine02`, `TestPlane01`, `TestPlaneAudit01`, `TestPoint01`) contra un build de referencia en `git worktree`: **cero diferencias numéricas** en los 6 — ningún test existente ejercita dim>7, así que el fix es transparente para todo lo ya verificado.

`Line.VERSION`: `1.4→1.5`.

**EXACTO PUNTO DE RETOMADA (previo)**: `com.ipserc.arith.geom` cerrado del todo. El usuario preguntó si la revisión JAVA de `com.ipserc.arith` estaba completa — inventario cruzado contra el historial de commits reveló 6 clases sin auditoría dedicada: `LUfactor.java`/`combinatoric/CombinationNoReps.java` (cero mención en ninguna sesión), y `QRfactor.java`/`SVDfactor.java`/`polynom/Spline.java`/`syseq/Syseqnum.java` (algún roce, sin caza de bugs dedicada).

## Decimoctava sesión, continuación — auditoría de `LUfactor.java` (7 agosto 2026)

A petición del usuario ("Sigamos con LUfactor.java"). **3 hallazgos reales, confirmados en ejecución antes de arreglar, todos arreglados**:

1. **Aliasing por `clone()` superficial en los 2 constructores `LUfactor(MatrixComplex[,LUmethod])`** — mismo bug exacto ya encontrado y arreglado en `Schurfactor` esta sesión. Confirmado con el mismo driver de mutación. Arreglado con `matrix.copy().complexMatrix`.

2. **`CROUTfactorize()` (el método probado primero por el `factorize()` por defecto) declaraba éxito con `NaN`/`Infinity` dentro** — el bootstrap de fila 0/columna 0 dividía por `A[0][0]` sin guarda, y a diferencia de `PIVOTfactorize()`/`CHOLESKIfactorize()`, nunca hacía la comprobación final de `NaN`/`Infinite`. Confirmado con `[[0,1],[1,0]]` (determinante `-1`, perfectamente invertible): `factorized()=true` con `L`/`U` llenos de `NaN`/`Infinity`, impidiendo el fallback automático a `PIVOTfactorize()`. Arreglado con una guarda temprana (`A[0][0]==0` → `return` limpio) más la comprobación final ya presente en los otros métodos.

3. **`CHOLESKYcoef()`/`CHOLESKIfactorize()` usaban la forma bilineal en vez de la Hermitiana** — mismo patrón que `Line.normalPoint()` (ya arreglado esta sesión): `.power(2)` sin conjugar en las sumas, y `cU = cL.transpose()` en vez de `cL.adjoint()`. Invisible para matrices reales simétricas, rota para Hermitianas genuinamente complejas (que el propio Javadoc de la clase dice soportar) — confirmado con una Hermitiana PD 2×2 compleja: `L·L^H` no reconstruía `A`. **De propina, encontrado al re-derivar la fórmula correcta**: un off-by-one independiente en el Paso 6 de `CHOLESKYcoef()` (`k<n-1` en vez de `k<n` en la suma del último elemento diagonal, invisible en matrices 2×2 porque el Paso 3 que lo habría expuesto no llega a ejecutarse para ese tamaño) — confirmado con una matriz real simétrica PD 3×3 aislando ese bug específico del de la conjugación. Arreglados los tres a la vez: conjugar el segundo factor en Steps 4/5/6, corregir el límite del bucle del Paso 6, y `cU = cL.adjoint()`.

**De propina**: `DOOLITTLEfactorize_()`/`DOOLITTLE_U()`/`DOOLITTLE_L()` (con guion bajo) eran código muerto — cero llamadores, sustituidos por `DOOLITTLEfactorize()` (reutiliza CROUT sobre la transpuesta). Eliminados los tres juntos.

**Verificación** (`ScratchLUfactorAudit01.java`, conservado, 6/6 OK): incluye casos diseñados para aislar cada hallazgo por separado — Hermitiana 2×2 (conjugación), real simétrica PD 3×3 (off-by-one del Paso 6, sin conjugación de por medio), Hermitiana PD 3×3 (ambos bugs combinados). Batería completa (`TestLU01`, `TestLU02`, `TestSolve09`) contra un build de referencia: los 3 exit=0 en ambos, con diffs de contenido — investigados y confirmados **enteramente explicados por matrices aleatorias sin semilla** en las secciones Hermitianas/Cholesky de esos tests (confirmado ejecutando el mismo build ya arreglado dos veces seguidas y viendo el mismo tipo de diferencia contra sí mismo, mismo patrón ya documentado repetidamente en el proyecto) — no hay ninguna sección con matriz fija cuyo resultado haya cambiado de forma inesperada.

`LUfactor.VERSION`: `1.4→1.5`.

**EXACTO PUNTO DE RETOMADA (previo)**: `LUfactor.java` cerrado. Quedaban sin auditoría dedicada: `combinatoric/CombinationNoReps.java`, `QRfactor.java`, `SVDfactor.java`, `polynom/Spline.java`, `syseq/Syseqnum.java`.

## Decimoctava sesión, continuación — auditoría de `QRfactor.java` + barrido de aliasing en todo `factorization/` (7 agosto 2026)

A petición del usuario ("Sigamos con QRfactor.java"). **3 hallazgos reales en `QRfactor.java` mismo, confirmados en ejecución, todos arreglados**:

1. **Aliasing por `clone()` superficial en el constructor** — mismo patrón exacto que `Schurfactor`/`LUfactor` (tercera aparición esta sesión). Arreglado con `matrix.copy().complexMatrix`.
2. **`qrHouseholder()` lanzaba `NullPointerException` con una matriz de 1 fila** — el bucle `k<colLen && k<rowLen-1` nunca se ejecuta cuando `rowLen==1` (`rowLen-1==0`), dejando `q[0]` sin asignar antes de `cQ=q[0]`. Una matriz de 1 fila tiene una QR trivial y válida (`Q`=identidad, nada por debajo de la diagonal que eliminar). Arreglado con `cQ=I` (la identidad ya construida) cuando `k==0` tras el bucle. Verificado también con 1×1.
3. **`cleanCR()` — código muerto** (cero llamadores en todo el proyecto). Eliminado. Tenía además un bug propio (solo limpiaba la última columna, no todas las de las filas por debajo de la diagonal) — irrelevante al ser inalcanzable.

**Investigado y descartado**: la cancelación catastrófica de `qrHouseholder()` (misma convención de signo ya diagnosticada y arreglada en `QRSchurfactor`/`Hessenbergfactor`, pero solo bajo reaplicación iterativa cerca de la convergencia). Probado con una columna deliberadamente casi alineada con su propio eje (`~1e-10`): reconstrucción y ortogonalidad ambas a precisión de máquina — confirma que no es un problema real para el uso de una sola pasada que `QRfactor` hace de sí mismo. No se tocó.

**Verificación** (`ScratchQRfactorAudit01.java`, conservado, 4/4 OK).

`QRfactor.VERSION`: `1.2→1.3`.

### Hallazgo sistémico: el mismo bug de aliasing en 4 clases más

Al preguntar el usuario si el patrón se repetía en otras clases usadas hoy, un `grep` de `matrix.complexMatrix.clone()` en `factorization/` reveló **5 ocurrencias más sin arreglar**, en 4 clases que ya habían tenido su propia sesión de auditoría dedicada en el pasado — pero *antes* de que este patrón de aliasing se descubriera (empezó con `Schurfactor`, esta misma sesión):

- `Diagfactor.java:111`
- `Hessenbergfactor.java:91`
- `QRSchurfactor.java:114`
- `SVDfactor.java:120` y `SVDfactor.java:131` (dos constructores)

(`Jordan.java:120` tiene el mismo patrón pero **comentado** — código aparcado, no activo, sin riesgo actual, no tocado.)

**Arreglado el mismo fix de una línea en los 5 sitios activos**, a petición explícita del usuario: `matrix.complexMatrix.clone()` → `matrix.copy().complexMatrix`. `Diagfactor.VERSION` `1.4→1.5`, `Hessenbergfactor.VERSION` `1.1→1.2`, `QRSchurfactor.VERSION` `1.1→1.2`, `SVDfactor.VERSION` `1.2→1.3`.

**Importante — alcance de este barrido**: estas 4 clases (`Diagfactor`, `Hessenbergfactor`, `QRSchurfactor`, `SVDfactor`) solo recibieron **este único fix mecánico de aliasing**, NO una auditoría completa a fondo como la que sí tuvieron `Schurfactor`/`LUfactor`/`QRfactor` esta sesión (formulas, off-by-ones, casos límite, etc.). Si se retoma alguna de estas 4 en el futuro con intención de auditoría profunda, el aliasing ya está resuelto pero el resto de cada clase sigue sin la misma revisión exhaustiva.

**Verificación**: `ScratchFactorizationAliasSweep01.java` (nuevo, conservado) — 5/5 OK, mismo driver de mutación que confirmó el bug en `Schurfactor`/`LUfactor`/`QRfactor`, aplicado a las 5 combinaciones clase/constructor. Además, compilados y ejecutados 9 tests directos representativos (`TestHessenberg01`, `TestQRSchur01`, `TestQRfactor01/02/03`, `TestSVD01`, `TestDiag01`, `TestDiagonal01`, `TestEigenV01`) — los 9 con `exit=0`. Dado que el fix es un cambio puro de semántica de copia (matemáticamente un no-op salvo que alguien mute el objeto construido después, lo que ninguno de estos callers hace) y ya se verificó exhaustivamente contra build de referencia 3 veces esta sesión con el mismo patrón exacto (`Schurfactor`/`LUfactor`/`QRfactor`, cero regresiones en los tres), no se repitió el ciclo completo de `git worktree` + diff numérico para los 4 restantes — juicio de riesgo/beneficio explícito, dado que la sesión se pausó a petición del usuario por conectividad.

## SESIÓN PAUSADA — Decimoctava sesión, continuación (7 agosto 2026), a petición del usuario ("Paramos por ahora... la conexión a internet apenas funciona")

**EXACTO PUNTO DE RETOMADA**: todo el código de esta sub-sesión (`QRfactor.java` completo + el barrido de aliasing en las 4 clases) está **arreglado, compilado y verificado** — commiteado y pusheado antes de cerrar (ver commits más abajo si esta nota no se ha actualizado con los hashes reales todavía). Nada a medias a nivel de código.

**Sin empezar, quedan 3 clases sin auditoría dedicada**: `combinatoric/CombinationNoReps.java`, `polynom/Spline.java`, `syseq/Syseqnum.java` — de la lista de 6 que salió al preguntar "¿hemos terminado la revisión JAVA de com.ipserc.arith?". `QRfactor.java`/`SVDfactor.java` de esa lista original ya están resueltos (`QRfactor` con auditoría completa, `SVDfactor` solo con el fix de aliasing — ver nota de alcance arriba).

**Patrón de bug recurrente a tener en cuenta para cualquier clase nueva que se audite en `com.ipserc.arith.factorization`** (y potencialmente otros paquetes con el mismo estilo, aunque no confirmado fuera de `factorization/`): el constructor `Clase(MatrixComplex matrix)` que hace `this.complexMatrix = matrix.complexMatrix.clone()` es casi siempre un bug de aliasing (shallow `Complex[][].clone()`, comparte las filas con el original) — el arreglo es mecánico y ya probado 7 veces esta sesión: `matrix.copy().complexMatrix`. Vale la pena un `grep -rn "complexMatrix.clone()"` de rutina al empezar cualquier auditoría nueva.

Candidatos grandes heredados, sin cambios: sustitución de GnuPlot/JavaPlot por Jzy3D/XChart; multiplicidad geométrica >1 en `Jordan.java`; decisión de infraestructura Java 1.8→16+/17+; pasada dedicada de Matemáticas Aplicadas y revisión de Física/Mecánica Cuántica reservadas para el final.

## Decimoctava sesión, continuación — retomada tras caída de conexión, auditoría de `CombinationNoReps.java` (7 agosto 2026)

Retomada la sesión ("Continuamos con complexarith. Lee el ComplexArithRev.md...") tras la pausa por conectividad de la sub-sesión anterior. Antes de continuar, verificación completa a petición del usuario ("Repasa lo último con lo qué estabas... no sé si terminaste todo completamente"): `git fetch`+`status` confirma 0 commits de diferencia con `origin/master`; recompilación **desde cero** (sourcepath limpio, sin reutilizar `classes/` para las clases propias del proyecto — solo como dependencia externa de `JavaPlot`/`Chronometer`, que no tienen fuente en el repo) de `ScratchFactorizationAliasSweep01.java` (5/5 OK) y de los 9 tests representativos citados en el commit `57b2233` (`TestHessenberg01`, `TestQRSchur01`, `TestQRfactor01/02/03`, `TestSVD01`, `TestDiag01`, `TestDiagonal01`, `TestEigenV01` — los 9 `exit=0`) — confirmado en vivo, no solo por el diff, que nada quedó a medias.

Nota de entorno nueva (no documentada hasta ahora): un classpath multi-entrada con `;` pasado a `java`/`javac` desde el `Bash` tool de este entorno (Git Bash sobre Windows) se corrompe de forma silenciosa — la clase principal no se encuentra aunque el `.class` exista. Workaround: nunca pasar más de una ruta en `-cp`; si hacen falta varias (p.ej. las clases propias recién compiladas + `JavaPlot`/`Chronometer` sin fuente en el repo), copiar los `.class` de la dependencia externa dentro del mismo directorio de salida antes de ejecutar.

Elegido `combinatoric/CombinationNoReps.java` (163 líneas, motor de combinaciones sin repetición usado por `MatrixComplexRank.rank0()`/`majorIL()`) de la lista de 3 pendientes.

### Auditoría, verificada contra fuerza bruta antes de reportar (`ScratchCombinationAudit01.java`, conservado)

El algoritmo central es **matemáticamente correcto**: 305/305 checks contra una enumeración de referencia independiente (`getCollection` para `grade=0..8`/`order=0..grade` exhaustivo, `numberOf()` contra C(n,k) para `grade=0..15`, `getItem(n)` contra `getCollection()[n]`).

**2 hallazgos reales, confirmados en ejecución**:
1. **`order > grade` → `StackOverflowError`, no una excepción clara.** `numberOf()` llama `factorial(grade-order)`; con `order>grade` el argumento es negativo y `factorial()` (`if(num==0) return 1; else factorial=num*factorial(--num);`) nunca llega al caso base — recursión infinita. Confirmado: `numberOf(3,5)` agota la pila.
2. **`factorial(grade)` desborda `long` en silencio para `grade>=21`, corrompiendo `numberOf()`.** `21! ≈5.1×10¹⁹ > Long.MAX_VALUE`; Java no lanza excepción, da la vuelta. Confirmado con un caso trivialmente exacto: `numberOf(25,1)` daba `0` en vez de `25`.

Impacto real: **latente, ninguno de los dos se dispara hoy** — el único llamador de producción (`MatrixComplexRank.rank0()`/`majorIL()`) siempre invoca con `order<=maxRank<=grade` (demostrado por construcción: `maxRank=min(rows,cols)` tras el posible `transpose()`) y `grade` (dimensión de matriz) rara vez llega a 21+ (a ese tamaño el propio algoritmo de rango por menores ya es inviable, `C(20,10)≈185.000`). `getItem`/`getAll`/`numberOf` en sí son públicos pero sin llamador externo actual — minas reales para uso futuro directo de la API.

**Colateral encontrado en `MatrixComplexRank.java` (el único llamador) al revisar el contexto de uso**: copy-paste en `rank0()`/`majorIL()` — el bucle que construye `colsi[]` usaba `idx < rowsi.length` en vez de `idx < colsi.length` (inofensivo hoy porque ambos siempre miden `order`, pero incorrecto por diseño).

### Arreglado, los 3 hallazgos, a petición del usuario ("Sí, arregla los 2 hallazgos y también el copy-paste de MatrixComplexRank")

**`CombinationNoReps.java`** (VERSION 1.0→1.1): `factorial(int)` gana una guarda `num<0` → `IllegalArgumentException` (arregla el hallazgo 1 en su raíz — cualquier llamador futuro de `factorial()` con negativo, no solo el camino vía `numberOf()`, queda protegido). `numberOf(int,int)` reescrito con la fórmula multiplicativa iterativa (`result = result*(grade-i)/(i+1)`, sin pasar por `factorial()` en absoluto) — evita el desbordamiento intermedio de raíz, y añade guardas explícitas `grade<0`/`order<0||order>grade` con mensaje claro.

**`MatrixComplexRank.java`**: copy-paste arreglado (`idx < colsi.length`). A continuación, el usuario señaló que las 4 copias idénticas del patrón "convertir `long[]` a `int[]`" (2 en `rank0()`, 2 en `majorIL()`) eran código duplicado de verdad ("¿El copy-paste es el mismo código? Entonces cámbialo por la llamada al método. No quiero código duplicado") — extraído `private static int[] toIntArray(long[])`, las 4 copias sustituidas por la llamada. `MatrixComplex.VERSION` `1.54→1.55` (nota de versión en el fichero padre, ya que `MatrixComplexRank` es un helper extraído sin `VERSION` propio).

### Verificación tras el fix

- `ScratchCombinationAudit01.java` ampliado a regresión permanente (448/448 OK): las 305 comprobaciones originales siguen pasando; `numberOf(25,1)` ahora da `25`; `numberOf(3,5)` y `factorial(-1)` ahora lanzan `IllegalArgumentException` en vez de `StackOverflowError`; barrido adicional `grade=16..40` (más allá del punto de desbordamiento antiguo) contra una referencia independiente, sin desviaciones.
- Batería completa (`TestRank01/02/03/05`, `TestRankCheck01`, `TestKernel01`, `TestNullspace01`) recompilada desde cero (sourcepath limpio) y ejecutada contra un build de referencia en `git worktree` desde `HEAD` (commit `57b2233`): `exit=0` en ambos para los 7. Diffs de contenido presentes pero investigados y confirmados **ruido puro** de matrices/artwork ASCII sin semilla fija (mismo patrón ya documentado repetidamente) — confirmado ejecutando el propio build ya arreglado dos veces seguidas y viendo el mismo tipo de diff contra sí mismo. Dentro de cada ejecución, `Rank0(aMatrix)` coincide con `TRUE Rank`/`Rank1`/`Rank2` en todos los casos de `TestRank01/02/03` (consistencia interna, ya que el contenido exacto no es comparable por el ruido de semilla).
- `TestRank04` (no estaba en la lista original de "9 representativos", se incluyó por explorar la carpeta): se cuelga (timeout) tanto antes como después del fix — **confirmado no relacionado**, su `main()` solo ejercita `rank1()`/`rank2()` en un bucle de 10000 matrices 5×6, nunca llama a `rank0()`/`majorIL()`/`CombinationNoReps` — cuelgue preexistente, fuera de alcance, no investigado más.
- `majorIL()` no tiene test dedicado en el proyecto (confirmado por grep) — verificado por construcción (misma estructura de bucle exacta que `rank0()`, que sí está verificado end-to-end) más el propio driver de la clase base (`ScratchCombinationAudit01.java`).

`CombinationNoReps.VERSION`: `1.0→1.1`. `MatrixComplex.VERSION`: `1.54→1.55`.

**EXACTO PUNTO DE RETOMADA**: `CombinationNoReps.java` **CERRADO**, arreglado y verificado, sin commitear todavía (commit inmediatamente después de esta nota). De la lista de 3 clases sin auditoría dedicada, quedan **2**: `polynom/Spline.java`, `syseq/Syseqnum.java`.

## Decimoctava sesión, continuación — auditoría de `Spline.java`, destapa 2 bugs reales en `MatrixComplex` (7 agosto 2026)

A petición del usuario ("Sigamos con Spline.java"). La propia matemática del spline cúbico natural (`interpolate3Natural`) resultó **correcta** — verificada contra una implementación de referencia independiente (algoritmo de Thomas, sin compartir código con `Spline.java`) con datasets de 4/5/6 puntos y espaciado irregular: error máximo `~1e-14` (precisión de máquina), interpola los nudos exactamente. Pero la batería de verificación (barrida hasta los casos mínimos, 3 y 2 puntos) destapó **2 bugs reales que no viven en `Spline.java` sino en `MatrixComplex`**, expuestos por esos casos límite.

### Hallazgo 1: `MatrixComplex.dividesleft()` — copy-paste de `dividesright()`, HIGH, resultado numérico incorrecto en silencio

```java
public MatrixComplex dividesleft(MatrixComplex cMatrix) {
    if (this.rows() == 1 && this.cols() == 1) return cMatrix.inverse().times(this.getItem(0, 0));
    ...
```
`dividesleft` documenta `this⁻¹·cMatrix`. Con `this` 1×1 (escalar `a`), debería devolver `a⁻¹·cMatrix`, pero la fórmula (copiada de `dividesright()`, donde SÍ es correcta para `this·cMatrix⁻¹`) calcula `cMatrix⁻¹·a` — para un sistema de 1 ecuación/1 incógnita `a·x=b`, da `a/b` en vez de `b/a`. Confirmado con un caso trivial: `6·x=-15` (esperado `-2.5`) daba `-0.4` (`=6/-15`). Exactamente la ruta que usa `MatrixComplexEquationSystems.solveGauss()` en su rama DETERMINATE (`coefMatrix.dividesleft(indMatrix)`) — **cualquier sistema lineal de una sola incógnita resuelto vía `Syseq`/`solve()`/`solveGauss()` en todo el proyecto daba la respuesta invertida, en silencio**. Lo disparó el spline natural con exactamente 3 puntos (1 incógnita interior, `Syseq(1)`). También alcanzable desde `VectorComplex.baseChg()` para un cambio de base en un espacio 1-D.

**Arreglado**: `cMatrix.times(this.getItem(0, 0).reciprocal())` (escala `cMatrix` por `1/a`, por simetría con la rama correcta de `dividesright()`). La segunda rama rápida (`cMatrix` 1×1) tenía el mismo problema en espejo — `this.divides(cMatrix.getItem(0,0))` nunca invierte `this`, incorrecto para una división por la izquierda — arreglada a `this.inverse().times(cMatrix.getItem(0,0))`; hoy inalcanzable desde `solveGauss()` (esa rama y la primera coinciden exactamente cuando ambos operandos son 1×1, y la primera gana), arreglada de todos modos por ser el mismo tipo de bug en el mismo método.

### Hallazgo 2: `MatrixComplex.cols()` devuelve `0` para cualquier matriz de 0 filas → crash en sistemas de 0 incógnitas, MEDIUM

`cols()` lee `complexMatrix[0].length`; con 0 filas no existe `complexMatrix[0]`, cae al `catch`, devuelve `0` (la columna real se pierde, es información que un array irregular de Java no puede recuperar una vez `rows=0` — limitación arquitectónica de fondo, no arreglada en general, ver nota de alcance abajo). `Spline` con exactamente 2 puntos crea `Syseq(0)` (0 filas, 1 columna nominal) — `coefMatrix()` calcula `colLen-1 = 0-1 = -1` y `new MatrixComplex(0,-1)` explota con `NegativeArraySizeException`.

**Arreglado, en `Spline.interpolate3Natural()` (no en `MatrixComplex.cols()`)**: con menos de 2 intervalos no hay incógnitas interiores que resolver (condiciones de contorno natural ya fijan `M_0=M_n=0`, ver `Mnatural()`) — envuelta la construcción/resolución del sistema en `if (this.intervals > 1)`, saltando directo a la construcción polinómica (trivialmente correcta, todo `M=0`) cuando no aplica. Se descartó tocar `MatrixComplex.cols()` en general por desproporcionado (exigiría guardar el número de columnas como campo aparte, tocando la representación central de la clase) frente a esta guarda local, mucho más barata y suficiente para el disparador real encontrado.

**De propina**, en la misma auditoría: la guarda del superdiagonal en la construcción del sistema (`j+1 <= this.intervals`) era mucho más laxa de lo pretendido — confirmado inofensiva en la práctica (la escritura incondicional del RHS en la línea siguiente siempre sobreescribía el valor erróneo cuando la guarda era demasiado laxa), pero ajustada al límite matemáticamente correcto (`j+1 < M.cols()-1`) en vez de depender del orden de escritura para disimularlo.

### Verificación

- `ScratchSplineAudit01.java` (conservado): 29/29 OK — los 6 datasets (3/4/5/6 puntos, espaciado irregular, degenerado de 2 puntos) contra la referencia independiente, incluidos los 2 casos que antes fallaban (3 puntos: error `0.54` → `~1e-14`; 2 puntos: `NegativeArraySizeException` → se reduce correctamente a línea recta).
- `ScratchDividesLeftAudit01.java` (nuevo, conservado): 7/7 OK — caso 1×1 puro, broadcast escalar en ambos sentidos, caso general NxN sin cambios, consistencia contra `inverse().times()`.
- Batería de 15 ficheros (`TestBase01/02`, `TestMatrixOperations01`, `TestSolve00-05`, `TestVector01/02/03/05/06/07`) recompilada desde cero y ejecutada contra un build de referencia en `git worktree` desde `HEAD` (commit `5cfefad`): mismos `exit code` en los 15; diffs de contenido investigados y confirmados ruido de matrices/vectores sin semilla fija (incluido `TestVector05`, que usa `baseChg()` pero con bases 3×3 fijas — no ejercita la rama 1×1 del bug, confirmado con round-trip `vb1==vb3==vb4` intacto en ambos builds). `TestSpline01`/`TestSpline02` (datos deterministas, uso real con `degree=3`) dan salida **idéntica byte a byte** entre referencia y build arreglado, salvo el número de versión — cero regresión en el camino ya ejercitado por el proyecto.
- Repasado el resto de `Spline.java` a petición del usuario: sin más bugs reales. `getComponentFromPoint_DEBUG`/`getComponentFromPoint1` son variantes sin llamador externo (código muerto). `interpolate3Periodic`/`interpolate3Complete` son stubs `TODO` explícitos del propio autor, inalcanzables desde la API pública `interpolate()`. El clamp de ángulo en `walkInterval()` (`vectAngle > Math.PI`/`< -Math.PI`) nunca se dispara (`Math.atan()` nunca excede `±π/2`) — vestigial, inofensivo.

`MatrixComplex.VERSION`: `1.55→1.56`. `Spline.VERSION`: `1.0→1.1`.

**EXACTO PUNTO DE RETOMADA**: `Spline.java` **CERRADO**, arreglado y verificado, sin commitear todavía (commit inmediatamente después de esta nota). De la lista de 3 clases sin auditoría dedicada, queda **1**: `syseq/Syseqnum.java`. Nota para esa próxima auditoría: `Syseq.java` (mismo paquete) tiene el mismo patrón de aliasing por `clone()` superficial ya visto repetidamente en `factorization/` esta sesión (`Syseq(MatrixComplex matrix)`, línea 83: `this.complexMatrix = matrix.complexMatrix.clone();`) — confirma que el patrón existe fuera de `factorization/` (antes solo sospechado, no confirmado); no tocado hoy por estar fuera del alcance de `Spline.java`, pero vale la pena revisarlo al auditar `Syseqnum.java` o el propio `Syseq.java`.

## Decimoctava sesión, continuación — parche de ventana de gnuplot en los 23 sitios de `.plot()` de la librería (7 agosto 2026)

Interrupción a petición del usuario, antes de seguir con `Syseqnum.java`: "Los métodos plot no funcionan correctamente y hay que introducir un parche... antes del plot" — el zoom de la ventana de gnuplot se queda congelado. El usuario ya había aplicado y probado el parche por su cuenta (fuera de esta sesión, en Eclipse) en sus propios ficheros sueltos `src/TestComplex/plotFunc01-09.java` (confirmados como suyos, no tocar — mismo patrón ya documentado en memoria); pidió replicar el mismo parche en el código de librería real.

**Parche** (idéntico en los 23 sitios, solo cambia el nombre de la variable `JavaPlot` local — `p` en casi todos, `plt` en `PolynomPlot.java`): justo antes de cada `X.plot();`,
```java
X.setPersist(true);
X.getPostInit().add("set terminal windows");
```
`grep -rn "\.plot();" src/com/ipserc/arith/` localizó los 23 sitios en 5 ficheros: `PolynomPlot.java` (11), `Fourier.java` (6), `Laplace.java` (3), `Z.java` (2), `MatrixComplexFunctions.java` (1) — todos con `X.plot();` como línea exacta y única indentación por fichero, lo que permitió un `Edit` con `replace_all` por fichero (confirmado `setPersist`/`.plot()` con el mismo recuento tras cada uno). Confirmado antes de tocar nada que `setPersist`/`getPostInit` no se usaban ya en ningún sitio de la librería (sin duplicados).

**Verificación**: compilación limpia de los 5 ficheros desde fuente fresca (sin errores/warnings nuevos); diff puramente aditivo, 92 inserciones (23 sitios × 4 líneas), cero líneas borradas o modificadas fuera del parche. ~~No verificable de punta a punta en este entorno — gnuplot no es ejecutable de punta a punta aquí (limitación ya documentada varias veces esta sesión)~~ → **CORREGIDO** (8 agosto 2026, sesión de ampliación de `MatrixComplexPlot.java`): resultó ser una suposición incorrecta, nunca comprobada en vivo — `where gnuplot` no lo encuentra en el `PATH` de Git Bash, pero el propio JVM sí localiza y lanza un `gnuplot` real (probado sin querer con un script de auditoría que invocaba `plot()` de verdad: el usuario confirmó ver ventanas de gnuplot abrirse en su escritorio). El bloqueo real de esta sesión no era la ausencia de gnuplot sino las rutas Linux hardcodeadas (`/home/ipserc/...`) en algunos test drivers — eso sigue siendo cierto y sigue bloqueando esos ficheros concretos. Ver la sección "Ampliación de `MatrixComplexPlot.java`" más abajo para el detalle y la regla nueva de precaución al invocar `plot()` en pruebas. El resto de esta sesión ya validó el comportamiento real por otra vía (el propio usuario, fuera de esta sesión), así que la conclusión práctica de aquel momento no cambia — solo el diagnóstico de *por qué* no se verificó aquí.

`Polynom.VERSION`: `1.13→1.14` (cubre `PolynomPlot.java`, helper sin `VERSION` propio). `Fourier.VERSION`: `1.5→1.6`. `MatrixComplex.VERSION`: `1.56→1.57` (cubre `MatrixComplexFunctions.java`, helper sin `VERSION` propio). `Laplace.java`/`Z.java` sin campo `VERSION` (ninguno lo tenía antes, consistente con el patrón ya documentado).

**EXACTO PUNTO DE RETOMADA**: parche de gnuplot **CERRADO** en los 23 sitios, sin commitear todavía. Retomar `syseq/Syseqnum.java` (última de las 3 clases sin auditoría dedicada) queda pendiente, sin cambios respecto a la nota de arriba.

---

## Decimoctava sesión, continuación — auditoría de `syseq/Syseqnum.java`, cierra la lista de 6 clases pendientes (7 agosto 2026)

Retomada tras confirmar (`git log`/`git status`) que los 3 commits de la pausa anterior (`5cfefad`, `d85c085`, `162478c`) seguían pusheados y nada quedaba a medias.

**Bug de aliasing confirmado en 3 sitios** (mismo patrón de `clone()` superficial de array 2D de Java ya arreglado 9+ veces esta sesión en `factorization/`, y ya sospechado en `Syseq.java` al auditar `Spline.java`):
- `Syseq.java:83` — constructor `Syseq(MatrixComplex matrix)`: `this.complexMatrix = matrix.complexMatrix.clone();`
- `Syseqnum.java:104` — constructor `Syseqnum(MatrixComplex matrix)`: mismo patrón.
- `Syseqnum.java:136` — override `clone()`: `newSyseqnum.complexMatrix = this.complexMatrix.clone();` (ni siquiera reutilizaba `MatrixComplex.clone()`/`copy()`, que sí hacen copia profunda correctamente).

Verificado ANTES de arreglar con `ScratchSyseqnumAlias01.java` (conservado en `src/TestComplex/`): mutar el `Syseq`/`Syseqnum`/su clon corrompía silenciosamente la `MatrixComplex` original pasada al constructor. Impacto real en la librería (`Eigenspace.java:732`, `MatrixComplexKernel.java:76`, `Polynom.java:1905`, `Spline.java:238`) bajo porque la matriz pasada en esos sitios es siempre un resultado temporal recién construido, pero el riesgo para cualquier código futuro que reutilice la matriz original es el mismo de siempre. Arreglado: los 3 sitios ahora usan `copy().complexMatrix`. `Syseq.VERSION`: `1.6→1.7`. `Syseqnum.VERSION`: `1.2→1.3`.

**Falsa alarma descartada tras verificar numéricamente** (antes de reportarla): `gaussSeidel()` y `sucor()` tienen `for (j = 0; j < i-1; ++j)` en la primera suma de sigma, en vez de `j < i` como en `symsucor()` (que sí tiene el mismo bucle bien escrito) — a primera vista parecía un bug real (omite el término `unkMatrix[i][i-1]*x[i-1]`). Pero ambos métodos ejecutan siempre `syseqTriang.triangleUp()` antes de iterar, y `triangleUp()` resultó hacer eliminación gaussiana real (no solo reordenar filas, pese a su Javadoc) dejando toda la submatriz por debajo de la diagonal a cero — así que el término que "falta" siempre multiplica un cero, y el bucle es código muerto inofensivo en la práctica actual. Verificado con `ScratchSyseqnumGS01.java` (conservado): sistema 3×3 de prueba, `gaussSeidel()` converge exactamente a la solución exacta (0.9642857/0.8571429/0.4642857) tanto antes como después del fix de aliasing. No se toca — el usuario puede pedir limpieza cosmética en otro momento si quiere.

**Nota aparte, no bug**: `genminres()` (Generalized Minimal Residual) está claramente incompleto/experimental — `DEBUG_ON = true` fijo, `println("ESO")` de depuración suelto, sin chequeo de convergencia ni actualización de `solved`. No se toca, fuera de alcance de esta auditoría.

**Verificación**: compilación limpia de `Syseq.java`+`Syseqnum.java`+sus 4 llamadores directos (`Eigenspace.java`, `MatrixComplexKernel.java`, `Polynom.java`, `Spline.java`) desde fuente fresca. Los 2 tests `Scratch*` recompilados y re-ejecutados tras el fix: aliasing ya no se reproduce, `gaussSeidel()` sigue convergiendo a la solución exacta (sin regresión). Commit `7bb512c`, pusheado pendiente de confirmar en el próximo cierre.

**CIERRA la lista original de 6 clases sin auditoría dedicada** que salió el 7 de agosto (`LUfactor.java`, `QRfactor.java`, `Spline.java`, `SVDfactor.java`, `CombinationNoReps.java`, `Syseqnum.java`) — las 6 completadas.

---

## Decimoctava sesión, continuación — `genminres()` implementado entero, `congrad()` arreglado (7 agosto 2026)

A petición del usuario, revisado el candidato suelto que había quedado anotado tras cerrar la auditoría de `Syseqnum.java`: `genminres()` (Generalized Minimal Residual) estaba marcado como "incompleto/experimental". Verificado en vivo ANTES de tocar código (`ScratchGenminresProbe01.java`): el método calculaba vectores de Arnoldi y una matriz de Hessenberg pero **nunca actualizaba `xi`** — devolvía siempre el `initGuess` sin resolver nada, para cualquier entrada. Diagnóstico completo presentado al usuario (5 piezas ausentes: la actualización de la solución, el almacenamiento de la base de Krylov, la forma de `h` — `n×n` en vez de `(m+1)×m` —, la resolución del mínimo cuadrado sobre la Hessenberg, y `β` descartado; más 3 cabos sueltos: el aviso `isSymmetric()` copiado al revés de `congrad()`, sin chequeo de convergencia, `DEBUG_ON` sin cablear) antes de implementar nada, sin arreglar por iniciativa propia.

**Implementado entero** (commit `a2d99e1`) como GMRES(m) reiniciado: base de Krylov guardada en `V[]`, `h` con la forma `(kry+1)×kry` correcta, producto interno hermítico (`V[i].adjoint()`, no `.transpose()` — necesario para matrices genuinamente complejas, un bug adicional del esbozo original que también se corrigió), resolución del mínimo cuadrado sobre la Hessenberg vía rotaciones de Givens complejas + sustitución hacia atrás (ausente del todo antes), actualización real `xi += V·y` y chequeo de convergencia en cada reinicio. Se quitó el guard `isSymmetric()` (copiado de `congrad()`, con el aviso literalmente al revés — GMRES no requiere simetría, existe precisamente para el caso general) — ahora triangulariza siempre, igual que `jacobi()`/`gaussSeidel()`/`sucor()`/`symsucor()`. Verificado con 3 casos calculados/comprobados a mano (simétrico real, no simétrico real, no simétrico complejo — este último ejercita el producto interno hermítico): los 3 convergen a precisión de máquina, residuo verificado contra las ecuaciones originales.

**Hallazgo colateral durante la verificación**: al ejecutar `TestSyseqnum01.java` (que llama a `congrad()` justo antes de `genminres()`), `congrad()` reventaba con `IllegalArgumentException` en una matriz no simétrica cualquiera. Investigado a petición del usuario ("revísalo también"): **3 sitios de `congrad()` multiplicaban una matriz-escalar (1×1, resultado de un producto interno) por la IZQUIERDA de un vector `(n,1)`** — `(ro1.divides(ro2)).times(pi)`, `alpha.times(pi)`, `alpha.times(qi)` — inválido para `times(MatrixComplex)`, que exige `cols(izquierda)=filas(derecha)`; el orden correcto es `vector.times(escalar)`. Como `MatrixComplex.times()` no lanza excepción ante formas incompatibles (el mismo defecto ya visto enmascarando el bug de `genminres()` — solo imprime un aviso a `stderr` y sigue con una matriz de forma incorrecta), el fallo no explotaba ahí sino un paso después, en el primer `plus()` que sí comprueba formas — de ahí que el stack trace señalara una línea que no era la causa real. Confirmado reproduciendo con una matriz SPD 3×3 limpia (solución exacta conocida `(1,2,3)`): crashea en la primera iteración, independientemente de la rama simétrica/no-simétrica. Confirmado con `git log` que la línea no ha cambiado desde el commit original de 2021 (`97997c4`, `Syseqnum 1.1`) — **`congrad()` no ha funcionado nunca para ningún sistema de más de 1 incógnita, en toda la historia del proyecto**.

Diagnóstico presentado y arreglo verificado en una edición desechada (revertida con `git checkout`) ANTES de aplicarlo de verdad, siguiendo el mismo patrón de "análisis antes de arreglar" — el usuario confirmó y pidió aplicar y commitear (commit `d3b6b88`). Arreglado invirtiendo el orden de los 3 productos. Verificado con `ScratchCongradProbe01.java` (conservado): converge a la solución exacta en el sistema SPD de prueba. Con el crash ya arreglado, `congrad()` sobre una matriz NO simétrica falla limpiamente ("FAILS", no converge) en vez de crashear — comportamiento correcto y esperado (el Gradiente Conjugado clásico solo está garantizado para simétricas definidas positivas), no un bug nuevo.

De propina, a petición del usuario, las cabeceras Javadoc de `congrad()`/`genminres()` se ampliaron con una explicación real del algoritmo (qué problema resuelve cada uno, cómo funciona paso a paso, y por qué uno exige simetría y el otro no) — antes tenían `@param`/`@return` vacíos o una sola línea.

**Nota para futuras auditorías**: `MatrixComplex.times()`/`plus()` no siempre fallan alto ante formas incompatibles — `times()` en concreto solo avisa por `stderr` y continúa con una matriz de forma incorrecta (línea ~1983 de `MatrixComplex.java`, con un `//System.exit(1);` comentado, i.e. ya se planteó cortar ahí y se descartó en algún momento). Esto ya ha enmascarado 2 bugs reales distintos esta sesión (`genminres()` y `congrad()`) — cualquier método con encadenamientos de `.times()`/`.plus()`/`.minus()` merece sospecha extra si su comportamiento es "raro pero no crashea", y cualquier excepción real de forma incompatible puede señalar una línea que NO es la causa raíz (el fallo real ocurrió un paso antes, en el `times()` silencioso).

`Syseqnum.VERSION`: `1.3→1.5` (`1.4` genminres, `1.5` congrad). Ambos commits (`a2d99e1`, `d3b6b88`) pusheados a `origin/master`.

**Sin punto de retomada pendiente conocido tras este cierre** — preguntar al usuario por dónde seguir.

---

## Decimoctava sesión, continuación — inventario y cierre de los `KNOWN LIMITATION` documentados en todo el proyecto (7-8 agosto 2026)

A petición del usuario ("¿Qué hay documentado como incompleto (Javadoc+aviso) en el proyecto?"), barrido completo del código fuente (`grep -i "KNOWN LIMITATION\|limitación\|incompleto\|experimental"` sobre `src/com/ipserc/arith`, verificando cada resultado contra el Javadoc VIGENTE del método, no solo el changelog histórico, para no reportar como abierto algo ya cerrado). Encontrados 6 puntos reales, presentados sin suavizar con una evaluación honesta de coste/naturaleza de cada uno, más un hallazgo colateral (referencia cruzada obsoleta en `Line.java`). El usuario pidió limpiar el colateral y resolver los 6, en el orden propuesto, cerrando el más profundo como irresoluble.

**Hallazgo colateral, limpiado primero** (commit `9fbe2ee`): `Line.intersection(Line)`'s Javadoc todavía citaba "el KNOWN LIMITATION documentado arriba para `distance(Line)`" como si siguiera vigente — esa limitación (3D-only) se resolvió de verdad en VERSION 1.4, la referencia cruzada simplemente no se actualizó. Solo doc, `Line.VERSION` `1.5→1.6`.

**Punto 1, `sqrtTriangular()` (bloque nilpotente de autovalor cero repetido) — RECLASIFICADO tras investigar, no era lo que parecía** (commit `24ac6b7`): el triage inicial lo daba como "contenido, arreglo real razonable via Schur-Parlett por bloques". Al cavar la matemática antes de escribir código (Schur-Parlett SÍ ayuda para autovalores NO-cero repetidos, pero `sqrt` no es diferenciable en 0) se confirmó que un bloque de Jordan nilpotente de tamaño≥2 genuinamente NO tiene raíz cuadrada — ni triangular ni de ningún tipo, por ningún método, hecho matemático (la función `f(J)` vía cálculo funcional de Jordan exige que `f` sea diferenciable lo suficiente en el autovalor, y `sqrt` no lo es en 0). Y como `e^L` nunca puede tener autovalor 0, el logaritmo de una matriz con ese bloque tampoco existe — así que no había nada que "arreglar" matemáticamente. El cambio real: falla explícito con mensaje específico en cuanto la división degenerada está a punto de ocurrir, en vez de propagar `NaN`/`Infinity` hasta que `logm()` agota su tope genérico de 100 iteraciones con un mensaje mucho menos útil. Verificado con `ScratchLogmNilpotentProbe01.java` (mensaje específico confirmado en el primer intento, no en el intento 100) y `TestLogmAudit01.java` (15/15 sin regresión). `MatrixComplex.VERSION` `1.57→1.58`.

**Punto 2, `Fourier.DFT()` fallback O(n²) para señal compleja — arreglo real** (commit `78f84bf`): calculaba solo la primera mitad de las frecuencias y rellenaba el resto vía `X[N-k]=conj(X[k])`, simetría válida solo para señal de entrada real, incorrecta en silencio para una señal genuinamente compleja con N no potencia de 2. Arreglado calculando las N frecuencias directamente, sin el atajo. Verificado con `ScratchFourierComplexDFT01.java` (señal compleja `e^{it}`, N=6) contra una DFT de fuerza bruta independiente: coincide a precisión de máquina; sin regresión para señal real (`ScratchFourierRealDFT01.java`, N=7). `Fourier.VERSION` `1.6→1.7`.

**Punto 3, `QRSchurfactor` — desplazamientos excepcionales — arreglo real** (commit `c7a42f8`): añadido `exceptionalShift()` (fórmula ad-hoc estándar de LAPACK `dlahqr`/`zlahqr`) que sustituye al desplazamiento de Wilkinson cada `EXCEPTIONAL_SHIFT_INTERVAL` (10) iteraciones consecutivas sin deflacionar, para escapar del raro caso de estancamiento. Verificado sin regresión (`TestQRSchur01` 9/9, `TestEigenspaceQRCompare01` 4/4 incluyendo 300 matrices aleatorias, `TestEigenspaceFallback01` 3/3); el propio código del desplazamiento excepcional verificado forzándolo a disparar en cada iteración (interval=1 temporal, revertido): ejecuta sin corromper nada, solo converge más despacio (esperado, es un escape de emergencia). `QRSchurfactor.VERSION` `1.2→1.3`.

**Punto 4, `ComplexCalculus` (`func` no debe mutar su argumento) — SIN cambio de código, tras verificar** (commit ninguno, solo análisis): el candidato era "copiar defensivamente el argumento antes de invocar `func`". Al revisar cada sitio de `func.apply(...)` (12+ en el fichero), TODOS pasan un `Complex` recién construido con operaciones no-mutantes, nunca una referencia reutilizada entre llamadas — así que incluso un `func` hipotético que mutara-y-devolviera su argumento no podría corromper nada observable en este código, ya que nada más retiene esa referencia. Copiar defensivamente añadiría una asignación en un bucle caliente (Simpson's rule, miles de evaluaciones) sin cerrar ningún riesgo real. Se deja el Javadoc existente tal cual — ya es la conclusión correcta.

**Punto 5, `VectorComplex.vectorprod()` — decisión: reforzar, NO deprecar, más un arreglo real** (commit `696d11a`): confirmado (teorema de Eckmann) que un producto vectorial BINARIO genuino solo existe en dimensión 3 o 7 — `crossprod()` ya cubre 7D vía octoniones, así que no hay forma de generalizar la fórmula de `vectorprod()` sin cambiar de operación. Decidido NO deprecar (~20 call-sites, sigue siendo la operación correcta y estándar en su alcance 3D) — en su lugar se cerró el defecto real: fuera de 3D devolvía basura en silencio (`(0,0)` en 2D) en vez de fallar. Ahora lanza `IllegalArgumentException` explícito si algún vector no es exactamente 3D. Verificado sin regresión (`TestVectorAudit01/02`, 28+9 OK, `vectorprod()` en 3D intacto); los scripts exploratorios sin aserciones `TestVector03/04/05/06` (que ya llamaban a `vectorprod()` en 5D/6D) ahora fallan explícito en vez de calcular basura — comportamiento correcto, no una regresión. `VectorComplex.VERSION` `1.10→1.11`.

**Tangente del usuario durante este punto, confirmada correcta y ya implementada**: el usuario propuso una interpretación "romántica" — el producto vectorial de 2 vectores 3D coplanares es como el de 2 vectores 2D que "se abre" a 3D, y por extensión 4/5/6D "se abrirían" a 7D. Confirmado que **no es solo poético, es literalmente lo que `crossprod()` ya hace** (`VectorComplex.java:829-839`: `colLen` 2-3 → `crossprodP(vector,3)`; `colLen` 4-7 → `crossprodP(vector,7)`) — verificado en vivo con `TestVector03` (2 vectores 5D dan un resultado de 7D). El usuario extendió la idea al concepto físico de "momento" (torque `r×F`): confirmado que el momento angular es genuinamente un BIVECTOR (`r∧F`, tensor antisimétrico de rango 2, `n(n-1)/2` componentes) que solo "se disfraza" de vector en 3D porque `n(n-1)/2=n` únicamente para `n=3` (dualidad de Hodge) — en cualquier otra dimensión (incluida 2D, donde se queda como escalar) el momento angular NO es un vector genuino. Es un objeto distinto de `vectorprodN()` (que envuelve `n-1` vectores, no 2) — candidato anotado para una futura pasada de Física/Mecánica Cuántica: un `momentum()`/`wedge2()` que devuelva la matriz antisimétrica genuina en cualquier dimensión, coincidiendo con `vectorprod()` solo en 3D vía esa dualidad. No implementado, solo documentado aquí para no perderlo.

**Punto 6, `Polynom.solveAberth()`/`Jordan.factorize()` (mal condicionamiento de raíces/autovalores repetidos) — cerrado como IRRESOLUBLE en firme** (commit `4dbeb81`): redactado explícitamente que la sensibilidad `~O(ε^(1/m))` de una raíz repetida ante perturbación de coeficientes es un hecho matemático del problema (resultado clásico de Wilkinson), cierto para cualquier método de precisión finita — no un hueco pendiente de una idea mejor. La deflación ya se investigó y descartó con rigor (barrido de 298+295 casos, sesión Decimosexta); QR-con-desplazamientos ya arregló el AGRUPAMIENTO, un problema distinto de la precisión de la raíz en sí. Solo aritmética exacta/simbólica lo eliminaría — paradigma computacional distinto por completo, fuera de alcance por arquitectura de toda la librería, no por omisión. Sin cambio de comportamiento, solo doc. `Polynom.VERSION` `1.14→1.15`, `Jordan.VERSION` `1.4→1.5`.

**Verificación agregada**: cada punto verificado individualmente antes de commitear (ver arriba); ningún test preexistente roto salvo los 4 scripts exploratorios sin aserciones de `vectorprod()` en no-3D, cuyo nuevo comportamiento (fallar explícito) es la mejora, no una regresión. 7 commits en este bloque: `9fbe2ee`, `78f84bf`, `24ac6b7`, `c7a42f8`, `696d11a`, `4dbeb81`, más este mismo commit de doc.

**Sin punto de retomada pendiente conocido tras este cierre** — preguntar al usuario por dónde seguir. Candidato suelto anotado (no urgente): el `momentum()`/bivector de arriba, para cuando se aborde la fase de Física/Mecánica Cuántica.

---

## Decimoctava sesión, continuación — auditoría a fondo de `SVDfactor.java`, primera vez (8 agosto 2026)

A petición del usuario ("¿qué queda de com.ipserc.arith por revisar?"), inventario cruzado de los 39 ficheros del paquete contra el historial de auditorías documentado — un único candidato real quedó: `SVDfactor.java` (756 líneas), que solo había recibido el fix mecánico de aliasing de la VERSION 1.3, nunca una revisión de la factorización SVD en sí. El resto del paquete tiene al menos una pasada real documentada (algunas clases de presentación/parsing puras confirmadas sin algoritmo numérico que auditar, ya revisadas en la Fase 2 de `Complex.java`).

**Bug real encontrado y arreglado, severidad alta**: `factorizeSVD()` podía devolver `factorized()=true` con una `U` (o `V`) que NO era unitaria de verdad, para cualquier matriz de rango deficiente. Causa raíz: el código decidía si un valor singular era "cero" mirando el valor YA con la raíz cuadrada aplicada (`cSS.getItem(colV,colV).isZero()`), en vez del autovalor crudo — `sqrt()` amplifica el ruido de coma flotante (`sqrt(1e-16)≈2.7e-8`), así que un autovalor genuinamente cero (correctamente detectado como tal) podía dar un valor singular por encima del umbral y pasar desapercibido. Cuando eso ocurría, la columna correspondiente de `cVV` (que se convierte en `U` o `V` según la orientación) se quedaba en su valor inicial (cero) en vez de completarse por Gram-Schmidt — una matriz NO unitaria que `factorized()` seguía reportando como `true`, porque la reconstrucción `U·S·V*≈A` seguía "cuadrando" (un valor singular casi nulo por una columna incorrecta da un error de reconstrucción también casi nulo, invisible al autochequeo). `factorizeREDUCED()` (el método alternativo de la misma clase) ya hacía esta comprobación bien — solo `factorizeSVD()` estaba afectado.

Confirmado con `SVDfactor.debugON()` ANTES de tocar código: la tercera columna de `cVV` se imprimía como columna exacta de ceros pese a `factorized()==true`, y `U^H*U` no se parecía en nada a la identidad. Arreglado en 2 sitios relacionados: el chequeo de "es cero" ahora mira el autovalor crudo (igual que ya hacía `factorizeREDUCED()`), y `cSS` deja de escribir el valor `sqrt()` ruidoso para un autovalor cero (se queda en su cero exacto por defecto) — sin este segundo arreglo quedaba un residuo de reconstrucción más pequeño pero real (`~4e-8`), confirmado con 10 ejecuciones repetidas antes de dar el arreglo por bueno (la ruta de compleción usa un vector aleatorio, no bastaba con verificar una vez).

Verificado con una batería nueva de 12 casos (`ScratchSVDAudit01.java`: cuadrada/alta/ancha, real/compleja, rango completo/deficiente, casos degenerados 1×N/N×1) comprobando reconstrucción Y unitariedad de `U`/`V` por separado — el propio autochequeo `factorized` de la clase NO bastaba para detectar este bug, lección reutilizable: verificar propiedades matemáticas independientes (aquí, unitariedad), no solo el criterio de éxito que la propia clase se autoimpone. Sin regresión en las 6 baterías `TestSVD`/`TestSVD01-05` preexistentes.

De paso, limpiados 2 hallazgos menores: eliminados 3 métodos privados muertos (`orientMatrixLE`/`GT`/`GE`, cero llamadores en todo el proyecto, solo `orientMatrix()` se usa realmente) — incluían un comentario del propio autor original ("no debería funcionar PERO SÍ LO HACE!!!!") sobre la variante nunca usada; limpiado un comentario de clase obsoleto que describía un "truco" de sustitución por `ZERO_THRESHOLD_R` que ya no existe en el código actual.

`SVDfactor.VERSION`: `1.3→1.4`. Commits `1743551`/`8eb66c6`, pusheados.

**Con esto, todas las clases de `com.ipserc.arith` con algoritmo numérico real tienen al menos una auditoría dedicada.**

---

## Decimoctava sesión, continuación — `MatrixComplexPlot.java` + presentación cuadrada de matrices (8 agosto 2026)

A petición del usuario: (1) un módulo `MatrixComplexPlot.java` con los métodos de plot usados por clases derivadas de `MatrixComplex`; (2) que la presentación de matrices (`println()`/`toString()`) salga "cuadrada", con las columnas apiladas en la misma posición.

**Investigación previa a escribir código**: `Fourier`/`Laplace`/`Z` (las 3 únicas clases derivadas de `MatrixComplex` con plotting propio, todas en `com.ipserc.arith.signal`) llevaban cada una una copia byte a byte idéntica de `plot(String,int,MatrixComplex,boolean,e_lineStyle)` y `setLineStyle(e_lineStyle)` — confirmado leyendo las 3 completas antes de tocar nada. El resto de sus métodos de plot (`plotFunction`/`plotSamples`/`plotSeries`/`plotCompare`/`plotDFT*`/`plotDLT*`/`plotZT*`) NO están duplicados entre sí — cada uno usa estado privado propio (`samples`, `transform`, `N`...).

**Decisión de alcance, acordada explícitamente con el usuario** (se le presentaron 2 opciones vía pregunta directa): mover SOLO lo genuinamente duplicado (opción 1), no los métodos específicos de cada clase (opción 2, que habría exigido ensanchar campos privados y tocar la API pública de las 3 clases) — el usuario confirmó opción 1, con la ampliación aplazada explícitamente ("lo ampliaremos más adelante") para una pasada futura.

**Implementado** (commit `f18217e`):
1. Nueva clase `MatrixComplexPlot` (paquete `com.ipserc.arith.matrixcomplex`, **pública** — a diferencia del resto de extracciones de esta reestructuración, que son package-private, porque `Fourier`/`Laplace`/`Z` viven en un paquete distinto y necesitan llamarla desde ahí). Recoge `e_lineStyle`, `setLineStyle()`, `plot(...)` (el primitivo genérico) y `doPlot(String,double[][],int)` (movido desde `MatrixComplexFunctions`, el plot de desviación de los bucles de convergencia Taylor/Mercator, 8 call sites).
2. `Fourier`/`Laplace`/`Z` mantienen su propio enum `e_lineStyle` y su firma pública exacta — solo la implementación de `plot()` delega, convirtiendo el enum en la frontera.
3. `MatrixComplexFormat.toString()`: cada celda se rellena ahora al ancho del elemento más largo de TODA la matriz (ancho único, no por columna — el usuario confirmó explícitamente esta opción sobre la alternativa "ancho por columna"), para que la cuadrícula salga uniforme.

**Percance durante la implementación**: un `*/` literal dentro de un comentario Javadoc (`plotDFT*/plotDLT*` — el propio texto contenía la secuencia de cierre de comentario de Java) cerró el bloque de VERSION Release Note antes de tiempo, causando ~100 errores de compilación en cascada. Detectado inmediatamente por el propio compilador, diagnosticado (la secuencia `*/` literal en el texto) y arreglado (reescrito sin esa secuencia) antes de verificar y commitear — nunca llegó a mezclarse con el commit real.

**Verificación**: compilación limpia de los 7 ficheros tocados + `TestQRSchur01` (9/9), `TestSVD`, `TestVectorAudit01` (28/28), `TestJordanAudit01` (3/3), `TestLogmAudit01` (15/15), `TestTaylorSeries05/08`, `TestLogDispatch01`, `TestLogTaylorAudit01` — todos `exit=0`, sin regresión. Alineación de columnas verificada visualmente con `ScratchMatrixSquarePrint01.java` (nuevo, conservado). `MatrixComplex.VERSION`: `1.58→1.59`. `Fourier.VERSION`: `1.7→1.8`. Commit `f18217e`, pusheado.

**Candidato futuro anotado explícitamente por el usuario**: ampliar `MatrixComplexPlot.java` para mover también los métodos de plot específicos de cada clase (`plotFunction`/`plotSamples`/`plotDFTxxx`/`plotDLTxxx`/`plotZTxxx`), no solo lo genérico ya movido — pendiente, sin decidir cómo (¿pasar la instancia como parámetro, igual que `PolynomPlot` con `Polynom`? ¿ensanchar campos privados?).

**Sin punto de retomada pendiente conocido tras este cierre** — preguntar al usuario por dónde seguir.

---

## Decimoctava sesión, continuación — nota ampliada al candidato `momentum()`/`wedge2()`: conexión Eckmann↔$G_2$↔Teoría M (8 agosto 2026)

Retomada la sesión, el usuario trajo una observación propia relacionando el teorema de Eckmann (producto vectorial binario solo en 3D/7D, ya documentado como candidato `momentum()`/`wedge2()` en el punto 5 del bloque "KNOWN LIMITATION" de arriba) con las 11 dimensiones de la Teoría M de Witten (10 espaciales + 1 temporal, 3 expandidas + 7 compactificadas).

**Conclusión, no numerología vacía**: la coincidencia es una **misma estructura algebraica** apareciendo en ambos sitios, no dos números de dimensión coincidiendo por azar.
- El producto vectorial binario solo existe en dimensión 3 y 7 porque viene de las álgebras de división normadas de Hurwitz ($\mathbb{R}$,$\mathbb{C}$,$\mathbb{H}$,$\mathbb{O}$): la parte imaginaria de $\mathbb{H}$ (cuaterniones, 4D) da el producto cruzado 3D clásico; la parte imaginaria de $\mathbb{O}$ (octoniones, 8D) da el producto cruzado 7D no asociativo — el que implementa `crossprodP(vector,7)` en `VectorComplex.java`.
- El grupo excepcional $G_2$ es, por definición, $\mathrm{Aut}(\mathbb{O})$ (grupo de automorfismos de los octoniones). Las compactificaciones de Teoría M de 11D→4D que preservan supersimetría $N{=}1$ se hacen sobre variedades de **holonomía $G_2$**, de dimensión 7 — a diferencia de las cuerdas de 10D, que compactifican sobre Calabi-Yau de 6D (grupo $SU(3)$, ligado a $\mathbb{C}^3$, no a $\mathbb{O}$). Es el mismo $G_2$ en ambos papeles.
- Matiz sobre la imagen popular "enrolladas formando anillos" (Kaluza-Klein clásico, $S^1$): un $T^7$ literal tiene holonomía trivial, no $G_2$ genuina, y no reproduce la física de partículas correcta — la compactificación real necesita una variedad $G_2$ con singularidades cónicas (de ahí salen campos gauge y materia quiral). La intuición del "anillo" es útil pero la geometría real es más rica que un toro.
- Dato adicional que refuerza el patrón: las dimensiones críticas de la supercuerda clásica ($D=3,4,6,10$) son exactamente $\dim(\mathbb{R},\mathbb{C},\mathbb{H},\mathbb{O})+2$ (resultado de Evans/Kaiser, finales de los 80: la SUSY de Green-Schwarz solo cierra algebraicamente en esas 4 dimensiones, por identidades de Fierz que solo funcionan sobre álgebras de división).

Solo análisis, sin cambio de código — nota que amplía el candidato `momentum()`/`wedge2()` ya anotado (bivector de momento angular, $r\wedge F$, genuino en cualquier dimensión, coincide con `vectorprod()` solo en 3D vía dualidad de Hodge) para cuando se aborde la pasada de Física/Mecánica Cuántica: al implementarlo, documentar ahí mismo esta conexión Eckmann↔$G_2$↔Teoría M como motivación matemática de fondo, no solo como curiosidad.

**Sin punto de retomada pendiente** — preguntar al usuario por dónde seguir.

---

## Decimoctava sesión, continuación — ampliación de `MatrixComplexPlot.java` (8 agosto 2026)

A petición del usuario, retomado el candidato anotado el 8 de agosto: mover también los métodos de plot específicos de cada clase (`plotFunction`/`plotSamples`/`plotDFT*`/`plotDLT*`/`plotZT*`), no solo lo genérico ya movido en `MatrixComplexPlot.VERSION` (vía `MatrixComplex.VERSION` 1.59).

**Investigación previa reveló que el estado real era distinto de lo asumido al cerrar la sesión anterior**: `Laplace`/`Z` ya delegaban correctamente (`plotFunction`/`plotSamples`/`plotDLT`/`plotDZT` llaman a un `plot()` privado que a su vez llama a `MatrixComplexPlot.plot()`); sus antiguas versiones duplicadas de `plotSamples(title,int,...)`/`plotDLTsamp` estaban ya **aparcadas (comentadas)**, código muerto sin llamador. Solo `Fourier` se había quedado atrás: `plotSamples(title,int,...)`, `plotSeries`, `plotCompare`, `plotDFTsamp` y `plotDFTfrec` seguían llevando el bloque `JavaPlot`/`setTitle`/`addPlot`/`style`/`grid`/`persist`/`plot()` duplicado a mano.

**Plan acordado con el usuario (2 fases + limpieza), confirmado con `AskUserQuestion` antes de tocar código**:
- **Fase A**: `Fourier.plotSamples(title,int,...)` simplificada a delegar en el `plot()` privado existente (mismo dato que `Laplace`/`Z`) — de paso se elimina un `System.out.println` de depuración suelto que no aportaba nada.
- **Fase B**: nuevo `MatrixComplexPlot.plotSeries(String, e_lineStyle, double[][]...)` (y su sobrecarga con `x2label`/`xlabel`/`logscale`) que consolida la cola de construcción de `JavaPlot` — título, series, `zeroaxis`, estilo, grid, persist/terminal windows, `plot()` — repetida en los 4 métodos restantes de `Fourier`. El cálculo específico de cada serie (usa `transform`/`samples`/`eval()`, estado privado de `Fourier`) se queda en `Fourier.java`; solo la cola de `JavaPlot` se centraliza, mismo patrón que ya usa `PolynomPlot`. Añadido `Fourier.toMCStyle()` privado (antes un ternario inline usado 1 vez, ahora 5) para no repetirlo.
- **Limpieza**: confirmado explícitamente con el usuario, borrado el código ya aparcado en `Laplace.java` (`plotSamples(int)`, `plotDLTsamp`) y `Z.java` (`plotSamples(int)`) — duplicaba exactamente la lógica ya centralizada, sin motivo de referencia futura distinto. Tras la limpieza, `setLineStyle(e_lineStyle)` y el `import com.panayotis.gnuplot.JavaPlot` quedaron sin uso en los 3 ficheros (`Fourier`/`Laplace`/`Z`) y también se eliminaron.

**Verificación**: compilación limpia desde fuente fresca (sourcepath limpio + dependencias externas `JavaPlot`/`Chronometer` copiadas al mismo dir de salida, workaround de entorno ya documentado) de los 5 ficheros tocados, más un barrido de 11 ficheros consumidores (`TestLaplace01`, `ScratchFourierComplexDFT01`, `ScratchFourierConvolutionAudit01`, `ScratchFourierFFTVerify01`, `ScratchFourierFilterAudit01/02/03`, `ScratchFourierRealDFT01`, `ScratchLaplaceCLTVerify01`, `ScratchLaplaceDLTVerify01`, y el propio `TestFourier01.java` del usuario en modo solo-lectura) — todos compilan limpio, cero regresión de firma pública.

### Hallazgo colateral importante: la nota de "gnuplot no ejecutable en este entorno" era incorrecta

Al intentar verificar en vivo (no solo por compilación) con un script nuevo (`ScratchMatrixComplexPlotAudit01.java`, conservado en `src/TestComplex/`) que invocaba los métodos de plot tocados de verdad, **el usuario confirmó ver ventanas de gnuplot abrirse en su escritorio** — contradiciendo la suposición repetida en sesiones anteriores ("no verificable de punta a punta aquí, gnuplot no es ejecutable"), que resultó ser una suposición nunca comprobada en vivo: `where gnuplot` no lo encuentra en el `PATH` de Git Bash, pero el propio JVM sí localiza y lanza un `gnuplot` real. Corregida la nota original en la sección "parche de ventana de gnuplot" de arriba (8 agosto, sesión anterior) con un tachado + corrección, sin reescribir el resto del historial (las notas antiguas describen lo que se creía cierto en su momento). El bloqueo real en las sesiones anteriores no era la ausencia de gnuplot sino las rutas Linux hardcodeadas (`/home/ipserc/...`) en algunos test drivers — eso sigue siendo cierto y sigue bloqueando esos ficheros concretos.

**Regla nueva, importante**: `MatrixComplexPlot.e_lineStyle`/`plot()`/`plotSeries()` con `setPersist(true)` mantienen la ventana de gnuplot abierta hasta que se cierra a mano — invocar estos métodos (o los de `Fourier`/`Laplace`/`Z`/`Polynom`/`PolynomPlot` que delegan en ellos) desde un script de verificación **abre ventanas reales en el escritorio del usuario, sin aviso previo**. La ejecución además se quedó colgada a mitad (probablemente esperando el cierre de alguna ventana) y tuvo que detenerse manualmente con `TaskStop` — confirmado sin procesos `java`/`gnuplot` residuales tras detenerla. **A partir de ahora, no invocar `plot()`/métodos que deleguen en él desde un script de verificación sin avisar antes al usuario** — verificar estos caminos solo por compilación limpia + revisión de código (como ya se hacía, correctamente, en el parche de ventana del 7-8 agosto), o pedir permiso explícito antes de una prueba en vivo.

`Fourier.VERSION`: `1.8→1.9`. `MatrixComplex.VERSION`: `1.59→1.60` (cubre `MatrixComplexPlot.java`, helper sin `VERSION` propio). `Laplace.java`/`Z.java` sin campo `VERSION` (ninguno lo tenía antes, consistente con el patrón ya documentado).

**Sin punto de retomada pendiente** tras el commit de este bloque — preguntar al usuario por dónde seguir. Candidato aún sin decidir, ya anotado antes: ninguno nuevo generado por este trabajo (el candidato de ampliación que motivó esta sesión queda cerrado).

---

# DECIMONOVENA SESIÓN — `Polynom.e_rootCalcMode.STATISTIC`, agrupamiento de raíces por multiplicidad (8 agosto 2026), CERRADA

A propuesta del usuario: un enfoque nuevo para el cálculo de raíces que, en vez de fiarse de un único valor por raíz, calcule sin redondeo, almacene todas las raíces halladas, las agrupe por cercanía usando un criterio estadístico, y pondere cada grupo a un único valor — asignando así la multiplicidad correctamente. Pedido explícito de no eliminar los métodos de cálculo actuales: un Proxy (`rootCalcMode: DETERMINISTIC | STATISTIC`) debía seleccionar entre el comportamiento de siempre y el nuevo, con DETERMINISTIC por defecto "por ahora". `TestRoots02.java` (fichero nuevo del propio usuario, construye polinomios a partir de raíces con multiplicidad arbitraria) señalado como fuente de pruebas.

**Análisis previo, antes de tocar código** (el usuario pidió explícitamente opinar sobre si la propuesta tenía sentido): confirmado que el mismo patrón (ordenar por módulo, agrupar por distancia, promediar el grupo, multiplicidad = tamaño del grupo) ya está implementado y en producción para autovalores en `Eigenspace.eigenval()` (VERSION 1.10, Decimosexta sesión) — no es un tiro a ciegas, es portar una técnica ya medida y validada. Distinguido explícitamente de 2 heurísticas ya probadas y descartadas en `Polynom` (estimar multiplicidad por el tamaño de la corrección durante la iteración — insegura, un transitorio puede simular una raíz repetida; deflación por bloques — cambia un modo de fallo por otro peor) — la propuesta del usuario es posterior a la convergencia, no hereda esos riesgos.

## Fase 1 — Proxy + implementación inicial (commit `3b4ff65`)

`Polynom.e_rootCalcMode {DETERMINISTIC, STATISTIC}`, dispatcher `solve(e_rootCalcMode[,double])`. `solveWeierstrass()`/`solveAberth()`/`solveRobust()`/`solve()`/`solve(double)` intactos — DETERMINISTIC sigue siendo lo único que usan. `STATISTIC` llama a `solveRobust()` sin tocarlo (decisión de diseño: NO forzar `Complex.exact(false)` para obtener "todos los decimales de Java" como pedía el punto 1 de la propuesta original — ese flag también alimenta el criterio de convergencia interno de Durand-Kerner/Aberth, no solo el redondeo final, así que tocarlo cambiaría más de lo pretendido; y no hace falta, el redondeo actual ya deja ~13 decimales, muy por debajo de la dispersión típica de una raíz repetida). Ordena por módulo, agrupa en cadena por distancia (primera versión, calcada de `Eigenspace`), sustituye cada miembro de un grupo por la media — mismo contrato de salida de siempre (columna de `degree` raíces, decisión del usuario sobre 2 alternativas presentadas vía `AskUserQuestion`).

Verificado con `ScratchRootStatisticProbe01.java` (conservado): mecanismo correcto para multiplicidad 2-3, parcial 4-5, roto a partir de ~6 — las `m` estimaciones de Durand-Kerner/Aberth para una raíz de multiplicidad alta forman un **anillo** de radio creciente con `m` (visto literalmente: 12 puntos en círculo para multiplicidad 9), consistente con el límite `O(ε^(1/m))` ya documentado. `Polynom.VERSION`: `1.15→1.16`.

## Fase 2 — Calibración, 2 rondas (commits `0cc4deb`, más el arreglo de algoritmo)

**Ronda 1** (`ScratchRootStatisticCalibration01.java`): confirmado que la tolerancia ABSOLUTA necesaria escala con la magnitud de la raíz (multiplicidad 9 necesitaba `tol≈0.03` en magnitud 1 pero `≈3.0` en magnitud 30) — ningún valor fijo sirve en general. Probada tolerancia RELATIVA (fracción del módulo) — mejora clara, la misma `relTol` funciona igual en todas las magnitudes probadas.

**Ronda 2** (`ScratchRootStatisticCalibration02.java`, ampliada a petición del usuario: más magnitudes 0.1-200, raíces complejas — pares conjugados de multiplicidad `m`, y un caso de grado 11 con 3 clusters simultáneos): confirma la tolerancia relativa también para raíces complejas. **Hallazgo importante**: el caso multi-cluster reveló que el agrupamiento EN CADENA (heredado de `Eigenspace`, comparar solo con el vecino tras ordenar por módulo) puede fragmentar un cluster genuino sin remedio — 2 valores complejos pueden compartir módulo casi idéntico (simétricos respecto al eje real) y aun así estar muy separados, rompiendo la cadena justo donde no debería. La multiplicidad 4 del caso de grado 11 nunca se recomponía a ningún umbral probado.

**Investigación de alternativas, a petición del usuario**: diagnosticado el mecanismo exacto (dos puntos en lados opuestos de un "anillo" de dispersión comparten módulo pero están lejos entre sí — chord `~2r·sin(θ)` puede ser grande aunque el módulo sea casi igual). Sustituido el agrupamiento en cadena por **componentes conexas** (Union-Find sobre TODOS los pares dentro de tolerancia, no solo los adyacentes tras ordenar) — arregla el caso de grado 11 al completo (OK en un rango de tolerancia de 3 órdenes de magnitud) y además mejora los casos aislados de magnitud extrema (200, donde la cadena fallaba para multiplicidad ≥5), con el MISMO perfil de falso positivo que la cadena — mejora limpia, sin contrapartida medida.

`ROOT_GROUPING_TOL_FACTOR` fijado en `0.001` (relativo): recupera multiplicidad 2-4 en todos los casos probados (real, complejo, aislado y multi-cluster), riesgo de falso positivo acotado a raíces que coinciden en ~3 cifras significativas. Multiplicidad ≥5 sigue sin garantía — mismo límite `IRRESOLUBLE` ya documentado en `solveAberth()`, ahora medido con datos reales en vez de solo teoría. `Polynom.VERSION`: `1.16→1.18` (`1.17` tolerancia relativa + calibración inicial, `1.18` ver Fase 3).

**Nota para el futuro**: `Eigenspace.eigenval()` hereda potencialmente la misma debilidad de la cadena por módulo (mismo patrón, no verificado allí en esta sesión) — candidato suelto para una futura auditoría de `Eigenspace`, no investigado aquí por estar fuera de alcance de esta tarea sobre `Polynom`.

## Fase 3 — Decisión de modo por defecto (commit `e350d86`)

Analizado con el usuario antes de decidir: confirmado por `grep` que `solve()`/`solve(double)` **no tienen ningún llamador dentro de la propia librería** (`MatrixComplex.rank2()` y `Eigenspace.eigenval()` ya llaman a `solveRobust()` directamente, nunca a `solve()`) — solo ficheros de test/demo en `TestComplex/` alcanzan ese punto de entrada, así que cambiar el default no podría corromper `rank()`/autovalores en ningún caso. Presentada la recomendación (mantener DETERMINISTIC, con el razonamiento explícito) y confirmada por el usuario vía `AskUserQuestion`: **DETERMINISTIC se queda como default PERMANENTE**, decisión en firme, no un "por ahora". Motivo: el riesgo de falso positivo de STATISTIC es real y medido, no hipotético, y la multiplicidad ≥5 sigue sin garantía — un llamador de `solve()` que nunca pidió agrupamiento no debería recibirlo como sorpresa silenciosa. `STATISTIC` sigue disponible, con soporte completo, vía `solve(e_rootCalcMode[,double])`. Sin cambio de código salvo el Javadoc del propio enum, que documenta esta decisión en firme. `Polynom.VERSION`: `1.18`.

**CIERRA la propuesta completa del usuario** (cálculo estadístico de raíces con detección de multiplicidad) en sus 3 fases. Scripts conservados: `ScratchRootStatisticProbe01.java`, `ScratchRootStatisticCalibration01.java`, `ScratchRootStatisticCalibration02.java`, `ScratchRootStatisticGroupC01.java`.

**Sin punto de retomada pendiente** — preguntar al usuario por dónde seguir. Candidato suelto anotado: revisar si `Eigenspace.eigenval()` se beneficiaría del mismo cambio de cadena→componentes conexas — **investigado y cerrado en la continuación de esta misma sesión, ver bloque siguiente**.

---

## Continuación — `Eigenspace.eigenval()` (componentes conexas) + `Polynom.solveQRCompanion()` (8 agosto 2026), CERRADA

Dos investigaciones seguidas, ambas a petición del usuario, retomando candidatos sueltos de los bloques anteriores.

### Parte A — `Eigenspace.eigenval()` ¿tiene el mismo fallo de la cadena? (commit `7da702e`)

Investigado con el mismo método de calibración que en `Polynom`: matrices de autovalor conocido vía `A=P·D·P⁻¹` (multiplicidad 2-9, magnitud 1-30, más un caso multi-cluster de 3 multiplicidades simultáneas — mismos valores que el "Group C" de `Polynom`, para comparación directa).

**El motor POR DEFECTO (`QRSchurfactor`) no tiene el fallo** — 28/28 casos correctos, incluida multiplicidad 9 en las 3 magnitudes y el caso multi-cluster. Razón: calcula autovalores por iteración QR directamente sobre la matriz, sin pasar nunca por el polinomio característico — evita la fuente de mal condicionamiento (`ε^(1/m)`) que produce el "anillo" de dispersión en `Polynom`. Consecuencia feliz de la arquitectura QR-con-desplazamientos ya decidida en la Décima sesión, no una casualidad.

**El motor de RESERVA (`charactPoly().solveRobust()`, el mismo Durand-Kerner/Aberth que usa `Polynom`) SÍ lo tenía**, confirmado aplicando el criterio de agrupamiento exacto de `Eigenspace` sobre su salida cruda: la mayoría de casos con multiplicidad ≥3 no se agrupaban en absoluto, y el caso multi-cluster fragmentaba la multiplicidad 4 igual que le pasaba a `Polynom` antes del arreglo.

**Arreglado**: mismo cambio que en `Polynom` — cadena por orden de módulo → componentes conexas (Union-Find sobre todos los pares dentro de tolerancia). El motor de reserva recupera ahora multiplicidad 2-4 (antes fallaba incluso en multiplicidad 2); multiplicidad ≥5 sigue sin garantía ahí, pero es el mismo techo de precisión ya aceptado y documentado en `BEST_NUM_DECS_CAP` ("multiplicidad 3+ sigue fallando aproximadamente igual"), no un hueco nuevo. Riesgo real pero estrecho: el motor de reserva solo se activa si `QRSchurfactor` lanza excepción (documentado como raro, 5 matrices en una búsqueda acotada, Décima sesión).

Verificado con una batería de 19 ficheros: 18/19 `exit=0`, `TestJordan01` reproduce el mismo `exit=1` preexistente (confirmado idéntico byte a byte contra el `Eigenspace.java` de `HEAD` sin este cambio — fallo de `checkReconstruction()` no relacionado). Sin cambio en el motor por defecto (28/28 idénticos antes/después). `Eigenspace.VERSION`: `1.12→1.13`. Script conservado: `ScratchEigenspaceGroupC01.java`.

### Parte B — ¿Sirve `QRSchurfactor` para calcular raíces de polinomios directamente? (commit `fdba674`)

Investigado el enfoque estándar de matriz companion (la misma técnica que usa `roots()` de MATLAB internamente): construir la matriz companion de los coeficientes normalizados del polinomio y hallar sus autovalores con `QRSchurfactor` — las raíces de un polinomio mónico son exactamente los autovalores de su matriz companion.

**Precisión en casos que ya funcionan: comparable, sin ganancia sistemática** (ratio medido 0.5x-1.3x frente a `solveWeierstrass`/`solveAberth`) — a diferencia de lo encontrado en la Parte A. Motivo: una matriz companion hereda matemáticamente el mismo mal condicionamiento que el propio polinomio (hecho conocido en álgebra lineal numérica), así que QR no esquiva aquí el problema de fondo como sí lo esquivaba para una matriz genérica.

**Robustez en casos que fallaban: mejora real y limpia.** Probados los 8 casos exactos que hacían `solveAberth()` lanzar overflow en la Fase 2 de `Polynom` (pares conjugados complejos, multiplicidad ≥6, magnitud ≥8) — los 8 se resuelven sin excepción vía companion+`QRSchurfactor`, con precisión razonable para lo extremo del caso (~2.7% de error relativo en multiplicidad 9/magnitud 200, verificado contra la raíz real).

**Implementado**: nuevo `Polynom.solveQRCompanion(double)`/`solveQRCompanion()`. `solveRobust(double)` gana un tercer escalón de reserva (`solveWeierstrass` → `solveAberth` → `solveQRCompanion`, solo si las 2 anteriores lanzan excepción) — mismo patrón "prueba lo conocido, cae a lo robusto solo ante excepción explícita" ya establecido, cero riesgo para el camino existente (verificado `solveRobust()==solveWeierstrass()` byte a byte en un caso normal; batería de 8 ficheros consumidores compila y ejecuta idéntico). `Polynom.VERSION`: `1.18→1.19`. Scripts conservados: `ScratchPolynomQRCompanion01.java`, `ScratchSolveRobustTier301/302.java`.

### Parte C — purificación del centroide de `solveStatistic()` (commit `f76ad5b`)

El usuario trajo un caso real de su propio `TestRoots02.java` (raíces `1.12131415^3`, `3^1`, `-1^3`) donde el `DETERMINISTIC` de siempre mostraba una de las 3 estimaciones de la raíz repetida sin parte imaginaria y las otras 2 con `~1e-5i` — preguntó si convenía definir un umbral firme para presentar/asignar como puro, usarlo para la multiplicidad, y asignar un mismo valor a las raíces múltiples. Reproducido con precisión completa (sin el redondeo de presentación) para diagnosticar antes de opinar: confirmado que no es una inconsistencia del código, es la dispersión real y desigual entre las 3 estimaciones de la misma raíz (ya medida y aceptada en la Fase 2). Respuesta: los puntos 3-4 de la propuesta son exactamente lo que `STATISTIC` ya hace (demostrado con el mismo caso: 3 copias idénticas por cluster, valor mucho más cercano a la raíz real que cualquier estimación individual); un umbral de purificación nuevo y más ancho sobre `DETERMINISTIC` sería peligroso (mismo riesgo de falso positivo ya medido para el agrupamiento).

**Hallazgo real encontrado durante la comprobación**: `solveStatistic()` (Fase 1) se había quedado sin la misma purificación `maxPrec` (parte real/imaginaria despreciable → 0) que ya aplican `solveWeierstrass`/`solveAberth`/`solveQRCompanion` a su propia salida — por eso el centroide de un cluster mostraba `imp≈1e-8` (ruido de la propia media aritmética) en vez de un `0.0` limpio. Arreglado aplicando la misma purificación ya existente (no una nueva). Verificado con el caso exacto del usuario: `STATISTIC` pasa de `imp=2.37e-8`/`7.03e-8` a `imp=0.0` exacto en ambos clusters; `DETERMINISTIC` sin cambios; el caso multi-cluster de grado 11 sigue agrupando exacto; batería de 8 ficheros consumidores compila y ejecuta idéntico. `Polynom.VERSION`: `1.19→1.20`. Script conservado: `ScratchPurificationProbe01.java`.

**Sin punto de retomada pendiente** — preguntar al usuario por dónde seguir.

### Parte D — revisitada la decisión de default, reafirmada con más datos (misma sesión)

Tras ver la comparación lado a lado en `TestRoots02.java`, el usuario reabrió la pregunta de la Fase 3 varias veces, cada vez con un ángulo distinto — se investigó cada uno antes de responder, sin repetir el mismo argumento:

1. **"¿Y si STATISTIC es el default pero cae a DETERMINISTIC automáticamente si detecta multiplicidad >4?"** — analizado y descartado: ese disparador no protege el riesgo real (el falso positivo de fusionar 2 raíces distintas produce un grupo PEQUEÑO, no uno grande) y probablemente ni siquiera se activaría para multiplicidad alta genuina (que tiende a fragmentarse, no a sobre-agruparse, con la tolerancia calibrada). Señalado además que es estructuralmente la misma familia de heurística ("decidir qué motor fiarse según una señal derivada del propio cálculo") ya probada y descartada por insegura en `solveRobust()` (ver su propio Javadoc).

2. **"La multiplicidad es clave para muchos métodos ya implementados, démosles STATISTIC por defecto"** — comprobado por `grep`: **ningún método interno de la librería llama a `Polynom.solve()`**. Los que necesitan multiplicidad (`Jordan.java`, vía `arithMult`) la obtienen de `Eigenspace.arithmeticMultiplicity()`, mecanismo aparte, siempre activo, ya arreglado en la Parte A de esta sesión — no pasa por `e_rootCalcMode` en absoluto.

3. **"Decidámoslo en función de lo que necesiten los métodos de factorización"** — revisado el paquete `com.ipserc.arith.factorization` completo (`Jordan`, `QRSchurfactor`, `SVDfactor`, `LUfactor`, `QRfactor`, `Diagfactor`, `Schurfactor`, `Hessenbergfactor`): ninguno llama a `Polynom.solve()`/root-finding: son completamente ajenos a esta decisión.

**Conclusión, confirmada por el usuario**: `DETERMINISTIC` se queda como estaba decidido en la Fase 3 — el usuario decidirá el modo explícitamente en cada programa que desarrolle. La decisión ya no descansa solo en el argumento original de la Fase 3 (falso positivo + multiplicidad ≥5 sin garantía) sino en un hecho adicional confirmado hoy: **nada existente en la librería depende de qué se elija aquí** — es una decisión de convención para código futuro, no de corrección del código actual. Sin cambio de código en esta parte.

### Parte E — `eval()`/`evalNorm()`, sin cambio de código (misma sesión)

Preguntas de cierre del usuario sobre `Polynom.eval()`, respondidas por análisis de código (sin tocar nada):

- **¿Qué precisión usa `eval()`/`evalHorner()`?** Ninguna en el sentido de `solve*`: es aritmética `double` IEEE-754 cruda vía Horner sobre `this.complexMatrix` (coeficientes SIN normalizar), sin redondeo ni purificación — confirmado leyendo `Complex.plus()`/`times()` (no miran `Complex.exact()`/`precision()` en absoluto). Distinto de `solveWeierstrass`/`solveAberth`/`solveQRCompanion`/`solveStatistic()`, que sí toman un `precision` explícito para su criterio de convergencia y purifican/redondean su salida.
- **¿Conviene exponer `evalNorm()` (privado, opera sobre `polyNorm`) públicamente para evaluar de forma más estable?** No tal cual: `polyNorm` solo se rellena como efecto colateral de haber llamado antes a un `solve*`/`normalize()` — si no, es `null` y lanzaría `NullPointerException` opaco. Ya existe un camino público equivalente sin exponer nada nuevo: `polinomio.normalize().eval(raiz)`. **Autocorrección durante la respuesta**: se había sugerido que esto ayudaría con el caso extremo de magnitud 200/multiplicidad 9 visto en la Parte B — comprobado que NO, porque ese polinomio ya era mónico por construcción (coeficiente líder ≈1), así que `normalize()` no reescala nada ahí; el `f(raíz)≈9.5e31` de ese caso viene de cancelación catastrófica por la dispersión de magnitud entre coeficientes intermedios de un polinomio de grado 19, no de un coeficiente líder no-mónico — un problema de fondo distinto (evaluación estable cerca de raíces con coeficientes muy dispares, p.ej. forma factorizada o Horner compensado) que `evalNorm()` no resuelve. Ofrecido investigarlo, el usuario paró la sesión antes de decidir — **candidato suelto, sin empezar, no urgente** (ningún método interno llama a `eval()` en ese régimen extremo hoy).

## SESIÓN PAUSADA — Decimonovena sesión (8 agosto 2026), a petición del usuario ("Paramos por ahora")

**EXACTO PUNTO DE RETOMADA**: todo lo de esta sesión está commiteado y pusheado a `origin/master` (último commit `eeff839`, más este mismo commit de cierre). Nada a medias a nivel de código. El hilo completo de `e_rootCalcMode` (propuesta del usuario de cálculo estadístico de raíces) está CERRADO en firme: 3 fases + 2 continuaciones (Parte A `Eigenspace`, Parte B `solveQRCompanion`, Parte C purificación, Parte D reafirmación del default) + Parte E de cierre (`eval()`/`evalNorm()`, solo análisis).

**Único candidato suelto, sin empezar, anotado explícitamente y sin urgencia** (el propio usuario paró antes de decidir si seguir): evaluación numéricamente estable de un `Polynom` cerca de una raíz cuando los coeficientes tienen dispersión de magnitud extrema (visto en el caso de grado 19/magnitud 200 de la Parte B) — `eval()`/`evalHorner()` sufre cancelación catastrófica ahí; `evalNorm()`/`normalize()` NO lo arregla (solo normaliza por el coeficiente líder, no por la dispersión entre coeficientes intermedios). Posibles vías sin explorar: evaluación en forma factorizada `Π(z-rᵢ)` en vez de coeficientes expandidos, o Horner compensado/mayor precisión. Sin caso de uso interno que lo necesite hoy (ningún método de la librería llama a `eval()` en ese régimen), así que no es urgente — preguntar al usuario si quiere retomarlo antes de asumir que es la prioridad.

---

# VIGÉSIMA SESIÓN — retomada tras la pausa (8 agosto 2026)

## `plotFunc01-09.java` migrados a `MatrixComplexPlot` (commit `142d73e`)

A petición del usuario: los 9 ficheros `plotFuncXX.java` (scripts de demo del propio usuario en `TestComplex/`) llevaban cada uno una copia manual del boilerplate `JavaPlot` (con el parche de zoom ya aplicado a mano por el usuario en una sesión anterior) en vez de usar `MatrixComplexPlot.plotSeries()`, el módulo ya consolidado para `Fourier`/`Laplace`/`Z`/`PolynomPlot` (sesión anterior, 8 agosto). Migrados los 9 a delegar en `MatrixComplexPlot.plotSeries()`. `plotFunc01/03/04/05` pasaban series de 1 columna (solo Y, X implícito por índice de gnuplot) — como `plotSeries()` exige pares `[x,y]`, se reconstruyeron con `x=índice` antes de delegar (mismo resultado visual que el índice implícito). El resto ya usaba pares `[x,y]`, migración directa. `plot__()` de `plotFunc05` (variante muerta sin llamadores, sin el parche de zoom) se dejó intacta, fuera de alcance. Verificado por compilación limpia contra fuente fresca; sin llamadores externos a ningún `plot()` de estos 9 ficheros (confirmado por `grep`), así que sin riesgo de regresión fuera de estos ficheros. Sin ejecución en vivo (regla ya establecida: no lanzar ventanas de gnuplot sin avisar). Pusheado a `origin/master`.

## `evalNorm(double)` — bug de copia-pega arreglado (commit `70b721a`)

Encontrado de rebote mientras se investigaba el candidato de `eval()` numéricamente estable (ver abajo): `Polynom.evalNorm(double)` llamaba a `evalFact(cNum)` (potencias sobre `complexMatrix` SIN normalizar) en vez de `evalNorm(cNum)` (Horner sobre `polyNorm`, el polinomio normalizado) — devolvía un valor incorrecto en silencio. Presentado al usuario antes de arreglar (patrón "análisis antes de arreglar"): único llamador interno, `TestPolynom05.java`, descartaba el resultado sin aserción, así que el impacto real era nulo hasta ahora.

**Efecto colateral del fix, también presentado antes de decidir**: `evalNorm(Complex)` exige `polyNorm` ya poblado (precondición ya documentada en la Parte E de la sesión anterior) — `TestPolynom05.java` nunca llamaba a `normalize()` antes de su bucle `evalNorm(i)`, así que pasaba de "funcionar mal en silencio" a `NullPointerException`. El usuario eligió arreglar `TestPolynom05.java` (añadido `myPolynom.normalize();` antes del bucle, mismo patrón que ya exige `evalNorm(Complex)` en `solveWeierstrass`/`solveAberth`) en vez de hacer `evalNorm(double)` defensivo o dejarlo como estaba.

Verificado con `ScratchEvalNormFix01.java` (conservado): `evalNorm(double)` coincide ahora con `normalize().eval(value)`, el camino público equivalente ya documentado, en un polinomio no mónico (que enmascararía el bug si fuera mónico). `TestPolynom05`/`TestPolynomAudit01` recompilados y re-ejecutados, `exit=0` sin regresión. `Polynom.VERSION`: `1.20→1.21`.

## Candidato de `eval()` numéricamente estable — CERRADO, `evalFromRoots()` implementado (commit `adbc9c1`)

Retomado el único candidato suelto de la sesión anterior. Reproducido el caso exacto de la Parte B (grado 19, magnitud 200, multiplicidad 9) y medido con rigor antes de decidir el arreglo.

**Diagnóstico más preciso que el original**: evaluando los MISMOS coeficientes ya almacenados en `p` con Horner en `BigDecimal` a 60 dígitos significativos (~4× la precisión de `double`), el resultado cae en el MISMO orden de magnitud astronómico que `evalHorner()` en `double` (`~1e33` en vez de `~0`), en un barrido de magnitud (1/8/30/200) × multiplicidad (2/3/5/7/9) donde la dispersión de coeficientes (`max/min`) supera `~1e16-1e17`. Esto **descarta la vía "Horner compensado/mayor precisión"** anotada como candidata sin explorar: el problema no está en la evaluación, está en la CONSTRUCCIÓN — `Polynom.power()`/`.times()` en `double` corrompen los coeficientes monomiales ya al expandir `(z-r)^9`, antes de evaluar nada. Ninguna cantidad de precisión extra en la evaluación puede recuperar información ya destruida en los coeficientes almacenados. Medido con `ScratchEvalStabilityProbe01.java` (caso único) y `ScratchEvalStabilityProbe02.java` (barrido completo, ambos conservados).

**Confirma la otra vía**: la forma factorizada `Π(z-rᵢ)` evaluada directamente desde las raíces SÍ da el residuo pequeño y físicamente sensato esperado cerca de una raíz real (medido `~4.6e-28` en un punto cercano a la raíz, usando las raíces EXACTAS de construcción, frente a `~1.67e33` de `evalHorner()` en el mismo punto) — porque evita la expansión a coeficientes monomiales por completo.

**Implementado**: `Polynom.evalFromRoots(MatrixComplex roots, Complex/double value)` — evalúa `líder·Π(z-raíz_i)` en vez de los coeficientes expandidos. Complementario de `evalHorner()`/`evalFact()`, no sustituto: exige raíces ya conocidas (p.ej. las que devuelve `solve()`), pensado para evaluar de forma estable cerca de raíces conocidas o verificar el orden de magnitud de un residuo — no para evaluar un punto arbitrario de un polinomio conocido solo por coeficientes (ahí no hay forma factorizada disponible). Guarda de forma: exige una columna con `degree()` filas, lanza `IllegalArgumentException` si no.

Verificado con `ScratchEvalFromRootsVerify01.java` (conservado, ejercita el método real de la librería, no aritmética calcada a mano), 2 escenarios separados a propósito: (1) raíces exactas conocidas cerca de la raíz real — resultado limpio, `evalFromRoots` da `~4.6e-28` donde `evalHorner` da `~1.67e33`; (2) raíces resueltas (imperfectas) de `solveQRCompanion()` en el mismo caso de multiplicidad 9 — `evalFromRoots` es `~9×` más pequeño que `evalHorner` pero sigue siendo grande en términos absolutos, reflejando honestamente el límite de condicionamiento `ε^(1/m)` ya documentado y aceptado como irresoluble (Punto 6 del bloque `KNOWN LIMITATION`, sesión anterior) — no un fallo del método de evaluación. Batería de 17 ficheros consumidores de `Polynom` recompilada, sin regresión. `Polynom.VERSION`: `1.21→1.22`.

**CIERRA el candidato de `eval()` numéricamente estable** de la Decimonovena sesión, con diagnóstico medido (no solo teórico) y una vía de mitigación real implementada para el caso donde las raíces ya se conocen.

**Punto de retomada**: preguntar al usuario si los 2 commits de este bloque (`70b721a`, `adbc9c1`) se pushean ahora o se acumulan con trabajo posterior. (Resuelto: pusheados a continuación, junto con el commit de doc de este bloque.)

## Candidato: multiplicidad vía derivadas sucesivas — investigado y medido, DESCARTADO (misma sesión)

El usuario planteó una observación propia: las derivadas sucesivas de una función repiten una raíz múltiple hasta agotar su multiplicidad (`f(r)=f'(r)=...=f^(m-1)(r)=0`, `f^(m)(r)≠0` para una raíz de multiplicidad `m`) — ¿serviría eso para evitar la pérdida de precisión en el cálculo de raíces? Valorado primero por análisis (rol Matemáticas Aplicadas): la observación es correcta y es la base real de la factorización *squarefree* (`f/gcd(f,f')`) y del Newton modificado para raíces múltiples, pero **no evita la cota `ε^(1/m)` de Wilkinson** — esa cota es una propiedad del polinomio, no del algoritmo, exactamente la misma conclusión ya alcanzada con la deflación por división sintética (Decimosexta sesión). El usuario pidió medirlo de todas formas, con el mismo rigor que aquella investigación, antes de decidir.

**Diseñadas 2 pruebas** sobre la misma rejilla ya calibrada (magnitud 1/8/30/200 × multiplicidad 2/3/5/7/9, 20 casos), usando coeficientes de Taylor `f^(k)(z)/k!` calculados por división sintética repetida (el "esquema de Horner para Taylor", mismo coste/estabilidad que `evalHorner()` iterado — NO la diferenciación ingenua coeficiente×factorial, que amplificaría la misma corrupción de coeficientes ya diagnosticada para `evalFromRoots()`):

1. **Detección de multiplicidad**: en una estimación bruta real de `solveRobust()` (no la raíz exacta), los coeficientes de Taylor `taylor[k]` escalan como `δ^(m-k)` para `k<m` (con `δ`=distancia de la estimación a la raíz real) y se "aplanan" a partir de `k=m` — así que los cocientes consecutivos `|taylor[k]/taylor[k-1]|` se mantienen aproximadamente constantes hasta `k=m` y caen bruscamente después; detectado `m` como el índice del mayor salto proporcional entre cocientes consecutivos.
2. **Pulido de precisión**: un paso de Newton con multiplicidad conocida (`z - m·f(z)/f'(z)`, convergencia cuadrática en una raíz múltiple conocida, frente a la lineal del Newton normal ahí) partiendo de la misma estimación bruta, comparado contra la propia estimación bruta y contra el centroide de `STATISTIC`.

**Resultados** (`ScratchDerivativeMultiplicityProbe01.java`, conservado):
- **Detección de multiplicidad**: 100% correcta (12/12) en multiplicidad 2, 3 y 5, en las 4 magnitudes — degrada a 50% (2/4) en multiplicidad 7 y falla del todo (0/4) en multiplicidad 9. La degradación coincide exactamente con el umbral de dispersión de coeficientes (`>1e16-1e17`) ya diagnosticado esta sesión para `evalFromRoots()` — mismo muro, visto desde otro ángulo, no un límite nuevo.
- **Pulido de precisión**: solo mejora la estimación bruta en 7/20 casos y solo supera al centroide de `STATISTIC` en 4/20 — en varios casos empeora notablemente (hasta 70× peor en magnitud 30/multiplicidad 5). Sin patrón claro por magnitud o multiplicidad: hereda el mismo riesgo de corrupción de coeficientes que cualquier evaluación basada en ellos, pero al ser un único paso desde una única estimación no tiene el suavizado por promedio que sí aporta `STATISTIC` al mediar varias estimaciones ruidosas.

**Decisión, confirmada por el usuario**: **NO se implementa como método nuevo**. La parte de detección de multiplicidad es matemáticamente elegante (sin parámetro de tolerancia libre) pero cubre el mismo rango donde el agrupamiento por componentes conexas ya funciona bien — no hay mejora medible sobre lo existente. El pulido de precisión no ayuda de forma fiable, mismo patrón que la deflación descartada en la Decimosexta sesión (cambia un modo de fallo por otro, sin ganancia neta). Ningún llamador interno necesita hoy detectar multiplicidad a partir de una única estimación (todos los sitios que la necesitan ya tienen varias estimaciones simultáneas que agrupar). Sin cambio de código en la librería. Script conservado por si en el futuro aparece un caso de uso genuino que hoy no existe.

**CIERRA el hilo** de esta sesión (Vigésima). Sin punto de retomada pendiente — preguntar al usuario por dónde seguir.

## Continuación de la Vigésima sesión — `SimpleGnuplot`, sustituto propio de `com.panayotis.gnuplot` (8 agosto 2026)

A raíz de una pregunta del usuario ("`plot` detiene la ejecución, ¿se puede hacer asíncrono?"), investigado el mecanismo real: inspeccionado por bytecode (`javap`, no hay fuente de esa dependencia en el proyecto) que `GNUPlotExec.plot()` — la base de toda la cadena `JavaPlot`/`MatrixComplexPlot`/`PolynomPlot` — llama incondicionalmente a `Process.waitFor()` tras lanzar `gnuplot`. Es bloqueante por diseño de la librería, no un efecto de `setPersist(true)` (ese flag solo controla si la ventana sobrevive al fin del script, vía el flag de línea de comandos `-persist`, confirmado también por bytecode).

El usuario recordó el candidato ya investigado (no implementado) de sustituir GnuPlot por Jzy3D/XChart (memoria `complexarith_gnuplot_replacement`, Decimocuarta sesión) y preguntó si convenía en su lugar escribir un envoltorio propio, quedándose con gnuplot como motor. Valorado explícitamente antes de decidir: la superficie de API realmente usada en todo el proyecto (`grep` sobre 21 ficheros) resultó ser mínima — solo 8 operaciones (`setTitle`/`addPlot(double[][]/String)`/`set`/`setPersist`/`getPostInit`/`newGraph3D`/`plot`) — mucho más barato que migrar a Jzy3D (4-6 jars nativos sin Maven/Gradle, reescritura completa de cada sitio de plotting, API sin relación con la de gnuplot) y sin perder la potencia real de gnuplot en 2D (más rica que Jzy3D "básico" según la investigación original). Jzy3D queda como candidato aparte, específico para 3D interactivo (`TestSurface*.java`, 8 ficheros), si algún día compensa su coste.

**Investigación previa a escribir código**: volcado el texto EXACTO que genera Panayotis (`getCommands()`, solo construye el string, sin lanzar proceso, sin riesgo) para los 3 patrones reales del proyecto (`ScratchGnuplotCommandsDump01.java`, conservado) — serie única, series múltiples, y 3D vía `newGraph3D()`/`splot`. Reveló que `addPlot(double[][])` genera bloques de datos inline (`plot '-' title '...' \n <filas> \n e`) y que `PolynomPlot.java` usa además `addPlot(String)` con expresiones nativas de gnuplot (`plot [rango] expr title '...'`, `real(...)/imag(...)`, etc.) — un segundo modo de uso no cubierto por el primer diseño mental, encontrado ANTES de implementar gracias a este volcado.

**Implementado**: `com.ipserc.arith.plot.SimpleGnuplot` (paquete nuevo), ~150 líneas, sin dependencias externas — construye el script exacto reverse-engineered arriba, lo pasa a `gnuplot` por `stdin` vía `ProcessBuilder` (más simple que el fichero temporal de Panayotis), y dos métodos de lanzamiento: `plot()` (síncrono, mismo contrato que `JavaPlot.plot()`, para compatibilidad) y `plotAsync()` (nuevo, no espera). Resolución del ejecutable con la misma estrategia que `FileUtils.findPathExec()` de Panayotis (lista de rutas fijas + barrido de `PATH`) — necesaria porque `ProcessBuilder`/`CreateProcess` en Windows NO hace resolución `PATHEXT` como un shell: `"gnuplot"` sin extensión no se encuentra aunque `gnuplot.exe` exista y sea alcanzable desde una shell, confirmado en vivo (`CreateProcess error=2` con el nombre pelado, funciona con la ruta absoluta resuelta).

**Verificado en vivo en 3 pasadas, con permiso explícito del usuario en cada una**:
1. Lanzador mínimo a mano (`ScratchHomegrownGnuplotLive01.java`, conservado) — confirma el mecanismo base (spawn correcto, `stdin`, async real: `launchGnuplot()` vuelve en ~220ms).
2. La clase real `SimpleGnuplot` (`ScratchSimpleGnuplotLive01.java`, conservado) — 2 casos (estilo `MatrixComplexPlot` sync, estilo `PolynomPlot` async), usuario confirma ambas ventanas correctas; `plotAsync()` vuelve en 45ms; `plot()` (sync) bloquea hasta el cierre y devuelve `exit=0` limpio, sin `java`/`gnuplot` residuales.
3. Las rutas reales migradas (`ScratchSimpleGnuplotRealPathLive01.java`, conservado) — `Polynom.plotExpressionAbs()` y `MatrixComplexPlot.plotSeries()` a través de su API pública real, no una reimplementación aparte. Usuario confirma ambas ventanas correctas.

**Alcance de la migración, decidido explícitamente con el usuario**: solo los 2 puntos de integración de librería (`MatrixComplexPlot.java`, `PolynomPlot.java`) — los ~19 scripts sueltos de `TestComplex/` que importan `com.panayotis.gnuplot.JavaPlot` directamente quedan para una pasada futura, sin decidir cuándo. `com.panayotis.gnuplot` sigue en `classes/` (no se ha borrado nada), simplemente ya no lo usan estos 2 ficheros.

**Migración "drop-in"**: mismas firmas de método en los 11+3 sitios de `PolynomPlot`/`MatrixComplexPlot`, mismo motor gnuplot por debajo — solo cambia el import y el constructor. Verificado por compilación limpia desde fuente fresca: los 2 ficheros migrados + toda su cadena de consumidores (`Fourier`/`Laplace`/`Z`, que delegan en `MatrixComplexPlot`) + una batería de 14 tests (`TestPolynom01-03`, `TestQRSchur01`, `TestSVD01`, `TestVectorAudit01`, `TestJordanAudit01`, `TestLogmAudit01`, `TestFourier01`, `TestLaplace01`, `TestTaylorSeries05/08`, `TestLogDispatch01`, `TestLogTaylorAudit01`) + los ~19 ficheros AÚN sin migrar (confirmado que seguir usando `com.panayotis` directamente no se rompe). `MatrixComplex.VERSION`: `1.60→1.61`. `Polynom.VERSION`: `1.22→1.23`. `MatrixComplexPlot.java`/`PolynomPlot.java` siguen sin `VERSION` propio (helpers, cubiertos por la clase que los versiona), mismo patrón ya establecido. `SimpleGnuplot.java` tampoco lleva `VERSION` propio (mismo patrón).

**Candidato abierto, sin decidir cuándo**: migrar los ~19 ficheros sueltos de `TestComplex/` restantes a `SimpleGnuplot` (o dejarlos como están, ya que seguir usando `com.panayotis` en ellos no rompe nada) — decisión aplazada explícitamente por el usuario.

**Sin punto de retomada pendiente** — preguntar al usuario por dónde seguir.

## Continuación de la Vigésima sesión — pares `xxxSync`/`xxxAsync` en toda la superficie de plotting (8 agosto 2026)

A petición del usuario ("necesito que las ventanas gráficas sean asíncronas, no bloqueantes... quisiera tener las dos opciones mediante métodos `xxxSync`/`xxxAsync`... que llamen a un método genérico con parámetro SYNC o ASYNC"), ampliado el mecanismo async de `SimpleGnuplot` (ya implementado pero solo usado internamente) a TODA la superficie pública de plotting del proyecto.

**Alcance, decidido explícitamente con el usuario vía pregunta directa**: no solo `MatrixComplexPlot`/`PolynomPlot` (la capa migrada esta misma sesión), también `Fourier`/`Laplace`/`Z` (13 métodos: `plot`/`plotFunction`/`plotSamples`×2/`plotSeries`/`plotCompare`/`plotDFT` en `Fourier`; `plotFunction`/`plotSamples`/`plotDLT` en `Laplace`; `plotFunction`/`plotSamples`/`plotDZT` en `Z`). Sin alias sin sufijo (segunda pregunta explícita, decisión del usuario): los nombres viejos sin sufijo desaparecen del todo, no se mantiene compatibilidad — exige actualizar cada llamador existente en el proyecto.

**Diseño, con el patrón DRY que pidió el usuario** (evitar duplicar el cuerpo de cada método en 2 copias):
- `SimpleGnuplot`: rediseñado de `plot()`/`plotAsync()` (2 métodos) a un único `plot(e_syncMode mode)` genérico, con `e_syncMode{SYNC,ASYNC}` como enum público — el "método genérico con parámetro" que pidió el usuario, en la capa base.
- `MatrixComplexPlot`/`Fourier`/`Laplace`/`Z`: cada operación real (`plot`, `plotSeries`, `plotSamples`...) tiene UN método con un parámetro `SimpleGnuplot.e_syncMode mode` que hace el trabajo de verdad, más 2 métodos públicos triviales `xxxSync(...)`/`xxxAsync(...)` que solo llaman al genérico con el valor correspondiente. Los métodos genéricos de `MatrixComplexPlot` se hicieron `public` (no `private`) precisamente para que `Fourier`/`Laplace`/`Z` (paquete `com.ipserc.arith.signal`, distinto de `com.ipserc.arith.matrixcomplex`) puedan llamarlos directamente y encadenar su propio `mode`, en vez de reimplementar el `if/else` sync/async en cada punto de llamada.
- `PolynomPlot` (package-private, solo lo llama `Polynom.java`): más simple — sus 19 métodos ganaron un parámetro `e_syncMode` cada uno, SIN convertirse en pares, porque el naming `xxxSync`/`xxxAsync` solo hace falta donde vive la API pública real, que es `Polynom.java` (19 métodos públicos, ahora 38 pares `xxxSync`/`xxxAsync`).

**Trabajo mecánico de propagación**: cada método público reescrito en su clase (`MatrixComplexPlot` 3→9, `MatrixComplexFunctions.doPlot()` 1→3 con sus 8 llamadores internos actualizados a `doPlotSync`, `Fourier` 7→21, `Laplace` 3→9, `Z` 3→9, `Polynom` 19→38) y CADA llamador existente en el proyecto actualizado para usar el nuevo nombre con sufijo — sin alias, cualquier llamada sin actualizar es un error de compilación, así que la lista de ficheros a tocar salió del propio compilador además de `grep`: `plotFunc01-09.java`, `dnrPolynom.java`, `TestInterpolation01/04/05.java`, `TestRoots02.java`, `TestSpline01/02.java`, `ScratchMatrixComplexPlotAudit01.java`, `TestFilter01-06.java` (barrido con `sed` seguro, un solo patrón inequívoco por fichero), `TestFourier01.java`, `TestLaplace01.java`, `TestPolynom01/03.java`, `TestSigfunc01.java`, más los propios scripts de verificación de esta sesión (`ScratchSimpleGnuplotLive01.java`, `ScratchSimpleGnuplotRealPathLive01.java`) que usaban la API vieja de `SimpleGnuplot`.

**Cuidado especial con código aparcado**: `TestLaplace01.java` tiene 2 bloques de código aparcado con el truco `/** / ... /**/` (convención ya documentada, deliberada del usuario) que contienen llamadas a un `plotDLT(Title,domain,operator,logscale,lineStyle)` de 5 argumentos que NUNCA existió como método real (ni antes ni después de este cambio) — confirmado que son puramente código muerto dentro del comentario, no tocados, para no interferir con el aparcado deliberado.

**Hallazgo de entorno durante la verificación exhaustiva**: al preparar un directorio de compilación limpio para el barrido final, copiar `classes/com` completo (en vez de solo `classes/com/panayotis`, la dependencia externa real) arrastró `.class` viejos de `com.ipserc.arith.*` (compilados de una versión anterior del código, sin `timesEq()`/`plusEq()` en `MatrixComplex`) que `javac` prefirió sobre recompilar desde `-sourcepath` — 19 errores falsos de "cannot find symbol" que desaparecieron al dejar solo `classes/com/panayotis` + `classes/com/ipserc/chronometer` (la única dependencia de `com.ipserc` sin fuente en el proyecto) en el classpath auxiliar. Ampliación puntual del workaround ya documentado ("copiar dependencias externas sin fuente al mismo dir de salida") — la lección añadida es copiar solo lo que genuinamente no tiene fuente, no el árbol `classes/` entero.

**Verificación final**: barrido exhaustivo con `grep` (múltiples patrones, cruzando comentarios/parked code) confirmando cero llamadas sin actualizar en todo `src/`, seguido de compilación explícita de los 37 ficheros tocados + toda su cadena de dependencias vía `-sourcepath` (que arrastra el resto de la librería transitivamente) — limpia, sin errores. `MatrixComplex.VERSION`: `1.61→1.62`. `Polynom.VERSION`: `1.23→1.24`. `Fourier.VERSION`: `1.9→1.10`. `Laplace.java`/`Z.java` siguen sin `VERSION` propio (patrón ya establecido).

**Sin punto de retomada pendiente** — preguntar al usuario por dónde seguir. Candidato aún abierto, sin decidir cuándo (heredado del bloque anterior): migrar los ~19 ficheros sueltos de `TestComplex/` que aún importan `com.panayotis.gnuplot.JavaPlot` directamente a `SimpleGnuplot`.

## Continuación de la Vigésima sesión — migración de los ~19 ficheros sueltos de `TestComplex/` a `SimpleGnuplot` (8 agosto 2026)

A petición del usuario, cerrado el candidato aplazado en el bloque anterior. Inventario exacto: 20 ficheros con `com.panayotis` en el texto, de los cuales 3 se excluyeron deliberadamente por ser sobre Panayotis, no simples consumidores:
- `ScratchGnuplotCommandsDump01.java` — su propósito ES inspeccionar el texto crudo que genera Panayotis (para el reverse-engineering de `SimpleGnuplot`); migrarlo lo dejaría sin sentido.
- `ScratchHomegrownGnuplotLive01.java`/`ScratchMatrixComplexPlotAudit01.java` — solo mencionan "com.panayotis" en comentarios/strings (el segundo, en un `String.startsWith()` para clasificar excepciones), sin `import` real.

**Los 17 ficheros restantes, migrados**:
- `plotFunc05.java` — su método muerto `plot__()` (sin llamadores, dejado intacto en la migración de sesiones anteriores por estar fuera de alcance) también migrado ahora, ya que el alcance de hoy es explícitamente "todo lo que quede".
- `TestInterpolation01/02/03/05.java` — mismo patrón que `plotFunc01/03/04/05` (serie `[x,y]` única o doble, JavaPlot a mano) migrado a `MatrixComplexPlot.plotSeriesSync()`.
- `TestInterpolation04.java`, `TestSpline01.java`, `TestSpline02.java` — el import de `JavaPlot` estaba muerto (sin ningún uso real en el fichero), simplemente eliminado.
- `TestFuncSerie01.java` — caso distinto: su `addPlot(JavaPlot,...)` acumulaba hasta 30 series en un único objeto `JavaPlot` mutable dentro de un bucle. Reestructurado a un helper `toSeries(...)` que devuelve el array `double[][]` de cada serie sin tocar ningún objeto de plot, acumulados en `double[][][]` y pasados de una vez a `MatrixComplexPlot.plotSeriesSync(title, lineStyle, series)` (la firma varargs ya admite un array ya construido).
- `TestSurfaceCosc01/02.java`, `TestSurfaceLog01.java`, `TestSurfacePolyn01.java`, `TestSurfaceSin01.java`, `TestSurfaceSinc01.java`, `TestZeta05.java` (7 ficheros 3D) — usan `newGraph3D()` + `addPlot(double[][3])`, un patrón que `MatrixComplexPlot` no cubre (solo 2D) — migrados a `SimpleGnuplot` directamente, con el mismo parche de zoom (`setPersist`+`getPostInit`) que ya llevan los sitios 2D. Cada fichero conserva exactamente sus propios comentarios `p.set("style", ...)` (varían entre "boxplot"/"lines"/"surface" según el fichero) sin tocarlos.
- `TestZeta04.java` — caso especial: su `plot(long,double[][][])` nunca se llama desde `main()` (código muerto) y, aunque se llamara, no dibujaría nada real (`p.addGraph(points)` ya estaba comentado antes de esta sesión) — migrado igualmente por consistencia (mismo criterio que `plotFunc05.plot__()`), sin arreglar el `addGraph` comentado (fuera de alcance, no se tocó nada que no fuera JavaPlot→SimpleGnuplot).

**Verificación**: compilación limpia desde fuente fresca de los 17 ficheros migrados + los 3 excluidos (confirmado que siguen compilando sin cambios) + `grep` confirmando cero llamadores externos a los métodos reestructurados (todos son scripts `main()` autocontenidos, sin llamadores cruzados). Sin verificación en vivo esta vez — mismo mecanismo (`SimpleGnuplot`/`MatrixComplexPlot.plotSeriesSync`) ya verificado en vivo dos veces en bloques anteriores de esta sesión.

**Con esto, la migración de GnuPlot/JavaPlot a `SimpleGnuplot` queda completa en todo el proyecto** salvo los 3 ficheros excluidos a propósito (que no son consumidores reales) — `com.panayotis.gnuplot` sigue en `classes/` sin usarse por ningún camino real del proyecto, pero no se ha borrado la dependencia en sí.

**Sin punto de retomada pendiente** — preguntar al usuario por dónde seguir.

## Continuación — TestRoots02.java, e inventario final de Panayotis (misma sesión)

Commit suelto del usuario en su propio fichero (`TestRoots02.java`: `plotExpressionSync(-2,4)` → `plotExpressionAsync(-2,4)`, probando la opción async recién expuesta) — commiteado a petición explícita (`2e731da`).

**Pregunta de cierre del usuario**: ¿se puede eliminar Panayotis ya? Inventariado el estado exacto: el ÚNICO `import com.panayotis.gnuplot.JavaPlot` real que queda en todo `src/` es `ScratchGnuplotCommandsDump01.java` (su propósito literal es inspeccionar el texto que genera Panayotis, no tiene sentido migrarlo). Las demás menciones de "com.panayotis" en `MatrixComplex.java`/`MatrixComplexPlot.java`/`SimpleGnuplot.java`/`Polynom.java`/`PolynomPlot.java`/`ScratchHomegrownGnuplotLive01.java`/`ScratchMatrixComplexPlotAudit01.java` son solo Javadoc/comentarios históricos sobre la migración, no imports reales. `classes/com/panayotis` pesa 252K (57 `.class`). Presentado el trade-off al usuario (mantener el jar para ese único script histórico, o decidir qué hacer con él para poder borrar la dependencia del todo) — **sin decidir, sesión parada antes de responder**.

## SESIÓN PAUSADA — Vigésima sesión (8 agosto 2026), a petición del usuario ("Paramos por ahora")

**EXACTO PUNTO DE RETOMADA**: todo lo de esta sesión está commiteado y pusheado a `origin/master` (último commit `2e731da`). Nada a medias a nivel de código — verificado `git status`/`git log origin/master..HEAD` limpios antes de pausar. Solo quedan sin trackear/commitear `Claude/ClaudeRevisionComplexArith.txt` (modificado) y `Claude/Commands.txt` (nuevo) — ambos ficheros propios del usuario, no tocados en ninguna sesión, fuera del alcance de este documento.

**Resumen de la sesión completa** (retomada tras la pausa de la Decimonovena sesión, "SESIÓN PAUSADA — Decimonovena sesión"):
1. `plotFunc01-09.java` migrados a `MatrixComplexPlot.plotSeries()` (`142d73e`).
2. `evalNorm(double)` — bug de copia-pega arreglado, llamaba a `evalFact()` en vez de `evalNorm()` (`70b721a`).
3. `evalFromRoots()` — cierra el candidato de `eval()` numéricamente estable de la Decimonovena sesión: diagnóstico medido (la corrupción nace en la construcción de coeficientes vía `power()`/`times()`, no en la evaluación) + nuevo método de evaluación vía forma factorizada (`adbc9c1`).
4. Candidato de multiplicidad vía derivadas sucesivas — investigado y medido con el mismo rigor que la deflación (Decimosexta sesión), DESCARTADO: sin mejora sobre el agrupamiento por componentes conexas ya en producción (`ce72457`).
5. `SimpleGnuplot` — sustituto propio de `com.panayotis.gnuplot`, sin dependencias externas, motivado por el bloqueo de `Process.waitFor()` confirmado por bytecode; migrados `MatrixComplexPlot.java`/`PolynomPlot.java` (`6278455`).
6. Pares `xxxSync`/`xxxAsync` en toda la superficie de plotting del proyecto (`MatrixComplexPlot`, `Fourier`/`Laplace`/`Z`, `Polynom` — 60+ métodos), a petición explícita del usuario, con un único método genérico por operación parametrizado por `SimpleGnuplot.e_syncMode` (`ddf9672`).
7. Migración completa de los ~19 scripts sueltos de `TestComplex/` a `SimpleGnuplot` (`640a3cb`).
8. `TestRoots02.java` del usuario, probando `plotExpressionAsync()` (`2e731da`).

**Único candidato suelto, sin empezar, sin urgencia**: decidir si merece la pena borrar `classes/com/panayotis` (252K, 57 `.class`) del todo — el único bloqueador es `ScratchGnuplotCommandsDump01.java`, que necesita Panayotis instalado para cumplir su propósito (inspeccionar su salida). Opciones sin decidir: dejarlo como está (footprint pequeño, no afecta a nada real), o borrar/reescribir ese script para poder retirar la dependencia del todo. Preguntar al usuario antes de tocar nada aquí.

---

# VIGESIMOPRIMERA SESIÓN — bug real de autovector `NaN` para autovalor impreciso (9 agosto 2026)

El usuario reportó un caso real (matriz 7×7 aleatoria) donde `TestEigenV`-style mostraba `geom mult:0`, un autovector todo `NaN` para el autovalor `-2.6769`, `EigenVectors - Determinant:+NaN+NaNi` y `IS NOT DIAGONALIZABLE` para una matriz que sí lo era.

## Diagnóstico (sin tocar código hasta confirmar)

Reproducido con un script de investigación (`ScratchEigenGeomMultBug01.java`, conservado): el autovalor `-2.676946` (de `QRSchurfactor`) deja un residuo `~1e-11` en el pivote más pequeño de `(A-λI)` tras triangularizar — imperceptible en términos absolutos, pero el determinante COMPLETO (producto de los 7 pivotes) sale `~3e-7`, muy por encima del epsilon absoluto fijo (`Complex.equals(0,0)`'s `~1e-11`) que usa `inverse()` para decidir "¿es esto singular?". `inverse()` procedía entonces a invertir de verdad una matriz numéricamente singular, desbordando a `Infinity`, y como el sistema es homogéneo (`Infinity × 0`), el resultado era `NaN`. Por separado, `rank()`/`rank0()` (confirmado con fuerza bruta, no solo un método) TAMBIÉN contaban esta matriz como rango pleno (7), por el mismo motivo — de ahí `geom mult:0`.

## Calibración (`ScratchInverseRankRelTolCalib01.java`, conservado)

Medida la razón pivote-menor/pivote-mayor de una sola pasada `triangleUp()` contra 5 familias de matrices (bien condicionadas, singulares por construcción, los 7 autovalores reales del caso, casi-singulares sintéticas con autovalor conocido perturbado, y un Hilbert 8×8 como caso patológico pero genuinamente invertible) — margen de ~10 órdenes de magnitud entre "genuinamente singular" (razón ≤ ~2.2e-11 en todo lo medido) y "genuinamente bien condicionada" (razón ≥ ~0.3), con el Hilbert 8×8 (razón ~1.17e-9) marcando el límite superior seguro. `SINGULARITY_REL_TOL = 1e-9` elegido en ese hueco, con ~50× de margen sobre el peor caso singular medido.

## Fix, en 3 piezas (tras confirmar con el usuario el alcance exacto de cada una)

1. **`MatrixComplexUnary.inverse()` — GLOBAL**: el chequeo previo `determinant(m).equals(0,0)` sustituido por `isNumericallySingular(m)` (razón relativa). Verificado sin regresión en una batería de 67+ ficheros (Rank/Determinant/Jordan/QRSchur/Diag/Eigenspace/SVD/Schur/Spline/VectorAudit/MatrixOperators) — incluye las 2 fallas preexistentes ya documentadas, confirmadas byte a byte idénticas (`TestJordan01` exit=1, `TestDeterminant03/05` timeout `O(n!)`).
2. **`rank()`/`rank1()` — intentado GLOBAL, REVERTIDO**: aplicar la misma razón relativa a `rank1()` (usada por ~30 llamadores) rompió `TestDiag`/`TestDiag01` — `Eigenspace.setEigenvectors()`'s matriz `solutions` (autovectores candidatos) mezcla legítimamente una componente normalizada a 1 con otras genuinamente pequeñas, sin una escala única coherente; un umbral relativo por matriz zonificaba filas reales como "nulas". Confirmado aislando la causa (revertir solo `MatrixComplexRank.java` arregla `TestDiag`/`TestDiag01`). `rank()`/`rank1()` se dejan intactos.
3. **`Eigenspace.geometricMultiplicity()` + `eigenvectors3()` — acotado, dos métodos nuevos**: `MatrixComplex.rankNearSingular()` (`MatrixComplexUnary.rankByRelativePivot()`) y `MatrixComplex.nullspaceBasisNearSingular()` (`MatrixComplexKernel`, mismo algoritmo que `nullspaceBasis()` pero con el test relativo en vez de `isZero()` absoluto) — deliberadamente acotados a matrices con escala coherente (`A-λI`), usados SOLO por `Eigenspace`. `geometricMultiplicity()` usa `rankNearSingular()` en vez de `rank()`. `eigenvectors3()`: cuando `dMatrix.typeEqSys()` diría `DETERMINATE` pero `cMatrix.rankNearSingular()` dice que es singular (siempre cierto para un autovalor genuino), se calcula el autovector directamente vía `cMatrix.nullspaceBasisNearSingular()` en vez de `dMatrix.solution(1)` — bypass local, `Syseq.java`/`typeEqSys()` sin tocar.

**Verificado end-to-end** con el caso real completo (`ScratchEigenGeomMultBug02.java`, conservado): autovector real y finito (antes `NaN`), `A·v=λ·v` exacto, matriz correctamente diagonalizable (antes `IS NOT DIAGONALIZABLE`). `MatrixComplex.VERSION`: `1.62→1.63`. `Eigenspace.VERSION`: `1.13→1.14`. Scripts conservados: `ScratchEigenGeomMultBug01/02.java`, `ScratchInverseRankRelTolCalib01.java`, `ScratchRankDocumentedCases01/02.java` (estos últimos 2, usados para descartar una falsa alarma de regresión — el Javadoc de `rank1()` documentaba un bug YA arreglado en una sesión anterior, `rank1=4` no es el valor esperado actual, confirmado con `rank0()`/`rank2()` = 3 en ambos builds).

**Sin punto de retomada pendiente** — preguntar al usuario por dónde seguir.

---

# VIGESIMOSEGUNDA SESIÓN — desmontaje del acoplamiento EXACT/APPROXIMATED-a-precisión-numérica (9 agosto 2026)

Continuación directa de la Vigesimoprimera: el usuario reportó que ya no reproducía su demostración histórica de que `ZERO_THRESHOLD_APPROX` era un "coladero" de autovectores falsos con `Mode APPROXIMATED` — ahora, al revés, `TestEigenV21` mostraba `geometricMultiplicity()=0` para autovalores genuinos bajo `Complex.exact(false)`, mientras `exact(true)` funcionaba bien.

## Diagnóstico (sin tocar código hasta confirmar alcance)

Reproducido y medido con `ScratchApproxGeomMultDiag01.java` (conservado): `QRSchurfactor.factorize()` deflaciona vía `h.getItem(hi,hi-1).isZero()` (línea 188), que hereda el `ZERO_THRESHOLD` dependiente del flag global `Complex.exact()` — en `APPROXIMATED` (~3.16e-6 efectivo) es ~300x más laxo que en `EXACT` (~1e-11 efectivo). La iteración QR para antes de tiempo en modo APPROX, dejando cada autovalor calculado con un residuo de ~1e-9 a ~1e-8 en vez de ~1e-14/1e-15. El `SINGULARITY_REL_TOL=1e-9` fijo de la sesión anterior ya no consideraba eso "casi singular" para 3 de los 5 autovalores del caso de prueba, produciendo el falso `geomMult=0`.

**Explicación de por qué la demostración antigua ya no reproduce**: antes de la sesión anterior, `geometricMultiplicity()` usaba `rank()`, cuyo propio test de "es cero" también dependía del MISMO flag global — coincidía con el umbral laxo que infla el error del autovalor en `QRSchurfactor`, así que el sistema se auto-engañaba de forma consistente (veía la matriz como singular, devolvía un autovector que no era real). El arreglo de ayer sustituyó ese test por uno fijo y más estricto, cambiando el síntoma (de falso positivo a falso negativo) sin tocar la causa real.

## Alcance investigado antes de decidir

~70 sitios de código de producción dependen indirectamente (vía `.isZero()`/`.equals(...)`) del primitivo `Complex.isZero()`/`equals()`/`imPartNull()`/`rePartNull()`, repartidos por casi todo el núcleo numérico (rango, determinante, inversa, núcleo, sistemas de ecuaciones, SVD, LU, QR-Schur, normalización de vectores, geometría). Encontrado además un bug histórico independiente del mismo acoplamiento, en dirección contraria: `Polynom.java`'s solvers de raíces redondeaban el resultado a `numOfDecs` decimales SOLO si `Complex.exact()==true`, y la nota de `VERSION` 1.7 (1 agosto 2026) ya documentaba que ese redondeo bajo el modo por defecto (`EXACT=true`) rompía `Eigenspace.eigenvectors()` — "arreglado" entonces cambiando a `exact(false)` en el caso concreto, sin desacoplar el condicional. Identificados también varios sitios YA mode-independientes (`ComplexFunctions.integrate()`, `MatrixComplexFunctions.sqrtTriangular()`, los 4 chequeos de convergencia de `Syseqnum`) — prueba de que "tolerancia fija por algoritmo" ya era el patrón dominante en lo tocado recientemente. Y 2 sitios puramente de presentación (`ComplexFormat.java`), sin impacto algorítmico.

## Fix (commit `75f8ffa`)

1. **Primitivo central** (`Complex.java`, VERSION 1.30→1.31): `isZero()`, `imPartNull()`, `rePartNull()`, `equals(double,double)` fijados a `ZERO_THRESHOLD_EXACT` siempre — dejan de conmutar con `Complex.exact()`. Arregla `QRSchurfactor` (y el resto del núcleo numérico) sin tocar su fichero, por herencia.
2. **`ComplexFunctions.zeta_primes()`**: convergencia del producto de Euler, mismo fix.
3. **`MatrixComplexOrtho.normalizeByCols()/normalizeByRows()`** (`MatrixComplex.java` VERSION 1.63→1.64): decisión de vector despreciable en Gram-Schmidt, mismo fix.
4. **`VectorComplex.isNormal()`** x2 (VERSION 1.11→1.12): mismo fix.
5. **`Polynom.java`** (VERSION 1.24→1.25), 4 sitios (`solveWeierstrass`, `solveAberth`, `solveQRCompanion`, centroide de agrupamiento): el redondeo condicionado a `Complex.exact()` eliminado — se devuelve SIEMPRE la precisión completa. Cierra de raíz el bug documentado en la nota 1.7.
6. **`ComplexFormat.java`** dejado intacto a propósito: el modo EXACT/APPROXIMATED sigue controlando cuántos decimales se ven en pantalla, solo se retira su influencia sobre decisiones de algoritmo.

**Verificado sin regresión**: los 6 tests que comparan ambos modos (`TestEigenV19-23`, `TestSVD05`) dan ahora resultados idénticos entre EXACT y APPROXIMATED (antes divergían); batería de 38 tests de Polynom/Determinant/Diag/Jordan/LU/QR/Rank/SVD sin cambios de comportamiento (2 fallos preexistentes ya documentados, confirmados idénticos: `TestJordan01` exit=1, `TestRank04` — el único "fallo" fue un timeout de script de 30s, el test en sí tarda ~33s de forma inherente, no es una regresión). Script de diagnóstico conservado: `ScratchApproxGeomMultDiag01.java`.

Commits `75f8ffa`/`a5b4bf1` pusheados a `origin/master` (confirmado por el usuario tras esta parte).

## Continuación de la Vigesimosegunda sesión — eliminación completa del mecanismo EXACT/APPROXIMATED

El usuario, tras confirmar que el modo APPROXIMATED ya no afectaba a ningún cálculo (solo un rastro cosmético en `ComplexFormat`, invisible con el `setFixedON(4)` que usa prácticamente todo el proyecto), pidió eliminarlo del todo. Investigado el alcance exacto antes de tocar nada (presentado al usuario, confirmado "son los .java de TEST? si son esos, adelante, elimina" antes de proceder a editar los ficheros de test).

**Producción (commit `3fb5d5e`)**: retirados `Complex.exact()`/`Complex.exact(boolean)`/`exact_str()`, `ComplexState.EXACT`, `ZERO_THRESHOLD` (el agregado conmutado) y `ZERO_THRESHOLD_DEF`. `Complex.zero_treshold()`/`Complex.zero()` (ambos conmutaban con el modo) consolidados en `Complex.zero_treshold_exact()`, único getter que sobrevive para "es esto cero" en todo el proyecto. Investigando el alcance real aparecieron **9 sitios de producción más** que la sesión anterior no había detectado por no pasar por `Complex.isZero()`/`equals()` sino por `Complex.zero()` directamente: `Hessenbergfactor.java` (reducción de Householder), `QRSchurfactor.java` (un umbral distinto del que causó el bug original) y `MatrixComplexUnary.java` (8 sitios, clasificación de signo/tipo de autovalores) — los 9 repunteados al mismo getter fijo. `ZERO_THRESHOLD_APPROX` se conserva a propósito, como constante fija e independiente (ya no conmutable): `Syseqnum.java`/`MatrixComplexFunctions.sqrtTriangular()`/`Complex.setCre()` ya la usaban directamente sin pasar por el modo, para un propósito real distinto (tolerancia laxa deliberada). Código muerto retirado en el mismo barrido: `Complex.isZeroRed__()`/`imPartNullRed__()`/`rePartNullRed__()`/`equalsred__()` (las 5 variantes) — existían solo para documentar el viejo experimento de "umbral reducido", ligado al mismo modo. **Corrección durante la propia limpieza**: `Complex.equals(double,double,int)`/`equals(Complex,int)` se habían marcado como muertos en la sesión anterior por un grep que no detectaba argumentos que eran llamadas a método (`Complex.significative()`, `Complex.getMaxDecimals()`) en vez de identificadores simples — SÍ tenían llamadores reales (`MatrixComplex.java`, `VectorComplex.java` x2, `MatrixComplexRank.java`); restaurados, con `equals(double,double,int)` simplificado para delegar en `equals(double,double)` (el parámetro `numDecs` ya estaba documentado como no usado en el cuerpo original). `Complex.VERSION` 1.31→1.32, `MatrixComplex.VERSION` 1.64→1.65, `Hessenbergfactor.VERSION` 1.2→1.3, `QRSchurfactor.VERSION` 1.3→1.4.

**Tests (commit `0e9ddcb`, delegado a un fork)**: 75 ficheros de `TestComplex` llamaban a la API retirada — todos editados (ninguno borrado, regla permanente del proyecto), en 3 categorías: (a) 62 ficheros con una sola línea boilerplate `Complex.exact(true/false);`, línea eliminada sin más cambios; (b) 5 ficheros (`ScratchPurificationProbe01`, `TestSVD01-04`) con `Complex.exact()` embebido en un print, fragmento retirado; (c) 8 ficheros que comparaban de verdad ambos modos (`TestEigenV14/19/20/21/22/23`, `TestSVD05`, `ScratchApproxGeomMultDiag01`) — retirada la mitad APROXIMATED completa, dejando solo la ejecución EXACT (`TestEigenV14` tenía un patrón distinto, parámetro `boolean exact` en vez de duplicar la llamada — parámetro y su uso retirados). De paso, `TestPolynom04.java` tenía 2 usos adicionales de `Complex.zero_treshold()` (bare, no detectados por el grep original), corregidos igual.

**Verificado**: los 42 ficheros de `src/com` compilan limpios de forma aislada; los 312 ficheros de `src/TestComplex` compilan limpios salvo 2 con errores preexistentes sin relación (`matesJosete.java`, `Testproducts01.java`, confirmado vía `git log`/`git diff` que nunca se tocaron en esta sesión). Batería de 128 tests ejecutados, 124 exit 0; los 4 restantes investigados uno a uno y confirmados sin relación con el cambio (guardas deliberadas de `TestVector01/03/04`/`TestTaylorSeries0X`, ruta Linux hardcodeada de `TestZeta04`, gnuplot.exe poco fiable en este entorno para los `TestSurface*`, y `TestZeta06` reproducido colgándose igual en el commit original `71fa2ab`, de antes de toda la sesión). `TestJordan01`/`TestDeterminant03/05`/`TestRank04` excluidos por lentitud/fallo ya documentados en sesiones anteriores.

Commits `3fb5d5e`/`0e9ddcb` + doc `f29ec01` pusheados a `origin/master`.

## Continuación de la Vigesimosegunda sesión — revisión del cierre de `Polynom.java` (a petición del usuario)

El usuario pidió revisar específicamente el punto "los 4 solvers de raíces dejan de redondear condicionalmente" del resumen anterior. Revisión: la lógica en sí es correcta y está verificada (`solveRobust()==solveWeierstrass()` byte a byte con `ScratchSolveRobustTier301.java`, sin tests que comparen raíces de `Polynom` con `equals()`/asserts que dependieran del redondeo retirado). Encontrado un resto menor: en `solveWeierstrass()`/`solveAberth()` la variable `numOfDecs` (y ~18 líneas de comentario justificando su cálculo, escritas para el redondeo ya retirado) seguía calculándose sin uso real, solo referenciada por un `System.out.println` dentro de `DEBUG_ON` — limpiada junto con un bloque ya comentado (`isZeroRed()`/`Complex.round()`, más antiguo que el propio `numOfDecs`) que también la mencionaba. Sin cambio de comportamiento, reverificado con la misma batería. `Polynom.VERSION` 1.25→1.26. Commit `1182631`, pusheado a `origin/master`.

## SESIÓN PAUSADA — Vigesimosegunda sesión (9 agosto 2026), a petición del usuario ("Paramos por ahora")

**EXACTO PUNTO DE RETOMADA**: todo lo de esta sesión está commiteado y pusheado a `origin/master` (último commit `1182631`). Nada a medias a nivel de código — verificado `git status`/`git rev-parse HEAD` == `git rev-parse origin/master` antes de pausar. Solo quedan sin trackear/commitear `Claude/ClaudeRevisionComplexArith.txt` (modificado) y `Claude/Commands.txt` (nuevo) — ambos ficheros propios del usuario, no tocados en ninguna sesión, fuera del alcance de este documento.

**Resumen de la sesión completa** (arrancó retomando `Claude/ComplexArithRev.md` desde cero al inicio de la sesión, sin punto de retomada pendiente de la Vigesimoprimera):
1. Trabajo previo a esta sesión (no relacionado con EXACT/APPROXIMATED): eliminación de la dependencia `com.panayotis.gnuplot` (clases compiladas + javadoc + el único script bloqueador aparcado con el convenio del "* /"), y `README.md`/`README.txt`/`LEEME.txt` reescritos con los highlights reales del proyecto (commits `1c6ed53`/`b551234`).
2. El usuario reportó que su demostración histórica del "coladero" de `ZERO_THRESHOLD_APPROX` ya no reproducía — investigado hasta la causa raíz (`QRSchurfactor.factorize()` deflacionaba con un umbral dependiente de modo, dejando autovalores con más error residual en `APPROXIMATED`, que el `SINGULARITY_REL_TOL` fijo de la sesión anterior ya no consideraba "casi singular").
3. Desacoplamiento inicial del primitivo `Complex.isZero()`/`equals()`/`imPartNull()`/`rePartNull()` del modo global (commits `75f8ffa`/`a5b4bf1`) — confirmado que `APPROXIMATED` deja de afectar a cualquier cálculo, solo quedaba un rastro cosmético en `ComplexFormat`.
4. A petición explícita del usuario ("elimínalo del todo"), investigado el alcance completo (~70 sitios directos + 9 más descubiertos vía `Complex.zero()`, no detectados en el paso 3) y eliminado el mecanismo EXACT/APPROXIMATED por completo de `com.ipserc.arith.complex` — `Complex.exact()`/`exact(boolean)`/`exact_str()`/`EXACT`/`ZERO_THRESHOLD` (el agregado) retirados; `ZERO_THRESHOLD_APPROX` conservado como constante fija independiente (commit `3fb5d5e`).
5. Los 75 ficheros de `TestComplex` que llamaban a esa API, editados (nunca borrados) vía un fork delegado — 3 categorías (boilerplate/getter embebido/comparación real de ambos modos retirada) — compilación completa + batería de 128 tests verificada (commit `0e9ddcb`).
6. Documentación de continuidad actualizada en 2 pasadas (commits `a5b4bf1`/`f29ec01`).
7. Revisión a petición del usuario del punto de `Polynom.java`, resto muerto (`numOfDecs`) encontrado y limpiado (commit `1182631`).
8. Todo pusheado a `origin/master` a medida que se completaba cada parte.

**Único candidato suelto, sin empezar, sin urgencia** (heredado de la Vigésima sesión, sin cambios): decidir si merece la pena borrar `classes/com/panayotis` — YA RESUELTO en esta sesión (ver punto 1 arriba), este candidato queda CERRADO.

**Sin punto de retomada pendiente** — preguntar al usuario por dónde seguir la próxima vez.

---

# VIGESIMOTERCERA SESIÓN — bug real de autovector nulo para par conjugado impreciso (9 agosto 2026)

Continuación en conversación nueva tras la pausa de la Vigesimosegunda. El usuario reportó un caso real (matriz 5×5) donde, para un par de autovalores complejos conjugados, uno daba un autovector correcto y el otro `[0,0,0,0,0]` ("Is eigenvector: No"), pese a que por ser la matriz real ambos deben ser exactamente conjugados. Visible en `TestEigenV02.java` (uno de los ficheros con esa matriz codificada).

## Diagnóstico (con trazas de depuración, `MatrixComplex.debugON()`)

`Eigenspace.eigenvectors3()` (VERSION 1.14, arreglo de la sesión anterior) solo tenía un bypass a `nullspaceBasisNearSingular()` para el caso `typeEqSys()==DETERMINATE` mal clasificado. Aparecieron 2 fallos más de la MISMA familia (epsilon absoluto fijo, ~1e-11 efectivo, usado donde hace falta un criterio relativo a la escala):
- **INCONSISTENT espurio**: `typeEqSys()` calcula el rango de la matriz aumentada y del coeficiente con 2 triangularizaciones independientes; un residuo justo por encima del epsilon puede desalinearlas para un sistema que, siendo homogéneo, es SIEMPRE consistente — produce excepción o autovector saltado en silencio.
- **INDETERMINATE bien clasificado pero mal resuelto**: `solveGauss()` decide qué fila es la "variable libre" mirando si el pivote triangularizado es `Complex.ZERO` bajo el mismo epsilon fijo — si el residuo del autovalor deja ese pivote justo por encima del umbral, no se planta la semilla `λ=1` y la sustitución hacia atrás propaga cero puro, dando un vector trivial que `checkSingleSol()` no detecta como erróneo (0 satisface cualquier sistema homogéneo). Este es el caso que reprodujo el usuario: los 2 residuos del par conjugado (QRSchurfactor no es perfectamente simétrico en punto flotante) caen en lados opuestos del mismo umbral fijo, sin diferencia matemática real entre ambos.

## Fix (commit `3100c08`, pusheado)

`cMatrix.rankNearSingular()` se comprueba AHORA antes que `dMatrix.typeEqSys()`: si dice singular (siempre cierto para un autovalor genuino), se usa `nullspaceBasisNearSingular()` incondicionalmente, ya no solo para el caso DETERMINATE. `typeEqSys()`/`solveGauss()` sin tocar (uso general en `MatrixComplexKernel.kernel()`/`Spline.java`, fuera de alcance — mismo criterio de acotar el cambio a `Eigenspace` ya usado en la sesión anterior).

Calibrado con ~90 casos sintéticos (autovalores simples/repetidos/conjugados complejos/defectuosos vía bloque de Jordan, 4 escalas, arnés conservado en `ScratchEigenvectorsIndeterminateCalib01.java`) antes de tocar código de producción, a petición explícita del usuario — cero regresiones, 3 casos adicionales arreglados de rebote (2 excepciones INCONSISTENT espurias + el vector nulo original). Batería de 111 tests sin regresión: solo `TestJordan01` exit=1, confirmado byte a byte el mismo fallo preexistente ya documentado (con una mejora de rebote: un vector nulo intermedio en ese mismo test también se corrige). `Eigenspace.VERSION`: `1.14→1.15`. Scripts conservados: `ScratchEigenInconsistentBug01-04.java`, `ScratchEigenvectorsIndeterminateCalib01.java`.

Verificado además que un reporte posterior del usuario sobre el mismo síntoma en `TestEigenV02.java` era una `.class` compilada ANTES del fix (no una regresión) — confirmado recompilando y re-ejecutando: resultado correcto en las 5 raíces, `IS DIAGONALIZABLE`.

## Candidato pendiente anotado (sin empezar, sin decidir cuándo)

El usuario pidió explícitamente **anotar como pendiente a revisar** (no implementar todavía): `MatrixComplexPlot.java` necesita métodos propios para gráficos 3D. Contexto relevante ya documentado (sesión 18, bloque "Continuación — `MatrixComplexPlot.java`"): la clase hoy solo cubre 2D (`plot()`/`plotSeries()`, primitivos genéricos ya consolidados desde `Fourier`/`Laplace`/`Z`/`PolynomPlot`); el 3D (`newGraph3D()`+`addPlot(double[][3])`, patrón `splot` de gnuplot) sigue viviendo directamente en `SimpleGnuplot` en cada uno de los 7 ficheros `TestSurface*.java`+`TestZeta05.java` migrados en la Vigésima sesión, sin pasar por `MatrixComplexPlot`. Sin decisión tomada sobre alcance/diseño (¿método(s) genéricos tipo `plotSeries3D()` análogos a los 2D? ¿mover también el parche de zoom (`setPersist`+`getPostInit`) que ya llevan esos 7 sitios? ¿mantener los `xxxSync`/`xxxAsync` ya establecidos en toda la superficie de plotting?) — queda para cuando el usuario decida retomarlo.

**Inventario previo, hecho con un agente `Explore` de solo lectura (misma sesión, sin tocar código)**, para no tener que rehacerlo cuando se retome:

- **La pieza base ya existe** a nivel de motor: `SimpleGnuplot.newGraph3D()` (activa `splot` en vez de `plot`) + `addPlot(double[][3])` (mismo método que 2D, admite filas `[x,y,z]`) — pero no está expuesta en ninguna capa de conveniencia. Ni `MatrixComplexPlot.java` ni `PolynomPlot.java` tienen hoy ningún método 3D, ni parcial ni sin usar (confirmado leyendo ambos ficheros completos).
- **8 ficheros de test la usan directamente, duplicando boilerplate**:
  - 6 ficheros `TestSurfaceCosc01/02.java`, `TestSurfaceLog01.java`, `TestSurfacePolyn01.java`, `TestSurfaceSin01.java`, `TestSurfaceSinc01.java` — mismo patrón copy-paste exacto: `newGraph3D()` + `addPlot()` con nube de puntos `[x,y,z]` (aplanados desde `Complex[][]`, columnas `[Re(x),Im(x),Re(z)]`/`[Re(x),Im(x),Im(z)]`, 2 llamadas a `plot()` por fichero para Re/Im) + el mismo parche de zoom (`setPersist(true)`+`getPostInit().add("set terminal windows")`) ya documentado en los sitios 2D, con el comentario literal `"--- SOLUCION PARA QUE NO SE CONGELE EL ZOOM (METODOS NATIVOS) ---"` repetido en los 6.
  - `TestZeta05.java` — mismo patrón, único con `set("style","data surface")` (los demás usan `"data boxplot"`/`"data lines"`, sin convención única — candidato a enum tipo `e_lineStyle` para el futuro método 3D).
  - `TestZeta04.java` — caso aparte, relevante para el diseño: necesita una superficie tipo **grid/malla real** (no solo nube de puntos) y esquiva `SimpleGnuplot` por completo, volcando a mano un fichero `.dat` en formato matricial de `splot` (primera fila/columna = valores de cada eje). Revela que `SimpleGnuplot.addPlot()` hoy **no soporta grids/superficies**, solo listas planas de puntos — decisión pendiente si el futuro método 3D de `MatrixComplexPlot` debe cubrir también este caso o solo el de nube de puntos.
- `ScratchGnuplotCommandsDump01.java` (aparcado/comentado) conserva un ejemplo mínimo de la API `com.panayotis.gnuplot.JavaPlot.newGraph3D()` predecesora, solo como referencia histórica — no compila (dependencia retirada).
- `TestLine02.java`/`TestLineW01.java` mencionan `splot` solo en un comentario con ecuaciones de plano para pegar a mano en gnuplot — no usan `SimpleGnuplot`, sin relación real con este candidato.

**Sin punto de retomada pendiente sobre el bug arreglado** — preguntar al usuario por dónde seguir.

## Continuación — Vector API, retomado el candidato "Camino A" (9 agosto 2026)

A petición del usuario ("vamos con Vector API"), retomado el candidato de rendimiento heredado. Antes de tocar código, reconocimiento del estado actual (no dado por sentado el de la sesión 17):

- **Compliance del proyecto**: sigue en Java 1.8 (`.settings/org.eclipse.jdt.core.prefs`), sin cambios.
- **Hallazgo nuevo sobre "Camino B"** (`jdk.incubator.vector`): el único JDK instalable en esta máquina (el que usan `java`/`javac` en `PATH` y el propio Eclipse) es un JRE recortado de Eclipse (JustJ 17.0.9) que **no incluye el módulo `jdk.incubator.vector`** (confirmado con `--list-modules`) — no hay otro JDK en el sistema ni `JAVA_HOME` apuntando a otro sitio. Camino B ya no es solo "subir compliance": primero haría falta instalar un JDK 17+/21+ completo aparte del de Eclipse. Presentado al usuario junto con el resto de razones ya conocidas (API incubating, `Complex` con 5 campos no un `double[2]` limpio, migración de layout de ~13.700 líneas como prerrequisito real para que el módulo aporte algo) — usuario confirmó seguir por Camino A.
- **Corrección importante sobre "Camino A"**: al leer el código para diseñarlo, se descubrió que **ya estaba hecho** — `Complex.plusEq/minusEq(MatrixComplex)`/`timesEq(MatrixComplex)` existen y ya estaban cableados en los 7 métodos Taylor/Mercator desde la Decimoctava sesión (4 fases + benchmark, `MatrixComplex.VERSION` 1.50→1.54), con resultado medido de "menos alocación/GC, sin ganancia de tiempo de pared medible" — la sesión 17 no había leído el resultado de esa sesión posterior al escribir el resumen de candidatos pendientes.

### Diagnóstico más preciso: el cuello de botella real no era la alocación

Investigado por qué la Fase 5 de la Decimoctava sesión no vio ganancia: `Complex.times()` ya es barato (usa el atajo `raw()`, mod/fase aditivos, sin `hypot`/`atan2`). El coste real está en `Complex.plusEq(Complex)`: muta `rep`/`imp` in-place pero llama a `setPolCoord()` (que sí hace `Math.hypot()`+`Math.atan2()`+normalización de fase) en **cada uno** de los `n` términos sumados en una celda del triple bucle `O(n³)` de `times(MatrixComplex)` — aunque el `mod`/`pha`/`cre` intermedios nunca se leen, se sobrescriben en el siguiente paso antes de que nadie los use.

### Implementación (commit `ecd3ea5`)

- **`Complex.plusEqRaw(Complex)`** (nuevo): acumula solo `rep`/`imp`, cero trigonometría. **`Complex.syncPolar()`** (nuevo): wrapper público de `setPolCoord()`, para cerrar la cadena una sola vez. Matemáticamente sin pérdida — `plusEq(Complex)` nunca lee `mod`/`pha`/`cre` de su argumento, así que saltarse los `setPolCoord()` intermedios no cambia nada observable, verificado bit a bit (no solo en teoría). `Complex.VERSION`: `1.32→1.33`.
- **`MatrixComplex.timesEqRaw(MatrixComplex)`** (nuevo): mismo contrato que `timesEq()` (incluida la seguridad ante `cMatrix==this`), pero con `plusEqRaw()`+un solo `syncPolar()` por celda de salida — de `O(rows·cols·inner)` a `O(rows·cols)` llamadas trigonométricas. `times()`/`timesEq()` **sin tocar**, método nuevo aparte (cero riesgo para el resto del proyecto, que sigue usando el camino de siempre). Cableado en los 10 sitios de acumulador `powMatrix`/`powMat` de los 7 métodos Taylor/Mercator (`exp_`, `trigonTaylor` ×3, `trigonHyperbolycTaylor` ×2, `logTaylor`, `logMercator`, `logHat` ×2, más el último vía `xMat`), sustituyendo `timesEq()` por `timesEqRaw()`. `MatrixComplex.VERSION`: `1.65→1.67`.

### Verificación

- **Correctitud**: `ScratchTimesEqRawVerify01.java` (conservado) — bit a bit idéntico a `times()` en 5 casos (real/complejo, cuadrada/no cuadrada, auto-multiplicación con aliasing genuino, 8×8 con valores deterministas) más paridad exacta de comportamiento ante dimensiones incompatibles (mismo aviso por `stderr` + misma `ArrayIndexOutOfBoundsException`, confirmado también contra `times()` directo con `ScratchTimesDirectCheck01.java`). `ScratchTimesEqRawWiringVerify01.java` (conservado) — salida byte a byte idéntica contra un build de referencia desde `HEAD` en los 9 delegadores públicos afectados.
- **Regresión**: batería de 11 ficheros de la Decimoctava sesión, exit codes idénticos en ambos builds (5 fallos preexistentes de `TestTaylorSeries01-04/07`, mismo stack trace exacto salvo número de línea desplazado por los comentarios nuevos). Batería adicional de 100 ficheros (Eigen/Jordan/Diag/SVD/Schur/Rank/Solve/Syseq/Line/MatrixOperators/LU/Determinant), exit codes idénticos (solo `TestJordan01` exit=1, preexistente y ya documentado).
- **Rendimiento**: `ScratchTimesEqRawBench01.java` (conservado) — producto aislado, `3.3x` (N=8) a `6.9x` (N=200) más rápido que `timesEq()`; cadena de 20 productos encadenados (el patrón real del `do-while` de Taylor), `5-6x` más rápido en N=8/50/100. **A diferencia del intento de la Decimoctava sesión, esta vez la ganancia es real, grande y medible** — confirma que el diagnóstico (recómputo trigonométrico redundante, no alocación) era el correcto.

**Candidato "Camino A" ampliado y cerrado de nuevo**, esta vez con ganancia de tiempo de pared confirmada. Candidato "Camino B" (JDK completo + `jdk.incubator.vector`) sigue abierto, sin decidir, con el bloqueador nuevo de esta sesión anotado (JRE de Eclipse sin el módulo incubating).

**Sin punto de retomada pendiente** — preguntar al usuario por dónde seguir (el propio usuario ya indicó que después de Vector API seguiríamos con el pendiente de `MatrixComplexPlot` 3D, ver bloque de arriba).

## Continuación — `MatrixComplexPlot` 3D, diseño + migración (9 agosto 2026)

A petición del usuario ("empieza directamente con el diseño"), implementado el pendiente anotado antes en esta misma sesión (bloque "Candidato pendiente anotado" de arriba, con el inventario del agente `Explore`).

### Diseño (commit `1bcb7f8`)

`MatrixComplexPlot.e_lineStyle3D {LINES, BOXPLOT, SURFACE}` (los 3 estilos realmente usados en los 8 scripts inventariados — `polygons`/`rgbalpha`/`isosurface`/`pm3d` aparecen solo comentados, nunca en vivo) + `setLineStyle3D()` + el par `plotSeries3DSync`/`Async` + entrada genérica `plotSeries3D()`, mismo diseño exacto que la superficie 2D ya consolidada (`plotSeriesSync`/`Async` parametrizado por `SimpleGnuplot.e_syncMode`). Overload con `logscaleZ` para el único caso (`TestSurfaceLog01`) que lo necesitaba.

**Verificado sin lanzar gnuplot** (regla ya establecida — invocar `plot()` abre una ventana real en el escritorio del usuario sin aviso): `ScratchMatrixComplexPlot3DVerify01.java` (conservado) compara vía reflexión (`SimpleGnuplot.buildScript()`, privado, sin exponer ninguna API nueva solo para testear) el texto EXACTO del script generado entre una réplica a mano de los 3 patrones reales (`TestSurfaceCosc01` BOXPLOT, `TestSurfaceLog01` BOXPLOT+logscale Z, `TestZeta05` SURFACE) y la API nueva — script idéntico en los 3, más el caso de varias series simultáneas. `MatrixComplex.VERSION`: `1.67→1.68` (`MatrixComplexPlot.java` sigue sin `VERSION` propio, helper cubierto por esta).

### Migración de los 7 scripts de nube de puntos (commit `4fafbad`)

A petición explícita del usuario ("migramos los 8 scripts ahora también"), migrados `TestSurfaceCosc01/02.java`, `TestSurfaceLog01.java`, `TestSurfacePolyn01.java`, `TestSurfaceSin01.java`, `TestSurfaceSinc01.java`, `TestZeta05.java` — mismo patrón que la migración 2D de `plotFunc01-09.java` (Vigésima sesión): firma pública de cada `plot()` local intacta (`main()` sin cambios), cuerpo reducido a una sola línea delegando en `MatrixComplexPlot.plotSeries3DSync()` con el estilo correcto de cada fichero (confirmado leyendo la línea `p.set("style", ...)` NO comentada de cada uno antes de editar).

**`TestZeta04.java` (el 8º del inventario) queda SIN migrar, a propósito**: no son realmente 8 scripts migrables, son 7 — el `plot()` de `TestZeta04.java` es código muerto (nunca se llama desde `main()`, y ni siquiera dibujaría nada real aunque se llamara: `addGraph()` ya estaba comentado antes de esta sesión) y el trabajo real de `main()` escribe un `.dat` en formato grid/matricial a mano, sin pasar por `addPlot()` en absoluto — un caso (superficie tipo grid real) que `plotSeries3D()` no cubre (solo nube de puntos), ya señalado como limitación conocida en el inventario original.

**Verificación**: compilación limpia de los 7 ficheros + `TestZeta04.java` (confirmado que sigue compilando sin cambios); confirmado que las 9 llamadas en `main()` de los 7 ficheros siguen encajando con la firma local de `plot()` sin cambios (incluida la semántica `true`/`false` de `logScale` en `TestSurfaceLog01`). Sin verificación en vivo (misma razón que el diseño) — la corrección de la delegación en sí ya se verificó por reflexión al diseñar `plotSeries3D()`.

**Candidato "`MatrixComplexPlot` 3D" cerrado**, diseño + migración completos en la misma sesión. Sin candidato suelto nuevo (el caso grid/superficie de `TestZeta04.java` queda documentado como limitación conocida, no urgente, sin caso de uso interno que lo necesite hoy).

**Sin punto de retomada pendiente** — preguntar al usuario por dónde seguir.

## Continuación — superficie 3D REAL para `TestZeta05` (9 agosto 2026, commit `1698749`)

A petición del usuario ("¿puedes hacer que TestZeta05 haga un plot de superficie real?"), retomado justo el caso que el bloque anterior había dejado fuera (el estilo `SURFACE` seguía siendo la misma nube de puntos que `BOXPLOT`/`LINES`, solo con otra etiqueta).

**Diagnóstico, presentado al usuario antes de arreglar (2 problemas distintos, no uno)**:
1. `SimpleGnuplot.addPlot()` vuelca TODOS los puntos como un único bloque plano sin separadores — `splot` no tiene forma de saber dónde termina una "línea de barrido" y empieza la siguiente, así que nunca podía conectar los puntos en una malla real, aunque los datos de `TestZeta05` ya se calculaban en orden de grid (bucle `x` fuera, `y` dentro, 110×110).
2. El estilo usado, `"data surface"`, no parece ser una palabra clave válida de `set style data` en gnuplot — sospecha razonada, **no verificada en vivo** (gnuplot no es fiable en este entorno para confirmarlo), señalada explícitamente antes de tocar código.

Usuario confirmó arreglar ambos.

**Implementado**:
- `SimpleGnuplot.addPlotGrid(double[][][])` (nuevo) + `buildScript()` ampliado: inserta una línea en blanco tras cada fila de un grid — la convención que `splot` necesita para conectar puntos DENTRO de una fila sin conectar a través de filas. Sigue sin `VERSION` propio.
- `MatrixComplexPlot.plotGrid3D()`/`plotGrid3DSync`/`Async` (nuevo): deliberadamente **sin** parámetro de estilo (a diferencia de `plotSeries3D()`) — `LINES` es la única de las 3 opciones de `e_lineStyle3D` que tiene sentido para datos en grid (`BOXPLOT` dibujaría una caja desconectada por punto, ignorando el grid; `SURFACE` era precisamente la suposición sin verificar que este cambio sustituye). `set hidden3d` activado siempre, para que la malla se vea como superficie sólida real, no un alambre transparente.
- `TestZeta05.java` reconstruido: pasa un grid `double[110][110][3]` en vez de una lista plana — los datos YA se calculaban en ese orden, solo hacía falta reindexar `coordPlot[k]` a `pointsRe/Im[row][col]` (`row=k/sampleBase`, `col=k%sampleBase`) en vez de aplanarlo. `plot()` pierde el parámetro `samples` (ya estaba muerto, solo en una línea comentada).

**Verificación, sin lanzar gnuplot en ningún momento** (misma regla ya establecida): `ScratchSimpleGnuplotGridVerify01.java` (conservado) inspecciona por reflexión el texto exacto del script generado — confirma `splot`, `set hidden3d`, líneas en blanco en las posiciones correctas (una tras cada fila) y orden de valores correcto. Compilación limpia de todo `com.ipserc.arith` + 25 scripts de plotting de `TestComplex/`, sin regresión. `MatrixComplex.VERSION`: `1.68→1.69`.

**Candidato "superficie 3D real" cerrado**. El caso grid/superficie de `TestZeta04.java` (que escribe un `.dat` a mano en vez de pasar por `SimpleGnuplot`) sigue siendo un candidato aparte, no retomado — ahora `MatrixComplexPlot.plotGrid3D()` ya podría cubrirlo si se decide migrarlo en el futuro (reconstruyendo su grid a partir de la malla que ya calcula, en vez de escribir el `.dat` a mano).

**Sin punto de retomada pendiente** — preguntar al usuario por dónde seguir.

## SESIÓN PAUSADA — Vigesimotercera sesión (9 agosto 2026), a petición del usuario ("Paramos por ahora")

**EXACTO PUNTO DE RETOMADA**: todo lo de esta sesión está commiteado y pusheado a `origin/master` (último commit `ad29fd5`, `HEAD`==`origin/master` verificado antes de pausar). Nada a medias a nivel de código. Solo quedan sin trackear/commitear `Claude/ClaudeRevisionComplexArith.txt` (modificado) y `Claude/Commands.txt` (nuevo) — ambos ficheros propios del usuario, no tocados en ninguna sesión, fuera del alcance de este documento.

**Resumen de la sesión completa** (arrancó retomando este documento desde cero al inicio de la sesión, sin punto de retomada pendiente de la Vigesimosegunda):

1. **Bug real de autovector nulo para par conjugado impreciso** (commit `3100c08`): reportado por el usuario en una matriz 5×5 real — uno de un par de autovalores complejos conjugados daba un autovector correcto, el otro `[0,0,0,0,0]`. Diagnosticado con trazas de depuración: `Eigenspace.eigenvectors3()` solo tenía bypass a `nullspaceBasisNearSingular()` para el caso `typeEqSys()==DETERMINATE` mal clasificado (sesión 21); aparecieron 2 fallos más de la misma familia (epsilon absoluto fijo) — INCONSISTENT espurio y, el que reprodujo el usuario, INDETERMINATE bien clasificado pero mal resuelto por `solveGauss()` (detección de "variable libre" con el mismo epsilon fijo, sin plantar la semilla, propagando cero puro). Arreglado comprobando `rankNearSingular()` ANTES que `typeEqSys()`, usando `nullspaceBasisNearSingular()` incondicionalmente. Calibrado con ~90 casos sintéticos (incluidos autovalores defectuosos/Jordan) sin contraejemplos, batería de 111 tests sin regresión. `Eigenspace.VERSION` `1.14→1.15`.
2. **Vector API — Camino A retomado y corregido de verdad** (commit `ecd3ea5`): el candidato "`*Eq` a nivel `MatrixComplex`" resultó estar YA HECHO desde la Decimoctava sesión (no pendiente, como asumía la sesión 17) pero sin ganancia de tiempo de pared medible. Diagnóstico más preciso: `Complex.plusEq()` recalcula `mod`/`pha`/`cre` trigonométricamente en CADA término sumado del triple bucle `O(n³)` de `times()`, no solo en el último (el único que se lee). Nuevos `Complex.plusEqRaw()`/`syncPolar()` + `MatrixComplex.timesEqRaw()`, cableados en los 10 sitios de acumulador de los 7 métodos Taylor/Mercator — `3.3x-6.9x` más rápido medido (a diferencia del intento anterior), verificado bit a bit sin regresión. También se investigó y descartó "Camino B" (`jdk.incubator.vector`): el único JDK de esta máquina (JustJ de Eclipse) no incluye el módulo incubating, haría falta instalar uno aparte — sigue abierto, sin decidir.
3. **`MatrixComplexPlot` gana soporte 3D** (commits `1bcb7f8`, `4fafbad`): diseño (`e_lineStyle3D`, `plotSeries3DSync/Async`) verificado por reflexión sin lanzar gnuplot, más migración de los 7 scripts reales de nube de puntos (`TestSurfaceCosc01/02`, `TestSurfaceLog01`, `TestSurfacePolyn01`, `TestSurfaceSin01`, `TestSurfaceSinc01`, `TestZeta05`). `TestZeta04.java` dejado sin migrar a propósito (código muerto, caso grid no cubierto entonces).
4. **Superficie 3D REAL para `TestZeta05`** (commit `1698749`): a petición del usuario, encontrados 2 problemas de fondo — `SimpleGnuplot.addPlot()` no soportaba datos en grid (sin líneas en blanco entre filas, `splot` no podía conectar una malla real) y el estilo `"data surface"` probablemente ni siquiera es válido en gnuplot (sospecha razonada, no verificable en este entorno). Nuevo `SimpleGnuplot.addPlotGrid()` + `MatrixComplexPlot.plotGrid3D()` (siempre `LINES`+`hidden3d`, la única combinación coherente para datos en grid). `TestZeta05` reconstruido para pasar el grid `110×110` que ya calculaba. Verificado por inspección de script vía reflexión, sin lanzar gnuplot.
5. **2 incidentes de `.class` desincronizado en Eclipse** (sin cambio de código): el usuario reportó dos veces un fallo que resultó ser ejecutar/compilar contra clases viejas tras el `git pull` (una vez runtime, una vez "Unresolved compilation problem") — resuelto con `Refresh`+`Clean`/`Rebuild` en Eclipse ambas veces. Anotado como patrón recurrente a tener presente.
6. Documentación de continuidad actualizada tras cada bloque cerrado (commits `a0a855d`, `a879c52`, `e27d068`, `5e5ab82`, `ad29fd5`).

**Candidatos abiertos, sin decidir cuándo retomarlos**:
- **"Camino B" del Vector API** (`jdk.incubator.vector`): requiere instalar un JDK 17+/21+ completo aparte del de Eclipse (el bundlado no trae el módulo incubating), más subir el compliance del proyecto de 1.8. Sin decidir si compensa frente al payoff ya conseguido con Camino A.
- **`TestZeta04.java`**: sigue con su `plot()` muerto y el volcado de `.dat` a mano — ahora `MatrixComplexPlot.plotGrid3D()` ya podría cubrir su caso (reconstruyendo el grid que ya calcula, en vez de escribir el fichero a mano), pero no se ha migrado.
- **Pasada dedicada del rol Matemáticas Aplicadas** y **rol Física/Mecánica Cuántica**: siguen reservadas para el final de la revisión completa (nota de secuenciación de roles, al principio de este documento) — la revisión de corrección de todo `com.ipserc.arith` sigue completa desde la Decimoctava sesión, el trabajo desde entonces (sesiones 19-23) ha sido bugs reales encontrados al usar la librería, no una auditoría sistemática pendiente.

**Sin punto de retomada pendiente urgente** — preguntar al usuario por dónde seguir la próxima vez, con estos 3 candidatos como opciones más probables si no trae uno nuevo.

## VIGESIMOCUARTA SESIÓN — cierre de `TestZeta04.java` + migración de los 6 `TestSurface*.java` a malla real (10 agosto 2026, commit `55aff0f`)

Continuación en conversación nueva tras la pausa de la Vigesimotercera. El usuario retomó directamente el primero de los 3 candidatos anotados ("vamos con el candidato de TestZeta04.java").

**`TestZeta04.java`**: dejaba de ser código muerto desde hacía varias sesiones — su `plot(long, double[][][])` (API `com.panayotis.gnuplot` retirada) nunca se llamaba desde `main()`, y el trabajo real volcaba un `.dat` a mano a `/home/ipserc/eclipse-workspace/complexarith_github/data/Zeta.dat`, una ruta Linux inexistente en esta máquina Windows. A diferencia de `TestZeta05` (que partía de una lista plana y necesitó reshape `row=i/sampleBase, col=i%sampleBase`), `TestZeta04` ya calculaba los datos directamente en forma de grid `coordPlot[i][j]` — migración más simple: `plot()` local reescrito para delegar en `MatrixComplexPlot.plotGrid3DSync()`, retirados `newFile()`/`newFileWriter()`/el `plot()` muerto y los imports de E/S de fichero que solo servían a ese volcado manual. `main()` ahora llama de verdad a `plot("Re(Z)", pointsRe)`/`plot("Im(Z)", pointsIm)`.

**A petición del usuario** ("aplica la nueva API de gráficos 3D a los TestSurface*.java que lo necesiten"), inventariados los 6 ficheros restantes (`TestSurfaceCosc01/02`, `TestSurfaceLog01`, `TestSurfacePolyn01`, `TestSurfaceSin01`, `TestSurfaceSinc01`): los 6 comparten exactamente el mismo patrón que tenía `TestZeta05` antes de su propia migración (barren todo `y` para cada `x`, orden de grid genuino, pero aplanado en `coordPlot[k]` y pintado como `BOXPLOT`/`LINES` — nube de puntos o cajas desconectadas, nunca una malla real; `TestSurfaceCosc02` en concreto usaba `LINES` sin separador de fila, lo que probablemente conectaba zigzag entre el final de una fila y el principio de la siguiente). Los 6 migrados al mismo patrón de reshape que `TestZeta05` (`row=i/sampleBase, col=i%sampleBase`, `double[sampleBase][sampleBase][3]` en vez de `double[k][3]`) + `MatrixComplexPlot.plotGrid3DSync()` (con el parámetro `logScale` conservado en `TestSurfaceLog01`).

**Precaución verificada antes de tocar `TestSurfaceCosc01.java`**: es el único con `try/catch` alrededor del cálculo (el dominio `-1..-0.001` hace que `incx=0.999/110` no sea exactamente representable en coma flotante, así que a veces sobra una iteración). Confirmado que el `ArrayIndexOutOfBoundsException`, si salta, solo puede dispararse **después** de haber rellenado ya las `sampleBase²` celdas completas (el array `coordPlot` mide exactamente eso) — así que `k` siempre acaba en `sampleBase²` exacto, la rejilla queda siempre completa sin filas a medias, migración segura sin caso especial.

**Verificación**: compilación limpia de los 7 ficheros (`TestZeta04` + los 6 `TestSurface*`) junto con `TestZeta05`, sin errores ni warnings; confirmado por `grep` que ninguno de los 6 tiene llamadores externos a su `plot()` (autocontenidos, cada uno con su propio `main()`). Sin ejecución en vivo (misma regla ya establecida: `plot()` abriría una ventana de gnuplot real sin avisar). Ningún fichero de producción tocado (`MatrixComplexPlot.java` sin cambios, solo consumidores en `TestComplex/`) — sin bump de `VERSION`.

**Candidato "`TestZeta04.java`" CERRADO.** Con esto, los 8 ficheros del inventario original de plotting 3D (Vigesimotercera sesión) están migrados y los 8 usan ya `plotGrid3D`/malla conectada real, no nube de puntos — el candidato "3D" de `MatrixComplexPlot` queda agotado del todo.

**Candidatos abiertos, sin decidir cuándo retomarlos** (sin cambios respecto a la sesión anterior, salvo el cierre de arriba):
- **"Camino B" del Vector API** (`jdk.incubator.vector`): requiere instalar un JDK 17+/21+ completo aparte del de Eclipse, más subir el compliance del proyecto de 1.8.
- **Pasada dedicada del rol Matemáticas Aplicadas** y **rol Física/Mecánica Cuántica**: siguen reservadas para el final de la revisión completa.

## SESIÓN PAUSADA — Vigesimocuarta sesión (10 agosto 2026), a petición del usuario ("Paramos por ahora")

**EXACTO PUNTO DE RETOMADA**: los 2 commits de esta sesión (`55aff0f` código, `8eec6bf` doc) están pusheados a `origin/master` (`HEAD`==`origin/master` verificado tras el push). Quedan **2 ficheros con cambios sin commitear, hechos por el usuario directamente en Eclipse tras la migración** — no revertidos, quedan tal cual para la próxima sesión:
- `TestSurfaceCosc02.java`: `plot()` cambiado de `plotGrid3DSync()` a `plotGrid3DAsync()`.
- `TestSurfaceSinc01.java`: mismo cambio a `plotGrid3DAsync()`, más `sampleBase` `110→161` y dominio `[-4,4]×[-4,4]` → `[-8,8]×[-8,8]` (más resolución, más área).

Ninguno de los 2 se ha compilado ni verificado en esta sesión (son posteriores al último commit) — probablemente el usuario esté probando el modo async y una resolución/dominio mayor para `Sinc`. Sin decidir si se generalizan al resto de `TestSurface*`/`TestZeta04`/`TestZeta05` o se quedan solo en estos 2. Además, sin trackear/commitear como siempre `Claude/ClaudeRevisionComplexArith.txt` (modificado) y `Claude/Commands.txt` (nuevo) — ficheros propios del usuario, fuera del alcance de este documento.

**Resumen de la sesión completa**: candidato "`TestZeta04.java`" cerrado (migrado a `plotGrid3D`, dejó de ser código muerto) + los 6 `TestSurface*.java` migrados de `BOXPLOT`/`LINES` (nube de puntos/cajas desconectadas) a malla real `plotGrid3D` — ver bloque "VIGESIMOCUARTA SESIÓN" arriba para el detalle completo. Con esto los 8 ficheros del inventario 3D original quedan con malla conectada real; el candidato "3D" de `MatrixComplexPlot` está agotado del todo.

**Candidatos abiertos, sin decidir cuándo retomarlos**:
- **Los 2 cambios sin commitear** (arriba) — decidir si se verifican/generalizan o se descartan.
- **"Camino B" del Vector API** (`jdk.incubator.vector`): sin cambios, ver arriba.
- **Pasada dedicada del rol Matemáticas Aplicadas** y **rol Física/Mecánica Cuántica**: sin cambios, reservadas para el final.

**Sin punto de retomada urgente de código** — el trabajo cerrado esta sesión está commiteado y pusheado del todo; lo único pendiente son los 2 cambios experimentales sin commitear de arriba, a decisión del usuario.

## VIGESIMOQUINTA SESIÓN — Camino B del Vector API retomado: compliance probado limpio + JDK 21 instalado (10 agosto 2026)

Continuación en conversación nueva tras la pausa de la Vigesimocuarta. De los 3 candidatos anotados al pausar (los 2 cambios experimentales sin commitear, "Camino B" del Vector API, los roles Matemáticas Aplicadas/Física), el usuario eligió retomar **"Camino B" del Vector API** (`jdk.incubator.vector`).

**Paso 1 — probar el compliance ANTES de instalar nada**, a petición explícita del usuario ("solo subir compliance a modo de prueba"): compilado el proyecto entero con `--release 17` usando el único JDK disponible en ese momento (JustJ 17.0.9 embebido en Eclipse) contra un directorio de salida en el scratchpad, sin tocar ningún fichero del proyecto:
- `com.ipserc.arith` (42 ficheros de producción): 0 errores, 0 warnings.
- `TestComplex` (323 ficheros, compilados en 5 lotes de ≤80 para esquivar el truncado silencioso de `javac` ya documentado): solo 2 errores, ambos confirmados **preexistentes y sin relación con compliance** — `matesJosete.java` (llama a `MatrixComplex.base(String)`, inexistente) y `Testproducts01.java` (llama a `tensorprod(MatrixComplex)`, inexistente) fallan exactamente igual compilando SIN `--release` con el mismo JDK.

Conclusión presentada al usuario: no hay ninguna barrera real de compatibilidad de código para subir el compliance a 17 (y, por extensión razonada aunque no probada directamente, tampoco a 21 — 17 pasa sin ni un warning).

**Paso 2 — instalación real del JDK**, tras recomendar saltar directamente a un JDK con el módulo en vez de pasar primero por 17 con el JustJ actual: instalado **Eclipse Temurin JDK 21** (`EclipseAdoptium.Temurin.21.JDK`, versión `21.0.12.8`) vía `winget`, en `C:\Program Files\Eclipse Adoptium\jdk-21.0.12.8-hotspot`. Confirmado `jdk.incubator.vector@21.0.12` presente (`--list-modules`) — el bloqueador de la Vigesimotercera sesión queda resuelto.

**Paso 3 — registro en Eclipse, BLOQUEADO por esta sesión**: a petición del usuario de registrar el JDK en Eclipse, se detectó `eclipse.exe` en ejecución (PID activo). El registro de "Installed JREs" vive en las preferencias del workspace (`.metadata/.plugins/org.eclipse.core.runtime/.settings/org.eclipse.jdt.launching.prefs`, fuera del repo git), que Eclipse mantiene cacheado en memoria — editarlo en caliente con Eclipse abierto arriesgaba una sobrescritura silenciosa del cambio en cuanto Eclipse volcara sus propias preferencias (mismo tipo de trampa que `[[complexarith_eclipse_stale_build]]`, pero en la dirección contraria: aquí el riesgo es que Eclipse pise el fichero, no al revés). Presentado el riesgo al usuario, que decidió cerrar Eclipse él mismo (implica cerrar esta sesión de consola) y reabrir desde una consola nueva para continuar con Eclipse ya cerrado.

**Sin cambios en el repo esta sesión** (más allá de esta entrada de documentación) — ninguna llamada a `Edit`/`Write` tocó ficheros del proyecto; todo el trabajo de compilación de prueba se hizo contra un directorio de salida en el scratchpad. Los 2 ficheros experimentales sin commitear de la Vigesimocuarta (`TestSurfaceCosc02.java`/`TestSurfaceSinc01.java`, ver bloque anterior) siguen exactamente igual, sin tocar, sin decisión tomada.

### SESIÓN PAUSADA — Vigesimoquinta sesión (10 agosto 2026), a petición del usuario ("Paramos por ahora... cuando vuelva a conectar me recuerdas por dónde seguir")

**EXACTO PUNTO DE RETOMADA**, en orden:
1. **Registrar el JDK 21 en Eclipse** (`C:\Program Files\Eclipse Adoptium\jdk-21.0.12.8-hotspot`) — con Eclipse ya cerrado al reabrir esta sesión, editar `.metadata/.plugins/org.eclipse.core.runtime/.settings/org.eclipse.jdt.launching.prefs` del workspace (`C:\Users\josel\workspace-eclipse\.metadata`) directamente, o guiar al usuario por la UI (`Window → Preferences → Java → Installed JREs → Add...`) si se prefiere no tocar metadata a mano.
2. **Subir el compliance del proyecto** 1.8→21: `.settings/org.eclipse.jdt.core.prefs` (`compliance`/`source`/`codegen.targetPlatform`) + `.classpath` (`JRE_CONTAINER` de `J2SE-1.5` a `JavaSE-21`) — ya probado limpio en el Paso 1 de esta sesión, sin riesgo de compatibilidad conocido, pendiente solo de aplicar y verificar compilación real dentro de Eclipse.
3. Una vez destrabado lo anterior, el propio uso de `jdk.incubator.vector` sigue siendo un proyecto grande aparte y sin diseñar (`Complex` con 5 campos, no `double[2]` limpio; ~13.700 líneas estimadas si se migra el layout de forma consistente) — sin empezar.

**Candidatos que quedan igual de abiertos, sin tocar esta sesión**:
- Los 2 cambios experimentales sin commitear de la Vigesimocuarta (`TestSurfaceCosc02.java`/`TestSurfaceSinc01.java` → `plotGrid3DAsync`, `Sinc01` con más resolución/dominio y código de depuración a medias) — sin decidir si se limpian/generalizan o se descartan.
- Pasada dedicada de Matemáticas Aplicadas y rol de Física/Mecánica Cuántica — reservadas para el final, sin cambios.

**Nada que empujar a `origin/master`** — no hubo commits esta sesión (solo esta entrada de documentación, que si se commitea será el único cambio). `HEAD`==`origin/master` seguía siendo cierto en el momento de pausar.

## VIGESIMOSEXTA SESIÓN — pasos 1 y 2 del Camino B completados: JDK 21 registrado en Eclipse + compliance del proyecto 1.8→21 (10 agosto 2026)

Continuación en conversación nueva tras la pausa de la Vigesimoquinta. El usuario eligió retomar el paso 1 de los 3 anotados como punto de retomada.

**Paso 1 — registro del JDK 21 en Eclipse**: confirmado que `eclipse.exe` ya no estaba en ejecución al reabrir esta sesión (a diferencia de la Vigesimoquinta), así que se pudo editar directamente sin riesgo de sobrescritura silenciosa. `.metadata/.plugins/org.eclipse.core.runtime/.settings/org.eclipse.jdt.launching.prefs` del workspace (`C:\Users\josel\workspace-eclipse\.metadata`) ampliado con una segunda entrada `<vm>` (`id="1786348513966" name="jdk-21.0.12.8-hotspot" path="C:\Program Files\Eclipse Adoptium\jdk-21.0.12.8-hotspot"`) dentro del mismo `vmType` que el JRE JustJ existente — el `defaultVM` del workspace se deja intacto (sigue siendo el JustJ 17) para no afectar a otros proyectos del mismo workspace; el nuevo JDK 21 queda solo *registrado y disponible*, no impuesto como JRE por defecto global.

**Paso 2 — compliance del proyecto 1.8→21**: `.settings/org.eclipse.jdt.core.prefs` (`compliance`/`source`/`codegen.targetPlatform` de `1.8` a `21`, `release` de `disabled` a `enabled`) + `.classpath` (`JRE_CONTAINER` de `.../StandardVMType/J2SE-1.5` a `.../StandardVMType/JavaSE-21`). Ambos ficheros están en `.gitignore` (proyecto Eclipse local), así que estos cambios no aparecen en el diff del repositorio — es el comportamiento esperado, no un descuido.

**Verificación, más estricta que la del Paso 1 de la sesión anterior** (aquella solo probó `--release 17` con el compilador JustJ 17; esta usa el compilador real de JDK 21 recién instalado, a compliance 21 nativo, sin `--release` simulando otra versión): compilado con `javac 21.0.12` de `C:\Program Files\Eclipse Adoptium\jdk-21.0.12.8-hotspot`.
- `com.ipserc.arith` (42 ficheros): 0 errores, 1 nota preexistente de API deprecada (`ComplexState.java`), igual que siempre.
- `TestComplex` (323 ficheros, 5 lotes de 70 para esquivar el truncado silencioso de `javac` ya documentado en `[[complexarith_javac_batch_truncation]]`): solo los mismos 2 errores preexistentes ya confirmados en el Paso 1 de la sesión anterior (`matesJosete.java` llama a `MatrixComplex.base(String)` inexistente, `Testproducts01.java` llama a `tensorprod(MatrixComplex)` inexistente) — sin relación con compliance, confirmado de nuevo.
- Nota de entorno encontrada al compilar: pasar el classpath como `"$OUT:classes"` (dos rutas unidas por `:`) a `javac` de Windows desde el Bash tool rompe la resolución de `classes/com/ipserc/chronometer/Chronometer.class` en silencio (32-58 falsos errores "cannot find symbol") — mismo síntoma que `[[complexarith_bash_classpath_semicolon_bug]]` pero con `:` en vez de `;`. Arreglado igual que ese caso: copiar el contenido de `classes/` al mismo directorio de salida y compilar con una sola ruta de `-cp`.

**Conclusión**: el compliance 21 compila limpio con el compilador real, no solo en la simulación `--release` de la sesión anterior. Sin cambios en ficheros de producción con `VERSION` (solo configuración de proyecto Eclipse, fuera del repo git) — sin bump de `VERSION`.

**Verificación dentro del propio Eclipse, misma sesión**: Eclipse abierto apuntando al workspace (`C:\Users\josel\workspace-eclipse`) — el usuario confirmó que arranca limpio con JavaSE-21, compila el proyecto sin errores y ejecuta `TestSurfaceSinc01.java` correctamente. Con esto la verificación queda completa tanto por línea de comandos (arriba) como dentro del IDE real — los pasos 1 y 2 de la hoja de ruta del Camino B quedan cerrados del todo. Paso 3 (diseño real del uso de `jdk.incubator.vector`, proyecto grande aparte) sigue sin empezar.

**Candidatos abiertos, sin cambios respecto a la sesión anterior**:
- Los 2 cambios experimentales sin commitear (`TestSurfaceCosc02.java`/`TestSurfaceSinc01.java` → `plotGrid3DAsync`, `Sinc01` con más resolución/dominio) — sin decidir.
- Pasada dedicada de Matemáticas Aplicadas y rol de Física/Mecánica Cuántica — reservadas para el final.

## Continuación — `TestSurfaceSinc01.java` finalizado (10 agosto 2026, commit `ada4f87`)

A petición del usuario ("crea `TestSurfaceSinc01.java` para dibujar sinc(z), dominio de `-6-6i` a `6+6i`"), ampliado el dominio de `[-5,5]×[-5,5]` a `[-6,6]×[-6,6]`. Verificado que compila limpio con el compilador real de JDK 21 (mismo patrón de verificación de esta sesión). El usuario confirmó dejar el resto tal cual (161×161 muestras, modo `plotGrid3DAsync`) y commitear — con esto el cambio experimental de `TestSurfaceSinc01.java` (heredado sin commitear desde la Vigesimocuarta sesión) queda decidido y cerrado.

**Candidato experimental que queda abierto**: `TestSurfaceCosc02.java` (→ `plotGrid3DAsync`, sin cambios de dominio/resolución) sigue sin commitear, sin decisión tomada.

## Continuación — `TestSurfaceCosc02.java` finalizado (10 agosto 2026, commit `5f8238f`)

A petición del usuario, retomado el último cambio experimental sin commitear. A diferencia de `TestSurfaceSinc01.java`, aquí el único cambio era el modo `plotGrid3DAsync` (sin dominio/resolución tocados) — verificado que compila limpio con el compilador real de JDK 21 y commiteado tal cual. Con esto **los 2 cambios experimentales heredados desde la Vigesimocuarta sesión quedan cerrados del todo**, sin candidatos sueltos de esa familia.

**Candidatos abiertos, sin cambios**:
- **"Camino B" del Vector API — paso 3**: uso real de `jdk.incubator.vector`, proyecto grande aparte, sin diseñar.
- Pasada dedicada de Matemáticas Aplicadas y rol de Física/Mecánica Cuántica — reservadas para el final.

## Continuación — `TestSurfaceSinc02.java` nuevo, primer push de la sesión (10 agosto 2026, commits `5cfea6e`/`5856145`/`46ee3bc`)

A petición del usuario ("crea `TestSurfaceSinc02.java` para dibujar sinc(z), dominio de `-6-6i` a `6+6i`"), creado primero como copia fiel de `TestSurfaceSinc01.java` (mismo dominio `[-6,6]`, 161 muestras, modo async, sin las líneas de depuración sueltas que traía `Sinc01`) — commit `5cfea6e`.

**Reescritura pedida explícitamente** ("reescribe `TestSurfaceSinc02` from scratch, no reutilices `TestSurfaceSinc01`"): el fichero se reescribió sin heredar la estructura de `Sinc01` — fuera el patrón de índice plano `k` con reshape posterior a `row/col`; ahora indexa directamente `row`/`col` sobre la malla `SAMPLES×SAMPLES` y calcula `re`/`im` como `LOW + row*step`/`LOW + col*step`. Diferencia real, no solo cosmética: los límites `[-6,6]` quedan exactos en ambos extremos del dominio (antes, con el `do-while` de incremento acumulado de `Sinc01`, había arrastre de error de coma flotante). Llama directamente a `MatrixComplexPlot.plotGrid3DAsync()`, sin el método `plot()` intermedio de una línea que tenían los ficheros `TestSurface*` heredados. Verificado que compila limpio con el compilador real de JDK 21 — commit `5856145`.

**Primer push de la sesión**: los 8 commits acumulados hasta este punto (JDK 21 + compliance 21, cierre de los 2 candidatos experimentales heredados, `TestSurfaceSinc02.java` nuevo) subidos a `origin/master` a petición del usuario (`ecb69bf..5856145`).

**Edición posterior del usuario en Eclipse, no como parte de una petición al asistente**: `TestSurfaceSinc01.java`/`TestSurfaceSinc02.java` — dominio ampliado de `[-6,6]` a `[-16,16]` en ambos. Verificado que compilan limpio con JDK 21 y commiteado tal cual a petición explícita ("commitea las dos ediciones tal cual") — commit `46ee3bc`, pusheado también a `origin/master`.

**`HEAD`==`origin/master` al cierre de este bloque** — nada pendiente de subir.

**Candidatos abiertos, sin cambios**:
- **"Camino B" del Vector API — paso 3**: uso real de `jdk.incubator.vector`, proyecto grande aparte, sin diseñar.
- Pasada dedicada de Matemáticas Aplicadas y rol de Física/Mecánica Cuántica — reservadas para el final.

## Continuación — "Camino B" del Vector API: diseñado, investigado y APARCADO por decisión del usuario (10 agosto 2026)

A petición del usuario ("vamos con el Camino B... haces el plan y el diseño... me indicas los posibles riesgos"), investigado a fondo con 3 agentes `Explore` en paralelo (solo lectura, sin tocar código) antes de diseñar nada:

**Hallazgos de la investigación**:
- `Complex` (`src/com/ipserc/arith/complex/Complex.java`): 5 campos `double` (`rep`/`imp`/`mod`/`pha`/`cre`), sin flag de "dirty". `plusEqRaw()`/`syncPolar()` (sesión 23) ya cubren la única ganancia algorítmica fácil de diferir trigonometría; `timesEq`/`dividesEq` ya son "eager pero baratos" (sin trig). Sin API de lote (`Complex[]`/`double[]`) en ningún sitio.
- `MatrixComplex` (`MatrixComplex.java:18`): almacén `Complex[][]` — array de objetos, no `double[]` contiguo. `timesEqRaw()` (VERSION 1.67) es la única optimización algorítmica existente, con sus 10 usos concentrados en los 7 métodos Taylor/Mercator de `MatrixComplexFunctions.java`.
- `VectorComplex` extiende `MatrixComplex` y hereda el mismo `Complex[][]` — tampoco es una estructura SoA (structure-of-arrays) de partida.
- Toolchain: `jdk.incubator.vector@21.0.12` confirmado presente (ver sesión anterior), pero al ser módulo *incubating* y el proyecto ser classpath-based sin `module-info.java`, hace falta `--add-modules jdk.incubator.vector` tanto en compilación como en ejecución — sin probar todavía.
- **Hallazgo determinante**: grep sobre `TestTaylorSeries*.java` (los ficheros que ejercitan los 7 métodos que usan `timesEqRaw`) confirma que las matrices reales en uso son **N=2..4** (`new MatrixComplex(2)`, `(3)`, `(4)`, `(2,2)`). El benchmark que validó el 3.3x-6.9x de `timesEqRaw` en la sesión 23 se midió en N=8/50/100/200 — muy por encima del uso real.

**Diseño propuesto** (documentado en detalle, no implementado): plan por fases con corte empírico antes de tocar producción — Fase 0 (spike de toolchain, aislado), Fase 1 (medición de viabilidad con el tamaño real N=2..4 antes de escribir ningún kernel de producción), Fase 2 (kernel SIMD aditivo tipo `MatrixComplexVectorKernel`, solo si la Fase 1 confirmaba ganancia real, enganchado detrás de una guarda por umbral de tamaño en los 10 puntos de uso de `timesEqRaw`). Fuera de alcance explícito: extender SIMD a otros bucles O(n³) (`inverse()`, `triangleUp()`, `gramSchmidt*`), y cualquier migración de layout de `Complex`/`MatrixComplex` a SoA nativo (el "~13.700 líneas" de la Decimoséptima sesión, ya descartado por tamaño/riesgo).

**Riesgos presentados al usuario** (6, resumidos): (1) ganancia incierta y probablemente negativa para N=2..4 real — el ancho de un `DoubleVector` apenas se llena y el coste de empaquetar/desempaquetar `Complex[][]`↔`double[]` puede superar cualquier ganancia SIMD; (2) fragilidad de un módulo incubating (sin garantía de estabilidad, riesgo de error duro en alguno de los 300+ Run Configurations si falta el flag); (3) riesgo de efecto colateral en el resto del proyecto al tocar el toolchain; (4) desajuste de layout estructural, no incidental; (5) coste de mantenimiento (3 caminos coexistiendo para "multiplicar matrices"); (6) la verificación no podría ser bit a bit como con `timesEqRaw` — la reducción SIMD reordena sumas de coma flotante, y el proyecto tiene historial de bugs sensibles a umbrales de precisión.

**Decisión del usuario, tras revisar**: no seguir adelante ("no veo que merezca la pena... prefiero dejar las cosas cómo están") — el propio riesgo 1 (tamaño real N=2..4 muy por debajo de donde el SIMD compensa) bastó para decidir sin necesidad de ejecutar la Fase 1 de medición empírica. El fichero de plan generado (`binary-gathering-pearl.md`, fuera del repo, en `~/.claude/plans/`) fue borrado a petición explícita del usuario — no queda ningún artefacto de planificación suelto, solo esta entrada de documentación.

**Candidato "Camino B" del Vector API queda CERRADO por decisión** (no por medición) — a diferencia de la heurística de deflación (Decimosexta sesión, cerrada por evidencia empírica), aquí el propio análisis de riesgos bastó. Si se retoma en el futuro, el punto de partida sería medir de verdad la Fase 1 (Este documento conserva el diseño completo por si acaso, ver arriba) antes de descartarlo definitivamente o reabrirlo con datos.

**Candidatos abiertos, sin cambios**:
- Pasada dedicada de Matemáticas Aplicadas y rol de Física/Mecánica Cuántica — reservadas para el final.
- Ningún otro candidato de rendimiento pendiente conocido en este momento.

## Continuación — Auditoría matemática dedicada, retomada: plan + Bloque 1 (`ComplexFunctions.java`) (10 agosto 2026, commit pendiente)

A petición del usuario ("vamos con la auditoría matemática... revisar que los métodos hacen lo que su nombre indica y cumplen la definición matemática, informar discrepancias, proponer nuevos instrumentos"), se hizo primero un plan (modo Plan) con inventario completo de cobertura de auditoría por paquete/fichero de `com.ipserc.arith` (31.564 líneas en 9 subpaquetes) y un orden propuesto por dependencia: `ComplexFunctions.java` → `Polynom.java` → `Eigenspace.java` → resto de `factorization` → `signal.*` → `geom.*` → `syseq.*` → `combinatoric`. Plan aprobado, guardado como hoja de ruta persistente (fuera del repo, `~/.claude/plans/`).

**Bloque 1: `ComplexFunctions.java`** — auditado con verificación numérica real (ficheros `ScratchComplexFunctionsAudit01/02.java`, conservados), no solo lectura de código. Hallazgo de contexto importante: este fichero YA había tenido una auditoría real en la Sexta sesión (varios `@apiNote`/`SCOPE DECISION` documentando bugs ya arreglados entonces: iteraciones de `gamma_weiertrass`/`gamma_euler`, off-by-one de `binomialCoef(Complex,Complex)`, fix de Euler-Maclaurin en `zeta_re`, optimización de `tan`/`tanh`, manejo de `arcsin`/`arccos` extremos) — el inventario del plan no lo reflejaba bien, corregido aquí.

**4 discrepancias nuevas encontradas y arregladas** (a petición explícita del usuario, "resuelve lo que vayas encontrando, evitamos detectar fallos heredados" — cambio respecto al patrón habitual de solo informar y esperar decisión, válido para este bloque de auditoría):

1. **`factorial(Complex n)` — bug real, off-by-one**: devolvía `gamma(n)=(n-1)!` en vez de `gamma(n+1)=n!` — mismo patrón que el bug ya arreglado en `binomialCoef(Complex,Complex)` en la Sexta sesión, pero sin corregir aquí. Verificado: `factorial(5+0i)` daba `24` en vez de `120`. Cero llamadores en todo el proyecto — bug real pero completamente latente. Arreglado: `gamma(n.plus(1))`.

2. **`arcsin`/`arccos` violaban la identidad `asin(z)+acos(z)=π/2` en 12 de 19 puntos barridos** (errores de 0.9 a 6.3, incluyendo el eje real fuera de un rango estrecho y el eje imaginario puro en ambos signos). Descartada la hipótesis inicial (raíces `sqrt(z²-1)` vs `i·sqrt(1-z²)` inconsistentes — verificado que SÍ coinciden). Causa: `arccos` usaba una fórmula logarítmica independiente de `arcsin`, susceptible al salto de rama principal `log(a)-log(b)≠log(a/b)`. La rama extrema (`arccosExtreme`, para `|z|>1e150`) YA evitaba este problema derivando de `π/2-arcsin(z)` — aplicado ese mismo principio a la fórmula por defecto. Verificado: identidad ahora exacta (error 0 o `2e-16`) en los 19 puntos.

3. **`gamma_integral(z)` con errores de hasta 4 órdenes de magnitud para `0<Re(z)<1`** (integrando `t^(z-1)e^-t` con singularidad integrable en `t=0`, no manejada por la cuadratura de Simpson de `ComplexCalculus.integrate` — este hueco de dominio ya estaba señalado como conocido pero fuera de alcance en el propio comentario de la Sexta sesión sobre `integrate()`). El único llamador interno (`gamma_zones`) evita esa zona, pero es API pública sin aviso de dominio. Arreglado con la recurrencia estándar `Γ(z)=Γ(z+1)/z`, desplazando `z` a la zona segura `Re(z)≥1` (recursivo, cubre también `Re(z)<0` no entero). Verificado: error baja de hasta `3.2e4` a `~1e-5..1e-8` en todo el rango probado, y confirmado con `TestGamma01-04` (exit 0, valores coherentes incluso para `z=-2.1`, `z=-2.1+0.3i`).

4. **`gamma_weiertrass`/`gamma_euler`: el criterio de convergencia no escalaba con los decimales pedidos** — mismo defecto de cola `O(1/k²)` ya diagnosticado y arreglado en `zeta_re` (Sexta sesión), nunca aplicado aquí. Arreglado dividiendo el umbral de parada entre el índice de iteración (autocalibrado: si el delta de un término es `O(C/i²)` y la cola real es `O(C/i)`, exigir `delta<umbral/i` garantiza `cola<umbral`, sin derivar la constante `C` explícita). Mejora real y medida: a 3/5 decimales pedidos, el error pasa de incumplir por 5.8x/58x a cumplir o casi cumplir. **Límite residual, no arreglado, documentado como esperado**: a partir de 7 decimales pedidos el error se estanca en `~6e-6` — causa raíz distinta a la que se arregló: la tabla de iteraciones del `switch` solo tiene casos explícitos hasta `getMaxDecimals()==6`, cualquier valor mayor (incluido el `MAX_DECIMALS_DEFAULT=8` del proyecto) cae en el mismo `default: 50000000` fijo — y alcanzar 7-9 decimales exigiría del orden de `10^11` iteraciones (convergencia `O(1/N)`, impráctico por fuerza bruta; requeriría una corrección analítica de cola tipo Euler-Maclaurin, un proyecto aparte, no emprendido aquí dado que ambos métodos siguen siendo "referencia/comparación, deliberadamente lentos" según la decisión de alcance ya tomada en la Sexta sesión). El comportamiento ahora es honesto (agota el tope de iteraciones y devuelve su mejor estimación) en vez de reclamar convergencia falsamente.

**Nota menor, no arreglada (no es un bug)**: `gamma_nemes` no tiene guarda de dominio para z pequeño (a diferencia de `gamma_fast`), su precisión se degrada de `~1e-7` en z=5 a `~1%` en z=0.5 — comportamiento esperado de una serie asintótica tipo Stirling, sin aviso en el Javadoc.

**Verificación de regresión**: compilación limpia de todo `com.ipserc.arith` (JDK 21 real) + `TestComplex` en 5 lotes (solo los 2 errores preexistentes ya conocidos, sin relación). Ejecutados `TestGamma01-04`, `TestBeta01/02`, `TestComplex01` (exit 0 todos, valores coherentes); `TestVector02` exit 0; `TestVector03` exit 1 por una excepción **totalmente no relacionada** (`vectorprod` con vectores 5D, `VectorComplex.java:610` — limitación de diseño ya documentada en la auditoría de `VectorComplex.java`, confirmada preexistente).

`Complex.VERSION`: `1.33→1.34`.

**Propuesta de nuevos instrumentos matemáticos** (a petición del usuario, huecos naturales detectados durante la auditoría de este bloque, ninguno implementado todavía): digamma/poligamma (`ψ(z)`, `ψⁿ(z)`, compañeros directos de gamma), función de error `erf(z)`/`erfc(z)`, función eta de Dirichlet `η(s)=(1-2^(1-s))ζ(s)` (casi gratis dado el `zeta()` ya existente), polilogaritmo `Li_s(z)` (generaliza `zeta` y `log`), funciones de Bessel `J_n`/`Y_n` (con vista al futuro rol de Física/Mecánica Cuántica).

**Sin punto de retomada pendiente sobre este bloque** — cerrado del todo. Bloque 2 de la hoja de ruta (`Polynom.java`) queda como siguiente paso natural, sin empezar.

## Continuación — Auditoría matemática dedicada, Bloque 2: `Polynom.java` (10 agosto 2026, commit pendiente)

A petición del usuario ("vamos con Polynom.java"), auditado con el mismo método (verificación numérica real, arreglos aplicados sobre la marcha por la instrucción ya registrada de esta hoja de ruta). Hallazgo de contexto importante, igual que en el Bloque 1: este fichero (2452 líneas, `VERSION` 1.26 al empezar) ya tenía una cantidad enorme de trabajo previo documentado en su propio changelog — desacoplamiento EXACT/APPROXIMATED, robustez de `solveWeierstrass`/`solveAberth`/`solveQRCompanion`/`solveRobust` (con el límite de mal condicionamiento de raíces repetidas cerrado como IRRESOLUBLE, resultado clásico de Wilkinson, no un hueco de implementación), calibración de `solveStatistic`, etc. La auditoría de esta sesión se centró en las partes SIN ese historial de escrutinio: aritmética básica de polinomios, familias de polinomios especiales (Hermite/Legendre/Laguerre/Chebyshev), interpolación, división.

**3 discrepancias encontradas y arregladas** (`ScratchPolynomAudit01.java`, conservado — 62→66 OK, 0 FAIL tras los arreglos):

1. **`power(int pot)` con `pot<=0` devolvía una matriz genuinamente vacía (0×0), no ni siquiera el polinomio cero** — `new Polynom()` usa el constructor sin argumentos de `MatrixComplex`, que crea `Complex[0][0]`. Confirmado que `power(0).eval(x)` lanzaba `IllegalArgumentException` ("0 rows"). Matemáticamente `P^0=1` para cualquier P (convención estándar). Arreglado: `pot==0` → polinomio constante `1`; `pot<0` → excepción explícita (los polinomios no tienen inverso multiplicativo en general, mejor fallar alto que devolver basura en silencio). Sin llamadores con `pot<=0` en todo el proyecto — bug real pero latente.

2. **`hermiteI(int)`/`legendreI(int)` recurrían sobre el método hermano REAL (`hermite()`/`legendre()`) en vez de sobre sí mismos** — único par de métodos de toda la clase que rompía el patrón autorreferente que sigue el resto de la familia (`hermite`/`hermiteP`/`legendre`/`laguerre`/`chebyshev`). Enmascarado en grado 0 y 1 porque los casos base coinciden por construcción; diverge a partir de grado 2-3. Verificado con una recurrencia autorreferente independiente calculada a mano (sin pasar por `Polynom` en absoluto): `hermiteI(3)(0.5)` daba `-3.0` (real) en vez de `-7.0i` esperado; `legendreI(3)(0.5)` daba `-0.229167` (real) en vez de `-1.0625i`. Arreglados para recursionar sobre sí mismos, quitando un `.times(Complex.i)` sobrante que compensaba a medias (el coeficiente base `hermite1`/`legendre1` ya lleva la "i" incorporada).

3. **`divides(Polynom)` tenía un `System.out.println("continue")` de depuración suelto en producción**, con el comentario "Kept for testing purposes" en el propio código — ensuciaba stdout de cualquier llamador cuyo dividendo tuviera coeficientes intermedios nulos. Eliminado (no es un bug matemático, pero es un defecto de calidad encontrado durante la auditoría, arreglado en el mismo pase).

**Todo lo demás auditado pasó limpio a la primera**: `hermite`/`hermiteP`/`legendre`/`laguerre`/`chebyshev1`/`chebyshev2` (reales) contra valores exactos conocidos (H₂=4x²-2, H₃=8x³-12x, P₂=(3x²-1)/2, T₂/T₃ vs. `cos(n·arccos(x))`, Laguerre₁/₂); `power(1)`/`power(2)`/`power(3)` contra evaluación directa; división polinómica (`cociente·divisor+resto==dividendo`); `fromRoots` (se anula en cada raíz dada, incluido un par conjugado complejo); `interpolationNewton`/`interpolationLagrange` (reproducen los puntos dados y coinciden entre sí en un punto no dado — interpolador único); `solve2d` contra raíces conocidas.

**Verificación de regresión**: compilación limpia de todo `com.ipserc.arith`. Batería de 17 ficheros consumidores de `Polynom`: 10 con exit 0 (`TestEigenspaceQRCompare01`, `TestFindRoots01`, `TestPolynom02/04/05`, `TestPolynomAudit01`, `TestPolynomFromRoots01`, `TestRoots01/02`, más los 2 propios scratch), 7 con timeout esperado (`TestInterpolation01-05`, `TestPolynom01`, `TestSpline01/02`) — todos ellos llaman a `plot()` real (ventana de gnuplot bloqueante), confirmado por su salida parcial que ya habían producido el resultado matemático correcto (interpolación, verificación de raíces con residuo ~0) antes de colgarse en el plot — mismo patrón ya establecido de no lanzar gnuplot en este entorno, no una regresión.

`Polynom.VERSION`: `1.26→1.27`.

**Sin nuevos instrumentos propuestos en este bloque** (a diferencia del Bloque 1) — el fichero ya cubre ampliamente las familias de polinomios ortogonales estándar (Hermite, Legendre, Laguerre, Chebyshev 1ª/2ª especie); no se detectó un hueco natural obvio equivalente a los de `ComplexFunctions.java`.

**Sin punto de retomada pendiente sobre este bloque** — cerrado del todo. Bloque 3 de la hoja de ruta (`Eigenspace.java`) queda como siguiente paso natural, sin empezar.

## Continuación — Auditoría matemática dedicada, Bloque 3: `Eigenspace.java` (10 agosto 2026, commit pendiente)

A petición del usuario ("vamos con Eigenspace.java"), auditado con el mismo método. Igual que en los Bloques 1 y 2, este fichero (1275 líneas, `VERSION` 1.15 al empezar) ya tenía una cantidad enorme de trabajo previo real (VERSION 1.6 a 1.15: agrupamiento por componentes conexas, `rankNearSingular()` para autovalores defectuosos imprecisos, calibraciones con cientos de casos sintéticos) — la auditoría se centró en los rincones sin ese escrutinio.

**3 discrepancias encontradas y arregladas, las 3 con el mismo patrón de fondo** (`ScratchEigenspaceAudit01.java`, conservado — 4/4 OK tras los arreglos): `eigenvalues` (el array de autovalores DISTINTOS, una fila por valor único) se confundía con `roots`/`solutions` (una fila por cada slot de multiplicidad algebraica, siempre `this.rows()` de ellas — estrictamente más que `eigenvalues.rows()` en cuanto hay un autovalor repetido).

1. **`arithmeticMultiplicity__(Complex,int)`** (variante legacy pre-VERSION-1.10, doble guión bajo) — indexaba `eigenvalues` con un bucle acotado por `this.rows()`. Confirmado `ArrayIndexOutOfBoundsException` para `diag(2,2,3)` (`this.rows()=3`, `eigenvalues.rows()=2`). Arreglado comparando contra `roots` (el array correcto para ese conteo).

2. **`geometricMultiplicityFromEVectors(Complex)`** — mismo patrón exacto, misma excepción confirmada. Arreglado igual (comparar contra `roots`, no `eigenvalues`).

3. **`orderSwap()`** — 2 bugs juntos: (a) ambos bucles de inversión usaban `eigenvalues.rows()` como límite Y como base del índice espejo para invertir `roots`/`solutions` — confirmado que invertir `[3,2,2]` daba el resultado corrupto `[2,3,2]` (solo se tocaban 2 de las 3 filas) en vez de `[2,2,3]`; (b) `eigenvalues` en sí nunca se reordenaba pese a que el propio comentario del método decía "swap eigenvalues" — confirmado que `eigenvalues()` y `roots()` quedaban en órdenes contradictorios tras una sola llamada. Arreglado: cada uno de los 3 arrays se invierte ahora con su propio número de filas, `eigenvalues` incluido de verdad.

**Los 3 bugs tenían cero llamadores en todo el proyecto** (producción y tests) — latentes, nunca ejercitados, coherente con el patrón ya visto en los Bloques 1 y 2 (bugs reales pero invisibles porque nadie los llamaba).

**El resto del fichero auditado sin discrepancias nuevas**: `eigenval()`, `eigenvectors3()`, `geometricMultiplicity()` (la versión activa, ya arreglada en sesiones anteriores), `arithmeticMultiplicity(Complex[,int])` (la versión activa), `eigenvector(idx)`, `setEigenvectors()` — todo ya con auditoría/calibración real previa documentada en el propio changelog de VERSION.

**Verificación de regresión**: compilación limpia de todo `com.ipserc.arith`. Batería de 35 ficheros consumidores de `Eigenspace` (los 23 `TestEigenV*`, `TestJordanAudit01`, `TestLogmAudit01`, `TestSchur00/01`, `TestOctaveEig01`, `TestEigenspaceFallback01`, `TestEigenspaceQRCompare01`, `TestMatrixOperators04`, 4×`TestTaylorLogExp*`, más `TestJordan02`, `TestDiag01`, `TestDiagonal01`): 34/35 exit=0, `TestJordan01` exit=1 — el mismo fallo preexistente ya documentado extensamente en el propio changelog de esta clase (no relacionado, confirmado repetidamente en sesiones anteriores).

`Eigenspace.VERSION`: `1.15→1.16`.

**Sin nuevos instrumentos propuestos en este bloque** — no aplica (esta clase no es una familia de funciones matemáticas como `ComplexFunctions`/`Polynom`, es el motor de autovalores/autovectores en sí).

**Sin punto de retomada pendiente sobre este bloque** — cerrado del todo. Bloque 4 de la hoja de ruta (`factorization/*` restante: `Diagfactor`, `LUfactor`, `QRfactor`, `SVDfactor`, `Schurfactor`, `Jordan`) queda como siguiente paso natural, sin empezar.

## Continuación — Auditoría matemática dedicada, Bloque 4: resto de `factorization/*` (10 agosto 2026, commit pendiente)

A petición del usuario ("vamos con el resto de factorization"), auditados `Diagfactor.java`, `LUfactor.java`, `QRfactor.java`, `SVDfactor.java`, `Schurfactor.java` y `Jordan.java`. **Hallazgo de contexto importante, más marcado aún que en los Bloques 1-3**: los 6 ficheros YA tenían auditorías reales completas de sesiones anteriores (todas fechadas 7-8 agosto, antes de esta sesión) — aliasing por `clone()` superficial arreglado en los 5 constructores `MatrixComplex→factorization`, guardas NaN en `CROUTfactorize()`, Cholesky Hermitiano correcto, detección de valor singular cero antes/después de `sqrt()` en SVD, y sobre todo `Jordan.java` con 5 versiones de trabajo real (generalización completa a multi-cadena, `checkReconstruction()` como autocomprobación, el límite IRRESOLUBLE de autovalores repetidos cerrado en firme). El plan inicial de esta hoja de ruta subestimó cuánto de este bloque ya estaba cubierto.

Dado ese contexto, se hizo una verificación numérica dirigida (identidades de reconstrucción/definición de cada factorización: `A=LU`, `A=QR` con `Q` unitaria, `A=U·Schur·U*`, `A=U·S·V*` con `U`/`V` unitarias, `A=P·D·P⁻¹`, `A=P·J·P⁻¹`) en vez de asumir que había tanta densidad de bugs nuevos como en los bloques anteriores — `ScratchFactorizationAudit01.java` (conservado).

**Resultado: los 6 ficheros pasaron limpio en la primera pasada** (LU con sus 4 métodos CROUT/PIVOT/CHOLESKY/DOOLITTLE, Schur, SVD con sus 2 métodos, Diagfactor con un caso de autovalor repetido `4,2,2;2,4,2;2,2,4` construido a propósito para forzar la correspondencia `roots()`↔`solutions()`, y Jordan con el caso defectuoso conocido `0,3,1;2,-1,-1;-2,-1,-1`) — **excepto 4 de los 5 métodos de `QRfactor`** (`qrGramSchmidt`/`qrGramSchmidtFull`/`qrGramSchmidtM`/`qrGramSchmidtMFull`, todos menos `qrHouseholder`), que fallaban con una matriz genuinamente rectangular (3×2): `Q` salía con la forma equivocada (2×2 en vez de 3×2), haciendo `Q*R` literalmente indefinido (`Infinity`).

**Investigación de la causa raíz — 2 bugs distintos, en 2 ficheros distintos**:

1. **`MatrixComplexOrtho.gramSchmidt()`/`gramSchmidtFull()`/`gramSchmidtM()`/`gramSchmidtMFull()`** (helper compartido, sin `VERSION` propio, cubierto por `MatrixComplex.VERSION`): los 4 métodos compartían una línea (`colLen = colLen>rowLen?rowLen:colLen`) que, para una matriz rectangular, encogía la DIMENSIÓN AMBIENTE de cada vector en vez de solo el número de vectores de salida. De propina, en `gramSchmidtFull()`/`gramSchmidtMFull()`: la rama de relleno aleatorio (`else x.initMatrixRandomInt(9)`) era código INALCANZABLE — el bucle nunca llegaba a superar el límite (ya recortado) que la propia guarda comprobaba, así que ninguno de los 2 métodos podía hacer nunca lo que su nombre/Javadoc prometen ("extendido a la dimensión completa... rellenado con vectores aleatorios"). **Intento revertido antes de commitear**: un primer arreglo reescribió los 4 métodos para operar directamente sobre las COLUMNAS de la matriz de entrada — rompía `Schurfactor` (que depende de `VectorComplex.base().orthonormalize()` con la convención "un vector por fila", usada en todo el proyecto — `Eigenspace.solutions()`, etc.). Revertido: la convención de filas se conserva intacta, solo se separa el número de vectores de salida de la dimensión ambiente (que ya no se recorta).

2. **`QRfactor.qrGramSchmidt()` y sus 3 hermanos**: incluso con el bug de `MatrixComplexOrtho` arreglado, seguían fallando para matrices rectangulares — desajuste propio de esta clase: `gramSchmidt()` ortogonaliza las FILAS de su argumento, pero QR necesita las COLUMNAS de la matriz ortogonalizadas. Invisible para matrices cuadradas (`R:=Q^H·A` hace que `Q*R=A` se cumpla trivialmente para CUALQUIER `Q` unitaria de la forma correcta, sin importar qué vectores se ortogonalizaron en realidad — un detalle sutil descubierto durante la investigación). Arreglado transponiendo antes y después de llamar a `gramSchmidt()`/etc., sin tocar el contrato compartido de esos 4 métodos. `qrHouseholder()` ya funcionaba correctamente (algoritmo distinto, sin este problema).

**Verificación final**: `ScratchFactorizationAudit01.java` — 42/42 OK (incluida la matriz 3×2 real para los 5 métodos de QR, con `Q^H·Q=I` y `A=Q·R` a precisión de máquina). Batería de 65 ficheros consumidores de esta infraestructura compartida (`QRfactor`, `SVDfactor`, `Schurfactor`, `LUfactor`, `Diagfactor`, `Jordan`, `gramSchmidt*`, `orthonormalize`/`orthogonalize`, incluidos los 23 `TestEigenV*` y los 6 `TestGram*`): 63/65 exit=0, `TestJordan01`/`TestVector03` exit=1 (ambos fallos preexistentes ya documentados en sesiones anteriores, confirmados no relacionados). Spot-check adicional en `TestGram01.java` (matriz real 4×6 del propio proyecto): `GN×GN*` da la identidad exacta tras el arreglo.

`MatrixComplex.VERSION`: `1.69→1.70`. `QRfactor.VERSION`: `1.3→1.4`.

**Sin nuevos instrumentos propuestos en este bloque** — no aplica (factorizaciones matriciales estándar, no una familia de funciones matemáticas con huecos naturales).

**Con esto, los 4 bloques de la hoja de ruta que tocan `com.ipserc.arith.complex`/`polynom`/`matrixcomplex`/`factorization` quedan cerrados.** Bloques 5-8 (`signal.*`, `geom.*`, `syseq.*`, `combinatoric.*`) quedan como siguiente paso natural, ninguno empezado todavía.

## Continuación — Auditoría matemática dedicada, Bloque 5: `signal.*` (10 agosto 2026, commit pendiente)

A petición del usuario ("seguimos con signal"), auditados `Fourier.java`, `Laplace.java`, `Z.java` y `Sigfunc.java` — el terreno de formación formal del usuario (Tratamiento Digital de la Señal, ETSIT-UPM). Igual que en el Bloque 4, `Fourier.java` (`VERSION` 1.10) y `Z.java` ya tenían auditorías reales de sesiones anteriores muy extensas (FFT añadida y cruzada contra la DFT de referencia; bugs reales arreglados en `bandPassFilter`/`slopeFilter`/`convolution`; `Z.DZT()`/`IDZT()` reescrito por completo en la Decimoctava sesión) — y `Laplace.DLT()`/`IDLT()` también (Decimonovena sesión: sigma parametrizado, bug de `Complex.exp(double)` vs `Complex.exp(Complex)` arreglado, la transformada dejó de ser estructuralmente incapaz de invertir nada).

**Verificación numérica dirigida** (`ScratchSignalAudit01.java`, conservado): round-trip `IDFT(DFT(x))==x` y `DFT(constante)` da un único pico en DC; `DLT(σ=0)` y `DZT(radio=1)` coinciden EXACTAMENTE con `Fourier.DFT()` para la misma señal (el caso de referencia cruzada que las tres clases prometen en su propio Javadoc); round-trip `IDLT(DLT(x,σ≠0))==x` y `IDZT(DZT(x,radio≠1))==x`; `Sigfunc.ramp()`/`saw()` acotadas y periódicas como prometen. **46/46 OK** — el trabajo de auditoría previo en estas 3 clases se sostiene, sin discrepancias numéricas nuevas.

**1 hallazgo real, código muerto** (no una discrepancia numérica): `Laplace.calc(Complex p)` — su Javadoc dice "Returns the value of the Fourier Series at a given point", pero los campos que lee (`series`/`isSerialized`) nunca se asignan en ningún sitio del fichero (a diferencia de `Fourier.java`, esta clase no tiene ningún método `serialize()` que los rellene) — `isSerialized` se queda en `false` para siempre, así que el método SIEMPRE devuelve `Complex(0)`, sin importar el punto `p`, contradiciendo su propio contrato. Confirmado cero llamadores en todo el proyecto. Mismo diagnóstico exacto que ya tenían sus dos vecinos inmediatos en el propio fichero, `printCoefs()`/`printSCoefs()`, ya aparcados con la convención `"* /"` del proyecto — aparcado `calc()` de la misma forma por consistencia, en vez de implementar un `serialize()` nuevo no pedido. La API real y funcional de la clase (`CLT()`/`DLT()`/`IDLT()`) no toca `series` en absoluto.

**Sin nuevos instrumentos propuestos en este bloque** — el terreno DSP básico (DFT/DLT/DZT, filtros, funciones discontinuas estándar) ya está bien cubierto; no se detectó un hueco natural obvio en esta pasada.

**Sin punto de retomada pendiente sobre este bloque** — cerrado del todo. Bloques 6-8 (`geom.*`, `syseq.*`, `combinatoric.*`) quedan como siguiente paso natural, ninguno empezado todavía.

## Continuación — Auditoría matemática dedicada, Bloque 6: `geom.*` (10 agosto 2026, commit pendiente)

A petición del usuario ("vamos con geom"), auditados `Point.java`, `Line.java` y `Plane.java`. Igual que en Bloques 4-5, ya existía una auditoría real completa de una sesión anterior (Decimoctava sesión: `Point(int)` off-by-one, patrón "sentinela muerto" en varios constructores/`intersection()` sustituido por excepciones claras, `Line.distance(Point)`/`distance(Line)`/`intersection(Line)` reescritos con fórmulas Hermitianas de propósito general en vez de `crossprod()`/`mixedprod()` — limitados a 7D por el teorema de Hurwitz), con 2 scripts de regresión permanentes ya existentes (`ScratchGeomAudit01/02.java`) — ejecutados primero: **18/18 OK**, todo lo de esa sesión se sostiene.

**Lección de proceso, guardada en memoria** (`[[complexarith_classes_dir_stale_scratch_false_positive]]`): al ejecutar `ScratchGeomAudit02.java` copiando `classes/` como base del classpath sin recompilar antes `com.ipserc.arith` completo desde `src/`, aparecieron 3 fallos que parecían una regresión real (`VectorComplex.angle()` dando `NaN` para vectores paralelos). Investigado antes de reportarlo: el `.class` de `VectorComplex` en `classes/` era del 5 de agosto, 4 días más viejo que el `.java` actual (9 agosto) — bytecode obsoleto, no una regresión. Repetido con una recompilación completa y fresca: 8/8 OK, sin ningún fallo. Añadida esta lección a la memoria persistente para no repetir el susto en bloques futuros.

**2 discrepancias nuevas encontradas y arregladas** (`ScratchGeomAudit03.java`, conservado — 13/13 OK tras los arreglos):

1. **`Line.angle(Line)`** calculaba el seno vía `crossprod()` — el mismo límite de 7D (teorema de Hurwitz) ya encontrado y arreglado dos veces en este mismo fichero (`distance(Point)`, `distance(Line)`), pero no en `angle()`. Para dimensión >7, `crossprod()` degenera a un vector vacío (norma 0), así que `angle()` devolvía `0.0` para CUALQUIER par de rectas cuyo ángulo no fuera exactamente π/2 (el atajo `cos==0` solo salvaba el caso ortogonal, por eso pasaba desapercibido). Confirmado con un caso de 60° en dimensión 8 (`<d1,d2>=1`, `|d1|=|d2|=√2` → coseno=1/2 → ángulo=π/3 esperado, daba `0.0`). Arreglado delegando en `VectorComplex.angle()` (ya general en dimensión, con clamp de `acos` desde su VERSION 1.10), el mismo patrón que `Plane.angle(Line)`/`angle(VectorComplex)`/`angle(Plane)` ya usaban correctamente.

2. **`Plane.intersection(Plane)` crasheaba con `IllegalArgumentException: Not valid sum`** para CUALQUIER par de planos genuinamente no paralelos — un bug nunca antes alcanzado por ningún test existente (el driver de regresión de la sesión anterior solo ejercitaba la detección de paralelismo, nunca la construcción real de la recta de intersección). Causa: `aMatrix.solve()` ya devuelve su solución con la orientación de fila (`1xN`) que `Point` espera internamente, pero el código le aplicaba un `.transpose()` de más antes de asignarla, dejando un array `Nx1` en un `Point` — la siguiente llamada a `Line.point(Complex)` sobre la recta devuelta reventaba al sumar formas incompatibles. Confirmado con el caso clásico plano XY / plano XZ (intersección = eje X): quitando la transposición sobrante, el punto resultante cae en AMBOS planos (distancia 0 a cada uno).

**El resto auditado sin discrepancias**: `Point.distance()`, `Line.distance(Point)`/`normalPoint()` (ya arreglados en la sesión anterior), `Plane.projection()`/`distance(Point)`/`distance(Plane)` (no paralelos), `Plane.intersection(Line)` — todo verificado contra casos conocidos a mano (ejes/planos coordenados).

**Verificación de regresión**: compilación limpia de `com.ipserc.arith` (con recompilación fresca completa, ver lección de proceso arriba). Batería de 5 ficheros consumidores (`TestLine01/02`, `TestPlane01`, `TestPlaneAudit01`, `TestPoint01`): 5/5 exit=0.

`Line.VERSION`: `1.6→1.7`. `Plane.VERSION`: `1.3→1.4`.

**Sin nuevos instrumentos propuestos en este bloque** — geometría vectorial básica (puntos/rectas/planos), sin huecos naturales obvios detectados.

**Sin punto de retomada pendiente sobre este bloque** — cerrado del todo. Bloques 7-8 (`syseq.*`, `combinatoric.*`) quedan como siguiente paso natural, ninguno empezado todavía.

## Continuación — Auditoría matemática dedicada, Bloques 7 y 8: `syseq.*` y `combinatoric.*` — ya cerrados, hoja de ruta completa (10 agosto 2026)

A petición del usuario ("vamos con syseq"), al entrar en `Syseq.java`/`Syseqnum.java` se confirmó por historial de commits que este terreno **ya estaba auditado y cerrado del todo desde la Decimoctava sesión (7 agosto 2026)**, fuera de esta hoja de ruta de 8 bloques (que arrancó después): en esa sesión se encontró y arregló aliasing por `clone()` superficial en 3 sitios (`Syseq`/`Syseqnum`, commit `7bb512c`), se eliminó la dependencia de `Syseq` en el marcador `NaN`/`Infinity` para sistemas INCONSISTENT (commit `c662ead`), se reescribió `genminres()` entero — era un esqueleto sin terminar que nunca actualizaba la solución — como GMRES(m) reiniciado con rotaciones de Givens complejas (commit `a2d99e1`), y se arregló un bug real en `congrad()` presente desde el commit original de 2021 (multiplicación de vector por escalar en el orden inválido para `MatrixComplex.times()`, crasheaba en la primera iteración para cualquier sistema de más de 1 incógnita — commit `d3b6b88`). `combinatoric/CombinationNoReps.java` (Bloque 8) también se cerró en esa misma sesión: `StackOverflowError` y desbordamiento de `long` arreglados (commit `5cfefad`, `VERSION` `1.0→1.1`).

**Verificación de que el estado actual sostiene ese trabajo** (recompilación fresca completa de `com.ipserc.arith` desde `src/`, sin depender del `classes/` versionado — lección de proceso de `[[complexarith_classes_dir_stale_scratch_false_positive]]`): batería de 5 scripts de regresión ya existentes de esa sesión (`ScratchSyseqnumAlias01`, `ScratchSyseqnumGS01`, `ScratchCongradProbe01`, `ScratchGenminresProbe01`, `ScratchCombinationAudit01`) — **todo OK, sin regresiones**: aliasing sigue sin reproducirse en los 3 constructores/`clone()`, `gaussSeidel()` converge a la solución exacta, `congrad()` da `(1,2,3)` exacto en 9 iteraciones sobre un sistema SPD, `genminres()` converge en los 3 casos (simétrico real, no-simétrico real, no-simétrico complejo) con norma de residuo ~1e-15, y `ScratchCombinationAudit01` da 448/448 OK.

**Ningún hallazgo nuevo en ninguno de los 2 bloques** — no había nada más que auditar que no se hubiera cubierto ya.

**Con esto, la hoja de ruta completa de 8 bloques de la auditoría matemática dedicada de `com.ipserc.arith` queda CERRADA DEL TODO** (Bloques 1-3: `ComplexFunctions`/`Polynom`/`Eigenspace`, esta sesión; Bloque 4: resto de `factorization/*`, esta sesión; Bloque 5: `signal.*`, esta sesión; Bloque 6: `geom.*`, esta sesión; Bloques 7-8: `syseq.*`/`combinatoric.*`, ya cerrados en la Decimoctava sesión, confirmados sin regresión hoy). Total de bugs matemáticos reales encontrados y arreglados a lo largo de toda la hoja de ruta (contando también el trabajo previo de la Decimoctava sesión que los Bloques 7-8 heredan): 4 (`ComplexFunctions`) + 3 (`Polynom`) + 3 (`Eigenspace`) + 2 (`factorization/*` resto) + 0 numéricos +1 código muerto aparcado (`signal.*`) + 2 (`geom.*`) + 4 (`syseq.*`, sesión previa) + 2 (`combinatoric.*`, sesión previa).

**Sin punto de retomada pendiente** — no queda ningún bloque de esta hoja de ruta sin auditar. Próximo paso natural: a decisión del usuario (candidatos ya anotados en sesiones anteriores: rol Física/Mecánica Cuántica al terminar TODO el proyecto; instrumentos/artefactos matemáticos nuevos propuestos a lo largo de esta hoja de ruta si el usuario quiere revisarlos como lista aparte).

## Continuación — Bug real reportado por el usuario tras cerrar la hoja de ruta: `rankNearSingular()` infravaloraba/sobrevaloraba el rango (10 agosto 2026)

El usuario reportó, con una matriz concreta (`[i,-i,i; i,-i,-i; i,-i,i]`), que `Eigenspace` imprimía `EigenValue: 0.000 - arith mult:1 - geom mult:2` — una violación directa del teorema fundamental (`geom_mult<=arith_mult` siempre). Investigado y confirmado real (`ScratchGeomMultBug01.java`): `A` tiene rango real 2 (fila0=fila2, `(1,1,0)` es el único vector del núcleo), pero `Eigenspace.geometricMultiplicity()` — vía `MatrixComplexUnary.rankByRelativePivot()`, usado por `rankNearSingular()` — decía rango 1.

**Causa raíz, ronda 1**: `rankByRelativePivot()` sólo leía la entrada DIAGONAL de cada fila tras `triangleUp()`. `triangleUp()` únicamente permuta FILAS (nunca columnas) — si una columna se anula del todo antes de su turno (columna 1 = -columna 0 en la matriz reportada), la eliminación la salta sin más, dejando un cero ESTRUCTURAL en la diagonal mientras el pivote real de esa fila queda desplazado a una columna posterior. Primer arreglo intentado: leer el máximo módulo de TODA la fila en vez de solo la diagonal.

**Ronda 2 — el primer arreglo resultó insuficiente, detectado en la propia batería de regresión de esta sesión antes de comitear**: con una matriz de `TestEigenV05` (`A-1*I` = `[2,2,-1;2,2,1;0,0,4]`, autovalor simple, geom mult debía seguir siendo 1), el "arreglo" de la ronda 1 pasó a reportar `geom mult:0` — matemáticamente imposible (todo autovalor genuino tiene geom mult≥1). Causa: `triangleUp()` de esa matriz da `[2,2,-1; 0,0,2; 0,0,4]` — las filas 1 y 2 quedan con su pivote desplazado a la MISMA columna posterior y son linealmente DEPENDIENTES entre sí (fila2=2×fila1), pero el conteo por fila las contaba como 2 filas independientes. Ni una segunda pasada de `triangleUp()` ayuda (el hueco estructural persiste). **Arreglo definitivo**: `rankByRelativePivot()` deja de depender de `triangleUp()` — eliminación gaussiana propia y autocontenida con AVANCE DE COLUMNA (si la columna actual no tiene pivote no-despreciable en las filas restantes, se prueba la siguiente columna sin avanzar de fila, la forma estándar de construir una forma escalonada por filas para calcular el rango), mismo umbral relativo `SINGULARITY_REL_TOL` de siempre, aplicado en cada paso de eliminación en vez de solo al leer el resultado final.

**Verificación**: `ScratchGeomMultBug01/02.java` (los 2 casos reportado/regresión) — ambos coinciden con `rank()` de referencia tras el arreglo. Batería completa de regresión (recompilación fresca completa, comparada contra un build de referencia del código previo al bug): 76 ficheros `TestEigenV*`/`TestJordan*`/`TestRank*`/`TestSchur*`/`TestSVD*`/`TestLU*`/`TestSolve*`/`TestDiag*`/`TestGram*`/`TestQRfactor*` + 5 de inversa/determinante — exit codes idénticos en los 81 (2 timeouts preexistentes en `TestDeterminant03`/`05`, confirmados idénticos en ambos builds, no relacionados). Las diferencias de contenido encontradas son en su enorme mayoría ruido ya documentado (matrices sin semilla fija — confirmado ejecutando el mismo build de REFERENCIA dos veces seguidas, con diferencias equivalentes). **1 diferencia real, reproducible, con matriz FIJA** (`TestEigenV12`, bloque de Jordan clásico `[7,-3,1;0,7,-3;0,0,7]`, autovalor 7 arith mult 3): el código previo decía `geom mult:3` (matriz totalmente diagonalizable en esa dirección, imposible para este bloque de Jordan genuino), el código arreglado dice `geom mult:1` — confirmado independientemente con `rank()` de referencia (`ScratchGeomMultBug03.java`): rango de `A-7I` es 2, nulidad 1. Era OTRO caso real del mismo bug de fondo, no relacionado con lo reportado por el usuario, descubierto de propina por la propia batería de regresión.

`MatrixComplex.VERSION`: `1.70→1.71`. Scratch conservados: `ScratchGeomMultBug01/02/03.java`.

**Sin punto de retomada pendiente** — arreglado, verificado, listo para commitear.

## Continuación — Nuevos instrumentos matemáticos, Bloque A: digamma/poligamma (10 agosto 2026, commit pendiente)

A petición del usuario ("Nuevos instrumentos matemáticos. planifica y lo revisamos"), planificados en modo Plan los 5 candidatos anotados durante el Bloque 1 de la auditoría (digamma/poligamma, `erf`/`erfc`, eta de Dirichlet, polilogaritmo, Bessel), con orden de implementación por dependencia (plan guardado, aprobado por el usuario, primer bloque: digamma/poligamma, porque Bessel `Y_n` de orden entero lo necesita más adelante).

**Implementado**: un único motor `polygamma(int n, Complex z)` en `ComplexFunctions.java` (n=0 es digamma; `digamma(Complex z)` es un delegador trivial `polygamma(0,z)`, patrón "un motor genérico + wrappers" ya preferido en el proyecto). Algoritmo: recurrencia estándar `psi^(n)(z)=psi^(n)(z+m)-(-1)^n·n!·Σ_{k=0}^{m-1} 1/(z+k)^(n+1)` para desplazar `z` a la zona segura `Re(z)≥10`, más la serie asintótica de Stirling allí — reutiliza los mismos números de Bernoulli `ZETA_RE_BERNOULLI_2J` (B_2..B_10) que `zeta_re` ya usa para su propia cola de Euler-Maclaurin (Sexta sesión), con distinta combinatoria de coeficientes. Los polos en `z=0,-1,-2,...` salen gratis: la recurrencia suma `1/(z+k)` para `w=z+k` subiendo en enteros desde `z`, así que un entero no positivo se alcanza exactamente y produce `Infinity` vía la misma convención de división por cero que ya usa `gamma_zones` — sin guarda explícita.

**Verificación** (`ScratchDigammaAudit01.java`, conservado — **24/24 OK**): valores conocidos (`psi(1)=-γ`, `psi(2)=1-γ`, `psi(1/2)=-γ-2ln2`), recurrencia `psi(z+1)-psi(z)==1/z` (6 puntos reales/complejos), reflexión `psi(1-z)-psi(z)==π·cot(πz)` (5 puntos, reutiliza `Complex.cot()` ya auditado), `psi'(1)==zeta(2)==π²/6` (cruce directo con `zeta()`), `psi(z)` cruzado contra la derivada numérica de `log(gamma(z))` vía `ComplexCalculus.derivative` (ya auditado), `psi'(z)` cruzado contra la derivada numérica de `psi(z)`, y la recurrencia de orden 2 `psi''(z+1)-psi''(z)==2/z³` — los 24 casos pasan a precisión de máquina o cerca (1e-3 a 1e-17 según la ruta de verificación).

**Verificación de regresión**: recompilación fresca completa de `com.ipserc.arith` (JDK 21 real). `TestGamma01-04`, `TestBeta01/02`, `TestComplex01`: 7/7 exit=0. `ScratchComplexFunctionsAudit01/02.java` (ya existentes): mismos resultados que antes de este cambio (62 OK/3 FAIL y los "NO CUMPLE" de `gamma_weiertrass`/`gamma_euler` más allá de 6 decimales son el límite residual ya documentado en la Vigesimosexta sesión, no relacionado con este bloque).

`Complex.VERSION`: `1.34→1.35`.

**Sin punto de retomada pendiente sobre este bloque** — cerrado del todo, commiteado (`ea2b749`). Bloque B (`erf`/`erfc`) queda como siguiente paso natural, sin empezar.

## Continuación — Nuevos instrumentos matemáticos, Bloque B: `erf`/`erfc` (10 agosto 2026, commit pendiente)

A petición del usuario ("sí, sigue con el Bloque B"), implementado según el plan ya aprobado.

**Implementado**: `erf(Complex z)` en `ComplexFunctions.java` vía la serie de Maclaurin `(2/√π)·Σ(-1)^n·z^(2n+1)/(n!(2n+1))` — función entera, converge para cualquier `z`. Cada término se deriva del anterior por la razón `term_n = term_(n-1)·(-z²(2n-1))/(n(2n+1))`, evitando recalcular potencias/factoriales desde cero en cada paso. Decaimiento factorial en cuanto `n>|z|²`, así que el criterio de parada "último término por debajo del umbral" (igual que `zeta_havil`) es válido sin la corrección de cola que sí hizo falta en `zeta_re`/`gamma_weiertrass`. `erfc(Complex z)` es un delegador trivial `ONE.minus(erf(z))`. Límite de dominio documentado y NO resuelto (alcance deliberadamente acotado, mismo patrón que `gamma_nemes`): para `|z|` grande la serie sufre cancelación catastrófica antes de converger — sin rama asintótica/fracción continua para ese régimen.

**Verificación** (`ScratchErfAudit01.java`, conservado — **20/20 OK**): `erf(0)=0`/`erfc(0)=1`, función impar `erf(-z)=-erf(z)` (4 puntos complejos), 3 valores tabulados conocidos en el eje real (`erf(0.5)`, `erf(1)`, `erf(2)`) más `erf(4)→1` (saturación), identidad `erfc(z)=1-erf(z)`, derivada `erf'(z)=(2/√π)·e^(-z²)` cruzada contra `ComplexCalculus.derivative` (ya auditado), y `erf(z)` cruzado contra integración numérica directa de `exp(-t²)` vía `Complex.integrate` (ya auditado) — todos pasan entre 1e-6 y precisión de máquina.

**Verificación de regresión**: recompilación fresca completa de `com.ipserc.arith`. `TestGamma01-04`, `TestBeta01/02`, `TestComplex01`, `ScratchDigammaAudit01.java` (Bloque A): 8/8 exit=0 sin cambios. `ScratchComplexFunctionsAudit01.java`: mismos 62 OK/3 FAIL que antes (límite residual ya documentado, no relacionado).

`Complex.VERSION`: `1.35→1.36`.

**Sin punto de retomada pendiente sobre este bloque** — cerrado del todo, commiteado (`760636d`). Bloque C (eta de Dirichlet) queda como siguiente paso natural, sin empezar.

## Continuación — Nuevos instrumentos matemáticos, Bloque C: eta de Dirichlet (10 agosto 2026, commit pendiente)

A petición del usuario ("sí, sigue con el Bloque C"), implementado según el plan ya aprobado.

**Implementado**: `eta(Complex s)` en `ComplexFunctions.java` — `η(s) = Σ(-1)^(k-1)/k^s = (1-2^(1-s))·ζ(s)`, con `s=1` resuelto al límite `ln(2)` (caso especial, evita `0/0`). **Hallazgo de reutilización confirmado durante la implementación**: `zeta_havil(s)` ya calculaba internamente, como paso previo a la división final por `(1-2^(1-s))`, exactamente la serie de Sondow/Euler-transformada que define `eta` — extraída a su propio método en vez de duplicar el bucle; `zeta_havil` ahora es un cuerpo de una línea que delega en `eta(s)` y solo añade esa división (su javadoc largo, con la historia de la optimización del criterio de parada por igualdad exacta, se movió a `eta()`, que es donde vive el bucle real ahora).

**Verificación** (`ScratchEtaAudit01.java`, conservado — **14/14 OK**): `η(1)=ln(2)`, `η(2)=π²/12`, identidad `η(s)==(1-2^(1-s))·ζ(s)` en 5 puntos (real, complejo, `Re(s)<0`), cruce contra una suma alternada directa independiente (`N=200000` términos, sin llamar a ningún método de `ComplexFunctions`) en 3 puntos, y regresión de `zeta_havil` tras la refactorización cruzada contra `zeta_re`/`zeta_ext` en la frontera de su dominio — todos pasan entre 1e-3 y precisión de máquina.

**Verificación de regresión**: recompilación fresca completa de `com.ipserc.arith`. `TestGamma01-04`, `TestBeta01/02`, `TestComplex01`, `ScratchDigammaAudit01.java`, `ScratchErfAudit01.java` (Bloques A/B): 9/9 exit=0 sin cambios. `ScratchComplexFunctionsAudit01.java`: mismos 62 OK/3 FAIL de siempre (límite residual ya documentado). `TestZeta01-06.java` (los consumidores directos de la familia zeta, más relevantes aquí por tocar `zeta_havil`): `TestZeta01-05` exit=0 sin anomalías; `TestZeta06` no termina en 30s — confirmado NO relacionado con este cambio, es un barrido de búsqueda de ceros por fuerza bruta (`s.rep()` en pasos de `1e-6`, `s.imp()` en pasos de `1e-4`, del orden de `10^10` evaluaciones por diseño), mismo coste antes y después del refactor (la aritmética interna no cambió, solo su ubicación en un método separado).

`Complex.VERSION`: `1.36→1.37`.

**Sin punto de retomada pendiente sobre este bloque** — cerrado del todo, commiteado (`2343067`). Bloque D (polilogaritmo) queda como siguiente paso natural, sin empezar.

## Continuación — Nuevos instrumentos matemáticos, Bloque D: polilogaritmo (10 agosto 2026, commit pendiente)

A petición del usuario ("sí, sigue con el Bloque D"), implementado según el plan ya aprobado.

**Implementado**: `polylog(Complex s, Complex z)` = `Li_s(z) = Σ z^k/k^s` en `ComplexFunctions.java`, vía la serie directa. Cada término se deriva del anterior por la razón `term_k = term_(k-1)·z·((k-1)/k)^s`, que tiende a `z` cuando `k` crece — decaimiento geométrico eventual para cualquier `|z|<1`, válido para el mismo criterio de parada "último término por debajo del umbral" que `zeta_havil`/`eta`. **Alcance deliberadamente acotado** (misma decisión de alcance que `beta`/`gamma_integral`, con dominio documentado): solo `|z|<1`, donde la serie converge; fuera de ahí falla alto con `IllegalArgumentException` en vez de devolver un resultado silenciosamente divergente/incorrecto — la continuación analítica general (fórmula de inversión de Jonquière, que necesitaría Hurwitz-zeta y polinomios de Bernoulli) es un proyecto bastante mayor y no está implementada. Único caso de conveniencia: `z=1` con `Re(s)>1` devuelve `zeta(s)` directamente (identidad `Li_s(1)=ζ(s)` exacta ahí), extendiendo el dominio útil sin coste.

**Verificación** (`ScratchPolylogAudit01.java`, conservado — **23/23 OK**): identidad cerrada `Li_1(z)==-log(1-z)` (5 puntos con `|z|<1`), 2 formas cerradas adicionales usadas como verificación cruzada extra no pedida explícitamente en el plan pero baratas de añadir (`Li_0(z)=z/(1-z)`, `Li_{-1}(z)=z/(1-z)²`), `Li_2(1)==ζ(2)==π²/6` y `Li_3(1)==ζ(3)` vía el caso especial `z=1`, comportamiento asintótico `Li_s(z)≈z` para `|z|` pequeño, y 3 casos de excepción confirmando que se lanza de forma consistente para `|z|≥1` salvo el caso especial (incluido el caso límite `z=1` con `Re(s)≤1`, donde el caso especial NO aplica y debe fallar igual).

**Verificación de regresión**: recompilación fresca completa de `com.ipserc.arith`. `TestGamma01-04`, `TestBeta01/02`, `TestComplex01`, `ScratchDigammaAudit01/ErfAudit01/EtaAudit01.java` (Bloques A/B/C): 10/10 exit=0 sin cambios. `ScratchComplexFunctionsAudit01.java`: mismos 62 OK/3 FAIL de siempre (límite residual ya documentado, no relacionado).

`Complex.VERSION`: `1.37→1.38`.

**Sin punto de retomada pendiente sobre este bloque** — cerrado del todo, commiteado (`f4bdb3d`). Bloque E (Bessel `J_ν`/`Y_n`, el único que depende de un bloque anterior — digamma, Bloque A) queda como último paso de la hoja de ruta, sin empezar.

## Continuación — Nuevos instrumentos matemáticos, Bloque E: Bessel `J_ν`/`Y_n` (10 agosto 2026, commit pendiente) — CIERRA la hoja de ruta

A petición del usuario ("sí, sigue con el Bloque E"), implementado según el plan ya aprobado. Último bloque de los 5.

**Implementado**: `besselJ(Complex nu, Complex z)` = `J_ν(z) = Σ[(-1)^k/(k!·Γ(ν+k+1))]·(z/2)^(ν+2k)`, generalizando a orden `ν` complejo reutilizando `gamma()` (Bloque A ya cerrado). Orden entero negativo usa la reflexión `J_(-n)(z)=(-1)^n·J_n(z)` en vez de la serie directa (evita depender de `1/Γ(entero≤0)=0`). `besselY(Complex nu, Complex z)`: orden no entero vía la fórmula de reflexión directa `Y_ν(z)=[J_ν(z)cos(νπ)-J_(-ν)(z)]/sin(νπ)` (sin digamma); orden entero no negativo vía la serie límite estándar (Abramowitz & Stegun 9.1.11), que sí necesita `digamma()` (Bloque A) porque `sin(nπ)=0` deja la reflexión en `0/0`. Orden entero negativo para `Y` **no implementado**, fuera de alcance por decisión ya tomada en el plan — falla alto.

**Bug real encontrado durante la propia verificación de este bloque, en código preexistente NO tocado hasta ahora**: `Y_0(z)` daba `NaN` en la primera pasada de la batería. Investigado (`DebugY0.java`/`DebugY0b.java`/`DebugIsInt.java`, temporales, no conservados): `besselY` decidía "¿orden entero?" con `Complex.isInteger()` (que depende de `isPureReal()`), y `new Complex(0,0).isPureReal()` da **`false`** — `isPureReal()` (`Complex.java`) tiene `if (rePartNull()) return false;` como primera guarda, así que el propio CERO (donde `rePartNull()` es cierto) queda excluido de "ser puramente real", en vez de incluido. Efecto en cadena: `isInteger()` decía que `nu=0` NO es entero, así que `besselY(0,z)` tomaba la rama de reflexión no-entera, con `sin(0·π)=0` en el denominador → `0/0=NaN`. **Confirmado que es un bug preexistente y genuino de `Complex.isPureReal()`/`isInteger()`, no de este bloque** — afecta a cualquier llamador que evalúe esos predicados exactamente en cero (con onda expansiva mucho más allá de Bessel: `isIntegerPositiveZero()`/`isIntegerNegativeZero()` también dependen de `isInteger()`). **Siguiendo el patrón acordado de análisis-antes-de-arreglar, NO se ha tocado `Complex.isPureReal()`** (fuera de alcance de "nuevos instrumentos matemáticos", blast radius amplio, decisión que corresponde al usuario) — en su lugar, `besselY` usa un predicado local propio `isIntegerOrder(Complex nu)` (comparación directa `imp()==0 && rep()==Math.rint(rep())`, sin pasar por `isPureReal()`), documentado en su propio `@apiNote` con el hallazgo completo. **Este bug queda reportado aquí para que el usuario decida si abre una investigación dedicada de `Complex.isPureReal()`/`isInteger()` — no se ha hecho nada más sobre él.**

**Verificación** (`ScratchBesselAudit01.java`, conservado — **45/45 OK** tras el workaround): `J_0(0)=1`/`J_n(0)=0` (n=1..3), 3 valores tabulados conocidos, recurrencia de 3 términos `J_(n-1)+J_(n+1)==(2n/z)J_n` (3 órdenes × 3 puntos), reflexión de orden negativo `J_(-n)==(-1)^n J_n`, forma cerrada de orden semientero `J_½(z)=√(2/(πz))·sin(z)` / `J_₋½(z)=√(2/(πz))·cos(z)` / sus contrapartidas `Y` (3 puntos, ejercita tanto la serie general de `J` como la rama de reflexión no-entera de `Y`), 2 valores tabulados de `Y_n` orden entero, Wronskiano `J_n·Y_n'-J_n'·Y_n==2/(πz)` (cruce independiente entre las dos familias, vía `ComplexCalculus.derivative`, 3 órdenes × 2 puntos), y la ecuación diferencial de Bessel completa `z²y''+zy'+(z²-n²)y=0` verificada con doble derivada numérica (3 órdenes × 2 puntos, `1e-2` de tolerancia — la más floja de toda la batería, esperado dado que compone dos derivadas numéricas independientes).

**Verificación de regresión**: recompilación fresca completa de `com.ipserc.arith`. `TestGamma01-04`, `TestBeta01/02`, `TestComplex01`, `ScratchDigammaAudit01/ErfAudit01/EtaAudit01/PolylogAudit01.java` (Bloques A-D): 11/11 exit=0 sin cambios. `ScratchComplexFunctionsAudit01.java`: mismos 62 OK/3 FAIL de siempre (límite residual ya documentado, no relacionado).

`Complex.VERSION`: `1.38→1.39`.

**Con esto, la hoja de ruta completa de "nuevos instrumentos matemáticos" (5 bloques: digamma/poligamma, `erf`/`erfc`, eta de Dirichlet, polilogaritmo, Bessel) queda CERRADA DEL TODO.** Único cabo suelto: el bug de `Complex.isPureReal()` en cero, reportado arriba, sin decisión tomada sobre si investigarlo aparte.

## Continuación — investigación dedicada y arreglo del bug de `isPureReal()`/`isPureImaginary()` en cero (10-11 agosto 2026, commit pendiente)

A petición explícita del usuario ("vamos a investigar el bug de isPureReal"), retomado el hallazgo del Bloque E.

**Causa raíz confirmada**: `isPureReal()` tenía `if (rePartNull()) return false;` como primera guarda — el propio CERO (donde `rePartNull()` es cierto) quedaba excluido de "ser puramente real", al revés de la convención matemática estándar (0 es trivialmente real, y por la misma extensión, también puramente imaginario a la vez — es el único valor que ambos predicados deberían aceptar). `isPureImaginary()` tenía la guarda simétrica (`if (imPartNull()) return false;`), mismo problema.

**Inventario completo de llamadores en `com.ipserc.arith`** (grep dirigido antes de decidir el arreglo, ningún test en `TestComplex/` ejercita estos predicados directamente — cero riesgo de tests codificando el comportamiento roto como "esperado"):
1. `ComplexFunctions.gamma_zones/gamma_integral/gamma_weiertrass/gamma_euler` — guarda `z.isIntegerNegativeZero()` para detectar el polo de gamma en enteros no positivos. **Confirmado roto en vivo antes del arreglo**: `gamma_zones(0)`/`gamma_integral(0)`/`gamma_weiertrass(0)`/`gamma_euler(0)` daban `-Infinity` (signo equivocado del polo; el correcto es `+Infinity`, verificado tras el arreglo). **Nota importante, NO arreglada aquí**: `Complex.gamma(0)` (el `gamma()` por defecto, vía `gamma_fast`/Lanczos) NO pasa por esta guarda en absoluto y sigue dando `-Infinity` — bug preexistente DISTINTO, en el propio manejo del polo de Lanczos, sin relación con `isPureReal()`.
2. `MatrixComplexUnary.isHermitian()/isAntiHermitian()` — exige que la diagonal sea pura real/pura imaginaria respectivamente. **Confirmado roto en vivo con una matriz Hermitiana/anti-Hermitiana construida a mano con un cero exacto en la diagonal**: ambas daban `false` en vez de `true`. Efecto en cadena: `isPostiveDefinite()`/`isPostiveSemiDefinite()`/`isNegtiveDefinite()`/`isNegtiveSemiDefinite()` (que exigen `isHermitian()` primero) también mal clasificaban cualquier matriz así. **Confirmado con un caso REAL ya existente en la batería de regresión** (`TestLU02.java`, matriz antisimétrica real fija con diagonal toda cero): `isSkewHermitian()` pasó de `false` (incorrecto) a `true` (correcto) tras el arreglo — no es un caso sintético, es una matriz de test que llevaba años en el repo dando el resultado equivocado sin que nadie lo notara.
3. `ComplexFunctions.besselJ`/`gamma_zones` (`isPureReal()`/`isIntegerNegative()` en otros puntos) — confirmado SIN impacto (los usos en `gamma_zones`'s `z.mod()>3` y en `besselJ`'s `isIntegerNegative()` nunca alcanzan el caso z=0 de forma que importe, por construcción de esos checks).

**Hallazgo colateral, investigado pero NO arreglado** (fuera de alcance, otra investigación aparte): mientras se verificaba el efecto de la guarda en `MatrixComplex.power_(Complex cExpo)` (que también usa `isPureReal()` para decidir si toma el atajo `power(double)` en vez de `exp(log(M)·cExpo)`), se descubrió que `MatrixComplex.power(double 0.0)` — llamado DIRECTAMENTE, sin pasar por `power_`/`isPureReal()` en absoluto — ya devolvía la matriz **CERO** en vez de la **IDENTIDAD** para una matriz no diagonalizable de prueba (`diag(2,2,2)` con una entrada 0.3 fuera de la diagonal), confirmado ANTES de tocar `isPureReal()`. Es decir: arreglar `isPureReal()` no arregla este caso concreto (para esa matriz, `power_` seguía dando la matriz cero incluso después del arreglo, porque cae en la misma rama rota de todos modos al no ser diagonalizable). Bug real, independiente, en `power()`/`exp()`/`log()` para el caso `M^0` de una matriz no diagonalizable — reportado aquí, sin investigar más a fondo.

**Arreglo aplicado**: quitada la guarda extra de ambos métodos —
```java
public Boolean isPureReal() { return imPartNull(); }
public Boolean isPureImaginary() { return rePartNull(); }
```

**Verificación**: `ScratchIsPureRealZeroAudit01.java` (nuevo, conservado) — **19/19 OK**: cero es ahora puro real Y puro imaginario a la vez (y por tanto entero, entero-positivo-o-cero, entero-negativo-o-cero); sin regresión para valores no nulos (positivos/negativos, reales/imaginarios/mixtos); las 4 variantes de gamma dan `+Infinity` en `z=0`; `isHermitian()`/`isAntiHermitian()` correctas con diagonal cero; el caso real de `TestLU02.java` confirmado.

**Verificación de regresión, con el rigor que amerita un predicado tan fundamental**: build de referencia pre-arreglo capturado (mismo `$OUT` antes de editar) contra una batería de 37 ficheros — los 24 que tocan Hermitian/Definite (`TestEigenV01/07/21`, `TestDiag`/`TestDiag01`, `TestDiagonal01/05`, `TestLU01/02`, `TestMatrixComplex01`, `TestInvertMatrix01`, `TestTaylorSeries*`, `TestTaylorLogExp*`, `ScratchFactorizationAudit01`, etc.) más `TestGamma01-04`/`TestBeta01/02`/`TestComplex01` y los 6 `Scratch*Audit01.java` de los Bloques A-E. Exit codes idénticos (salvo un timeout puntual de `TestGamma02` confirmado como fluctuación del sistema, no relacionado, reproducido limpio al repetir). Diffs de contenido revisados fichero a fichero: la inmensa mayoría es ruido ya documentado (arte ASCII de cajas aleatorio sin semilla vía `boxTitleRandom`/`boxTextRandom`, y matrices `initMatrixRandomInt/Rec()` sin semilla fija — ambos confirmados como fuentes de ruido conocidas, no relacionadas). Filtrando específicamente las líneas de `Hermitian`/`Definite`: **una única diferencia real y correcta** (`TestLU02`, el caso ya descrito), cero regresiones (`TestLU01`, con 13 comprobaciones Hermitian/SkewHermitian sobre matrices ya conocidas, da exactamente los mismos valores antes y después). Cero excepciones nuevas en ningún fichero de la batería (las 2 únicas excepciones presentes, en `TestTaylorSeries01`/`07`, son guardas de dominio ya documentadas, idénticas antes y después).

`Complex.VERSION`: `1.39→1.40`.

**Sin punto de retomada pendiente sobre este bug** — investigado, arreglado, verificado con rigor dado su alcance. **1 hallazgo colateral nuevo, reportado sin arreglar**: `MatrixComplex.power(double 0)`/`power_(Complex 0)` puede devolver la matriz cero en vez de la identidad para matrices no diagonalizables — candidato futuro, sin decisión tomada.

## Continuación — arreglado el hallazgo colateral: `MatrixComplexFunctions.exp()` devolvía la matriz cero en vez de la identidad para `exp(0)` (11 agosto 2026, commit pendiente)

A petición del usuario ("arregla MatrixComplex.power(0) da la matriz cero en vez de la identidad para matrices no diagonalizables"), investigada la causa raíz exacta antes de tocar código.

**Causa raíz, aislada con un caso mínimo** (`m=diag(2,2,2)` con una entrada 0.3 fuera de la diagonal, no diagonalizable — confirmado con `Diagfactor.isDiagonalizable()==false`): `power(double 0.0)` cae en la última rama, `MatrixComplex.exp((this.log()).times(dExpo))`. `this.log()` da una matriz finita correcta, `.times(0.0)` la escala exactamente a la matriz CERO — hasta aquí todo bien. El bug está en `MatrixComplexFunctions.exp(MatrixComplex m)`: su primera línea tenía la guarda `if (m.isNaN() || m.isNull() || m.isInfinite()) return m;` — correcta para `NaN`/`Infinito` (no hay mejor respuesta que propagarlos), pero **incorrecta para la matriz cero**: `exp(0)` es la matriz IDENTIDAD, no la matriz cero, y la guarda devolvía `m` (=cero) sin tocar, saltándose el cálculo real por completo.

**Arreglo**: quitado `m.isNull()` de la guarda. La matriz cero es diagonal por definición (toda entrada fuera de la diagonal es cero), así que tras el arreglo cae de forma natural en el atajo `isDiagonal()` ya existente justo debajo, que calcula `Complex.exp(0)=1` para cada entrada diagonal — la identidad, sin necesitar ningún caso especial nuevo.

**Hallazgo colateral relacionado, encontrado pero NO arreglado** (mismo patrón exacto `if (isNaN() || isNull() || isInfinite()) return m;`, presente también en `logTaylor()`/`logMercator()`/`logHat()`/`logm()`): para esas 4 funciones el caso `m=0` es una singularidad genuina (`log(0)` no existe, a diferencia de `exp(0)=I`), así que devolver la matriz cero sin tocar no es "una respuesta correcta saltada en silencio" como en `exp()` — es una decisión de diseño distinta (¿fallar alto con excepción, como el resto del proyecto prefiere, o mantener el centinela actual?), fuera de alcance de lo pedido, reportada para que el usuario decida si merece su propia investigación.

**Verificación** (`ScratchMatrixExpZeroAudit01.java`, nuevo, conservado — **8/8 OK**): `exp(matriz cero explícita)==identidad` (2 tamaños), `M^0==identidad` para la matriz no diagonalizable del caso reportado (tanto vía `power(double)` como vía `power_(Complex)`), `M^0==identidad` también para una matriz singular de rango deficiente, sin regresión en `exp()` de una matriz no nula (verificado contra `Complex.exp()` de referencia) ni en la propagación de `NaN`/`Infinito` (guardas intactas).

**Verificación de regresión**: recompilación fresca completa. Batería de 39 ficheros (los mismos 37 de la investigación de `isPureReal()` más los 2 nuevos scratches) — exit codes idénticos (mismas 2 excepciones preexistentes de siempre en `TestTaylorSeries01`/`07`, con solo el número de línea desplazado en la traza por el comentario nuevo, mismo mensaje/tipo de excepción). Diffs de contenido revisados: el único cambio de conteo notable (`TestTaylorLogExp03a`, mensajes "Error in the calculation of the exponential") se confirmó como ruido — reproducido el mismo rango de variación (448-460 ocurrencias) ejecutando el build YA ARREGLADO dos veces seguidas, sin ningún cambio de código entre medias (estos tests generan matrices aleatorias sin semilla fija, patrón de ruido ya documentado).

`MatrixComplex.VERSION`: `1.71→1.72`.

**Sin punto de retomada pendiente** — el hallazgo colateral queda cerrado. Único cabo suelto: la misma decisión de diseño (fallar alto vs. centinela) para el caso `m=0` en la familia `log*()`, sin decisión tomada, no urgente (singularidad genuina, no una respuesta correcta perdida).

Ambos commits (`ab7d061`/`8893d10`) pusheados a petición del usuario. `HEAD==origin/master==8893d10` confirmado con `git fetch`.

### SESIÓN PAUSADA — Vigesimoctava sesión (11 agosto 2026), a petición del usuario ("Paramos por ahora... cuando vuelva a conectar me recuerdas por dónde seguir")

**Resumen completo de la sesión** (continuación directa de la Vigesimoséptima, misma numeración de sesión de trabajo mantenida en memoria persistente por simplicidad, aunque son 2 conversaciones distintas): cerrada del todo la hoja de ruta de 5 bloques de "nuevos instrumentos matemáticos" (digamma/poligamma, `erf`/`erfc`, eta de Dirichlet, polilogaritmo, Bessel `J`/`Y` — commits `ea2b749`..`cce116c`, ver secciones "Nuevos instrumentos matemáticos" arriba), y a continuación 2 bugs reales investigados y arreglados en cadena: `Complex.isPureReal()`/`isPureImaginary()` excluían el propio cero (commit `ab7d061`), con un hallazgo colateral —`MatrixComplexFunctions.exp()` devolvía la matriz cero en vez de la identidad para `exp(0)`— investigado y arreglado también, a petición explícita del usuario (commit `8893d10`).

**Estado del repo**: árbol limpio salvo `Claude/ClaudeRevisionComplexArith.txt` (notas personales del usuario en Eclipse, ya documentado que no hay que tocarlo) y `Claude/Commands.txt`/`.claude/` (sueltos, sin relación). `HEAD==origin/master==8893d10`, todo pusheado.

**EXACTO PUNTO DE RETOMADA**: no hay ninguno pendiente de trabajo en curso — todo lo abierto en esta sesión quedó cerrado, verificado y pusheado. Candidatos abiertos para la próxima sesión, ninguno urgente, a elección del usuario:
1. **Decisión de diseño menor, sin decidir**: la familia `logTaylor()`/`logMercator()`/`logHat()`/`logm()` en `MatrixComplexFunctions.java` comparte el mismo patrón `if (isNaN()||isNull()||isInfinite()) return m;` que tenía el bug de `exp()` — pero para estas 4 funciones `log(0)` es una singularidad genuina (no hay una "respuesta correcta" que se esté saltando, a diferencia de `exp(0)=I`), así que el arreglo no es tan directo: haría falta decidir si se prefiere fallar alto con una excepción explícita (patrón ya establecido en el proyecto, p.ej. `Jordan.checkReconstruction()`) o mantener el centinela actual (devolver la matriz cero sin más). Sin urgencia, no bloquea nada.
2. **Rol Física/Mecánica Cuántica** — reservado para el final de todo el proyecto, sigue sin empezar.
3. Cualquier otra cosa que el usuario traiga a la próxima sesión.

## Continuación — Traducción del Javadoc de toda la API a inglés + generación de la documentación HTML (11 agosto 2026, commit pendiente)

A petición del usuario ("continua con: generar la documentación de las API a partir del código fuente de Java con Javadocs. Usa el idioma inglés y corrige mi redacción. Al final generas la documentación HTML"), retomado un trabajo que ya estaba en marcha sin documentar en este fichero: al reconectar, el árbol tenía 18 ficheros de `com.ipserc.arith` modificados sin commitear (traducción de Javadoc español→inglés con bump de `VERSION`, fechados 11 agosto entre las 12:00 y las 19:00), hecho en una sesión/herramienta anterior no reflejada aquí. Confirmado con el usuario que es continuación legítima del mismo encargo, no un accidente.

**Alcance**: los 42 ficheros de `com.ipserc.arith` (la API pública del proyecto; `src/TestComplex`/`src/Examenes` quedan fuera, no son API). De esos 42, 18 ya estaban hechos al empezar esta sesión; los 24 restantes se repartieron en 6 lotes y se procesaron en paralelo con 6 forks (ficheros más grandes en su propio lote — `MatrixComplex.java`, 5037 líneas, en un lote propio). Criterio aplicado uniformemente en los 6 lotes: traducir/corregir SOLO los bloques Javadoc `/** ... */` (clase, método, campo, `@param`/`@return`/`@apiNote`); el historial `/* VERSION Release Note ... */` se queda en español (convención ya establecida); cero cambios de lógica; bump de `VERSION` con nota en español donde el fichero tiene ese campo (las clases package-private de apoyo, extraídas en reestructuraciones previas, no lo tienen — no se fuerza la convención ahí).

**Hallazgos de Javadoc incorrecto corregidos de propina** (solo texto, sin tocar comportamiento): `Jordan.factorize()` decía "D contiene los autovectores, P los autovalores", al revés de lo que hace el código; `MatrixComplexUnary.abs()` decía "hace la matriz semidefinida positiva", cuando solo aplica valor absoluto entrada a entrada; `Laplace`/`Z` (`plotDLTSync`/`plotDZTSync`) documentaban parámetros `domain`/`operator`/`logscale` que ya no existen en la firma actual; `LUfactor.java`/`SVDfactor.java` no tenían Javadoc de clase en absoluto (la cabecera de fichero en español, con rutas locales a PDFs personales del usuario, se tradujo y se convirtió en el Javadoc de clase real); `MatrixComplex.repPositiveMainDiag()` tenía una descripción autocontradictoria; `MatrixComplex` (la clase en sí) no tenía Javadoc de clase, añadido.

**Verificación**: recompilación fresca completa de `com.ipserc.arith` (42 ficheros, `-cp classes -sourcepath src`, JDK 21 real) — limpia, sin errores (solo el aviso preexistente de API deprecada en `ComplexState.java`). Escaneo automatizado del diff completo de los 40 ficheros tocados filtrando líneas añadidas que no sean comentario/blank/`VERSION =`: sin resultados sospechosos (solo texto de Javadoc, 2 comentarios de línea con typo corregido junto a código sin tocar, y un espacio en blanco eliminado). Generación de HTML con `javadoc -tag apiNote:a:"API Note:" -author -version -use -private`: 89 errores — **confirmados TODOS preexistentes**, comparando por (fichero, tipo de error) contra una generación de HTML sobre el HEAD original (antes de esta sesión y de las 18 traducciones previas): mismo recuento exacto salvo 3 diferencias, las 3 mejoras genuinas producidas por las propias traducciones (`ComplexBoxArt`/`Laplace` con menos `@param` huérfanos, `SVDfactor` sin el HTML mal formado que tenía la cabecera vieja) y 1 único error nuevo introducido (`QRfactor.java`: `{@link MatrixComplexOrtho}` no resuelve porque esa clase es package-private de otro paquete — corregido a `{@code MatrixComplexOrtho}`). Los 89 errores preexistentes (mayormente `@param name not found` por desincronización histórica firma/Javadoc, algún `reference not found`/`malformed HTML`) quedan fuera de alcance de este encargo — son una auditoría de correctud de Javadoc bastante más grande, no una traducción — reportados aquí para que el usuario decida si merece su propio bloque de trabajo.

`doc/` regenerado con `javadoc` apuntando a `src/com/ipserc/arith` (subpackages), `-cp classes` para resolver `com.ipserc.chronometer.Chronometer` (solo `.class` preexistente en `classes/`, sin fuente en el repo — dependencia externa ya conocida, no relacionada con este bloque). `doc/` está en `.gitignore`, no se commitea.

VERSION bumps de esta sesión (18 previos + 24 de estos forks, todos fechados 11 agosto 2026): `Complex` (`1.40`, sin bump adicional este bloque salvo el que ya traía), `MatrixComplex` `1.72→1.73`, `Polynom` `1.27→1.28`, `Fourier` `1.10→1.11`, `VectorComplex` `1.12→1.13`, `Schurfactor` `1.1→1.2`, `QRfactor`/`QRSchurfactor` `1.4→1.5`, `Syseqnum` `1.5→1.6`, `Jordan`/`LUfactor` `1.5→1.6`, `SVDfactor` `1.4→1.5` (más los 18 bumps ya hechos antes de esta sesión, ver diffs). Ficheros package-private sin `VERSION` propio (`MatrixComplexEquationSystems/Functions/Unary/CharPoly/Rank/Format/Plot`, `ComplexCalculus`, `PolynomFormat/Plot`, `ComplexParser`, `Laplace`, `Z`) sin bump, consistente con la convención.

**Sin punto de retomada pendiente sobre este bloque** — los 42 ficheros de la API están traducidos/corregidos, compilación limpia verificada, HTML generado en `doc/`. Commiteado (`8dc0282`).

## Continuación — bloque dedicado: limpieza de los 89 errores de Javadoc preexistentes (11 agosto 2026, commit pendiente)

A petición explícita del usuario ("bloque dedicado a limpiarlos"), tras el bloque anterior de traducción. Mismo enfoque de 5 forks en paralelo, uno por lote de ficheros, cada uno con la lista exacta de errores (fichero:línea:tipo) ya extraída de la generación de `doc/` previa.

**Causas raíz encontradas, agrupadas por tipo** (89 errores, ninguno delataba un bug de comportamiento real — todos cosméticos/de sincronización Javadoc↔firma, excepto 2 hallazgos de interés menor anotados abajo):
- **`@param name not found`** (la mayoría): nombres de parámetro desincronizados tras renombres históricos del código (proyecto autodidacta desde 2017) — `text`→`title`, `expnz`→`expz`, `numDec`→`precision`, `strMatrix`→`matrix`, parámetros de una sobrecarga distinta pegados por copy-paste en otra, y algún método sin argumentos que aún documentaba un `@param` fantasma (`eye()`, `isNormal()`, `walkInterval()`).
- **`unknown tag: separator`** (14, en `Fourier`/`Laplace`/`Z`, bloque de código duplicado entre las 3 clases): NO era un `@separator` sin escapar como se sospechaba al principio, sino literal `&lt;separator&gt;`/`Re&lt;separator&gt;Im` en la prosa, que Javadoc interpretaba como una etiqueta HTML desconocida — escapado a `&amp;lt;.../&amp;gt;...`.
- **`unknown tag: real`/`imag`/`MatrixComplex`**: mismo patrón, `&lt;real&gt;,&lt;imag&gt;` sin escapar en `Complex.toStringGNUPlot()`, y genéricos Java (`List&lt;MatrixComplex&gt;`) sin escapar en `Polynom.java` — todos envueltos en `{@code}`.
- **`reference not found`**: `{@link}` rotos por métodos renombrados en reestructuraciones ya cerradas (`MatrixComplexPlot#doPlot`→`doPlotSync`, `plot`→`plotSync`/`plotAsync`, `Complex.exact()` que ya no existe desde que se eliminó el modo EXACT/APPROXIMATED) — convertidos a `{@code}` o corregidos al nombre real.
- **`invalid use of @param`/`@return`**: un bloque Javadoc de `zeta_re()` que había quedado pegado a un campo (`ZETA_RE_BERNOULLI_2J`) en vez de al método real (que ya tenía su propio Javadoc correcto más abajo) — duplicado eliminado; y la declaración `private enum hyptrigon` que se colaba entre el Javadoc y el método real que documentaba en `MatrixComplexFunctions.java` — reordenada (única línea de código movida en todo el bloque, sin cambio de comportamiento).
- **`malformed HTML`/`bad HTML entity`**: `<`/`>`/`&` sueltos sin escapar en varias clases (`i &lt;= j`, `BOXES &amp; TITLES`, `|point|&lt;=1`).

**2 hallazgos de interés menor, corregidos solo en el texto** (no en lógica): `MatrixComplexUnary.isHessenbergLower()` tenía su Javadoc copiado literalmente de `isHessenbergUpper()` ("Upper" en vez de "Lower"), y de paso se anotó que el código exige también diagonal cero, más estricto que la definición matemática estándar de lower-Hessenberg (sin tocar el comportamiento, solo documentado el matiz).

**Verificación**: recompilación fresca completa de `com.ipserc.arith` (limpia). Regeneración completa de `doc/` con los mismos flags de siempre — **0 errores** (frente a los 89 anteriores), 100 warnings sin cambios (avisos de estilo, no errores). Escaneo del diff completo desde el commit `8dc0282` filtrando líneas añadidas que no sean comentario/blank/`VERSION =`: una única línea de código detectada, el reordenamiento ya descrito de `hyptrigon` (confirmado que es solo mover la línea, no una reescritura).

VERSION bumps de este bloque: `Complex` `1.40→1.41`, `MatrixComplex` `1.73→1.74`, `VectorComplex` `1.13→1.14`, `Polynom` `1.28→1.29`, `Fourier` `1.11→1.12`, `Jordan` `1.6→1.7`, `Schurfactor` `1.2→1.3`, `Spline` `1.1→1.2` (más los ya hechos en el bloque de traducción anterior). `Laplace`/`Z`/los ficheros package-private de apoyo no tienen `VERSION` propio, sin bump forzado.

**Sin punto de retomada pendiente** — los 89 errores están cerrados del todo, `doc/` regenerado sin errores. Commiteado (`d239f4d`), pusheado a petición del usuario.

## Continuación — hallazgo del usuario tras revisar el HTML: 20 clases/tipos sin Javadoc real (11 agosto 2026, commit pendiente)

Tras hacer push, el usuario abrió `doc/com/ipserc/arith/matrixcomplex/package-summary.html` en el navegador y reportó que `MatrixComplexFunctions.hyptrigon` salía con la descripción vacía. Investigado: el `enum hyptrigon` (movido en el bloque de limpieza de errores de Javadoc de esta sesión, para dejar de colarse entre el Javadoc de `trigonHyperbolycTaylor()` y el propio método) se quedó sin su propio bloque Javadoc al moverlo — arreglado con un Javadoc de 1 línea (commit `faca474`).

El usuario reportó a continuación que `Eigenspace` tenía el mismo problema. Investigado a fondo: `Eigenspace.java` tenía 2 bloques `/** ... */` sueltos ANTES del `package`/`import` (uno vacío, otro solo `@author ipserc`), ninguno pegado a `public class Eigenspace` — la clase no tenía Javadoc real en absoluto, solo huérfano. Arreglado a mano, consolidando en un Javadoc real de clase.

**Dado el hallazgo, se hizo un escaneo automatizado de TODAS las páginas de clase/enum generadas** (no solo `package-summary.html`, sino cada página individual — el bug de `hyptrigon` solo era visible en el "Nested Class Summary", no en el resumen de paquete) buscando ausencia de `<div class="block">` justo después de la firma de tipo. Resultado: **19 sitios más con el mismo patrón**, además de `Eigenspace` (2017-era: hábito de poner una descripción antes del `package` y un `/** @author ipserc */` vacío pegado a la clase — ninguno de los 2 llega al doclet como descripción real de la clase). Repartidos en 5 forks paralelos (mismo enfoque que los bloques anteriores):

- **Con contenido matemático sustancioso suelto antes del `package`, consolidado en el Javadoc real**: `Diagfactor.java` (diagonalización, A=P·D·P⁻¹), `Hessenbergfactor.java` (cabecera en español, un comentario `/* */` normal ni siquiera Javadoc — traducida y convertida).
- **`/** */` vacío + `@author` vacío, Javadoc nuevo escrito de cero**: `Plane.java`.
- **Sin ningún comentario de cabecera en absoluto, Javadoc nuevo escrito de cero** (leyendo la clase para describirla con precisión): `Jordan.java`, `Schurfactor.java`, `Line.java`, `Point.java`, `CombinationNoReps.java`, `Syseqnum.java`, `Fourier.java`, `Laplace.java`, `Z.java`, `VectorComplex.java`.
- **Comando de shell residual sin valor descriptivo antes del `package` (basura histórica de 2017-2018), descartado**: `Polynom.java` — `/usr/lib/jvm/java-11-openjdk-amd64/bin/java ... TestComplex.plotPolynom`.
- **`Spline.java`**: `/** @author */` suelto + `/** */` vacío pegado a `public class Spline` (que convive en el mismo fichero con `SplineComponent`, ya bien documentada) — consolidado.
- **5 tipos anidados menores sin ningún Javadoc propio** (dentro de clases que sí tienen su propio Javadoc bueno): `Complex.Representation` (enum RECTANGULAR/POLAR), `ComplexState.State` (resultó ser una `private static final class`, no un enum como se esperaba), `LUfactor.LUmethod`, `SVDfactor.SVDmethod`, `SimpleGnuplot.SimpleGnuplotException` — añadida 1 línea a cada uno.

**Verificación**: recompilación fresca completa de `com.ipserc.arith` (limpia). Regeneración completa de `doc/` — **0 errores de javadoc** (se mantiene desde el bloque anterior). Escaneo automatizado repetido sobre las 20 páginas corregidas más las ~180 restantes: **0 sitios con descripción vacía** en todo `com.ipserc.arith`. Escaneo del diff completo filtrando líneas añadidas que no sean comentario/blank/`VERSION =`: solo reordenamientos de `package`/`import` (movidos antes del bloque Javadoc consolidado, en `Diagfactor.java` y análogos), confirmado que no hay cambios de lógica en ningún fichero.

VERSION bumps de este bloque: `MatrixComplexFunctions` (package-private, sin campo VERSION propio, sin bump), `Eigenspace` `1.16→1.17`, `Diagfactor` `1.6→1.7`, `Jordan` `1.7→1.8`, `Schurfactor` `1.3→1.4`, `Polynom` `1.29→1.30`, `Spline` `1.2→1.3`, `Syseqnum` `1.6→1.7`, `Fourier` `1.12→1.13`, `VectorComplex` `1.14→1.15`, `Complex` `1.41→1.42`, `LUfactor` `1.6→1.7`, `SVDfactor` `1.5→1.6` (más bumps en `CombinationNoReps`/`Line`/`Plane`/`Point`, ver diffs exactos). `Hessenbergfactor`/`ComplexState`/`SimpleGnuplot`/`Laplace`/`Z` no tienen campo `VERSION` propio, sin bump forzado.

**Sin punto de retomada pendiente** — los 20 sitios están cerrados del todo, `doc/` regenerado sin errores ni descripciones vacías. Commiteado (`faca474` el fix de `hyptrigon`, `c380786` los otros 19) y pusheado a petición del usuario. `HEAD==origin/master==c380786` confirmado con `git fetch`.

### SESIÓN PAUSADA — Vigesimonovena sesión (11 agosto 2026), a petición del usuario ("Paramos por ahora... cuando vuelva a conectar me recuerdas por donde seguir")

**Resumen completo de la sesión** (arranca donde la Vigesimoctava la dejó, `HEAD==origin/master==8893d10`, sin punto de retomada pendiente — el usuario pidió continuar con un encargo nuevo, no relacionado con bugs matemáticos): "genera la documentación de las API a partir del código fuente de Java con Javadocs, en inglés, corrigiendo mi redacción, y al final genera la documentación HTML en `doc/`". Al reconectar se encontró el árbol con 18 ficheros ya modificados sin commitear (traducción parcial hecha en una sesión/herramienta previa no reflejada en este fichero) — confirmado con el usuario que era continuación legítima, no accidente.

Trabajo hecho, en 4 bloques encadenados, cada uno con varios forks en paralelo (patrón ya establecido: 5-6 lotes por bloque, uno por fork, verificación local con `javadoc`/`javac` sin tocar la carpeta compartida `doc/` para evitar conflictos entre forks, verificación final secuencial mía tras cada bloque):

1. **Traducción de Javadoc a inglés** (commit `8dc0282`): los 42 ficheros de `com.ipserc.arith` (18 ya hechos + 24 completados esta sesión). De propina: 6 descripciones Javadoc incorrectas corregidas (`Jordan.factorize()` D/P al revés, `MatrixComplexUnary.abs()` decía "semidefinida positiva", `Laplace`/`Z` con parámetros ya eliminados documentados, `LUfactor`/`SVDfactor` sin Javadoc de clase, `MatrixComplex.repPositiveMainDiag()` autocontradictoria).
2. **Limpieza de los 89 errores de `javadoc` preexistentes** (commit `d239f4d`, a petición explícita del usuario tras el bloque 1): `@param` desincronizados por renombres históricos, HTML/tags sin escapar interpretados como etiquetas desconocidas (`<separator>`, `<real>`, `<imag>`, `List<MatrixComplex>`), `{@link}` rotos a métodos ya renombrados/eliminados. `doc/` pasó de 89 errores a 0.
3. **Fix puntual**: `MatrixComplexFunctions.hyptrigon` sin descripción, reportado por el usuario al revisar el HTML (commit `faca474`).
4. **19 clases/tipos más con el mismo patrón** (commit `c380786`), encontrados con un escaneo automatizado de TODAS las páginas de clase generadas (no solo `package-summary.html`) tras el reporte del usuario sobre `Eigenspace`: un hábito de estilo de 2017 (descripción suelta antes del `package`, o `/** @author ipserc */` vacío pegado a la clase) que nunca llega al doclet como descripción real. `doc/` terminó con 0 errores y 0 descripciones vacías en las ~200 páginas de la API.

**Lección de proceso para la próxima vez que se toque Javadoc en este proyecto**: los errores de `javadoc` (que SÍ salen por consola) no cubren todo — una clase sin descripción real NO es un error, es simplemente una página vacía, silenciosa. El único método fiable para detectarlo es escanear el HTML generado buscando ausencia de `<div class="block">` justo después de `<div class="type-signature">` en cada página de clase/enum/excepción (no solo en `package-summary.html`, que es donde el usuario lo vio la primera vez pero no cubre "Nested Class Summary" de forma completa). Guardar este patrón de escaneo si se vuelve a auditar Javadoc en el futuro.

**Estado del repo**: árbol limpio salvo `Claude/ClaudeRevisionComplexArith.txt` (notas personales del usuario en Eclipse, no tocar) y `src/TestComplex/ScratchBesselAudit01.java` (modificado, ajeno a esta sesión, sin relación con Javadoc), más `.claude/`/`Claude/Commands.txt` sueltos sin relación. `HEAD==origin/master==c380786`, todo pusheado.

**EXACTO PUNTO DE RETOMADA**: no hay ninguno pendiente de trabajo en curso — la hoja de ruta de documentación de la API (traducción + limpieza de errores + limpieza de descripciones vacías) quedó cerrada del todo, verificada y pusheada. Candidatos abiertos para la próxima sesión, ninguno urgente, a elección del usuario:
1. **Decisión de diseño menor, sin decidir, arrastrada de la Vigesimoctava sesión**: la familia `logTaylor()`/`logMercator()`/`logHat()`/`logm()` en `MatrixComplexFunctions.java` comparte el patrón `if (isNaN()||isNull()||isInfinite()) return m;` que tenía el bug (ya arreglado) de `exp()` — pero para estas 4 funciones `log(0)` es una singularidad genuina, así que haría falta decidir entre fallar alto con excepción explícita o mantener el centinela actual. Sin urgencia.
2. **Rol Física/Mecánica Cuántica** — reservado para el final de todo el proyecto, sigue sin empezar.
3. Cualquier otra cosa que el usuario traiga a la próxima sesión (p.ej. revisar visualmente el resto de `doc/` generado, ahora que está completo y limpio).

## Continuación — Trigésima sesión (11 agosto 2026): bug real en `TestTaylorLogExp03a.java` + decisión de diseño cerrada en `logTaylor`/`logMercator`/`logHat`/`logm`

A petición del usuario ("revisa TestTaylorLogExp03a, creo que la matriz de partida no se computa y salta a la siguiente"), investigado con una recompilación fresca completa y ejecución real del test (JDK 21, `C:\Program Files\Eclipse Adoptium\jdk-21.0.12.8-hotspot\bin`, no está en el `PATH` del Bash tool en este entorno — hay que anteponerlo cada sesión).

**Bug real confirmado en el propio test** (no en `MatrixComplexFunctions`): `doCalcs()` nunca llamaba a `calcLogs(aMatrix)` con la matriz de partida — solo generaba las 512 combinaciones de signo de `obtenerCombinaciones(aMatrix)` y las procesaba a ellas. La matriz original SÍ estaba entre esas 512 (la combinación con todos los bits a 1 reproduce sus valores exactos), pero es la ÚLTIMA de las 512 en procesarse, no la primera — de ahí la impresión de que "se saltaba". Además, `logTaylor()` ya fallaba alto correctamente con un mensaje explícito (`IllegalArgumentException`, serie de Taylor divergente) para esa matriz concreta, pero el `catch` de `calcLogs()` lo disfrazaba con el texto fijo `"Error in the calculation of the exponential"` (engañoso: la excepción es del logaritmo, no de la exponencial).

**Arreglado en 2 pasos, ambos a petición explícita del usuario** (commits `0827cf6`/`dd49767`, solo en el test, sin tocar `MatrixComplexFunctions`):
1. `doCalcs()` llama a `calcLogs(aMatrix)` con la matriz de partida ANTES de generar las combinaciones — ahora se computa (o falla) explícitamente la primera.
2. El `catch` de `logTaylor()` en `calcLogs()` no imprime nada — la divergencia esperada se descarta en silencio, sin ensuciar la salida (decisión final del usuario tras iterar sobre si mostrar el mensaje real de la excepción o no mostrar nada).

**Nota de proceso sobre una discrepancia del propio tool**: en un punto intermedio, una llamada a `Edit` fue interrumpida por el usuario y el tool devolvió explícitamente "the new_string was NOT written to the file" — pero al revisar el fichero más tarde, el cambio SÍ estaba aplicado en disco. Detectado únicamente porque se verificó con `git diff` antes de seguir editando, no por confiar en el mensaje del tool. Reportado con transparencia al usuario, que decidió mantener el cambio. **Lección para el futuro**: tras cualquier interrupción/rechazo de una edición, no asumir que el fichero quedó como estaba — comprobar con `git diff`/lectura antes de continuar, especialmente si se va a hacer una edición relacionada justo después.

**Decisión de diseño arrastrada desde la Vigesimoctava sesión, cerrada esta sesión** (a petición del usuario, "Sí, hazlo" tras mi recomendación): `logTaylor()`/`logMercator()`/`logHat()`/`logm()` en `MatrixComplexFunctions.java` compartían la guarda `if (isNaN()||isNull()||isInfinite()) return m;`, heredada del mismo patrón que tenía el bug (ya arreglado) de `exp()`. Para `exp()`, devolver `m` sin tocar en `m=0` era el bug (`exp(0)=I`, no la matriz cero). Para estas 4 funciones, `log(0)` es una singularidad genuina — no hay una "respuesta correcta" que se esté saltando — así que devolver la matriz cero en silencio no es un centinela válido, es una decisión de diseño incoherente con el resto de esas mismas funciones (que ya fallan alto con `IllegalArgumentException` explícito para la divergencia de sus propias series). **Arreglo** (commit `5d79b9d`): quitado `isNull()` de la guarda en las 4 funciones, sustituido por `throw new IllegalArgumentException(...)` explícito con el mismo estilo de mensaje que las excepciones de divergencia ya existentes en esas funciones. `isNaN()`/`isInfinite()` se siguen propagando igual (no hay mejor respuesta ahí).

**Verificación**: `ScratchLogZeroAudit01.java` (nuevo, conservado, **6/6 OK**): las 4 funciones fallan alto para la matriz cero; `isNaN()`/`isInfinite()` se siguen propagando sin excepción. Recompilación fresca completa de `com.ipserc.arith` (limpia). Batería de regresión de 11 ficheros (`TestTaylorLogExp01-06`, `TestTaylorSeries01/07`, `ScratchMatrixExpZeroAudit01`) comparada contra un build de referencia del commit anterior (`git worktree add --detach` sobre `dd49767`, limpiado al terminar): mismos exit codes en los 11 (las 2 excepciones preexistentes de siempre en `TestTaylorSeries01/07`, sin relación), cero diferencias de excepciones relacionadas con `log(0)` en ningún fichero (las matrices aleatorias sin semilla fija nunca tocan el caso exacto cero, esperado).

`MatrixComplex.VERSION`: `1.74→1.75`.

**Lección de proceso de entorno, para toda sesión futura**: `javac`/`java` no están en el `PATH` del Bash tool por defecto en esta máquina — hay que anteponer `export PATH="$PATH:/c/Program Files/Eclipse Adoptium/jdk-21.0.12.8-hotspot/bin"` (o usar el mismo bloque vía PowerShell con `Get-Command`) antes de cualquier `javac`/`java`. Al preparar un directorio scratch de classpath con la dependencia externa `com.ipserc.chronometer.Chronometer` (solo `.class`, sin fuente en el repo), copiar con `mkdir -p <scratch>/com/ipserc/chronometer && cp classes/com/ipserc/chronometer/*.class <scratch>/com/ipserc/chronometer/` — un `cp -r classes/com/ipserc/chronometer <scratch>/com/` cuando `<scratch>/com/ipserc` ya existe anida mal (crea `<scratch>/com/chronometer` en vez de `<scratch>/com/ipserc/chronometer`), dando `package does not exist` al compilar.

**Sin punto de retomada pendiente** — ambos bugs cerrados, verificados, commiteados y pusheados. Candidatos abiertos para la próxima sesión, ninguno urgente:
1. **Rol Física/Mecánica Cuántica** — reservado para el final del proyecto, sigue sin empezar.
2. Revisar visualmente el resto de `doc/` generado (candidato arrastrado, sigue sin hacerse).
3. Cualquier otra cosa que el usuario traiga.

## Continuación — Trigesimoprimera sesión (12 agosto 2026): limpieza de imports sin usar + plan de nombres de serie personalizados en los plots (PAUSADA por el usuario)

A petición del usuario ("revisa todo los .java y limpia de restos cómo variables o librerías no usadas"), acotado después a solo las 42 clases de `com.ipserc.arith` (sin `TestComplex`) y luego, tras una pregunta de scope, a **solo imports y variables sin usar** (dejando métodos/campos privados sin usar intactos).

**Herramienta usada, nueva para el proyecto**: en vez de heurísticas de grep, se localizó y usó `ecj` (Eclipse Compiler for Java), el mismo motor que usa Eclipse, vía su jar standalone `org.eclipse.jdt.core.compiler.batch_3.36.0...jar` (dentro de `C:\Users\josel\eclipse\plugins\`) con `-8 -warn:+unusedImport,+unusedLocal,+unusedPrivate`. Mucho más fiable que grep para esto — detecta shadowing (p.ej. un `enum` local que oculta un import del mismo nombre) y no requiere ejecutar nada. **Lección de proceso guardada para el futuro**: si hace falta repetir este tipo de auditoría, el jar del compilador standalone vive en `org.eclipse.jdt.core.compiler.batch_*.jar`, NO en `org.eclipse.jdt.core_*.jar` (ese solo tiene el compilador incremental embebido de la IDE, sin la clase `Main` batch) — y hace falta `-8` (o el nivel de código fuente real del proyecto) porque sin especificarlo `ecj` usa un nivel antiguo por defecto que da falsos errores de sintaxis en genéricos.

**33 avisos reales encontrados** en el escaneo inicial; de esos, **10 eran imports sin usar** (los únicos tocados, commit `053ed45`): `Complex.java` (`ArrayDeque`/`Deque`), `Diagfactor.java` (`Complex`), `MatrixComplex.java` (`combinatoric.*`, `factorization.Schurfactor`, `syseq.Syseq`), `Fourier.java` (`ByteOrder`), `Laplace.java` (`Fourier.e_domain`/`e_lineStyle`/`e_operator`, sombreados por sus propios `enum` internos del mismo nombre). **Dejado intacto a propósito**: los 6 `DEBUG_ON`/`METH_NAME` sin usar de `MatrixComplexRank.java` — confirmado que son el truco de aparcado `* /` ya documentado (memoria `complexarith_codigo_aparcado_convencion`), su único uso está dentro de bloques de traza deliberadamente comentados; y todos los métodos/campos privados sin usar que ecj marcó (`Jordan.VERSION` sin `version()` — hueco real en la convención, no arreglado; `Eigenspace.seed` guardado pero nunca leído en 4 constructores — posible hallazgo de diseño, no arreglado; `Complex.setComplexRandomInt(char,int)`, `ComplexFormat.chr()`, `MatrixComplexCharPoly.foundItem()` — código muerto genuino, no borrado por decisión del usuario de acotar a solo imports/variables). Recompilación fresca completa limpia (JDK 21 real) tras el cambio; batería de 4 tests consumidores 4/4 exit=0.

**Hallazgo adicional durante el cierre**: al revisar `git status` antes de commitear, `Z.java` tenía 3 campos comentados (`series`/`offset`/`isSerialized`) sin ningún registro de edición mía en la conversación — confirmado con el usuario que era una edición suya propia en Eclipse en paralelo, incluida en el mismo commit `053ed45`. **Lección de proceso**: revisar siempre `git status`/`git diff` fichero a fichero antes de un commit amplio, no asumir que el diff se corresponde 1:1 con las ediciones propias de la sesión.

`Complex.VERSION` `1.42→1.43`, `Diagfactor.VERSION` `1.7→1.8`, `MatrixComplex.VERSION` `1.75→1.76`, `Fourier.VERSION` `1.13→1.14`. `Laplace.java`/`Z.java` sin campo `VERSION` propio, sin bump forzado (consistente con la convención ya documentada). Commiteado y pusheado.

**A continuación**, a petición del usuario ("¿es posible dar nombre a las series en vez de 'Serie 1', 'Serie 2'? ¿Cómo lo implementarías?"), localizado el origen exacto: `SimpleGnuplot.buildScript()` (`src/com/ipserc/arith/plot/SimpleGnuplot.java:147`) pone `"Series " + seriesN` fijo a cada serie sin nombre. Tras la recomendación inicial, el usuario pidió planificar la implementación completa cubriendo también `Fourier`/`Laplace`/`Z` (`signal`) y `Polynom`/`PolynomPlot` — no solo `MatrixComplexPlot`. Hecho un inventario de solo lectura (1 fork) de TODA la cadena de llamadas de plotting del proyecto antes de diseñar, confirmando: qué overloads son varargs `double[][]...`/`double[][][]...` (con **27 ficheros de `TestComplex` que dependen de esas firmas exactas**, así que el plan NO toca ninguna firma existente, solo añade overloads nuevos), cuáles ya tienen su propio título (expresiones gnuplot nativas) y cuáles quedan fuera de alcance (`Laplace`/`Z` solo usan el par fijo Re/Im de `MatrixComplexPlot.plot()`, heredan la mejora gratis sin tocar su propio código).

**Plan completo diseñado y guardado, con 2 preguntas de alcance ya resueltas por el usuario** (ambas con la opción recomendada): incluir Polynom en esta misma pasada (no aplazarlo), y en `Fourier`/`Laplace`/`Z` poner solo defaults sensatos ("Real"/"Imaginary", "Fourier Series"/"Function"...) en vez de "Series N", **sin** exponer un parámetro para sobreescribirlos ahí (alcance mínimo en esa capa). Diseño en 5 capas: (1) `SimpleGnuplot.addPlot/addPlotGrid` ganan un overload con `String label`; (2) `MatrixComplexPlot` gana 2 tipos nuevos (`NamedSeries` para 2D/3D, `NamedGrid` para grid 3D) y el trío `xxxSync/xxxAsync/xxx` gemelo para cada familia (`plotSeries*`/`plotSeries3D*`/`plotGrid3D*`), con los overloads viejos convertidos en wrappers triviales de los nuevos (mismo patrón "1 método genérico + wrappers" ya establecido); (3) el par fijo Re/Im de `MatrixComplexPlot.plot()` pasa de "Series 1"/"Series 2" a "Real"/"Imaginary" por defecto, sin overload nuevo; (4) `Fourier.plotSeries/plotCompare/plotDFTsamp/plotDFTfrec` usan el nuevo overload `NamedSeries...` con labels ya evidentes por contexto; (5) `PolynomPlot`/`Polynom` (el bloque más grande, ~10 métodos públicos + 5 workers) ganan un `List<String> labels` paralelo a cada `List<...>` de puntos ya existente.

**Plan guardado en `C:\Users\josel\.claude\plans\quirky-wondering-yao.md`** — completo, con las 2 preguntas de alcance ya resueltas, secciones de diseño por capa y de verificación (recompilación + `ecj` + scratch nuevo que inspeccione el script de `SimpleGnuplot.buildScript()` por texto + batería de regresión de los 27 ficheros identificados + bump de VERSION en `MatrixComplex`/`Fourier`/`Polynom`). **`ExitPlanMode` fue rechazado por el usuario, que pidió parar la sesión antes de aprobar el plan** — no se ha escrito ni una línea de código de esta parte todavía, es puramente el plan.

**EXACTO PUNTO DE RETOMADA**: revisar el plan guardado (`quirky-wondering-yao.md`) con el usuario y, si lo aprueba, implementarlo capa por capa tal como está diseñado (empezar por `SimpleGnuplot`, verificar, seguir hacia arriba). Candidatos de fondo sin urgencia, sin cambios: Rol Física/Mecánica Cuántica al final del proyecto; revisar visualmente el resto de `doc/`.

## Continuación — Trigesimosegunda sesión (12 agosto 2026): plan de nombres de serie personalizados revisado y APROBADO, implementado del todo (commit `59d310b`)

A petición del usuario ("Aprobado tal cual, empieza a implementar"), tras un repaso conjunto del diseño guardado (`quirky-wondering-yao.md`), se implementaron las 5 capas exactamente como estaban diseñadas, sin desviaciones: (1) `SimpleGnuplot.addPlot/addPlotGrid` ganan un overload con `String label` (internamente, `plotTerms` pasa de `List<Object>` de datos crudos a envolver cada bloque en una clase privada `Term{data,label}`); (2) `MatrixComplexPlot` gana `NamedSeries`/`NamedGrid` y el trío `xxxSync/xxxAsync/xxx` gemelo en `plotSeries`/`plotSeries3D`/`plotGrid3D`, con los overloads `double[][]...`/`double[][][]...` viejos convertidos en wrappers de una línea; el par fijo Re/Im de `plot()` pasa a "Real"/"Imaginary" por defecto; (3) `Fourier.plotSeries/plotCompare/plotDFTsamp/plotDFTfrec` usan el nuevo overload con labels evidentes por contexto ("Real"/"Imaginary", "Fourier Series"/"Function", "Modulus"/"Phase" según `e_operator`); (4) `Laplace`/`Z` sin tocar, heredan la mejora; (5) `PolynomPlot`/`Polynom` ganan el `List<String> labels` paralelo en `plot(List,...)` y en los 4 hermanos `plotRe/Im/Mod/Pha(List<MatrixComplex>,...)`, con el par público `plotXxxSync/Async(...,labels,title)` añadido junto a cada uno de los ~10 métodos existentes en `Polynom.java`. Ninguna firma preexistente tocada en ningún punto (confirmado con la batería de los 27+ ficheros de `TestComplex` que dependían de las firmas varargs viejas).

**Lección de proceso nueva, guardada para el futuro**: al escribir la nota de `VERSION` de `MatrixComplex.java`, un primer intento con el texto `"plotSeries*/plotSeries3D*/plotGrid3D*"` rompió la compilación entera del fichero (cientos de errores en cascada) porque la secuencia `*/` dentro de un comentario de bloque `/* ... */` lo cierra en ese punto, dejando el resto del bloque como código Java real. Detectado inmediatamente al recompilar (no llegó a commitearse) y corregido reescribiendo la nota sin esa secuencia. A vigilar en cualquier nota de `VERSION` futura que mencione nombres de método con `*` (varargs, wildcards) seguidos de una `/`.

**Verificación nueva de este proyecto**: para comprobar por texto el `title '...'` que cada capa pone en el script real que recibiría gnuplot, sin abrir ninguna ventana ni bloquear el proceso, se usó una técnica nueva: reflexión sobre el campo privado `SimpleGnuplot.cachedExe` (cacheado tras la primera resolución) para redirigirlo a un `.bat` señuelo (`findstr "^"` con ruta absoluta a `C:\Windows\System32\findstr.exe` — con solo `findstr` a secas falla porque el `PATH` heredado del Bash tool no incluye `System32`) que copia el stdin (el script generado) a un fichero fijo y sale inmediatamente; con eso, hasta las llamadas `xxxSync` (que normalmente esperan a que la ventana persistente se cierre) vuelven al instante. `ScratchNamedSeriesAudit01.java` (nuevo, conservado) verifica así las 5 capas de punta a punta, **19/19 OK**. La misma técnica, envuelta en un lanzador reflexivo (`FakeGnuplotRunner`, fuera del repo), permitió correr la batería de regresión completa (33 ficheros de `TestComplex`/`signal`/`polynom` con llamadas de plot) contra un build de referencia del commit anterior (`git worktree --detach` sobre `f73800a`) sin abrir ventanas: **mismos exit codes en los 33** (las únicas diferencias de texto en `TestPolynom01`/`TestZeta05` son el "box-art" aleatorio ya documentado, y en `TestLaplace01` el timestamp de "Computing Time" — ruido conocido, no regresiones). Recompilación fresca completa de `com.ipserc.arith` limpia (JDK 21 real) y `ecj` sin avisos nuevos en ningún fichero tocado.

`MatrixComplex.VERSION` `1.76→1.77`, `Fourier.VERSION` `1.14→1.15`, `Polynom.VERSION` `1.30→1.31`. `SimpleGnuplot`/`MatrixComplexPlot`/`PolynomPlot`/`Laplace`/`Z` sin campo `VERSION` propio, sin bump forzado (consistente con la convención documentada). Commiteado (`59d310b`) — pendiente de decidir con el usuario si se pushea.

**Nota de sesión**: al llegar, había cambios sin commitear en el árbol de trabajo ajenos a este plan (`src/TestComplex/ScratchBesselAudit01.java` — un punto extra `{ln(2), √3}` añadido por el usuario en varias baterías de puntos de prueba de Bessel, confirmado como edición propia del usuario en paralelo; `Claude/ClaudeRevisionComplexArith.txt` con +6666 líneas, sin relación aparente con código) — dejados fuera del commit de esta sesión a propósito (staged selectivo por fichero), sin tocar.

**Sin punto de retomada pendiente** de este plan — las 5 capas implementadas, verificadas y commiteadas. Candidatos abiertos para la próxima sesión, ninguno urgente: (1) Rol Física/Mecánica Cuántica, reservado para el final del proyecto; (2) revisar visualmente el resto de `doc/` generado; (3) decidir si pushear el commit `59d310b`; (4) los 2 ficheros con cambios sin commitear ajenos a este plan, mencionados arriba.

### SESIÓN PAUSADA — Trigesimosegunda sesión (12 agosto 2026), a petición del usuario ("Paramos por ahora... cuando vuelva a conectar me recuerdas por donde seguir")

Los 2 ficheros ajenos al plan (`Claude/ClaudeRevisionComplexArith.txt`, `src/TestComplex/ScratchBesselAudit01.java`) también commiteados a petición del usuario (commit `eb66e9b`) — todo el trabajo de la sesión pusheado a `origin/master` (`eb66e9b`), árbol de trabajo limpio salvo `.claude/` y `Claude/Commands.txt` (sin tocar, presencia sin explicar todavía, ver nota abajo).

**Estado del repo al pausar**: `master` == `origin/master` == `eb66e9b`. Nada pendiente de commitear del trabajo de esta sesión.

**Sin punto de retomada pendiente** — el plan de nombres de serie personalizados (`quirky-wondering-yao.md`) está implementado, verificado y pusheado del todo. Candidatos abiertos para la próxima sesión, ninguno urgente:
1. **Rol Física/Mecánica Cuántica** — reservado para el final del proyecto, sigue sin empezar.
2. Revisar visualmente el resto de `doc/` generado (candidato arrastrado varias sesiones, sigue sin hacerse).
3. `.claude/` y `Claude/Commands.txt` — aparecieron como `??` (sin trackear) en esta sesión sin que se investigara qué son ni de dónde vienen; a preguntar/revisar la próxima vez antes de decidir si se trackean, se ignoran (`.gitignore`) o se eliminan.
4. Cualquier otra cosa que el usuario traiga.

## Continuación — Trigesimotercera sesión (12 agosto 2026): rutas de Linux hardcoded en TestComplex hechas portables a Windows (commit `92dd738`)

A petición del usuario ("revisa los test java para que las rutas de linux funcionen en windows"), escaneado `src/TestComplex` y `src/com/ipserc/arith` en busca de rutas absolutas de Linux (`/home/`, `/usr/`, `/tmp/`, etc.). Resultado dividido en 2 grupos:

- **Grupo A, cosmético, no tocado**: cabeceras de comentario `/* java -classpath /home/ipserc/... */` en ~35 ficheros (residuo de 2017-2018, nunca se ejecutan), la lista de rutas típicas de gnuplot en Linux en `SimpleGnuplot.java` (fallback de búsqueda correcto, ya convive con la detección de Windows), y referencias a PDFs personales en el Javadoc de `SVDfactor.java`.
- **Grupo B, código real que rompía en Windows**: `plotFunc09.java`, `TestFilter03/04/05/06.java`, `TestFourier01.java`, `TestLaplace01.java` — rutas absolutas Linux usadas de verdad en `File`/`Fourier`/`Laplace` para guardar/leer muestras y DFTs.

**Hallazgo antes de tocar nada**: `TestFourier01.saveData()` (líneas 236-247) ya tenía un precedente parcial no documentado en este fichero — `user.home` + `Paths.get("ipserc","saco",...)` + `mkdirs()` — pero solo aplicado ahí, y solo a las escrituras, no a las lecturas del propio fichero ni al resto de tests. Se adoptó ese mismo esquema (en vez del `java.io.tmpdir` propuesto inicialmente) para ser consistente con lo que ya existía.

**Arreglo aplicado**: nuevo helper `TestScratchPaths.java` (package `TestComplex`, conservado) con `static String path(String... relativeParts)`, que resuelve a `<user.home>/ipserc/saco/...` en cualquier SO y crea los directorios que falten. Aplicado en `TestFilter03/05/06.java` (ciclo autocontenido guardar→leer dentro del propio test, incluido un bloque de `TestFilter05.java` que parecía comentado pero no lo estaba — `/**/` es un comentario vacío, no abre nada, el código de después es real), `TestFourier01.java` (refactorizado `saveData()` para usar el helper, arregladas las 2 lecturas sueltas de `TestSDFT`/`TestIDFT`, quitados los imports `Paths`/`File` que quedaron sin uso) y `TestLaplace01.java` (2 lecturas).

**2 casos distintos, tratados aparte** (decisión explícita del usuario tras presentarle la disyuntiva): `TestFilter04.java` lee datos de `/home/ipserc/saco/fourier_20201023_2012/` y `.../2013/`, carpetas con ficheros que solo existían en la máquina Linux original del usuario, nunca generados por el propio test ni presentes en el repo — arreglar solo la ruta no lo hace ejecutable. `plotFunc09.java` tiene el mismo problema (lee un fichero generado por un script Python externo). En ambos casos: rutas migradas al mismo esquema `TestScratchPaths.path(...)` (por consistencia) + comentario explícito documentando que el test sigue necesitando que esos datos se copien a mano antes de poder ejecutarse — **marcados, no arreglados de fondo**, tal como decidió el usuario.

**Verificación**: recompilación fresca completa de los 8 ficheros tocados/creados (JDK 21 real, `-sourcepath src -cp classes`) — limpia (solo el aviso preexistente de `ComplexState.java`). `ScratchPathCheck.java` (nuevo, conservado) confirma en vivo que `TestScratchPaths.path(...)` resuelve a `C:\Users\josel\ipserc\saco\...` en Windows y crea el directorio padre. Durante la verificación en Eclipse, el usuario topó de nuevo con el patrón ya documentado de build desincronizado (`Unresolved compilation problem: TestScratchPaths cannot be resolved` — el `.class` nuevo aún no existía en el `bin/` de Eclipse); resuelto con Refresh+Clean, confirmado por el usuario que tras eso todo funciona.

Sin bump de `VERSION` — ninguna de las clases tocadas tiene ese campo (son todas de `TestComplex`, fuera de la convención de la API). Commiteado (`92dd738`) dejando fuera a propósito `Claude/ClaudeRevisionComplexArith.txt` y `src/TestComplex/ScratchErfAudit01.java` (cambios ajenos a este bloque, del usuario en paralelo en Eclipse).

**Sin punto de retomada pendiente** de este bloque — verificado en vivo por el usuario, commiteado y pusheado a petición. Candidatos abiertos para la próxima sesión, ninguno urgente:
1. **Rol Física/Mecánica Cuántica** — reservado para el final del proyecto, sigue sin empezar.
2. Revisar visualmente el resto de `doc/` generado (candidato arrastrado varias sesiones, sigue sin hacerse).
3. `.claude/` y `Claude/Commands.txt` — siguen como `??` sin trackear, sin investigar todavía qué son ni de dónde vienen.
4. `TestFilter04.java`/`plotFunc09.java` — quedaron marcados (ruta portable + comentario) pero siguen sin poder ejecutarse por falta de datos de entrada; candidato si algún día se quiere retomar (generar los datos de referencia a mano, o reescribir para autogenerarlos).
5. Cualquier otra cosa que el usuario traiga.

### SESIÓN PAUSADA — Trigesimotercera sesión (12 agosto 2026), a petición del usuario ("Paramos por ahora... cuando vuelva a conectar me recuerdas por donde seguir")

## Trigesimocuarta sesión (13 agosto 2026) — revisión visual de `doc/` confirmada correcta por el usuario, sin código tocado (PAUSADA)

Sesión breve: recuperado el contexto completo leyendo el final de este documento. El usuario confirmó ("he revisado los doc y son correctos") que la revisión visual del resto de `doc/` generado — candidato #2 arrastrado desde la Vigesimonovena sesión — queda **cerrada sin hallazgos**. Ningún fichero de código tocado esta sesión; sin commits nuevos que pushear (`HEAD==origin/master` ya coincidían al empezar). El usuario pidió parar de nuevo antes de decidir el siguiente candidato.

**Estado del repo al pausar**: `master`==`origin/master`==`92dd738` (sin cambios desde la Trigesimotercera). Sin tocar: `Claude/ClaudeRevisionComplexArith.txt`, `src/TestComplex/ScratchErfAudit01.java` (ediciones del usuario en paralelo en Eclipse, patrón habitual) y, nuevos esta vez, `src/TestComplex/TestDiag02.java`/`plotFunc08.java` (modificados, también ediciones del usuario en Eclipse ajenas a esta sesión, sin investigar) — más `.claude/`/`Claude/Commands.txt` sin trackear (candidato #3, sigue sin investigar).

**Sin punto de retomada pendiente** de trabajo en curso. Candidatos abiertos para la próxima sesión, ninguno urgente:
1. **Rol Física/Mecánica Cuántica** — reservado para el final del proyecto, sigue sin empezar.
2. `.claude/` y `Claude/Commands.txt` — siguen como `??` sin trackear, sin investigar todavía qué son ni de dónde vienen.
3. `TestFilter04.java`/`plotFunc09.java` — siguen marcados (ruta portable + comentario) pero sin poder ejecutarse por falta de datos de entrada.
4. Cualquier otra cosa que el usuario traiga.

### SESIÓN PAUSADA — Trigesimocuarta sesión (13 agosto 2026), a petición del usuario ("Paramos por ahora... Guarda todo el contexto... Cuando vuelva a conectar me recuerdas por donde seguir")

## Trigesimoquinta sesión (13 agosto 2026) — "hacer la clase plot más potente": SimpleGnuplot/MatrixComplexPlot/PolynomPlot/Polynom, guía de uso, demos completas

A petición del usuario ("vamos a mirar la clase plot, vamos a hacerla más potente"), inventario de solo lectura (1 fork) de `SimpleGnuplot.java`/`MatrixComplexPlot.java`/`PolynomPlot.java` identificó 7 huecos frente a lo que gnuplot permite: sin exportar a fichero, sin color/estilo por serie, sin `pm3d`/paleta, sin leyenda posicionable ni anotaciones, sin rangos `yrange`/`zrange` parametrizados, sin multiplot, y una duplicación estructural (`setPersist(true)` + `getPostInit().add("set terminal windows")`, repetida a mano en ~16 sitios entre `MatrixComplexPlot`/`PolynomPlot`). Diseñado con `EnterPlanMode` (plan `smooth-scribbling-toast.md`, no versionado) tras 2 preguntas de alcance resueltas por el usuario: **multiplot descartado** (obligaría a separar "construir script" de "ejecutar proceso" en `SimpleGnuplot`, cambio arquitectónico mayor e independiente) y **exportar con PNG (pngcairo) + escape hatch genérico** para otros formatos.

**Hallazgo clave del diseño**: `SimpleGnuplot.set(key,value)`/`getPostInit()` ya eran un escape hatch genérico — el hueco real no era el motor, era que las capas de dominio no exponían ninguna forma de llegar hasta ahí desde fuera (`SimpleGnuplot` es una variable local dentro de un método `static`). Por eso el diseño no añadió 10 setters tipados nuevos; añadió 2 objetos: `PlotStyle` (aspecto de una serie: color/linewidth/dashtype/pointtype/plotWith) y `CanvasOptions` (bolsa de paso genérico — rangos, leyenda, `pm3d`, anotaciones, exportar/terminal — que reutiliza el mismo patrón `set()`/`postInit()` un nivel más arriba).

**Implementado en 3 capas** (commit `236cd7b`): (1) `SimpleGnuplot` gana `PlotStyle`/`CanvasOptions` (ficheros nuevos), `setOutputFile(path)`/`setTerminal(rawSpec)`, y el bloque `persist`/`terminal windows` pasa a ser el default implícito del motor cuando el caller no configura nada — script byte-idéntico al camino por defecto anterior, verificado. (2) `MatrixComplexPlot` pierde los 5 bloques duplicados; sus 4 "generic entry point" (`plot`/`plotSeries`/`plotSeries3D`/`plotGrid3D`) ganan un overload con `CanvasOptions`, mismo patrón "método genérico + wrappers triviales" ya usado para `e_syncMode`; `NamedSeries`/`NamedGrid` ganan un campo `PlotStyle` opcional. (3) `PolynomPlot` pierde sus 11 bloques duplicados y gana el mismo patrón `CanvasOptions`; `Polynom.java` hila el mismo overload a través de sus ~19 pares `plotXxxSync`/`plotXxxAsync`.

**Verificación**: `ScratchPlotPowerAudit01.java` (nuevo, conservado, 19/19 OK) con la técnica ya establecida de redirigir `SimpleGnuplot.cachedExe` por reflexión a un `.bat` señuelo que captura el script (sin abrir ventanas). Recompilación fresca completa de `com.ipserc.arith` (44 ficheros) y de `TestComplex` (menos 2 ficheros con errores preexistentes sin relación, `matesJosete`/`Testproducts01`) limpia. `ecj` sin avisos nuevos. Batería de regresión de 63 ficheros de `TestComplex` con llamadas de plot, comparados por exit code contra un build de referencia del commit anterior (`git worktree --detach`): mismos exit codes en los 63 (la única discrepancia inicial, `TestLaplace01`, era ruido de temporización cerca del límite de 15s del harness de verificación, no una regresión). `Polynom.VERSION` `1.31→1.32`.

**Continuación 1** (a petición del usuario, "¿podría pasarse una lista de series con su configuración PlotStyle asociada en cada llamada?"): `Polynom.plotSeriesSync`/`plotSeriesAsync(List<NamedSeries>,...)` (commit `d1199e6`) — reutiliza el mismo `NamedSeries` de `MatrixComplexPlot` en vez de inventar un tipo propio. Nombrado distinto de `plotSync` (no un overload más) porque `List<NamedSeries>` y `List<double[][]>` comparten *erasure* en Java — el compilador rechaza dos métodos que solo difieran en el tipo genérico del parámetro (`name clash: ... have the same erasure`), mismo motivo por el que `MatrixComplexPlot` ya separaba `plot` de `plotSeries`. Alcance: solo llega a los métodos que reciben la lista de puntos directamente, no a `plotRe`/`plotIm`/`plotMod`/`plotPha(List<MatrixComplex>,...)` (que extraen Re/Im/módulo/fase primero) — dejado fuera a propósito, documentado como candidato de bajo riesgo. `Polynom.VERSION` `1.32→1.33`.

**Guía de uso** (a petición del usuario, "hazme un manual de uso"): `Claude/GuiaPlotting.md` (commit `8e5a607`), publicada también como Artifact (`https://claude.ai/code/artifact/35b07cc0-00b3-44c7-981d-37cae84bea47`, favicon 📈, tratamiento de manual técnico con paneles de código estilo terminal). Ampliada en 3 rondas más, todas reflejadas en ambos sitios (markdown + Artifact, mismo contenido):
1. Aclarado que `PlotStyle` no es parámetro suelto de `plotSeries`/etc. — viaja pegado a cada `NamedSeries`, mientras `CanvasOptions` sí es un único parámetro para todo el lienzo (confusión real del usuario al leer los ejemplos).
2. Nueva sección "Sync vs Async" (a raíz de la pregunta del usuario "¿para qué sirve `ASYNC`?"): explica que la única diferencia real es `if (wait) proc.waitFor();` en `SimpleGnuplot.launch()`, el motivo histórico (la librería `JavaPlot` anterior bloqueaba incondicionalmente), y 2 ejemplos reales del propio proyecto (`TestFilter01.java` — 3 gráficas seguidas sin cerrar ninguna; `TestSurfaceSinc02.java` — comparar 2 superficies lado a lado).
3. Sección 10 "Ejemplo completo" desglosando `plotFunc01FullOptions02.java` (ver abajo) en 4 bloques con código real y explicación (commit `f285050`).

**Demos completas** (a petición del usuario, "usa `plotFunc01.java` para hacerme un caso completo con todas las opciones"): `plotFunc01FullOptions.java` (commit `6c2cdb9`) reutiliza `plotFunc01.signalSin` (sin tocar ese fichero — tenía ediciones locales del usuario sin commitear) para demostrar `PlotStyle`+`CanvasOptions`+`Sync`/`Async`+exportar sobre una señal senoidal compleja. Ampliada a petición del usuario ("¿puedes hacer que use las funciones de `ComplexFunctions.java` como parámetro de `calcFunc01`?") en `plotFunc01FullOptions02.java`: `ComplexFunctions.java` es *package-private* (no se puede referenciar desde `TestComplex`), pero cada una de sus funciones tiene un delegador público en `Complex.java` con la misma firma — `Complex.sin`/`Complex.cos`/`Complex.tan`/`Complex.exp`/`Complex.log` encajan exactamente en `Function<Complex,Complex>` vía referencia a método, así que `calcFunc(String, Function<Complex,Complex>)` las recibe directamente, sin necesitar un método `signalXxx` nuevo por cada una. Añadido `doPlotComparacion(...)` — varias curvas (`sin`/`cos`/`tan`/`log`) en un solo canvas, cada una con su color vía `NamedSeries`+`PlotStyle`. El usuario editó el fichero varias veces en paralelo tras cada entrega (cambió el ángulo de `i*2*pi*freq*t` complejo a `2*pi/freq*t` real, extrajo `twoPI`, renombró `calcFunc01`→`calcFunc`, cambió `exp`→`tan` como demo principal, exportación a `Async`) — cada vez recompilado/reverificado antes de comitear (commits `4da826f`, y `a08c944` arreglando los comentarios que quedaron desincronizados con esos cambios, incluida la explicación de por qué `calcFunc("exp", Complex::exp)` ya no reproduce `signalSin` con el ángulo real).

**Lección de proceso nueva** (guardada en memoria persistente): `ecj` con `-8` da un falso `refers to the missing type <Nombre>` sobre cualquier `record` declarado en el propio fichero (Java 16+, no soportado en nivel 8) — usar el nivel de código fuente real del proyecto (`-21` con JDK 21) cuando el fichero auditado usa sintaxis moderna, confirmado con `plotFunc01FullOptions02.java`.

**Estado del repo al pushear**: todos los commits de esta sesión (`236cd7b`, `d1199e6`, `8e5a607`, `6c2cdb9`, `4da826f`, `a08c944`, `f285050`) pusheados a petición del usuario. `HEAD==origin/master==f285050` confirmado con `git fetch`. Sin tocar (ediciones del usuario en paralelo en Eclipse, patrón habitual): `Claude/ClaudeRevisionComplexArith.txt`, `src/TestComplex/ScratchErfAudit01.java`/`TestDiag02.java`/`plotFunc01.java`/`plotFunc08.java`; `.claude/`/`Claude/Commands.txt` siguen sin trackear, sin investigar.

**Sin punto de retomada pendiente** de este bloque. Candidatos abiertos para la próxima sesión, ninguno urgente:
1. **Multiplot/subplots** — descartado explícitamente de esta pasada, candidato para una pasada aparte si se quiere retomar.
2. **`PlotStyle` en `plotRe`/`plotIm`/`plotMod`/`plotPha(List<MatrixComplex>,...)`** — dejado fuera a propósito (extraen los datos de `MatrixComplex` en vez de recibirlos ya construidos), mismo patrón mecánico si hace falta.
3. ~~**Rol Física/Mecánica Cuántica** — reservado para el final del proyecto, sigue sin empezar.~~ → **Adelantado y arrancado en la misma sesión**, ver la continuación justo abajo.
4. `.claude/` y `Claude/Commands.txt` — siguen como `??` sin trackear, sin investigar todavía qué son ni de dónde vienen.
5. `TestFilter04.java`/`plotFunc09.java` — siguen marcados (ruta portable + comentario) pero sin poder ejecutarse por falta de datos de entrada.
6. Cualquier otra cosa que el usuario traiga.

## Continuación de la Trigesimoquinta sesión (13 agosto 2026) — Rol Física/Mecánica Cuántica adelantado: primer ejercicio, entrelazamiento + test de Bell (`com.ipserc.arith.quantum`, commit `e2bd1b3`)

A petición explícita del usuario ("Quiero empezar con el enfoque en mecánica cuántica... programar el concepto de entrelazamiento para ejecutar un experimento basado en el teorema de Bell"), el Rol 5 (Doctor en Física/Mecánica Cuántica) — documentado en varias sesiones anteriores como reservado para el final del proyecto — se adelanta y arranca en esta misma sesión, sin pausa entre el bloque de plotting y este.

**Decisiones de diseño, resueltas con el usuario antes de escribir código**:
1. **Ubicación**: paquete nuevo `com.ipserc.arith.quantum`, dentro de este mismo proyecto (no un proyecto Java aparte) — un estado cuántico de un qubit es un vector columna complejo, un operador de medida una matriz hermítica compleja, exactamente lo que `Complex`/`MatrixComplex` ya representan; un proyecto aparte obligaría a reimplementar ese motor de aritmética compleja sin ganar nada.
2. **Alcance del primer ejercicio**: cálculo analítico exacto primero (oráculo de referencia), simulación Monte Carlo después, verificada contra ese oráculo (ambas cosas, no solo una).
3. **Metodología de la revisión completa** (pedida explícitamente por el usuario, no solo el ejercicio): planificada como pasadas incrementales, cada una cerrando un hallazgo concreto y verificado (mismo patrón que las auditorías de los Roles 1-4 de este proyecto), con los hallazgos registrados en este documento tras cada ejercicio — este bloque es el primero de esos registros.

**Inventario de infraestructura reutilizable, hecho antes de escribir nada** (más completo de lo esperado): `MatrixComplex.kroneckerprod()` (producto tensorial de espacios de Hilbert — confirmado por lectura del código que funciona con vectores columna, no solo con matrices cuadradas pese a lo que dice su Javadoc), `.adjoint()` (bra desde ket), `.normalizeByCols()` (norma euclídea de un vector columna completo — distinto de `.normalize()`/`.normalizeByRows()`, que normalizarían cada fila de 1 elemento por separado, incorrecto para un vector de estado), y además ya existían **`commutator()`/`anticommutator()`** (`[A,B]`/`{A,B}`), **`isUnitary()`**, `trace()`/`cotrace()`, `hermitian()`/`skewHermitian()` — construidos en sesiones anteriores para álgebra lineal general, directamente reutilizables para mecánica cuántica sin tocarlos. Conclusión: el álgebra de espacios de Hilbert de dimensión finita ya estaba prácticamente completa; el hueco real era solo la capa de vocabulario físico (kets con nombre, bases de medida, regla de Born, estados de Bell), que es lo que añade este ejercicio.

**Implementado**: `Qubits.java` (kets `|0⟩`/`|1⟩`, matrices de Pauli + identidad, el estado de Bell `|Φ+⟩`, y `spinOperator(theta)=cos(theta)*Z+sin(theta)*X`, el operador de medida de espín estándar de los tests de Bell, autovalores `±1`). `BellTest.java`: `correlation()` (exacto, `⟨state|A⊗B|state⟩` vía álgebra matricial, falla alto con `IllegalStateException` si el resultado sale complejo — un observable físico real debería dar siempre un valor real), `chsh()` (`S=E(a,b)-E(a,b')+E(a',b)+E(a',b')`), `simulateCorrelation()`/`simulateChsh()` (Monte Carlo: muestreo por regla de Born sobre la autobase cerrada 2×2 de `spinOperator` — fórmula cerrada de espín-1/2, no hace falta diagonalizar con `Eigenspace`/`Jordan` para este caso concreto).

**Hallazgo real durante la verificación** (detectado precisamente por verificar contra un valor de referencia conocido, no por confiar en el cálculo): los ángulos "canónicos" del convenio de libro de texto de "ángulo de polarizador" (`0°/22.5°/45°/67.5°`, donde la correlación es `cos(2·(a-b))`) **no** maximizan CHSH con la parametrización usada aquí (`spinOperator(theta)` ya lleva el ángulo completo del operador, la mitad está en el autovector — `spinEigenket`), donde la correlación real es `E(a,b)=cos(a-b)` (derivado expandiendo `A(a)⊗B(b)` en la base de Pauli y usando `⟨Φ+|Z⊗Z|Φ+⟩=⟨Φ+|X⊗X|Φ+⟩=1`). Con esta correlación, los ángulos que maximizan CHSH están espaciados `π/4` (`0°/45°/90°/135°`), no `π/8`. Corregido en el Javadoc de `BellTest.chsh()` y en `TestBell01.java` antes de comitear. Con los ángulos correctos: `S` exacto `= 2.82842712474619` frente al límite de Tsirelson conocido `2√2 = 2.8284271247461903` — coincide hasta precisión de `double`.

**Verificación**: `TestBell01.java` (nuevo, conservado, **12/12 OK**) — `bellPhiPlus()` normalizado, `spinOperator(theta)²==I` en 5 ángulos, CHSH exacto igual al límite de Tsirelson, CHSH exacto y Monte Carlo violan la cota clásica (`S>2`) — la violación real del teorema de Bell, demostrada computacionalmente —, y el error del Monte Carlo decrece al aumentar los `trials` (2.000 → 200.000 → 2.000.000). Recompilación fresca completa de `com.ipserc.arith` limpia. `ecj -21` (no `-8` — ver la lección de la sesión anterior sobre falsos positivos con `record`, no aplica aquí pero se mantiene el nivel correcto) sin avisos nuevos salvo el patrón ya aceptado de `VERSION` sin uso programático (igual que en el resto de clases versionadas del proyecto). `Qubits.VERSION`/`BellTest.VERSION`: `1.0` (clases nuevas).

**Huecos genuinos identificados para la revisión, catalogados pero NO implementados en este ejercicio** (candidatos para las siguientes pasadas de la revisión, según la metodología del punto 3 de arriba):
1. **Matriz densidad** (`ρ=|ψ⟩⟨ψ|`) y **traza parcial** (necesaria para medir entrelazamiento de subsistemas vía entropía de von Neumann) — no existe nada parecido hoy en el proyecto.
2. **Generalización a *n* qubits** — hoy todo sería `kroneckerprod` encadenado a mano; candidato natural de continuación.
3. Diagonalización genérica del operador de medida (se usó la fórmula cerrada 2×2 en su lugar) — solo tendría sentido si se generalizara a operadores de medida arbitrarios.
4. Ruido/decoherencia, visualización (esfera de Bloch), algoritmos cuánticos de juguete (p.ej. teleportación, que combinaría medida+entrelazamiento+corrección clásica con las piezas ya construidas aquí).

**Sin punto de retomada pendiente** de este ejercicio concreto — implementado, verificado, comiteado (`e2bd1b3`, pendiente de decidir con el usuario si se pushea). El Rol 5 en sí queda abierto y en marcha (ya no "reservado para el final"): candidatos abiertos para continuar la revisión, orden sugerido no comprometido (a decidir con el usuario): (1) generalización a *n* qubits, (2) matriz densidad + traza parcial, (3) evolución temporal con un Hamiltoniano simple (`MatrixComplexFunctions.exp()` ya disponible para `U(t)=exp(-iHt)`), (4) algoritmo cuántico de juguete. Plan guardado en `C:\Users\josel\.claude\plans\smooth-scribbling-toast.md` (reemplazó el plan de plotting de esta misma sesión, ya cerrado).

`e2bd1b3` y `7927350` (cierre del registro de este bloque en este documento) pusheados a petición del usuario — `HEAD==origin/master==7927350` confirmado con `git fetch`.

### SESIÓN PAUSADA — Trigesimoquinta sesión (13 agosto 2026), a petición del usuario ("Paramos por ahora. Guarda todo el contexto... Cuando vuelva a conectar me recuerdas por donde seguir")

## Trigesimosexta sesión (13 agosto 2026) — Rol Física/Mecánica Cuántica, 2 candidatos más de la hoja de ruta: n qubits + matriz densidad/traza parcial/entropía de von Neumann (PAUSADA)

A petición del usuario ("Continuar Rol Física/Mecánica Cuántica"), retomados los 2 primeros candidatos catalogados al cierre de la Trigesimoquinta sesión, en el orden sugerido allí.

**Candidato 1 — generalización a n qubits** (commit `6f59e8a`). Tras una pregunta de alcance resuelta por el usuario ("solo la capa básica"), añadidos a `Qubits.java` (`VERSION` `1.0→1.1`): `ket(int... bits)` (construye {@code |b1...bn>} encadenando `kroneckerprod`, misma convención de bits MSB-first que ya usaba `bellPhiPlus()` a mano), `ghz(int n)` (generaliza `bellPhiPlus()` -- su caso `n=2` -- al estado GHZ máximamente entrelazado de n qubits), `operatorOnQubit(op, qubitIndex, nQubits)` (levanta un operador de 1 qubit al espacio de Hilbert completo, `I⊗...⊗op⊗...⊗I`, necesario para aplicar puertas/medidas locales a un registro de n qubits). Alcance acotado a esta capa básica, sin generalizar `BellTest.correlation()`/`chsh()` todavía (candidato aparte, dejado catalogado). Verificado con `ScratchQubitsNAudit01.java` (nuevo, conservado, 16/16 OK): `ket()` coincide con kron manual, `ghz(2)==bellPhiPlus()`, `ghz(n)` normalizado y no nulo solo en `|00..0>`/`|11..1>` para n=3/5, `operatorOnQubit` actúa localmente y deja identidad en el resto (verificado con autovalores de Z en kets de 3 qubits), validación de argumentos en los 3 métodos nuevos. `TestBell01` (12/12) sin regresión.

**Candidato 2 — matriz densidad + traza parcial + entropía de von Neumann** (commit `40ace1b`). `DensityMatrix.java` (nuevo, paralelo a `BellTest.java`): `of(state)=|psi><psi|`; `partialTrace(rho, nQubits, traceOutQubits...)` generalizado a **cualquier subconjunto** de qubits (no solo el último) -- suma sobre la subbase trazada usando el mismo convenio de bits MSB-first que `Qubits.ket()`, con helpers privados `bitsOf(value,width)`/`indexOf(bits)` para ida y vuelta entre índice lineal y bits por qubit; `vonNeumannEntropy(rho) = -sum(lambda_i*log2(lambda_i))` reutilizando el motor existente `Eigenspace.roots()` (ya cuenta cada autovalor con su multiplicidad algebraica, sin necesitar `arithmeticMultiplicity()` aparte). Sirve como testigo estándar de entrelazamiento: la entropía de un subsistema reducido de un estado global puro es 0 si es separable, mayor que 0 si está entrelazado con el resto. Verificado con `ScratchDensityMatrixAudit01.java` (nuevo, conservado, 18/18 OK) -- resultado central: el par de Bell reducido a 1 qubit da `I/2` con `S=1 bit` (el testigo de entrelazamiento funciona); además proyector puro/traza=1, `S(estado puro)=0`, `S(I/2)=1 bit`, estado producto reduce a puro, GHZ(3) reducido a 1 o 2 qubits da `S=1 bit` en ambos casos, traza parcial de todos los qubits da la traza completa `[[1]]`, validación de argumentos (dimensión, índices duplicados/fuera de rango, lista vacía). `TestBell01` (12/12) y `ScratchQubitsNAudit01` (16/16) sin regresión.

**Verificación de ambos bloques**: recompilación fresca completa de `com.ipserc.arith` (JDK 21 real, con el classpath externo `com.ipserc.chronometer.Chronometer` copiado desde `classes/` al scratch, ver lección de la Decimosexta/Trigesimotercera sesión) limpia. `ecj -21` sin avisos nuevos en ningún fichero tocado (solo el patrón ya aceptado de `VERSION` sin uso programático).

**Nota de proceso**: al llegar, `BellTest.java` ya tenía una línea en blanco añadida al principio del fichero en el árbol de trabajo, sin relación con ningún cambio de esta sesión (no se tocó ese fichero en ninguno de los 2 commits) -- dejada fuera de ambos commits a propósito, sin investigar el origen (mismo patrón habitual de ediciones ajenas en paralelo).

`Qubits.VERSION` `1.0→1.1`. `DensityMatrix.VERSION`: `1.0` (clase nueva).

**Estado del repo al pausar**: ambos commits (`6f59e8a`, `40ace1b`) pusheados a petición del usuario. `HEAD==origin/master` confirmado. Sin tocar (ediciones del usuario en paralelo en Eclipse, patrón habitual): `Claude/ClaudeRevisionComplexArith.txt`, `src/TestComplex/ScratchErfAudit01.java`/`TestDiag02.java`/`plotFunc01.java`/`plotFunc08.java`, y la línea en blanco suelta de `BellTest.java` mencionada arriba; `.claude/`/`Claude/Commands.txt` siguen sin trackear, sin investigar.

**Sin punto de retomada pendiente** de trabajo en curso. El Rol Física/Mecánica Cuántica sigue abierto y en marcha: candidatos abiertos para la próxima sesión, orden sugerido no comprometido:
1. **Evolución temporal** con un Hamiltoniano simple -- `U(t)=exp(-iHt)`, `MatrixComplexFunctions.exp()` ya disponible y conectado (`logm()`/`exp()`, ver sesiones anteriores), solo falta la capa de vocabulario físico.
2. **Algoritmo cuántico de juguete** (p.ej. teleportación -- combinaría medida+entrelazamiento+corrección clásica con las piezas ya construidas: `Qubits`/`BellTest`/`DensityMatrix`).
3. Generalizar `BellTest.correlation()`/`chsh()` a operadores en subconjuntos arbitrarios de qubits de un sistema de n -- dejado fuera a propósito en el Candidato 1 de esta sesión.
4. Diagonalización genérica del operador de medida en `BellTest` (hoy usa la fórmula cerrada 2x2 `spinEigenket`) -- solo tendría sentido si se generalizara a operadores de medida arbitrarios.
5. Ruido/decoherencia, visualización (esfera de Bloch) -- candidatos de fondo, sin urgencia.
6. Multiplot/subplots en la capa de plotting -- descartado explícitamente hace 2 sesiones, candidato aparte si se retoma.
7. `PlotStyle` en `plotRe`/`plotIm`/`plotMod`/`plotPha(List<MatrixComplex>,...)` -- dejado fuera a propósito, mismo patrón mecánico si hace falta.
8. `.claude/` y `Claude/Commands.txt` -- siguen como `??` sin trackear, sin investigar todavía qué son ni de dónde vienen.
9. `TestFilter04.java`/`plotFunc09.java` -- siguen marcados (ruta portable + comentario) pero sin poder ejecutarse por falta de datos de entrada.
10. Cualquier otra cosa que el usuario traiga.

### SESIÓN PAUSADA — Trigesimosexta sesión (13 agosto 2026), a petición del usuario ("Paramos por ahora. Guarda todo el contexto... Cuando vuelva a conectar me recuerdas por donde seguir")

**Estado del repo al pausar**: `master`==`origin/master`==`7927350`. Sin tocar (ediciones del usuario en paralelo en Eclipse, patrón habitual): `Claude/ClaudeRevisionComplexArith.txt`, `src/TestComplex/ScratchErfAudit01.java`/`TestDiag02.java`/`plotFunc01.java`/`plotFunc08.java`; `.claude/`/`Claude/Commands.txt` siguen sin trackear.

**Sin punto de retomada pendiente** de trabajo en curso — ambos bloques de la sesión (plotting más potente, Rol Física/Mecánica Cuántica adelantado) cerrados, verificados y pusheados del todo. Candidatos abiertos para la próxima sesión, ninguno urgente:
1. **Continuar la revisión del Rol Física/Mecánica Cuántica** — orden sugerido, no comprometido: generalización a *n* qubits → matriz densidad + traza parcial (entropía de von Neumann) → evolución temporal (`MatrixComplexFunctions.exp()` ya sirve) → algoritmo cuántico de juguete (p.ej. teleportación).
2. Multiplot/subplots en la capa de plotting — descartado explícitamente de la pasada de esta sesión, candidato para una pasada aparte si se quiere retomar.
3. `PlotStyle` en `plotRe`/`plotIm`/`plotMod`/`plotPha(List<MatrixComplex>,...)` — dejado fuera a propósito, mismo patrón mecánico si hace falta.
4. `.claude/` y `Claude/Commands.txt` — siguen como `??` sin trackear, sin investigar todavía qué son ni de dónde vienen.
5. `TestFilter04.java`/`plotFunc09.java` — siguen marcados (ruta portable + comentario) pero sin poder ejecutarse por falta de datos de entrada.
6. Cualquier otra cosa que el usuario traiga.

## Trigesimoséptima sesión (13 agosto 2026) — Rol Física/Mecánica Cuántica, candidato "evolución temporal" + bug real encontrado y arreglado en `Diagfactor.diagonalize()` (commits `eb8f377`/`e6eda1a`)

A petición del usuario ("Empieza con evolución temporal U(t)=exp(-i*H*t)"), retomado el primer candidato catalogado al cierre de la Trigesimosexta sesión.

**Implementado**: `TimeEvolution.java` (nuevo, paquete `com.ipserc.arith.quantum`) -- `unitary(H,t)=exp(-i*H*t)` para un Hamiltoniano hermítico (falla alto con `IllegalArgumentException` si no lo es), `evolve(state,H,t)=U(t)|state>`, y `expectationValue(state,op)` genérico -- construido directamente sobre `MatrixComplex.exp()`, ya conectado desde sesiones anteriores. De propina, `BellTest.correlation()` refactorizado para reusar `expectationValue()` en vez de duplicar el mismo cálculo `<state|op|state>` (mismo patrón DRY ya establecido en el proyecto), quitando el import `Complex` que quedó sin uso.

**Bug real encontrado durante la verificación** (no en el propio `TimeEvolution`, sino en infraestructura ya existente que usa): el primer intento de `ScratchTimeEvolutionAudit01.java` falló la comprobación de la propiedad de semigrupo `U(t1)·U(t2)=U(t1+t2)` para cualquier Hamiltoniano no diagonal. Investigado hasta la causa raíz: `Diagfactor.diagonalize()` (`src/com/ipserc/arith/factorization/Diagfactor.java`) construía `D` (autovalores) desde `eigenspace.roots()` y `P` (autovectores) desde `eigenspace.solutions()` -- ambos ordenados de forma **independiente** por `Eigenspace.eigenval()` (`roots` se ordena una vez nada más calcularse; `eigenvalues`, tras agruparlos por multiplicidad, se reordena aparte) con un comparador (`MatrixComplexCharPoly.compare()`) que solo mira la parte real. Para cualquier par de autovalores con la misma parte real -- un par complejo-conjugado, o los `±i` de un generador skew-Hermítico como `PauliX`/`PauliY` -- ese comparador los trata como empate, y el `quicksort` (no estable) puede dejarlos en orden distinto en `roots()` que en `eigenvalues()`/`solutions()`. Confirmado con `A=-i·PauliX`: `roots()=[+i,-i]` pero `eigenvalues()`/`solutions()=[-i,+i]` -- invertidos; `P·D·P⁻¹` no reconstruía `A` en absoluto (norma de la diferencia ≈2.83, no ruido numérico). Con una matriz de autovalores complejos que sí desempatan en parte real (p.ej. `1±i`) reconstruye bien -- por eso no se había visto en las auditorías anteriores del proyecto: solo se manifiesta con autovalores de igual parte real, exactamente la forma típica de los Hamiltonianos/generadores unitarios de mecánica cuántica.

**Arreglado** (commit `eb8f377`, tras presentar el hallazgo al usuario y esperar confirmación explícita, según la práctica ya establecida de analizar antes de arreglar un bug no pedido): `D` se construye ahora desde `eigenspace.eigenvalues()` (mismo orden que `solutions()`), repitiendo cada autovalor tantas veces como su multiplicidad aritmética (columna 1 de `eigenvalues()`) -- mismo avance de índice que ya usa `Eigenspace.eigenvectors3()` para rellenar `solutions()`. No se tocó `Eigenspace` ni el comparador de `quicksort`.

**Verificación**: `ScratchTimeEvolutionAudit01.java` (nuevo, conservado) -- fallaba 10/11 antes del fix de `Diagfactor` (solo la propiedad de semigrupo), **11/11 OK** después: unitariedad (`U(t)†U(t)=I`, 5 Hamiltonianos × 6 tiempos), `U(0)=I`, semigrupo `U(t1)U(t2)=U(t1+t2)`, estacionariedad exacta de autoestados de energía (`|0>`/`|1>` bajo `H=Z` recogen exactamente la fase `e^(-iEt)`), valores esperados estacionarios, la propia ecuación de Schrödinger comprobada por diferencias finitas (`i·dψ/dt≈Hψ`), rechazo de Hamiltonianos no hermíticos, y `BellTest.correlation` tras el refactor. Recompilación fresca completa de `com.ipserc.arith` (JDK 21 real) limpia. `ecj -21` sin avisos nuevos (solo el patrón ya aceptado de `VERSION` sin uso programático). Batería de regresión de **87 ficheros de `TestComplex`** que referencian `Diagfactor`/`Jordan`/`Eigenspace`/`.exp()`/`isDiagonalizable` (excluidos `matesJosete.java`/`Testproducts01.java`, ya documentados como rotos preexistentes sin relación), comparados por exit code contra un build de referencia del commit anterior (`git worktree --detach` sobre `ae50c17`, limpiado al terminar): **0 diferencias** -- los 6 fallos con exit=1 (`TestJordan01`, `TestTaylorSeries01/02/03/04/07`) son idénticos en ambos builds, ya documentados como preexistentes sin relación en sesiones anteriores. `TestBell01` (12/12), `ScratchQubitsNAudit01` (16/16) y `ScratchDensityMatrixAudit01` (18/18) sin regresión.

`Diagfactor.VERSION` `1.8→1.9`. `BellTest.VERSION` `1.0→1.1`. `TimeEvolution.VERSION`: `1.0` (clase nueva).

**Estado del repo**: ambos commits (`eb8f377` el fix de `Diagfactor`, `e6eda1a` `TimeEvolution`+refactor de `BellTest`), más `aa5623c` (registro de esta sección en este documento), pusheados a petición del usuario. `HEAD==origin/master==aa5623c` confirmado. Sin tocar (ediciones del usuario en paralelo en Eclipse, patrón habitual): `Claude/ClaudeRevisionComplexArith.txt`, `src/TestComplex/ScratchErfAudit01.java`/`TestDiag02.java`/`plotFunc01.java`/`plotFunc08.java`; `.claude/`/`Claude/Commands.txt` siguen sin trackear, sin investigar.

**Sin punto de retomada pendiente** de este bloque. El Rol Física/Mecánica Cuántica sigue abierto y en marcha: candidatos abiertos para la próxima sesión, orden sugerido no comprometido:
1. **Algoritmo cuántico de juguete** (p.ej. teleportación -- combinaría medida+entrelazamiento+corrección clásica con las piezas ya construidas: `Qubits`/`BellTest`/`DensityMatrix`/`TimeEvolution`).
2. Generalizar `BellTest.correlation()`/`chsh()` a operadores en subconjuntos arbitrarios de qubits de un sistema de n -- dejado fuera a propósito en el Candidato 1 de la Trigesimosexta sesión.
3. Diagonalización genérica del operador de medida en `BellTest` (hoy usa la fórmula cerrada 2x2 `spinEigenket`) -- solo tendría sentido si se generalizara a operadores de medida arbitrarios.
4. Ruido/decoherencia, visualización (esfera de Bloch) -- candidatos de fondo, sin urgencia.
5. Multiplot/subplots en la capa de plotting -- descartado explícitamente hace 3 sesiones, candidato aparte si se retoma.
6. `PlotStyle` en `plotRe`/`plotIm`/`plotMod`/`plotPha(List<MatrixComplex>,...)` -- dejado fuera a propósito, mismo patrón mecánico si hace falta.
7. `.claude/` y `Claude/Commands.txt` -- siguen como `??` sin trackear, sin investigar todavía qué son ni de dónde vienen.
8. `TestFilter04.java`/`plotFunc09.java` -- siguen marcados (ruta portable + comentario) pero sin poder ejecutarse por falta de datos de entrada.
9. Cualquier otra cosa que el usuario traiga.

## Continuación de la Trigesimoséptima sesión (13 agosto 2026) -- teletransportación cuántica (commit `6d9680c`)

A petición del usuario ("Empieza con teletransportación cuántica"), retomado el siguiente candidato de la hoja de ruta.

**Implementado**: `Qubits.java` (`VERSION` `1.1→1.2`) gana `hadamard()` (puerta de 1 qubit, mismo patrón que `pauliX/Y/Z`) y `controlledGate(op,control,target,nQubits)` (generaliza `operatorOnQubit()` a puertas controladas de 2 qubits -- `CNOT=controlledGate(pauliX,...)` -- control/target no necesitan ser adyacentes). `Teleportation.java` (nuevo): `circuitState(psi)` (`psi` entrelazado con un par de Bell, `CNOT` + `Hadamard` del lado de Alice, el truco estándar de expresar la medida en base de Bell como medida en base computacional tras un circuito), `probabilityOfOutcome(psi,m1,m2)`, `correctedStateForOutcome(psi,m1,m2)` y `simulate(psi,rng)` (muestreo Monte Carlo por regla de Born, mismo patrón que `BellTest.simulateCorrelation`).

**Tabla de corrección derivada analíticamente antes de escribir código** (no asumida de memoria, lección aprendida del bug de convención de ángulos de la Trigesimoquinta sesión en `BellTest.chsh()`): expandiendo `psi⊗Phi+` a través de `CNOT` y `Hadamard` en la base de Pauli, el estado sin corregir del qubit de Bob para el resultado `(m1,m2)` sale `X^m2·Z^m1·psi` salvo un factor de escala real positivo -- así que la corrección es `Z^m1` aplicado después de `X^m2`. Coincide con la convención de libro de texto (a diferencia del caso de `BellTest`, aquí no hay una parametrización de ángulo ambigua de por medio).

**Verificación**: `ScratchTeleportationAudit01.java` (nuevo, conservado, **9/9 OK**): `hadamard()` unitaria y autoinversa; `controlledGate(pauliX,...)` reproduce la tabla de verdad completa de `CNOT`; rechazo de `control==target`; `probabilityOfOutcome` sale **exactamente 0.25** para los 4 resultados, en 5 `psi` distintos (el sello distintivo de que la medida de Alice no lleva ninguna información sobre `psi`); `correctedStateForOutcome` sale **exactamente igual** a `psi` (no solo salvo fase global) para los 4 resultados × 5 `psi`; `simulate()` recupera `psi` exactamente en 1000 tiradas (5 `psi` × 200), visitando las 4 ramas de medida. Recompilación fresca completa de `com.ipserc.arith` (JDK 21 real) limpia. `ecj -21` sin avisos nuevos (import `Complex` sin usar detectado y quitado antes del commit). `TestBell01` (12/12), `ScratchQubitsNAudit01` (16/16), `ScratchDensityMatrixAudit01` (18/18) y `ScratchTimeEvolutionAudit01` (11/11) sin regresión.

`Qubits.VERSION` `1.1→1.2`. `Teleportation.VERSION`: `1.0` (clase nueva).

**Estado del repo**: commit `6d9680c` creado localmente -- pendiente de decidir con el usuario si se pushea. Sin tocar: mismos ficheros ajenos de siempre (ver arriba).

**Sin punto de retomada pendiente** de este bloque. El Rol Física/Mecánica Cuántica sigue abierto y en marcha: candidatos abiertos para la próxima sesión, orden sugerido no comprometido:
1. Generalizar `BellTest.correlation()`/`chsh()` a operadores en subconjuntos arbitrarios de qubits de un sistema de n -- dejado fuera a propósito hace 2 sesiones.
2. Diagonalización genérica del operador de medida en `BellTest` (hoy usa la fórmula cerrada 2x2 `spinEigenket`) -- solo tendría sentido si se generalizara a operadores de medida arbitrarios.
3. Ruido/decoherencia, visualización (esfera de Bloch) -- candidatos de fondo, sin urgencia.
4. Multiplot/subplots en la capa de plotting -- descartado explícitamente hace 3 sesiones, candidato aparte si se retoma.
5. `PlotStyle` en `plotRe`/`plotIm`/`plotMod`/`plotPha(List<MatrixComplex>,...)` -- dejado fuera a propósito, mismo patrón mecánico si hace falta.
6. `.claude/` y `Claude/Commands.txt` -- siguen como `??` sin trackear, sin investigar todavía qué son ni de dónde vienen.
7. `TestFilter04.java`/`plotFunc09.java` -- siguen marcados (ruta portable + comentario) pero sin poder ejecutarse por falta de datos de entrada.
8. Cualquier otra cosa que el usuario traiga.

**Nota de push**: `6d9680c`/`dcfedd7` (teletransportación cuántica + su registro en este documento) pusheados a petición del usuario.

## Continuación de la Trigesimoséptima sesión (13 agosto 2026) -- `BellTest` generalizado a n qubits (commit `ddb64bc`)

A petición del usuario ("Generaliza BellTest a n qubits"), retomado el siguiente candidato de la hoja de ruta.

**Implementado**: `correlation()`/`chsh()`/`simulateCorrelation()`/`simulateChsh()` ganan una forma general `(state, opA, qubitA, opB, qubitB, nQubits)` que mide 2 qubits arbitrarios (no necesariamente adyacentes) de un registro de n qubits, usando `Qubits.operatorOnQubit()` en vez del `kroneckerprod` fijo a 2 qubits -- el resto de qubits queda como identidad implícita. Las firmas de 2 qubits originales se mantienen intactas, convertidas en wrappers triviales de la forma general (`qubitA=0`, `qubitB=1`, `nQubits=2`) -- mismo patrón "método genérico + wrappers" ya establecido en el proyecto. `simulateCorrelation()`/`simulateChsh()` recableados internamente a proyectores de autoestado de espín (`TimeEvolution.expectationValue(state,proj)`, reusando la clase de la sesión anterior) en vez del cálculo de amplitud/kron fijo a 2 qubits -- matemáticamente idéntico para el caso n=2, pero generaliza de forma natural a proyectar sobre cualquier par marginalizando el resto.

**Verificación cruzada entre los 2 ejercicios del Rol** (punto fuerte de esta sesión): además de las comprobaciones directas (GHZ(n) da correlación Z-Z=1 entre CUALQUIER par de qubits para n=3,4,5; 2 pares de Bell independientes empaquetados en 4 qubits dan correlación 0 entre pares y 1 dentro de cada par, confirmando que la marginalización no fabrica correlación espuria), se validó `correlation()` contra un camino de cálculo completamente independiente: `Tr(rho_reducida·(opA⊗opB))` usando `DensityMatrix.partialTrace()`+`trace()` (de la sesión Trigesimosexta) sobre `GHZ(n)`, n=3,4 -- coincide exactamente, tendiendo un puente entre `BellTest` y `DensityMatrix` que ninguno de los 2 ejercicios había cruzado hasta ahora.

**Verificación**: `ScratchBellTestNQubitAudit01.java` (nuevo, conservado, **12/12 OK**). Recompilación fresca completa limpia, `ecj -21` sin avisos nuevos. `TestBell01` (12/12), `ScratchTeleportationAudit01` (9/9), `ScratchTimeEvolutionAudit01` (11/11), `ScratchQubitsNAudit01` (16/16) y `ScratchDensityMatrixAudit01` (18/18) sin regresión.

`BellTest.VERSION` `1.1→1.2`.

**Estado del repo**: commit `ddb64bc` creado localmente -- pendiente de decidir con el usuario si se pushea. Sin tocar: mismos ficheros ajenos de siempre.

**Sin punto de retomada pendiente** de este bloque. El Rol Física/Mecánica Cuántica sigue abierto y en marcha: candidatos abiertos para la próxima sesión, orden sugerido no comprometido:
1. Diagonalización genérica del operador de medida en `BellTest` (hoy usa la fórmula cerrada 2x2 `spinEigenket`) -- solo tendría sentido si se generalizara a operadores de medida arbitrarios.
2. Ruido/decoherencia, visualización (esfera de Bloch) -- candidatos de fondo, sin urgencia.
3. Multiplot/subplots en la capa de plotting -- descartado explícitamente hace 3 sesiones, candidato aparte si se retoma.
4. `PlotStyle` en `plotRe`/`plotIm`/`plotMod`/`plotPha(List<MatrixComplex>,...)` -- dejado fuera a propósito, mismo patrón mecánico si hace falta.
5. `.claude/` y `Claude/Commands.txt` -- siguen como `??` sin trackear, sin investigar todavía qué son ni de dónde vienen.
6. `TestFilter04.java`/`plotFunc09.java` -- siguen marcados (ruta portable + comentario) pero sin poder ejecutarse por falta de datos de entrada.
7. Cualquier otra cosa que el usuario traiga.

**Nota de push**: `ddb64bc`/`8294a19` (generalización de `BellTest` a n qubits + su registro en este documento) pusheados a petición del usuario.

## Continuación de la Trigesimoséptima sesión (13 agosto 2026) -- ruido/decoherencia (operadores de Kraus, commit `8fe593f`)

A petición del usuario ("Continúa con ruido/decoherencia"), retomado el siguiente candidato de la hoja de ruta.

**Implementado**: `Decoherence.java` (nuevo) -- `apply(rho,kraus,qubitIndex,nQubits)` genérico (`rho'=sum_k E_k·rho·E_k†`, cada `E_k` elevado al registro completo vía `Qubits.operatorOnQubit()`, el mismo patrón de elevación ya usado por `TimeEvolution`/`BellTest`), y 5 familias de canales de 1 qubit como operadores de Kraus: `bitFlip(p)`, `phaseFlip(p)`, `bitPhaseFlip(p)`, `depolarizing(p)` (forma estándar de Nielsen&Chuang, `p=1` da exactamente `I/2`) y `amplitudeDamping(gamma)` (relajación espontánea `|1>→|0>`, único canal NO simétrico bajo `|0>↔|1>`).

**Verificación**: `ScratchDecoherenceAudit01.java` (nuevo, conservado, **10/10 OK**): completitud de Kraus (`sum E_k†E_k=I`) para las 5 familias × 6 probabilidades; `p=0`/`gamma=0` es el canal identidad; `bitFlip(1.0)=X·rho·X` exacto; `depolarizing(1.0)` da exactamente `I/2` para varios estados; `amplitudeDamping` fija `|0>` y decae `|1>→|0>` exacto en `gamma=1`; preservación de traza en todos los canales. **Dos resultados físicos más fuertes, no solo mecánicos**: decoherencia real de un par de Bell (la entropía de von Neumann del sistema COMPLETO pasa de 0 -puro- a positiva -mixto- al aplicar ruido a un solo qubit, creciendo con la intensidad del ruido); y "no-signalling" -- el estado reducido del qubit NO tocado (trazando el otro con `DensityMatrix.partialTrace()`) queda **exactamente** igual sin importar el ruido aplicado al otro qubit, en todas las probabilidades probadas -- propiedad fundamental de los canales que preservan traza (`Tr_A(E_A(rho))=Tr_A(rho)` siempre), no una aproximación, y otro puente de verificación entre `Decoherence` y `DensityMatrix`. Recompilación fresca completa limpia, `ecj -21` sin avisos nuevos. `TestBell01` (12/12), `ScratchTeleportationAudit01` (9/9), `ScratchTimeEvolutionAudit01` (11/11), `ScratchQubitsNAudit01` (16/16), `ScratchDensityMatrixAudit01` (18/18) y `ScratchBellTestNQubitAudit01` (12/12) sin regresión.

`Decoherence.VERSION`: `1.0` (clase nueva).

**Estado del repo**: commit `8fe593f` creado localmente -- pendiente de decidir con el usuario si se pushea. Sin tocar: mismos ficheros ajenos de siempre.

**Sin punto de retomada pendiente** de este bloque. El Rol Física/Mecánica Cuántica sigue abierto y en marcha: candidatos abiertos para la próxima sesión, orden sugerido no comprometido:
1. Visualización (esfera de Bloch) -- candidato de fondo, encajaría bien con `Decoherence` (mostrar el vector de Bloch encogiéndose con el ruido) y con la capa de plotting ya potente.
2. Diagonalización genérica del operador de medida en `BellTest` (hoy usa la fórmula cerrada 2x2 `spinEigenket`) -- solo tendría sentido si se generalizara a operadores de medida arbitrarios.
3. Multiplot/subplots en la capa de plotting -- descartado explícitamente hace 3 sesiones, candidato aparte si se retoma.
4. `PlotStyle` en `plotRe`/`plotIm`/`plotMod`/`plotPha(List<MatrixComplex>,...)` -- dejado fuera a propósito, mismo patrón mecánico si hace falta.
5. `.claude/` y `Claude/Commands.txt` -- siguen como `??` sin trackear, sin investigar todavía qué son ni de dónde vienen.
6. `TestFilter04.java`/`plotFunc09.java` -- siguen marcados (ruta portable + comentario) pero sin poder ejecutarse por falta de datos de entrada.
7. Cualquier otra cosa que el usuario traiga.

**Nota de push**: `8fe593f`/`05c90ba` (ruido/decoherencia + su registro en este documento) pusheados a petición del usuario.

## Continuación de la Trigesimoséptima sesión (13 agosto 2026) -- visualización de la esfera de Bloch (commit `16204d4`) -- CIERRA la hoja de ruta del Rol Física/Mecánica Cuántica catalogada al cierre de la Trigesimosexta sesión

A petición del usuario ("Continúa con la esfera de Bloch"), retomado el último candidato pendiente de la hoja de ruta.

**Implementado**: `BlochSphere.java` (nuevo) -- `vector(rho)`/`vectorOfState(psi)` (`Tr(rho·X),Tr(rho·Y),Tr(rho·Z)`, mismo patrón de fallo alto ante parte imaginaria no despreciable que `BellTest`/`TimeEvolution`), `fromVector(x,y,z)` (inversa, `rho=(I+xX+yY+zZ)/2`, rechaza vectores fuera de la bola unidad) y `plotTrajectory(title,puntos,mode)` -- esfera de referencia (wireframe paramétrico) + trayectoria superpuestas en el mismo `splot` vía `SimpleGnuplot.addPlot`/`addPlotGrid` de bajo nivel (la capa `MatrixComplexPlot` de la Trigesimoquinta sesión solo expone una familia de forma por llamada; combinar superficie+puntos en un mismo gráfico exige el motor directo), ejes a escala igual (`view equal xyz`) para que la esfera se vea redonda de verdad.

**Verificación**: `ScratchBlochSphereAudit01.java` (nuevo, conservado, **12/12 OK**): vectores de libro de texto (`|0>,|1>,|+>,|+i>`) en las posiciones correctas; todo estado puro cae EXACTAMENTE en la superficie (norma 1, 20 estados aleatorios); `fromVector(0,0,0)=I/2`; ida y vuelta exacta. **Puente con las 2 clases previas de la sesión** (patrón ya establecido en este bloque de puentes cruzados entre ejercicios): `depolarizing(p)` encoge el vector de Bloch por exactamente `(1-p)` (4 estados × 5 `p`, confirmado numéricamente, no asumido de la fórmula de libro); `amplitudeDamping(1.0)` lleva `|1>` exactamente a `|0>`, con la trayectoria completa quedándose siempre dentro de la bola unidad; la evolución temporal unitaria mantiene el vector EXACTAMENTE en la superficie en todo `t` (a diferencia de la decoherencia, la evolución unitaria nunca mezcla un estado puro). Verificación del script generado por `plotTrajectory()` sin abrir ninguna ventana (técnica de reflexión sobre `SimpleGnuplot.cachedExe` ya establecida en la Trigesimosegunda sesión). Recompilación fresca completa limpia, `ecj -21` sin avisos nuevos. `TestBell01` (12/12), `ScratchTeleportationAudit01` (9/9), `ScratchTimeEvolutionAudit01` (11/11), `ScratchQubitsNAudit01` (16/16), `ScratchDensityMatrixAudit01` (18/18), `ScratchBellTestNQubitAudit01` (12/12) y `ScratchDecoherenceAudit01` (10/10) sin regresión.

`BlochSphere.VERSION`: `1.0` (clase nueva).

**Con esto se cierra del todo la hoja de ruta del Rol Física/Mecánica Cuántica** catalogada al cierre de la Trigesimosexta sesión: los 7 candidatos (n qubits, matriz densidad + traza parcial + entropía de von Neumann, evolución temporal, teletransportación, `BellTest` generalizado a n qubits, ruido/decoherencia, esfera de Bloch) están implementados y verificados, con varios puentes de verificación cruzada entre ejercicios (`BellTest`↔`DensityMatrix`, `BlochSphere`↔`Decoherence`↔`TimeEvolution`). El paquete `com.ipserc.arith.quantum` queda con 7 clases: `Qubits`, `BellTest`, `DensityMatrix`, `TimeEvolution`, `Teleportation`, `Decoherence`, `BlochSphere`.

**Estado del repo**: commit `16204d4` pusheado a petición del usuario junto con `0a0159e` (su registro en este documento).

**Sin punto de retomada pendiente** de este bloque ni de la hoja de ruta del Rol Física/Mecánica Cuántica. Candidatos de fondo, todos SIN relación con el Rol Física, sin urgencia:
1. Ruido/decoherencia con más de un canal encadenado, teleportación con canales ruidosos, algoritmos cuánticos más grandes (Deutsch-Jozsa, Grover a pequeña escala) -- extensiones del Rol Física, ninguna catalogada explícitamente todavía, a proponer si el usuario quiere seguir en este rol.
2. Multiplot/subplots en la capa de plotting -- descartado explícitamente hace 3 sesiones, candidato aparte si se retoma.
3. `PlotStyle` en `plotRe`/`plotIm`/`plotMod`/`plotPha(List<MatrixComplex>,...)` -- dejado fuera a propósito, mismo patrón mecánico si hace falta.
4. `.claude/` y `Claude/Commands.txt` -- siguen como `??` sin trackear, sin investigar todavía qué son ni de dónde vienen.
5. `TestFilter04.java`/`plotFunc09.java` -- siguen marcados (ruta portable + comentario) pero sin poder ejecutarse por falta de datos de entrada.
6. Cualquier otra cosa que el usuario traiga.

## Continuación de la Trigesimoséptima sesión (13 agosto 2026) -- algoritmo de Deutsch-Jozsa (commit `3f9588f`)

A petición del usuario ("Empieza con Deutsch-Jozsa"), primera extensión del Rol Física/Mecánica Cuántica tras cerrar la hoja de ruta de 7 candidatos.

**Implementado**: `DeutschJozsa.java` (nuevo) -- `oracle(f,n)` construye `U_f:|x>|y>->|x>|y XOR f(x)>` como matriz de permutación `2^(n+1)x2^(n+1)` directamente de la tabla de verdad de `f` (`java.util.function.IntPredicate`, oráculo caja negra, sin simular ningún circuito para `f` en sí); `probabilityAllZero(f,n)` ejecuta el circuito completo (`H^(n+1)`, oráculo, `H^n` solo en el registro de entrada, vía `Qubits.hadamard()`/`kroneckerprod` encadenado) y devuelve la probabilidad del resultado todo-ceros; `isConstant(f,n)` da el veredicto (`true`=constante, `false`=equilibrada) con una ÚNICA consulta al oráculo, fallando alto si `f` no cumple la promesa constante-o-equilibrada.

**Verificación**: `ScratchDeutschJozsaAudit01.java` (nuevo, conservado, **8/8 OK**): `oracle(f,n)` unitario y autoinverso (4 `f` × n=1..4); tabla de verdad del oráculo exacta para cada `x`; `isConstant()` acierta en funciones constantes y equilibradas (incluidas 5 tablas de verdad equilibradas distintas generadas por fuerza bruta, no solo los 2 ejemplos de mano -- paridad y bit más significativo) hasta n=6; `probabilityAllZero()` sale **exactamente** `1.0`/`0.0` a precisión `double` completa (no solo aproximada dentro de una tolerancia), confirmando la garantía "no hay tercera posibilidad" del algoritmo; rechazo explícito de una `f` que no es ni constante ni equilibrada (viola la promesa). Recompilación fresca completa limpia, `ecj -21` sin avisos nuevos. `TestBell01` (12/12), `ScratchTeleportationAudit01` (9/9), `ScratchTimeEvolutionAudit01` (11/11), `ScratchQubitsNAudit01` (16/16), `ScratchDensityMatrixAudit01` (18/18), `ScratchBellTestNQubitAudit01` (12/12), `ScratchDecoherenceAudit01` (10/10) y `ScratchBlochSphereAudit01` (12/12) sin regresión.

`DeutschJozsa.VERSION`: `1.0` (clase nueva).

**Estado del repo**: commit `3f9588f` pusheado a petición del usuario junto con `ba6f54f` (su registro en este documento).

## Continuación de la Trigesimoséptima sesión (13 agosto 2026) -- algoritmo de Bernstein-Vazirani (commit `7ca087f`)

A petición del usuario ("Continúa con Bernstein-Vazirani"), segunda extensión del Rol Física/Mecánica Cuántica tras Deutsch-Jozsa.

**Refactor previo**: `DeutschJozsa.java` (`VERSION` `1.0→1.1`, sin cambios de comportamiento en la API pública) -- `hadamardChain()`/el cuerpo de `probabilityAllZero()` extraídos a `runCircuit()` (paquete-visible), el mismo circuito `H^(n+1)`-oráculo-`H^n` que Bernstein-Vazirani necesita, evitando duplicarlo (mismo patrón `circuitState()` ya usado por `Teleportation`).

**Implementado**: `BernsteinVazirani.java` (nuevo) -- `oracleFunction(secret,n)` construye `f(x)=(secret·x) mod 2` para un secreto oculto de n bits; `findSecret(f,n)` ejecuta `DeutschJozsa.runCircuit(f,n)` y lee qué estado base del registro de entrada tiene probabilidad 1 (marginando la ancilla) -- para `f` lineal, ese estado es EXACTAMENTE `|secret>`, recuperado con una única consulta al oráculo (frente a n consultas clásicas en el peor caso).

**Verificación**: `ScratchBernsteinVaziraniAudit01.java` (nuevo, conservado, **7/7 OK**): `findSecret()` recupera CADA secreto posible exactamente, n=1..6 (exhaustivo, no una muestra); el oráculo de secreto=0 es simultáneamente `DeutschJozsa`-constante y `BernsteinVazirani`-secreto-0 sobre el MISMO objeto función (puente de verificación cruzada entre los 2 algoritmos); el oráculo de secreto=todo-unos es `DeutschJozsa`-equilibrado; rechazo de una `f` no lineal genuina (delta en x=0). **Hallazgo real durante la verificación, no un bug**: una función CONSTANTE colapsa al MISMO resultado que secreto=0 -- el circuito no puede distinguirlas, la función constante solo aporta una fase global que no perturba la interferencia -- documentado en el propio test en vez de descartado como contraejemplo inválido (el primer intento de "rechazar constante-1 como no lineal" falló porque, de hecho, sí colapsa determinísticamente). Recompilación fresca completa limpia, `ecj -21` sin avisos nuevos. `TestBell01` (12/12), `ScratchTeleportationAudit01` (9/9), `ScratchTimeEvolutionAudit01` (11/11), `ScratchQubitsNAudit01` (16/16), `ScratchDensityMatrixAudit01` (18/18), `ScratchBellTestNQubitAudit01` (12/12), `ScratchDecoherenceAudit01` (10/10), `ScratchBlochSphereAudit01` (12/12) y `ScratchDeutschJozsaAudit01` (8/8, tras el refactor de `runCircuit()`) sin regresión.

`BernsteinVazirani.VERSION`: `1.0` (clase nueva).

**Estado del repo**: commit `7ca087f` pusheado a petición del usuario junto con `4eab0b4` (su registro en este documento).

## Continuación de la Trigesimoséptima sesión (13 agosto 2026) -- algoritmo de búsqueda de Grover a pequeña escala (commit `516dd5d`)

A petición del usuario ("Continúa con Grover a pequeña escala"), tercera extensión del Rol Física/Mecánica Cuántica tras Deutsch-Jozsa y Bernstein-Vazirani.

**Implementado**: `Grover.java` (nuevo) -- `oracle(target,n)` (volteo de fase diagonal en `|target>`), `diffusion(n)` (inversión respecto a la media, `D=2|s><s|-I` vía la identidad estándar `H^n·(2|0..0><0..0|-I)·H^n`, reusando `DeutschJozsa.hadamardChain()` paquete-visible), `initialState(n)` (superposición uniforme), `optimalIterations(n)` (`floor(pi/4·sqrt(N))`), `run()`/`search()` (aplica las iteraciones y devuelve el estado/probabilidad final).

**Verificación, con 2 hallazgos reales durante la propia auditoría** (ninguno un bug en `Grover.java`, ambos en el diseño del test): `ScratchGroverAudit01.java` (nuevo, conservado, **9/9 OK** tras corregir ambos): (1) el primer intento de un margen de seguridad "≥10× la base clásica `1/N`" en el test era matemáticamente erróneo para `N` pequeña -- `10/N` puede superar `1`, un techo imposible, dando falsos negativos (confirmado con `N=8`: probabilidad real `0.945`, muy buena, pero por debajo del techo roto `10/8=1.25`) -- sustituido por comparaciones directas sin márgenes inventados. (2) `N=2` (n=1) resultó ser una degeneración matemática genuina del ángulo de rotación: `theta=asin(1/sqrt(2))=45°`, y cualquier múltiplo impar de 45° da `sin²=0.5` exacto -- Grover no da NINGUNA ventaja para `N=2` (la suposición inicial del test, "probabilidad 1 exacta", era incorrecta y quedó atrapada por el propio test fallando). Verificado además: oráculo/difusión unitarios; superposición inicial exacta; `search()` encuentra CUALQUIER objetivo con probabilidad ≥0.5 (n=2..6, todos los objetivos) y supera la base clásica `1/64` en ≥50× en n=6; la probabilidad medida coincide EXACTAMENTE con la fórmula cerrada `sin²((2k+1)·theta)`; la sobre-rotación (la probabilidad NO crece monótonamente, cae de nuevo tras el punto óptimo) confirmada dentro de 1 periodo completo calculado analíticamente, no con un margen fijo adivinado. Recompilación fresca completa limpia, `ecj -21` sin avisos nuevos. `TestBell01` (12/12), `ScratchTeleportationAudit01` (9/9), `ScratchTimeEvolutionAudit01` (11/11), `ScratchQubitsNAudit01` (16/16), `ScratchDensityMatrixAudit01` (18/18), `ScratchBellTestNQubitAudit01` (12/12), `ScratchDecoherenceAudit01` (10/10), `ScratchBlochSphereAudit01` (12/12), `ScratchDeutschJozsaAudit01` (8/8) y `ScratchBernsteinVaziraniAudit01` (7/7) sin regresión.

**Nota de proceso de entorno**: `search()`/`run()` con `n` grande (probado hasta n=8, dim=256) son notablemente lentos en este entorno -- `MatrixComplex` no está optimizado para álgebra densa, y cada iteración de Grover multiplica matrices `2^n x 2^n` completas. Un barrido ingenuo sobre "todos los objetivos × varias iteraciones" con n=8 tardó más del timeout de 120s del Bash tool y hubo que matarlo (`TaskStop`) y acotar el alcance de la batería a n≤6 para las comprobaciones exhaustivas. A tener en cuenta si se retoma este algoritmo con `n` mayor en el futuro.

`Grover.VERSION`: `1.0` (clase nueva).

**Estado del repo**: commit `516dd5d` pusheado a petición del usuario junto con `f4550b7` (su registro en este documento).

## Continuación de la Trigesimoséptima sesión (14 agosto 2026) -- teletransportación con ruido, primera combinación cruzada `Decoherence`+`Teleportation` (commit `aac50ad`)

A petición del usuario ("Combina Decoherence con Teleportation"), primera combinación cruzada entre ejercicios del Rol Física/Mecánica Cuántica, tras cerrar los algoritmos de juguete (Deutsch-Jozsa, Bernstein-Vazirani, Grover).

**Implementado**: `NoisyTeleportation.java` (nuevo) -- aplica un canal de ruido (`Decoherence`, cualquier familia) a un qubit del registro de 3 qubits ANTES del circuito local de Alice, recasteado en el formalismo de matriz densidad (`DensityMatrix`) ya que un canal puede volver genuinamente mixto un estado que `Teleportation` solo representa como vector puro. `probabilityOfOutcome()`/`correctedDensityMatrixForOutcome()`/`fidelityForOutcome()` por rama, y `averageFidelity()` (suma ponderada por probabilidad, calculada SIN normalizar cada rama individualmente -- la normalización y el peso de probabilidad se cancelan algebraicamente, evitando dividir por una probabilidad casi nula).

**Verificación, con un puente de verificación especialmente fuerte**: `ScratchNoisyTeleportationAudit01.java` (nuevo, conservado, **8/8 OK**): canal sin efecto (`p=0`) da `averageFidelity()=1.0` EXACTO para 5 estados × 3 qubits con ruido; **con `p=0`, `correctedDensityMatrixForOutcome()` coincide EXACTAMENTE con `DensityMatrix.of()` del propio `Teleportation.correctedStateForOutcome()`** -- la maquinaria nueva de matriz densidad concuerda con la implementación de vector puro ya verificada en la Trigesimoséptima sesión, la comprobación más directa posible de que el nuevo camino de cálculo es correcto; preservación de traza con ruido real; `averageFidelity()` decrece estrictamente con más ruido `depolarizing` en el par de Bell compartido (5 estados × 5 probabilidades); ruido en el propio qubit de Alice (no solo en el recurso compartido) también degrada la fidelidad, mismo marco sin casos especiales; `amplitudeDamping` (familia de canal distinta, asimétrica) también degrada; `correctedDensityMatrixForOutcome()` siempre devuelve una matriz densidad válida (traza 1, hermítica) incluso con ruido fuerte. Recompilación fresca completa limpia, `ecj -21` sin avisos nuevos. `TestBell01` (12/12), `ScratchTeleportationAudit01` (9/9), `ScratchTimeEvolutionAudit01` (11/11), `ScratchQubitsNAudit01` (16/16), `ScratchDensityMatrixAudit01` (18/18), `ScratchBellTestNQubitAudit01` (12/12), `ScratchDecoherenceAudit01` (10/10), `ScratchBlochSphereAudit01` (12/12), `ScratchDeutschJozsaAudit01` (8/8), `ScratchBernsteinVaziraniAudit01` (7/7) y `ScratchGroverAudit01` (9/9) sin regresión.

`NoisyTeleportation.VERSION`: `1.0` (clase nueva).

**Estado del repo**: commit `aac50ad` pusheado a petición del usuario junto con `d63777c` (su registro en este documento).

## Continuación de la Trigesimoséptima sesión (14 agosto 2026) -- Deutsch-Jozsa con ruido, segunda combinación cruzada `Decoherence`+`DeutschJozsa` (commit `6de93f2`)

A petición del usuario ("Combina Decoherence con DeutschJozsa"), segunda combinación cruzada entre ejercicios del Rol Física/Mecánica Cuántica, tras `NoisyTeleportation`.

**Implementado**: `NoisyDeutschJozsa.java` (nuevo) -- aplica un canal de ruido (`Decoherence`) a un qubit del registro de n+1 qubits justo tras preparar el estado, antes de que corra ningún circuito, recasteado en el formalismo de matriz densidad (`DensityMatrix`). `probabilityAllZero(f,n,kraus,noisyQubit)` -- análogo con ruido de `DeutschJozsa.probabilityAllZero()`, leyendo directamente las entradas diagonales relevantes de la matriz densidad (que SON las probabilidades, sin necesitar proyector/traza, a diferencia de `NoisyTeleportation` que mide 2 qubits conjuntamente).

**2 hallazgos reales durante la propia verificación** (ninguno un bug, ambos llevaron a reescribir las expectativas iniciales del test, que eran incorrectas -- el primer intento asumía "el ruido siempre degrada" sin comprobarlo primero): (1) el ruido en la ANCILLA NUNCA cambia `probabilityAllZero()` para una `f` CONSTANTE (se queda EXACTAMENTE en `1.0` bajo cualquier canal, cualquier intensidad, incluso `amplitudeDamping(1.0)` que fuerza la ancilla a un estado completamente distinto) -- una `f` constante nunca entrelaza la ancilla con el registro de entrada, así que el `H^n` final siempre deshace exactamente el `H^n` inicial independientemente del estado de la ancilla; pero SÍ degrada una `f` EQUILIBRADA, con fórmula cerrada exacta para `depolarizing` (`p/2`) y `amplitudeDamping` (`gamma`). (2) el ruido en un qubit de ENTRADA es justo al revés: degrada una `f` CONSTANTE (`bitFlip` da la fórmula cerrada exacta `1-p`, ese qubit es parte de lo que se mide), pero `amplitudeDamping`/`phaseFlip` en un qubit de entrada NO tienen ningún efecto para ninguna `f`, porque los qubits de entrada arrancan EXACTAMENTE en `|0>`, el punto fijo de esos 2 canales. Documentado con detalle en el propio Javadoc de `probabilityAllZero()` como hallazgo verificado.

**Verificación**: `ScratchNoisyDeutschJozsaAudit01.java` (nuevo, conservado, **6/6 OK** tras la reescritura): no-op channel coincide exactamente con `DeutschJozsa.probabilityAllZero()`; robustez exacta ante ruido en la ancilla para `f` constante (3 canales); fórmulas cerradas exactas (`p/2`, `gamma`) para `f` equilibrada bajo ruido en la ancilla; fórmula cerrada exacta (`1-p`) para `f` constante bajo `bitFlip` en un qubit de entrada; invariancia exacta de `amplitudeDamping`/`phaseFlip` en un qubit de entrada; acotación `[0,1]` bajo ruido máximo. Recompilación fresca completa limpia, `ecj -21` sin avisos nuevos. `TestBell01` (12/12), `ScratchTeleportationAudit01` (9/9), `ScratchTimeEvolutionAudit01` (11/11), `ScratchQubitsNAudit01` (16/16), `ScratchDensityMatrixAudit01` (18/18), `ScratchBellTestNQubitAudit01` (12/12), `ScratchDecoherenceAudit01` (10/10), `ScratchBlochSphereAudit01` (12/12), `ScratchDeutschJozsaAudit01` (8/8), `ScratchBernsteinVaziraniAudit01` (7/7), `ScratchGroverAudit01` (9/9) y `ScratchNoisyTeleportationAudit01` (8/8) sin regresión.

`NoisyDeutschJozsa.VERSION`: `1.0` (clase nueva).

**Estado del repo**: commit `6de93f2` creado localmente -- pendiente de decidir con el usuario si se pushea. Sin tocar: mismos ficheros ajenos de siempre.

**Sin punto de retomada pendiente** de este bloque. Candidatos abiertos para la próxima sesión, ninguno urgente:
1. Otras combinaciones cruzadas -- oráculos ruidosos para `BernsteinVazirani`/`Grover` (mismo patrón `NoisyDeutschJozsa` ya establecido, y con la lección de esta sesión de verificar dónde importa el ruido antes de asumirlo), o encadenar más de un canal de `Decoherence` en la misma ejecución.
2. Multiplot/subplots en la capa de plotting -- descartado explícitamente hace 3 sesiones, candidato aparte si se retoma.
3. `PlotStyle` en `plotRe`/`plotIm`/`plotMod`/`plotPha(List<MatrixComplex>,...)` -- dejado fuera a propósito, mismo patrón mecánico si hace falta.
4. `.claude/` y `Claude/Commands.txt` -- siguen como `??` sin trackear, sin investigar todavía qué son ni de dónde vienen.
5. `TestFilter04.java`/`plotFunc09.java` -- siguen marcados (ruta portable + comentario) pero sin poder ejecutarse por falta de datos de entrada.
6. Cualquier otra cosa que el usuario traiga.

### SESIÓN PAUSADA — Trigesimoséptima sesión (13-14 agosto 2026), a petición del usuario ("Paramos por ahora. Guarda todo el contexto... Cuando vuelva a conectar me recuerdas por donde seguir")

**Resumen completo de la sesión** (la más larga en número de bloques hasta ahora): arrancó continuando el Rol Física/Mecánica Cuántica desde `HEAD==origin/master==ae50c17`, y cerró con `HEAD==origin/master==2d93ca1` -- 10 bloques de trabajo encadenados, cada uno pedido explícitamente por el usuario, cada uno con su propio commit de feature + commit de documentación, todos pusheados:

1. **Evolución temporal** `U(t)=exp(-i·H·t)` (`TimeEvolution.java`) -- de camino, encontró y arregló un **bug real preexistente** en `Diagfactor.diagonalize()`: `D` y `P` podían quedar en orden distinto para autovalores con la misma parte real (pares complejo-conjugados, o `±i` como en Pauli X/Y) -- `P·D·P⁻¹` no reconstruía la matriz en absoluto. Exactamente el tipo de matriz típico en mecánica cuántica, por eso no se había visto en auditorías anteriores del proyecto (commits `eb8f377`/`e6eda1a`/`aa5623c`).
2. **Teletransportación cuántica** (`Teleportation.java`, más `Qubits.hadamard()`/`controlledGate()`) -- corrección `Z^m1·X^m2` derivada analíticamente antes de escribir código, no asumida de memoria (commit `6d9680c`/`dcfedd7`).
3. **`BellTest` generalizado a n qubits** -- validado cruzadamente contra `DensityMatrix.partialTrace()` (commit `ddb64bc`/`8294a19`).
4. **Ruido/decoherencia** (`Decoherence.java`, 5 canales de Kraus) -- demuestra la propiedad de "no-signalling" exactamente (commit `8fe593f`/`05c90ba`).
5. **Esfera de Bloch** (`BlochSphere.java`, con visualización 3D) -- **cierra del todo** la hoja de ruta original de 7 candidatos catalogada al final de la Trigesimosexta sesión (commit `16204d4`/`0a0159e`).
6. **Deutsch-Jozsa** (`DeutschJozsa.java`) -- primer algoritmo "más grande", determinista, verificado a precisión `double` completa (commit `3f9588f`/`ba6f54f`).
7. **Bernstein-Vazirani** (`BernsteinVazirani.java`, reusa `DeutschJozsa.runCircuit()`) -- hallazgo real: una función constante colapsa al mismo resultado que secreto=0, el circuito no puede distinguirlas (commit `7ca087f`/`4eab0b4`).
8. **Grover a pequeña escala** (`Grover.java`) -- 2 hallazgos reales durante la verificación, ninguno bug en el algoritmo: el margen de test inicial era matemáticamente imposible para N pequeña, y N=2 es una degeneración genuina del ángulo de rotación donde Grover no aporta ninguna ventaja (commit `516dd5d`/`f4550b7`).
9. **Teletransportación con ruido** (`NoisyTeleportation.java`, primera combinación cruzada `Decoherence`+`Teleportation`) -- puente de verificación fuerte: con ruido nulo, coincide EXACTAMENTE con la implementación de vector puro ya verificada (commit `aac50ad`/`d63777c`).
10. **Deutsch-Jozsa con ruido** (`NoisyDeutschJozsa.java`, segunda combinación cruzada) -- 2 hallazgos reales más: el ruido en la ancilla NUNCA afecta a una f constante (invariante exacto), pero SÍ degrada una f equilibrada; el ruido en un qubit de entrada es justo al revés (commit `6de93f2`/`2d93ca1`).

**Patrón repetido toda la sesión, la lección de proceso más importante**: en al menos 4 de los 10 bloques (Diagfactor, Bernstein-Vazirani, Grover, NoisyDeutschJozsa) la primera hipótesis/expectativa del propio test resultó ser incorrecta, y el propio test la atrapó al fallar -- nunca al revés (nunca se debilitó un test para que pasara). Cada vez que un test falló, la investigación llevó a un hallazgo físico/matemático genuino (a veces un bug real preexistente, a veces una propiedad correcta pero no anticipada del sistema) documentado con precisión en vez de descartado. Ver `feedback_verificar_heuristicas_numericas.md` -- esta sesión añade varios ejemplos nuevos a esa lección ya guardada.

**Paquete `com.ipserc.arith.quantum` al cierre de la sesión**: 12 clases -- `Qubits`, `BellTest`, `DensityMatrix`, `TimeEvolution`, `Teleportation`, `Decoherence`, `BlochSphere`, `DeutschJozsa`, `BernsteinVazirani`, `Grover`, `NoisyTeleportation`, `NoisyDeutschJozsa`.

**Nota de proceso de entorno, nueva esta sesión**: `Grover.run()`/`search()` con `n` grande (probado hasta n=8, dim=256) son notablemente lentos -- `MatrixComplex` no está optimizado para álgebra densa, cada iteración multiplica matrices `2^n x 2^n` completas. Un barrido exhaustivo sobre "todos los objetivos × varias iteraciones" con n=8 superó el timeout de 120s del Bash tool y hubo que matar el proceso con `TaskStop` (herramienta nueva usada por primera vez en este proyecto para detener un proceso en segundo plano colgado) y acotar el alcance de la batería a n≤6. A tener en cuenta si se retoma cualquier algoritmo de este paquete con `n` mayor en el futuro.

**Estado del repo al pausar**: `master`==`origin/master`==`2d93ca1`. Sin tocar (ediciones del usuario en paralelo en Eclipse, patrón habitual): `Claude/ClaudeRevisionComplexArith.txt`, `src/TestComplex/ScratchErfAudit01.java`/`TestDiag02.java`/`plotFunc01.java`/`plotFunc08.java`; `.claude/`/`Claude/Commands.txt` siguen sin trackear, sin investigar.

**Sin punto de retomada pendiente** de trabajo en curso -- los 10 bloques cerrados, verificados y pusheados del todo. Candidatos abiertos para la próxima sesión, ninguno urgente:
1. Más combinaciones cruzadas -- oráculos ruidosos para `BernsteinVazirani`/`Grover` (mismo patrón `NoisyDeutschJozsa` ya establecido), o encadenar más de un canal de `Decoherence` en la misma ejecución.
2. Multiplot/subplots en la capa de plotting -- descartado explícitamente hace varias sesiones, candidato aparte si se retoma.
3. `PlotStyle` en `plotRe`/`plotIm`/`plotMod`/`plotPha(List<MatrixComplex>,...)` -- dejado fuera a propósito, mismo patrón mecánico si hace falta.
4. `.claude/` y `Claude/Commands.txt` -- siguen como `??` sin trackear, sin investigar todavía qué son ni de dónde vienen (candidato arrastrado varias sesiones).
5. `TestFilter04.java`/`plotFunc09.java` -- siguen marcados (ruta portable + comentario) pero sin poder ejecutarse por falta de datos de entrada.
6. Cualquier otra cosa que el usuario traiga.

## Continuación de la Trigesimoséptima sesión (14 agosto 2026) -- oráculos ruidosos para Bernstein-Vazirani, tercera combinación cruzada `Decoherence`+`BernsteinVazirani`

A petición del usuario ("Continúa con oráculos ruidosos para Bernstein-Vazirani"), retomada la sesión desde `HEAD==origin/master==7d2b95f`, primer candidato de la lista de la sesión anterior.

**Refactor previo**: `NoisyDeutschJozsa.java` (`VERSION` `1.0→1.1`, sin cambios de comportamiento) -- `diagonalProbability()` pasa de `private` a paquete-visible para que `NoisyBernsteinVazirani` la reuse en vez de duplicarla.

**Implementado**: `NoisyBernsteinVazirani.java` (nuevo) -- reusa `NoisyDeutschJozsa.circuitDensityMatrix()` VERBATIM (el circuito ruidoso es byte a byte el mismo, Bernstein-Vazirani solo es una `f` particular), sin necesitar su propia construcción de circuito. `outcomeProbability(f,n,kraus,noisyQubit,x)` (probabilidad de un resultado concreto del registro de entrada, marginando la ancilla), `successProbability(secret,n,kraus,noisyQubit)` (probabilidad de recuperar CORRECTAMENTE un secreto conocido, vía `BernsteinVazirani.oracleFunction()`), `findMostLikelySecret(f,n,kraus,noisyQubit)` (análogo ruidoso de `BernsteinVazirani.findSecret()` -- mejor conjetura por máxima probabilidad, nunca lanza excepción ya que el ruido puede legítimamente bajar la confianza por debajo de 1).

**Hallazgos verificados numéricamente antes de escribir las aserciones** (sondas `Probe01`/`Probe02` en `/tmp`, no comiteadas): (1) `secret=0` es exactamente la `f` constante de `DeutschJozsa` -- hereda su invariante exacto: el ruido en la ANCILLA nunca mueve `successProbability()`, que se queda EXACTAMENTE en `1.0` bajo cualquier canal, cualquier intensidad. (2) Para un secreto NO nulo, el ruido en la ancilla SÍ degrada, con fórmula cerrada exacta -- `depolarizing(p)`: `1-p/2`; `amplitudeDamping(gamma)`: `1-gamma` -- y la probabilidad perdida aterriza ENTERA en el resultado espurio `x=0` (verificado leyendo `outcomeProbability` directamente, no solo inferido). (3) El ruido en un qubit de ENTRADA degrada CUALQUIER secreto por igual -- `bitFlip(p)` en cualquier posición de entrada da `successProbability()=1-p` EXACTO, independientemente del valor del bit del secreto en esa posición (el canal no depende del valor actual). (4) `amplitudeDamping`/`phaseFlip` en un qubit de entrada tienen efecto CERO para cualquier secreto -- generalización del hallazgo de `NoisyDeutschJozsa`, aquí es un hecho puramente sobre el estado ANTES del oráculo (los qubits de entrada arrancan en `|0>`, punto fijo de esos 2 canales), independiente de `f`. (5) `findMostLikelySecret()` sigue recuperando el secreto correcto bajo ruido sustancial mientras no se llegue al empate exacto (`depolarizing(p=1)`/`amplitudeDamping(gamma=0.5)` en la ancilla empatan `x=secreto` con `x=0`, señal destruida genuinamente, no un bug).

**Verificación**: `ScratchNoisyBernsteinVaziraniAudit01.java` (nuevo, conservado, **7/7 OK**): puente exacto con canal sin efecto (`successProbability()==1.0` y `findMostLikelySecret()==secreto`, coincide con `BernsteinVazirani.findSecret()`, n=1..4, todo secreto, todo qubit); robustez exacta de secreto=0 ante ruido en la ancilla; fórmulas cerradas exactas para secreto no nulo con verificación de dónde aterriza la probabilidad perdida; `bitFlip(p)` en cualquier qubit de entrada da `1-p` exacto para todo secreto; invariancia exacta de `amplitudeDamping`/`phaseFlip` en un qubit de entrada; recuperación robusta bajo ruido sub-crítico; conservación de probabilidad (`outcomeProbability()` suma `1` sobre todo `x`). Recompilación fresca completa (paquete `quantum`+`matrixcomplex`+`complex`+`polynom`) limpia. `ScratchNoisyDeutschJozsaAudit01` (6/6, tras el refactor de visibilidad), `ScratchNoisyTeleportationAudit01` (8/8), `ScratchBernsteinVaziraniAudit01` (7/7), `ScratchDeutschJozsaAudit01` (8/8), `ScratchBlochSphereAudit01` (12/12), `ScratchDecoherenceAudit01` (10/10), `ScratchBellTestNQubitAudit01` (12/12), `ScratchDensityMatrixAudit01` (18/18), `ScratchQubitsNAudit01` (16/16), `ScratchTimeEvolutionAudit01` (11/11), `ScratchTeleportationAudit01` (9/9) y `TestBell01` (12/12) sin regresión.

`NoisyDeutschJozsa.VERSION`: `1.0→1.1`. `NoisyBernsteinVazirani.VERSION`: `1.0` (clase nueva).

**Estado del repo**: pendiente de commit local -- sin tocar: mismos ficheros ajenos de siempre (`Claude/ClaudeRevisionComplexArith.txt`, `ScratchErfAudit01.java`/`TestDiag02.java`/`plotFunc01.java`/`plotFunc08.java`; `.claude/`/`Claude/Commands.txt` siguen sin trackear).

**Sin punto de retomada pendiente** de este bloque. Candidatos abiertos para la próxima sesión, ninguno urgente:
1. Oráculos ruidosos para `Grover` (mismo patrón ya establecido 2 veces), o encadenar más de un canal de `Decoherence` en la misma ejecución.
2. Multiplot/subplots en la capa de plotting -- descartado explícitamente hace varias sesiones, candidato aparte si se retoma.
3. `PlotStyle` en `plotRe`/`plotIm`/`plotMod`/`plotPha(List<MatrixComplex>,...)` -- dejado fuera a propósito, mismo patrón mecánico si hace falta.
4. `.claude/` y `Claude/Commands.txt` -- siguen como `??` sin trackear, sin investigar todavía qué son ni de dónde vienen.
5. `TestFilter04.java`/`plotFunc09.java` -- siguen marcados (ruta portable + comentario) pero sin poder ejecutarse por falta de datos de entrada.
6. Cualquier otra cosa que el usuario traiga.

## Continuación de la Trigesimoséptima sesión (14 agosto 2026) -- oráculos ruidosos para Grover, cuarta combinación cruzada `Decoherence`+`Grover`

A petición del usuario ("Continúa con Grover"), retomado el candidato 1 de la lista de la sesión anterior.

**Decisión previa consultada con el usuario**: a diferencia de `DeutschJozsa`/`BernsteinVazirani` (circuito de un solo disparo), `Grover` repite oráculo+difusión `~sqrt(N)` veces -- se preguntó si el ruido debía inyectarse UNA vez al preparar el estado (mismo patrón ya establecido) o en CADA iteración (más realista físicamente pero patrón nuevo, más caro). El usuario eligió la opción recomendada: una sola dosis al preparar el estado.

**Implementado**: `NoisyGrover.java` (nuevo) -- `circuitDensityMatrix(target,n,iterations,kraus,noisyQubit)` prepara `Grover.initialState(n)`, aplica `kraus` a `noisyQubit`, luego `iterations` rondas de `diffusion(n)*oracle(target,n)` por conjugación; `probabilityOfTarget(rho,target)` (lectura diagonal directa, reusando `NoisyDeutschJozsa.diagonalProbability()` paquete-visible); `search(target,n,kraus,noisyQubit)` (análogo ruidoso de `Grover.search()`).

**2 hallazgos genuinamente sorprendentes, verificados numéricamente antes de escribir las aserciones** (sondas `Probe03`/`Probe04`/`Probe05` en `/tmp`, no comiteadas), ninguno anticipado por analogía con `NoisyDeutschJozsa`/`NoisyBernsteinVazirani`: (1) `bitFlip(p)` tiene efecto EXACTAMENTE CERO sobre `search()`, para cualquier `target`/qubit/probabilidad -- el estado inicial de Grover es la superposición uniforme `|+>^n`, y `|+>` es el autoestado punto fijo EXACTO de `X` (`X|+>=|+>`), así que el canal de bit-flip deja `rho_q=|+><+|` intacto sin importar la intensidad (mismo tipo de invariante de punto fijo que `amplitudeDamping`/`phaseFlip` sobre `|0>` en `NoisyDeutschJozsa`/`NoisyBernsteinVazirani`, pero con el canal y el estado fijo intercambiados). (2) `amplitudeDamping` es el ÚNICO de los 4 canales cuyo efecto depende de CUÁL estado base es -- concretamente del bit del `target` en `noisyQubit` (0 o 1, 2 valores exactos, confirmado exhaustivamente sobre los 16 `target`×4 qubits para n=4) -- porque es el único de los 4 canales aquí que NO es simétrico bajo `|0><->|1>`. `depolarizing`/`phaseFlip`, en cambio, SÍ son simétricos y degradan `search()` de forma UNIFORME, exactamente igual sin importar qué `target` ni qué qubit se ruidea, monótonamente decreciente con `p`.

**Verificación**: `ScratchNoisyGroverAudit01.java` (nuevo, conservado, **6/6 OK**): canal sin efecto (`p=0`) coincide exactamente con `Grover.search()`, n=2..4, todo `target`×qubit; invariancia EXACTA de `bitFlip` (punto fijo de `|+>`), todo `target`×qubit×probabilidad hasta `p=1.0`; degradación uniforme y monótona de `depolarizing`/`phaseFlip`; `amplitudeDamping(1.0)` da exactamente 1 de 2 valores, indexados solo por el bit del `target` en `noisyQubit`; conservación de probabilidad (diagonal de `circuitDensityMatrix()` suma `1`); acotación `[0,1]` bajo ruido máximo, 3 canales × todo `target`×qubit. Recompilación fresca completa (paquete `quantum`+`matrixcomplex`+`complex`+`polynom`) limpia. `ScratchNoisyBernsteinVaziraniAudit01` (7/7), `ScratchNoisyDeutschJozsaAudit01` (6/6), `ScratchNoisyTeleportationAudit01` (8/8), `ScratchGroverAudit01` (9/9), `ScratchBernsteinVaziraniAudit01` (7/7), `ScratchDeutschJozsaAudit01` (8/8), `ScratchBlochSphereAudit01` (12/12), `ScratchDecoherenceAudit01` (10/10), `ScratchBellTestNQubitAudit01` (12/12), `ScratchDensityMatrixAudit01` (18/18), `ScratchQubitsNAudit01` (16/16), `ScratchTimeEvolutionAudit01` (11/11), `ScratchTeleportationAudit01` (9/9) y `TestBell01` (12/12) sin regresión.

`NoisyGrover.VERSION`: `1.0` (clase nueva).

**Estado del repo**: pendiente de commit local -- sin tocar: mismos ficheros ajenos de siempre (`Claude/ClaudeRevisionComplexArith.txt`, `ScratchErfAudit01.java`/`TestDiag02.java`/`plotFunc01.java`/`plotFunc08.java`; `.claude/`/`Claude/Commands.txt` siguen sin trackear).

**Sin punto de retomada pendiente** de este bloque. Con esto quedan los 4 algoritmos del Rol combinados con ruido (`NoisyTeleportation`, `NoisyDeutschJozsa`, `NoisyBernsteinVazirani`, `NoisyGrover`). Candidatos abiertos para la próxima sesión, ninguno urgente:
1. Encadenar más de un canal de `Decoherence` en la misma ejecución (candidato de fondo repetido varias sesiones, aún sin tocar).
2. Ruido "por iteración" en Grover (patrón nuevo descartado explícitamente esta sesión a favor de la dosis única) -- candidato aparte si se retoma.
3. Multiplot/subplots en la capa de plotting -- descartado explícitamente hace varias sesiones, candidato aparte si se retoma.
4. `PlotStyle` en `plotRe`/`plotIm`/`plotMod`/`plotPha(List<MatrixComplex>,...)` -- dejado fuera a propósito, mismo patrón mecánico si hace falta.
5. `.claude/` y `Claude/Commands.txt` -- siguen como `??` sin trackear, sin investigar todavía qué son ni de dónde vienen.
6. `TestFilter04.java`/`plotFunc09.java` -- siguen marcados (ruta portable + comentario) pero sin poder ejecutarse por falta de datos de entrada.
7. Cualquier otra cosa que el usuario traiga.

## Continuación de la Trigesimoséptima sesión (14 agosto 2026) -- encadena varios canales de Decoherence en una ejecución (commit `b0d9474`) -- CIERRA la cadena de desarrollos del Rol Física/Mecánica Cuántica a petición del usuario

A petición del usuario ("Encadena más de un canal de Decoherence en la misma ejecución"), último candidato de la lista de la sesión anterior. El usuario pidió además que este commit incluyera sus propias ediciones en paralelo (`ScratchErfAudit01.java`/`TestDiag02.java`/`plotFunc01.java`/`plotFunc08.java`, `Claude/ClaudeRevisionComplexArith.txt`) y que, al terminar este bloque, se PARARA la cadena de desarrollos para continuarla más adelante -- el resto de la sesión (ver bloque siguiente) se dedicó en cambio a documentación pedagógica.

**Implementado**: `Decoherence.applyChain(rho,nQubits,channels,qubitIndices)` (nuevo, `VERSION` `1.0→1.1`) -- encadena varias llamadas a `apply()` (repeticiones del mismo canal, canales distintos, mismo qubit o qubits distintos) en una sola ejecución, reusando `apply()` sin duplicar el bucle `sum_k E_k·rho·E_k†`.

**2 hallazgos verificados numéricamente antes de escribir las aserciones** (sondas `Probe06`/`Probe07`/`Probe08` en `/tmp`, no comiteadas): (1) encadenar el MISMO canal 2 veces con probabilidades `p1,p2` NO es lo mismo que una sola aplicación con `p1+p2` -- la fórmula exacta de combinación para 2 bit-flips independientes es `p1+p2-2·p1·p2` (la probabilidad clásica de que ocurra exactamente uno de 2 eventos independientes). (2) si el ORDEN de la cadena importa depende de qué 2 familias se combinan: `bitFlip`/`phaseFlip` conmutan entre sí (identidad algebraica exacta, `X·Z·rho·Z·X` y `Z·X·rho·X·Z` se reducen ambos a `Y·rho·Y` vía `XZ=-iY`, `ZX=iY`), y `amplitudeDamping` conmuta con `phaseFlip` (`Z` anticonmuta con el operador de Kraus fuera de diagonal de `amplitudeDamping`, pero un canal es insensible a un signo global en un operador de Kraus, así que `Z·E1·Z=-E1` da el mismo canal) -- pero `amplitudeDamping` NO conmuta con `bitFlip` en general (confirmado numéricamente, sin cancelación algebraica análoga).

**Verificación**: `ScratchDecoherenceChainAudit01.java` (nuevo, conservado, **8/8 OK**): cadena de canales sin efecto dejan `rho` intacta EXACTAMENTE; cadena de 1 eslabón coincide con `apply()` directo; desenrollar una cadena de 2 eslabones a mano coincide exactamente con `applyChain()`; fórmula de combinación exacta para 2 `bitFlip` encadenados (y explícitamente NO la suma ingenua); conmutatividad exacta de los 2 pares que sí conmutan; NO conmutatividad confirmada de `amplitudeDamping`+`bitFlip`; preservación de traza tras una cadena de 3 canales de familias distintas sobre 2 qubits; rechazo de arrays de longitud distinta. Recompilación fresca completa (paquete `quantum`+`matrixcomplex`+`complex`+`polynom`) limpia. `ScratchNoisyGroverAudit01` (6/6), `ScratchNoisyBernsteinVaziraniAudit01` (7/7), `ScratchNoisyDeutschJozsaAudit01` (6/6), `ScratchNoisyTeleportationAudit01` (8/8), `ScratchGroverAudit01` (9/9), `ScratchBernsteinVaziraniAudit01` (7/7), `ScratchDeutschJozsaAudit01` (8/8), `ScratchBlochSphereAudit01` (12/12), `ScratchDecoherenceAudit01` (10/10), `ScratchBellTestNQubitAudit01` (12/12), `ScratchDensityMatrixAudit01` (18/18), `ScratchQubitsNAudit01` (16/16), `ScratchTimeEvolutionAudit01` (11/11), `ScratchTeleportationAudit01` (9/9) y `TestBell01` (12/12) sin regresión.

`Decoherence.VERSION`: `1.0→1.1`.

**Estado del repo**: commit `b0d9474` creado localmente (incluye la feature + las ediciones en paralelo del usuario pedidas explícitamente) -- pendiente de decidir con el usuario si se pushea.

**CIERRE explícito de la cadena de desarrollos del Rol Física/Mecánica Cuántica, a petición del usuario.** Con este bloque quedan 5 combinaciones cruzadas con `Decoherence` (`NoisyTeleportation`, `NoisyDeutschJozsa`, `NoisyBernsteinVazirani`, `NoisyGrover`, y ahora `applyChain()` para encadenar canales dentro de cualquiera de ellas). Candidatos que quedan aparcados, sin urgencia, para cuando se retome esta cadena:
1. Ruido "por iteración" en Grover (descartado explícitamente hace 1 bloque a favor de la dosis única).
2. Multiplot/subplots en la capa de plotting -- descartado explícitamente hace varias sesiones.
3. `PlotStyle` en `plotRe`/`plotIm`/`plotMod`/`plotPha(List<MatrixComplex>,...)` -- dejado fuera a propósito.
4. `.claude/` y `Claude/Commands.txt` -- siguen como `??` sin trackear, sin investigar todavía qué son ni de dónde vienen.
5. `TestFilter04.java`/`plotFunc09.java` -- siguen marcados (ruta portable + comentario) pero sin poder ejecutarse por falta de datos de entrada.
6. Cualquier otra cosa que el usuario traiga.

## Continuación de la Trigesimoséptima sesión (14 agosto 2026) -- guía de aprendizaje completa de `com.ipserc.arith.quantum` en `quantum_doc/` (commit `858dad2`)

A petición del usuario ("Necesito aprender todo desde el principio... soy
absolutamente novato en esta materia"), tras cerrar explícitamente la cadena
de desarrollos del Rol Física en el bloque anterior. Se creó documentación
pedagógica pura (sin tocar código) para las 13 clases del paquete.

**Implementado**: 17 documentos Markdown en `quantum_doc/` (directorio ya
existente, vacío, en el repo):
- `00_introduccion.md` -- mapa del paquete, orden de lectura recomendado,
  cómo compilar/ejecutar en este entorno (JDK, classpath), convención MSB
  de qubits.
- `01_conceptos_basicos.md` -- primer de mecánica cuántica ligado
  directamente a cómo se representa cada concepto en este código (ket como
  `MatrixComplex`, medida como matriz Hermítica, matriz densidad, Kraus...).
- `02` a `15` -- un documento por clase (`Qubits`, `BellTest`,
  `DensityMatrix`, `TimeEvolution`, `Teleportation`, `Decoherence`,
  `BlochSphere`, `DeutschJozsa`, `BernsteinVazirani`, `Grover`,
  `NoisyTeleportation`, `NoisyDeutschJozsa`, `NoisyBernsteinVazirani`,
  `NoisyGrover`) -- qué es, para qué sirve, cada método público con su
  firma/parámetros/ejemplo de uso, los hallazgos no obvios de cada clase
  explicados con la misma precisión que las baterías de verificación, y un
  "experimento guiado" ejecutable al final de cada documento.
- `16_experimentos_guiados.md` -- catálogo de las 16 baterías de
  verificación ya existentes (`Scratch*Audit01.java`/`TestBell01.java`),
  qué comprueba cada una, comandos exactos de compilación/ejecución, y una
  receta para construir experimentos propios a partir de ellas.

**Verificación**: TODOS los fragmentos de código Java de ejemplo de los 17
documentos se extrajeron a ficheros reales, se compilaron contra el
paquete `quantum` recién recompilado, y se ejecutaron -- confirmando que
cada resultado numérico afirmado en el texto (probabilidades, fidelidades,
el valor `2*sqrt(2)` de Tsirelson, las fórmulas cerradas de degradación por
ruido, etc.) coincide exactamente con lo que produce el código real, no
solo con lo recordado de las sesiones anteriores.

**Estado del repo**: commit `858dad2` creado localmente -- pendiente de
decidir con el usuario si se pushea.

**Sin punto de retomada pendiente.** La cadena de desarrollos del Rol
Física/Mecánica Cuántica sigue explícitamente PARADA (petición del usuario
en el bloque anterior) -- la próxima sesión, si el usuario quiere seguir
aprendiendo, puede apoyarse en `quantum_doc/`; si quiere retomar
desarrollo nuevo, los candidatos aparcados siguen siendo los mismos:
1. Ruido "por iteración" en Grover, encadenar canales dentro de un
   algoritmo `Noisy*` concreto (la pieza `applyChain()` ya existe, falta
   usarla ahí).
2. Multiplot/subplots en la capa de plotting.
3. `PlotStyle` en `plotRe`/`plotIm`/`plotMod`/`plotPha(List<MatrixComplex>,...)`.
4. `.claude/` y `Claude/Commands.txt` -- siguen como `??` sin trackear.
5. `TestFilter04.java`/`plotFunc09.java` -- sin datos de entrada.
6. Cualquier otra cosa que el usuario traiga.

## Continuación de la Trigesimoséptima sesión (14 agosto 2026) -- Qubits.bra() (commit `43e2ac1`), ruido por iteración en Grover (commit `d3bda15`) y encadenar canales dentro de NoisyDeutschJozsa (commit `2ab335e`)

Retomada tras un desvío de aprendizaje (el usuario empezó a leer `quantum_doc/`
en paralelo). A petición del usuario ("prefiero que lo añadas para hacer más
legible el código"), se añadió `Qubits.bra(ket)` -- envoltorio de 1 línea
sobre `MatrixComplex.adjoint()`, con la aclaración de que solo tiene sentido
semántico sobre kets (no sobre operadores, donde `.adjoint()` sigue
significando su dagger, un concepto distinto). Se actualizaron los 5 puntos
del código donde el operando ya era un ket
(`Qubits.controlledGate`/`BellTest.spinEigenProjector`/`DensityMatrix.of`/
`TimeEvolution.expectationValue`/`NoisyTeleportation`), dejando intactos los
usos sobre operadores (`Decoherence.apply`, los `u.adjoint()` de las clases
`Noisy*`).

Después, a petición del usuario ("sigue con los candidatos aparcados... ruido
por iteración en Grover, encadenar canales dentro de un Noisy* concreto"), se
retomaron 2 de los candidatos de la lista de la sesión anterior:

**Ruido por iteración en Grover**: `NoisyGrover.circuitDensityMatrixPerIteration()`/
`searchPerIteration()` (nuevo, `VERSION` `1.0→1.1`) -- el canal se reaplica
tras CADA ronda de oráculo+difusión, en vez de una única vez al preparar el
estado (que sigue existiendo intacto, ninguno de los 2 modelos sustituye al
otro). Hallazgo genuino: `bitFlip` deja de ser invariante bajo este modelo (a
diferencia de la dosis única, donde `|+>^n` es punto fijo exacto de `X`) --
tras la 1ª ronda el estado marginal de un qubit ya no es `|+>`, así que sí
degrada `search()`; pero, sorprendentemente, la degradación sigue siendo
UNIFORME entre `target`s (igual que `depolarizing`/`phaseFlip`), no depende
de cuál sea el objetivo. Verificación: `ScratchNoisyGroverPerIterationAudit01.java`
(nuevo, conservado, **7/7 OK**).

**Encadenar canales dentro de un `Noisy*` concreto**: `NoisyDeutschJozsa.circuitDensityMatrixChain()`/
`probabilityAllZeroChain()` (nuevo, `VERSION` `1.1→1.2`) -- primer uso real
de `Decoherence.applyChain()` (existente desde el bloque anterior, sin
consumidor todavía) dentro de una clase `Noisy*`. Hallazgo: la invariancia de
la ancilla ante una `f` CONSTANTE (`probabilityAllZero()` exactamente `1.0`
con ruido en la ancilla, cualquier canal) se generaliza EXACTAMENTE a una
cadena entera de varios canales distintos aplicados a la ancilla, no solo a
1 -- y encadenar ruido extra en la ancilla DESPUÉS de ruido en un qubit de
entrada no cambia nada, el resultado es idéntico al de solo el ruido de
entrada. Verificación: `ScratchNoisyDeutschJozsaChainAudit01.java` (nuevo,
conservado, **4/4 OK**).

Recompilación fresca completa (paquete `quantum`+`matrixcomplex`+`complex`+`polynom`)
limpia en ambos bloques. Las 16 baterías de regresión existentes sin
regresión en ningún punto.

**Estado del repo**: commits `43e2ac1`/`d3bda15`/`2ab335e` creados
localmente -- pendientes de decidir con el usuario si se pushean.

**Sin punto de retomada pendiente.** Candidatos abiertos, ninguno urgente:
1. Multiplot/subplots en la capa de plotting -- descartado explícitamente
   varias veces, candidato aparte si se retoma explícitamente.
2. `PlotStyle` en `plotRe`/`plotIm`/`plotMod`/`plotPha(List<MatrixComplex>,...)`.
3. `.claude/` y `Claude/Commands.txt` -- siguen sin trackear.
4. `TestFilter04.java`/`plotFunc09.java` -- sin datos de entrada.
5. Cualquier otra cosa que el usuario traiga.

## Continuación de la Trigesimoséptima sesión (14 agosto 2026) -- multiplot en la capa de plotting (commit `fae7be7`)

A petición del usuario ("Evalúa coste y me presentas la planificación con la
medida de riesgo. Luego veré si lo ejecutamos o no."), se usó `EnterPlanMode`
para investigar `SimpleGnuplot.java` a fondo antes de comprometerse: el
motivo por el que multiplot llevaba descartado varias sesiones ("obligaría a
separar construir script de ejecutar proceso") resultó ser MENOR de lo que
sonaba una vez leído el código real -- `buildScript()` ya separaba
internamente esas 2 partes, solo hacía falta extraerlas. Plan aprobado con
alcance acotado (a elección del usuario vía `AskUserQuestion`: solo el
núcleo genérico, sin envoltorios de conveniencia en capas superiores).

**Implementado**: refactor mínimo de `SimpleGnuplot.java` (extracción pura,
sin cambio de comportamiento) -- `buildScript()` se divide en
`terminalHeader(outputFile,terminal)` + `buildPanelBody(boolean
includeTerminalFallback)` + `runScript(script,wait,persist)`, los 3
package-visible. `GnuplotMultiPlot.java` (nuevo) -- tilea varios paneles
(cada uno un `SimpleGnuplot` normal, reusando su API al 100%) en 1 sola
ventana/fichero vía `set multiplot layout R,C`, con `layout()` opcional
(por defecto 1 fila × tantas columnas como paneles), `setTitle()` global, y
`plot()` que construye 1 script combinado y lo lanza con `runScript()` --
sin tocar ningún punto de llamada existente (`MatrixComplexPlot`,
`PolynomPlot`, `BlochSphere`, `Fourier`/`Laplace`/`Z`, `Polynom`).

**Verificación**: `ScratchGnuplotMultiPlotAudit01.java` (nuevo, conservado,
**7/7 OK**) -- incluye la comprobación de regresión más importante (el
script de un `SimpleGnuplot` de 1 panel, usado exactamente como antes,
coincide CARÁCTER A CARÁCTER con el trazado a mano del código previo al
refactor), más layout explícito/automático, rechazo de 0 paneles y de
`layout()` inválido, paneles 2D/3D mezclados sin fuga de estado entre ellos,
y `setOutputFile()` aplicado una sola vez a nivel de multiplot.
`ScratchBlochSphereAudit01` (12/12) sin regresión (ejercita el mismo
`buildScript()` de bajo nivel). Además de la verificación sin ventana
(técnica de redirección por reflexión ya establecida), se generó una
**renderización real a PNG** (2×2, 4 curvas distintas -- seno, coseno,
parábola, recta) y se inspeccionó visualmente: paneles en su sitio, sin
solapes, títulos correctos. Recompilación fresca completa
(`plot`+`matrixcomplex`+`complex`+`polynom`+`quantum`+`signal`) limpia.

**Estado del repo**: commit `fae7be7` creado localmente -- pendiente de
decidir con el usuario si se pushea.

**Sin punto de retomada pendiente.** Con esto se cierra el último candidato
de la lista que llevaba varias sesiones aparcado. Envoltorios de conveniencia
en capas superiores (p. ej. Re/Im/Mod/Pha como multiplot 2×2 automático en
`MatrixComplexPlot`) quedan como candidato aparte, dejado fuera
explícitamente en esta pasada. Candidatos abiertos, ninguno urgente:
1. Envoltorios de conveniencia sobre `GnuplotMultiPlot` en capas superiores.
2. `PlotStyle` en `plotRe`/`plotIm`/`plotMod`/`plotPha(List<MatrixComplex>,...)`.
3. `.claude/` y `Claude/Commands.txt` -- siguen sin trackear.
4. Cualquier otra cosa que el usuario traiga.

## Continuación de la Trigesimoséptima sesión (14 agosto 2026) -- `TestFilter04.java`/`plotFunc09.java` arreglados (commit `a3c2db8`)

A petición del usuario ("arregla TestFilter04.java/plotFunc09.java"). Ninguno
era un bug de código -- ambos dependían de ficheros de datos externos de
2020/2023 nunca versionados.

**`plotFunc09.java`**: cero cambios de código. El usuario localizó el
fichero original (`C:\Users\josel\workspace-python\primes\puntos_funcion_primos.txt`,
840 líneas, generado por un script Python), copiado a
`<user.home>/ipserc/saco/primes/` (la ruta que `TestScratchPaths` ya
esperaba). Verificado: 839 puntos leídos, script de gnuplot válido.

**`TestFilter04.java`**: los datos de Fourier (`signal_samples.txt`,
`dft_filt_signal_*.txt`, `convolution_*.txt`) están en otra máquina del
usuario, sin subir a la nube -- genuinamente irrecuperables en este entorno.
En vez de eso, `main()` se reescribió para generar todo en Java: reconecta
`func14()`..`func18()` (definidas en el propio fichero desde antes, sin
ningún llamador) con la API ya existente de `Fourier` (constructor
`Function<Complex,Complex>`, `DFT()`, `filter()`, `convolution()`) -- los
nombres de los ficheros perdidos ("dft_filt_signal", "convolution")
encajaban exactamente con lo que esos 2 métodos calculan, señal fuerte de
que el diseño original generaba los datos así antes de cambiar a leer
ficheros cacheados.

**Hallazgo real durante la verificación** (no asumido, medido): el
comentario que escribí inicialmente ("`DFT-CONV` debería salir cerca de 0,
teorema de convolución") era FALSO -- verificado numéricamente,
`max|DFT-CONV|≈0.37` sobre 1024 muestras, no un error de redondeo.
Investigado el porqué: `Fourier.filter()` multiplica DFTs completas
(convolución CIRCULAR, con wraparound periódico), pero
`Fourier.convolution()` calcula una suma CAUSAL truncada en la ventana
`[0,N)` (corta en cuanto `t-n<0`, sin wraparound) -- convolución LINEAL, no
circular. Para un filtro ideal paso bajo/alto (respuesta al impulso tipo
sinc, ni corta ni causal) ambas difieren de verdad -- el aviso clásico de
DSP de que "filtrar multiplicando en frecuencia" y "convolucionar en
tiempo" no son intercambiables sin más salvo relleno de ceros. Comentario
corregido para reflejar lo medido, no la suposición inicial.

**Verificación**: `main()` completo (18 llamadas de plot) corre sin
excepciones (comprobado con la técnica de redirección por reflexión, sin
abrir ventanas); verificación numérica independiente de la diferencia
`DFT-CONV`; señal original sin `NaN`/`Inf`, rango `[-1,1]` como cabía
esperar de una señal basada en coseno. Recompilación fresca limpia
(`plot`+`matrixcomplex`+`complex`+`polynom`+`signal`, con `Chronometer`
copiado desde `classes/` como siempre en este entorno).

**Estado del repo**: commit `a3c2db8` pusheado a petición del usuario junto
con `1c223b6` (su registro en este documento). `HEAD==origin/master==1c223b6`
confirmado.

## Trigesimoctava sesión (15 agosto 2026) — preguntas de aprendizaje sobre representación de partículas + `quantum_doc/17_limites_y_extensiones.md` (commit `2029235`) + plan guiado de la QFT (PAUSADA antes de escribir código)

Sesión de continuidad, sin bugs. Encadenó 3 bloques:

**Bloque 1 — "¿cómo representas un fotón en `quantum`?"**: pregunta de
aprendizaje, respondida sin tocar código -- el paquete no modela un fotón
como partícula física, sino el qubit abstracto (cualquier sistema de 2
niveles); un fotón se representa por su polarización (`|H>`↔`|0>`,
`|V>`↔`|1>`), exactamente `Qubits.ket0()`/`ket1()` con la interpretación
física de "polarización" en vez de "espín".

**Bloque 2 — "¿se puede representar cualquier partícula fundamental,
fermión o bosón?"**: respondida en 3 capas (verificado leyendo `Qubits.java`,
no de memoria): (1) SÍ para el grado de libertad discreto de 1 partícula --
`MatrixComplex` no está limitado a 2D, espín `s` general cabría en dimensión
`2s+1`, aunque hoy solo existan fábricas para el caso 2D; (2) NO para
grados de libertad continuos (posición/momento -- espacio de Hilbert
infinito, fuera del diseño de vectores finitos); (3) NO para la estadística
fermión/bosón de partículas idénticas -- `kroneckerprod()` no impone
(anti)simetría, haría falta una pieza nueva (determinante de Slater/
permanente, o segunda cuantización).

A petición del usuario, esto se documentó en
**`quantum_doc/17_limites_y_extensiones.md`** (nuevo, 17º documento de la
guía, sin clase Java asociada -- nota conceptual pura), con una sección 4
"¿sería extensible en el futuro?" que valora cada uno de los 3 huecos por
separado: (a) espín general, esfuerzo moderado, encaja en el patrón ya
existente; (b) simetrización para partículas idénticas, proyecto nuevo pero
compatible con las piezas ya existentes, coste factorial en el número de
partículas; (c) grados de libertad continuos, solo aproximable por
truncamiento, con una conexión conceptual señalada hacia
`com.ipserc.arith.signal` (una función de onda discretizada en la base de
posiciones es, estructuralmente, una señal muestreada). Índice de
`00_introduccion.md` actualizado a la vez. Commiteado como `2029235`
("doc: añade quantum_doc/17_limites_y_extensiones.md..."), sin código
tocado.

**Bloque 3 — "¿qué experimento podría modelar para aprender a usar
`quantum`?"**: pregunta exploratoria, respondida en 2-3 frases con
recomendación y tradeoff (regla de estilo para preguntas exploratorias) --
propuesta la **Transformada Cuántica de Fourier (QFT)**, por encajar con la
formación formal del usuario en DSP/Fourier (Ingeniería de
Telecomunicación) y por no necesitar ninguna pieza nueva de infraestructura
(se monta con `Qubits.hadamard()`+`controlledGate()`, igual que
`DeutschJozsa`/`Grover`), con la codificación superdensa como alternativa
más corta si quería calentar antes. El usuario confirmó la QFT, pero
pidió desarrollarla **él mismo, guiado paso a paso**, para aprender la API
de primera mano -- cambio de modo de trabajo explícito para este bloque:
Claude como tutor, no como implementador.

Se preparó un plan de 5 etapas (verificado leyendo `Qubits.java` completo
antes de proponerlo, para no inventar firmas que no existen):

1. **`phaseGate`** -- la única pieza que falta en `Qubits.java` (una
   puerta de fase `R_k = diag(1, e^(2*pi*i/2^k))`, mismo patrón que
   `pauliZ()`/`pauliY()` pero con `Complex` de parte imaginaria no nula).
2. **QFT de 1 qubit** (caso trivial, `= hadamard()`) -- para fijar la
   fórmula antes de complicarla.
3. **QFT de 2 qubits a mano** -- `H` + fase controlada (`controlledGate()`)
   + `SWAP` final (montable con 3 `controlledGate(pauliX(),...)`, sin
   necesitar una puerta `SWAP` nueva) -- verificar contra la DFT clásica de
   tamaño 4 (posible comparación con `com.ipserc.arith.signal.Fourier`,
   sin decidir aún cómo).
4. **Generalización a `n` qubits** (bucle `for j`/`for k>j`).
5. **Verificación + documentación** -- batería `TestComplex/TestQFT01.java`
   (patrón `OK`/`FAIL` habitual) + `quantum_doc/18_QFT.md` si procede.

### SESIÓN PAUSADA — Trigesimoctava sesión (15 agosto 2026), a petición del
usuario ("Paramos por ahora... Cuando vuelva a conectar me recuerdas por
donde seguir")

**Punto de retomada EXACTO**: Etapa 1 del plan de arriba, sin empezar --
`phaseGate` NO está escrita todavía (ni por el usuario ni por Claude, a
propósito: el usuario quiere escribirla él mismo). La próxima sesión debe
retomar ofreciendo confirmar la firma/estilo de `phaseGate` antes de que el
usuario escriba el código, tal y como quedó planteado.

**Estado del repo al pausar**: commit `2029235` pusheado a `origin/master`
a petición del usuario (verificar con `git fetch`+`git status` al
retomar). Sin tocar (patrón habitual, ediciones del usuario en paralelo):
`Claude/ClaudeRevisionComplexArith.txt`; `.claude/`/`Claude/Commands.txt`
siguen sin trackear; varios `.pdf`/`.html` nuevos sueltos en `quantum_doc/`
(incluido uno nuevo, `16_experimentos_guiados.pdf`, generado por el usuario
aparte); `src/TestComplex/TestQuantum01.java` sin trackear desde antes de
esta sesión, sin investigar (no es de Claude, no tocado).

Ningún hallazgo de código nuevo esta sesión -- fue una sesión puramente de
aprendizaje/documentación/planificación.

### SESIÓN PAUSADA — Trigesimoséptima sesión (13-14 agosto 2026), la más larga hasta ahora, a petición del usuario ("Paramos por ahora. Guarda todo el contexto... Cuando vuelva a conectar me recuerdas por donde seguir")

**Resumen completo**, repartida en varias conversaciones seguidas, desde
`HEAD==ae50c17` hasta `HEAD==1c223b6`:

**Parte A (10 bloques)** — cierre de la hoja de ruta cuántica de 7
candidatos + extensiones: evolución temporal (+ bug real arreglado en
`Diagfactor.diagonalize()`), teletransportación, `BellTest` generalizado a
n qubits, ruido/decoherencia (`Decoherence`, 5 canales de Kraus), esfera de
Bloch (cierra la hoja de ruta original), Deutsch-Jozsa, Bernstein-Vazirani,
Grover, teletransportación con ruido, Deutsch-Jozsa con ruido.

**Parte B** — oráculos ruidosos para Bernstein-Vazirani (`NoisyBernsteinVazirani`)
y para Grover (`NoisyGrover`); encadenar canales de `Decoherence` en una
ejecución (`applyChain()`), cierre explícito de la cadena de desarrollos a
petición del usuario; **guía de aprendizaje completa `quantum_doc/`** (17
documentos en español, un documento por clase, TODOS los ejemplos de código
verificados compilando/ejecutando de verdad); `Qubits.bra(ket)` (a petición
del usuario, para legibilidad); retomados 2 candidatos más ("ruido por
iteración en Grover" -- `NoisyGrover.searchPerIteration()` -- y "encadenar
canales dentro de un `Noisy*` concreto" -- `NoisyDeutschJozsa.probabilityAllZeroChain()`)
con hallazgos genuinos verificados numéricamente en ambos.

**Parte C** — multiplot en la capa de plotting (`GnuplotMultiPlot`),
candidato descartado explícitamente varias sesiones por asumirse un cambio
arquitectónico mayor; investigado el código real con `EnterPlanMode` antes
de decidir, resultó ser una extracción de bajo riesgo. Ejemplo comentado
`plotFuncMultiPlot01.java` creado y ejecutado en vivo a petición del usuario.

**Parte D** — mantenimiento de repositorio: `README.md` reescrito (sección
`com.ipserc.arith.quantum` añadida, `com.ipserc.arith.plot` actualizado);
`VERSION` `1.1→1.2`; **licencia cambiada a MIT** (el repo tenía `LICENSE`=GPLv3
y `LICENSE.md`=AGPLv3 contradictorias, ninguna mencionada en el README);
**topics de GitHub actualizados** vía `gh repo edit` (quitados 4 de bajo
tráfico, añadidos 6 nuevos -- `java`, `quantum-computing`,
`quantum-simulation`, `linear-algebra`, `laplace-transform`, `z-transform`
-- 20/20, el máximo de GitHub).

**Parte E** — `TestFilter04.java`/`plotFunc09.java` arreglados (candidato
arrastrado desde la Trigesimotercera sesión): `plotFunc09.java` sin ningún
bug, solo le faltaba el dato (localizado por el usuario en
`workspace-python`, copiado a la ruta que `TestScratchPaths` ya esperaba).
`TestFilter04.java` (datos de Fourier de 2020 en otra máquina, sin subir a
la nube, irrecuperables) reescrito para generarlo todo en Java, reconectando
`func14()..func18()` (sin llamador hasta entonces) con `Fourier.filter()`/
`.convolution()` -- con un hallazgo real durante la verificación (un
comentario que asumía "deberían coincidir" resultó falso, corregido con la
explicación real: convolución circular vs lineal/causal).

**Parte F (esta, la última)** — cierre de sesión: memoria persistente
actualizada (`complexarith_continuity_doc`, `complexarith_quantum_package_notes`,
`complexarith_test_scratch_paths`, `complexarith_gnuplot_replacement`,
`complexarith_javac_path_and_scratch_setup`, ver detalle de cada una en su
propio fichero); `~/.bashrc` del usuario actualizado a petición suya para
que `javac`/`java` (JDK 21) y `gh` (GitHub CLI) queden en el `PATH` de
cualquier terminal interactiva nueva, sin tener que exportarlo a mano cada
vez (verificado con `bash -li`; el guard "no interactivo → no hacer nada"
de `.bashrc` significa que este cambio NO se aplica retroactivamente dentro
de la sesión de Bash tool ya en marcha, pero sí a partir de la próxima
terminal/sesión que se abra).

**Lección de proceso nueva de esta sesión**: `$HOME` de Bash (Git Bash/MSYS)
NO es `user.home` de Java (`/c/cygwin64/home/josel` vs `C:\Users\josel`) --
error real cometido copiando el dato de `plotFunc09.java` a la ruta
equivocada antes de detectarlo. Ver `[[complexarith_javac_path_and_scratch_setup]]`.

Paquete `com.ipserc.arith.quantum` al cierre de la sesión: **16 clases** --
`Qubits`, `BellTest`, `DensityMatrix`, `TimeEvolution`, `Teleportation`,
`Decoherence`, `BlochSphere`, `DeutschJozsa`, `BernsteinVazirani`, `Grover`,
`NoisyTeleportation`, `NoisyDeutschJozsa`, `NoisyBernsteinVazirani`,
`NoisyGrover` (14 -- las 2 restantes de la cuenta de 16 son `GnuplotMultiPlot`
y la guía `quantum_doc/`, ajenas al paquete Java en sí pero parte del mismo
bloque de trabajo).

**Estado del repo al pausar**: `master`==`origin/master`==`1c223b6`. Sin
tocar (ediciones del usuario en paralelo, patrón habitual):
`Claude/ClaudeRevisionComplexArith.txt`; `.claude/`/`Claude/Commands.txt`
siguen sin trackear, sin investigar; varios `.pdf`/`.html` sueltos en
`quantum_doc/` (generados por el usuario aparte, no tocados).

**Sin punto de retomada pendiente** de trabajo en curso. Candidatos abiertos
para la próxima sesión, ninguno urgente:
1. Envoltorios de conveniencia sobre `GnuplotMultiPlot` en capas superiores
   (p.ej. Re/Im/Mod/Pha como multiplot 2×2 automático en `MatrixComplexPlot`).
2. `PlotStyle` en `plotRe`/`plotIm`/`plotMod`/`plotPha(List<MatrixComplex>,...)`.
3. `.claude/` y `Claude/Commands.txt` -- siguen sin trackear, sin investigar
   (candidato arrastrado muchísimas sesiones).
4. Diagonalización genérica del operador de medida en `BellTest`.
5. Si el usuario sigue leyendo `quantum_doc/`, puede volver con preguntas
   de aprendizaje sobre cualquier concepto -- no es un "candidato de
   código", es simplemente continuar la conversación pedagógica donde la
   dejó.
6. Cualquier otra cosa que el usuario traiga.

## Continuación de la Trigesimoctava sesión (16 agosto 2026) -- QFT completa: `phaseGate` + Etapas 2-5 + `QFT.java` (commits pendientes de crear)

Retomada exactamente en el punto de pausa (Etapa 1, `phaseGate` sin escribir). Sesión
enteramente guiada por el usuario -- Claude como tutor, confirmando firmas y explicando el
porqué de cada pieza antes de que el usuario escribiera el código él mismo, tal y como quedó
pactado al pausar la Trigesimoctava sesión.

**Etapa 1 -- `Qubits.phaseGate(k)`** (`VERSION` `1.3→1.4`): puerta `R_k = diag(1,
e^(2*pi*i/2^k))`, escrita por Claude a petición explícita del usuario ("escríbelo tú mientras yo
lo pruebo") tras acordar la firma. Guard `k<0 -> IllegalArgumentException`, sin `try`/`catch`
envolvente -- se discutió con el usuario por qué un `try` no tenía sentido aquí (no hay ninguna
excepción ajena que capturar, solo una validación de entrada que lanza directamente) y se acordó
seguir el mismo patrón `if+throw` que ya usa el resto de `quantum/` (`DeutschJozsa.oracle()`,
`Grover.oracle()`, etc.).

**Etapa 2 -- QFT de 1 qubit**: verificado que la fórmula literal de la QFT para `N=2` coincide
exactamente con `Qubits.hadamard()` (razonado en detalle por qué: con 1 solo qubit no hay ningún
otro qubit `k>j` sobre el que iterar, así que el bucle de fases controladas queda vacío -- la
fase controlada es la pieza que mezcla el valor de un qubit en la rotación de otro, y con 1 solo
qubit no hay "otro" con quien mezclarse).

**Etapa 3 -- QFT de 2 qubits a mano** (en `TestComplex/TestQuantum_QFT01.java`, escrito por el
usuario con ayuda de Claude): `h0`/`h1` (Hadamard local a cada qubit vía `operatorOnQubit`),
`cphase` (`controlledGate(phaseGate(2), control=1, target=0, 2)`), y un `SWAP` final montado con
3 `controlledGate(pauliX(),...)` encadenados (identidad `CNOT-CNOT-CNOT`, sin puerta `SWAP`
dedicada en `Qubits`). Se explicó por qué el `SWAP` es imprescindible (el circuito, tal y como
está construido, calcula los bits de salida en orden invertido respecto a la fórmula -- hecho
estándar de la QFT, no un arreglo cutre) y por qué se usa `pauliX` para montarlo (es literalmente
la puerta `NOT` cuántica, y `CNOT=controlledGate(pauliX(),...)` ya existía). Verificado contra
`QFTmatrix(2)` -- **OK**. A petición explícita del usuario, este bloque manual se **conserva tal
cual** aunque quede téncicamente redundante con el caso `n=2` del generalizador de la Etapa 4 --
"me parece muy importante porque es muy didáctico".

**Etapa 4 -- generalización a `n` qubits** (`QFTCircuit(N)`, escrito por el usuario): tras
repasar a mano el caso `n=3` (el usuario adivinó correctamente que hacían falta `h0`,`h1`,`h2`,
no solo `h0`/`h1`) y la fórmula correcta del índice de fase `R_(k-j+1)` (no `R_N`, coincidencia
que solo funciona para el caso particular `n=2`), el usuario pidió ayuda explícita para el bucle
genérico ("me da pereza programar los arrays de h_n") -- Claude escribió `QFTCircuit(N)` (bucle
doble `for j`/`for k>j` con `phaseGate(k-j+1)`, más un bucle de `SWAP` que recorre `i<n/2`,
dejando el qubit central de un `n` impar sin tocar automáticamente). Verificado `n=1,2,3,4`
contra `QFTmatrix(N)` -- **6/6 OK**. Revisión posterior encontró una etiqueta de `check()` que
usaba la variable equivocada (`N` en vez de `i`, arrastrada de la Etapa 3, hacía que los 4
mensajes de la Etapa 4 dijeran todos "QFT(2 qubits)" aunque la comparación en sí fuera correcta)
-- corregida por el propio usuario.

**Clase permanente `com.ipserc.arith.quantum.QFT`** (nueva, `VERSION 1.0`): a petición del
usuario, `QFTCircuit`/`QFTmatrix` del fichero de aprendizaje se extrajeron a una clase del
paquete siguiendo el mismo patrón que `DeutschJozsa`/`Grover`/`BernsteinVazirani` --
`QFT.circuit(n)` (la construcción por puertas, documentada explícitamente como "así se haría en
un ordenador cuántico real") y `QFT.matrix(n)` (la fórmula literal, documentada como "el
solucionario, NO la forma práctica de calcularlo"). Renombradas sin alias de compatibilidad
(clase nueva, no hacía falta) y añadido el guard `n<1` que le faltaba a la versión de
aprendizaje, para quedar consistente con el resto del paquete. `TestComplex/TestQuantum_QFT01.java`
se deja intacto como registro pedagógico independiente, a petición explícita del usuario --
**no** se recablea para llamar a la clase nueva.

**Verificación -- `TestComplex/ScratchQFTAudit01.java`** (nuevo, conservado, **6/6 OK**):
`circuit(n)` unitaria (`U·U†=U†·U=I`) `n=1..6`; `circuit(n)==matrix(n)` `n=1..6`; `circuit(n)`
aplicada a `|0...0>` da la superposición equitativa exacta con fase EXACTAMENTE `0` (precisión
completa de `double`, no solo tolerancia); `circuit(n)|j>` coincide con la columna `j` de
`matrix(n)` para todo `j`, `n=2..4` (confirma que también funciona como transformación de
estado real, no solo como matriz abstracta comparada con otra matriz); `circuit()`/`matrix()`
fallan alto ante `n<1`. Recompilación fresca completa del paquete `quantum` (incluidos los 2
ficheros de test nuevos/tocados) limpia, sin warnings nuevos.

**Bloque final -- "¿dónde se usaría la QFT?"** (pregunta exploratoria, respondida en 2-3 frases
con recomendación y tradeoff, sin implementar): 2 candidatos presentados -- (A) puente con
`com.ipserc.arith.signal.Fourier` (aplicar `QFT.circuit(n)` a un estado periódico y comparar con
la `DFT()` clásica, corto de implementar, muy didáctico pero "de juguete", sin ventaja cuántica
real) recomendado como siguiente paso corto; (B) Estimación de Fase Cuántica / QPE (el uso
genuino de la QFT en computación cuántica, bloque de Shor/química cuántica, pero requiere
control-U elevado a potencias y la QFT INVERSA, que todavía no existe) como candidato más grande
y ambicioso, aparcado sin decidir.

**Estado del repo al pausar**: commits de esta sesión pendientes de crear y pushear (a
continuación, en el cierre de sesión). Sin tocar (patrón habitual, ediciones del usuario en
paralelo): `.claude/`/`Claude/Commands.txt` siguen sin trackear; varios `.pdf`/`.html` sueltos
en `quantum_doc/`, no tocados.

### SESIÓN PAUSADA — continuación de la Trigesimoctava sesión (16 agosto 2026), a petición del
usuario ("Tengo que parar aquí muy a mi pesar, esto me emociona... Cuando vuelva a conectar me
recuerdas por donde seguir")

**Punto de retomada EXACTO**: decidir entre los 2 candidatos del bloque final, ninguno empezado:
1. **Puente con `Fourier` clásico** (recomendado por Claude como primer paso, más corto) --
   aplicar `QFT.circuit(n)` a un estado que codifique una señal periódica discreta y comparar con
   `com.ipserc.arith.signal.Fourier.DFT()`.
2. **Estimación de Fase Cuántica (QPE)** -- más grande, uso genuino de la QFT (Shor, química
   cuántica), pero necesita 2 piezas que no existen todavía: un control-U genérico elevado a
   potencias, y la QFT INVERSA (`QFT.circuit(n).adjoint()` bastaría, ya que es unitaria -- pero
   no está probado ni documentado como tal todavía).

**Candidato pendiente, sin urgencia, de sesiones anteriores** (arrastrado, no tocado esta
sesión): `quantum_doc/18_QFT.md` -- documentación de la QFT en el mismo formato que los otros 17
documentos de la guía, ofrecida por Claude al cerrar la Etapa 5 pero explícitamente no
priorizada por el usuario frente a seguir con la implementación.

**Lección de proceso de esta sesión**: cuando el usuario pide "añade un try para cazar los k
negativos", conviene distinguir entre "validación de entrada que lanza directamente" (`if`+
`throw`, lo que hacía falta aquí) y un `try`/`catch` genuino (solo tiene sentido si hay una
excepción ajena que capturar) -- explicarlo en vez de escribir un `try` vacío sin función mejoró
el resultado y quedó confirmado por el usuario.

Paquete `com.ipserc.arith.quantum` al cierre de la sesión: **15 clases** -- las 14 de la sesión
anterior más `QFT` (nueva).

## Continuación de la Trigesimoctava sesión (17 agosto 2026) -- candidato 1 del bloque final:
puente con `Fourier` clásico, decidido y cerrado

Retomada exactamente en el punto de pausa: decidir entre los 2 candidatos del bloque final de la
sesión anterior (puente con `Fourier` vs QPE). El usuario eligió el puente (candidato recomendado,
más corto).

**Puente QFT ↔ DFT clásica** (`src/TestComplex/TestQuantum_QFTBridge01.java`, nuevo, commit
`53a43a6`): aplicar `QFT.circuit(n)` como matriz de álgebra lineal a un vector de `N` muestras
discretas (sin normalizar a estado físico -- ejercicio de álgebra, no preparación de estado) y
compararlo contra `com.ipserc.arith.signal.Fourier.DFT()`. Hallazgo genuino durante el diseño,
razonado antes de escribir el test: `QFT.matrix(n)` usa `M[k][j] = (1/sqrt(N)) * e^(+2*pi*i*j*k/N)`
(signo positivo en el exponente) -- el mismo signo que `Fourier.IDFT()`, NO el de `Fourier.DFT()`
(signo negativo, sin normalizar). No es una coincidencia ni un bug: es la convención estándar de la
QFT tal y como aparece en Nielsen & Chuang, elegida así porque en algoritmos cuánticos (QPE, Shor)
es la QFT INVERSA (`QFT†`, signo negativo) la que se usa para extraer información de fase -- mismo
signo que `Fourier.DFT()`. Por tanto, para comparar contra `Fourier.DFT()` hay que aplicar
`circuit(n).adjoint()` (QFT inversa, unitaria -- ya verificado en `ScratchQFTAudit01`), no
`circuit(n)` directamente. Verificado en 2 direcciones, `n=1..5` qubits, con una señal periódica
discreta **genuinamente compleja** (no solo real, para que ambos signos del exponente se ejerciten
de verdad y no coincidan por casualidad de simetría conjugada): (1) `circuit(n).adjoint()·x`,
escalado por `sqrt(N)`, == `Fourier.DFT(x)`; (2) `circuit(n)·DFT(x)`, escalado por `1/sqrt(N)`,
recupera las muestras `x` originales (viaje de vuelta, confirma que la QFT hacia adelante
implementa, salvo escala, la IDFT clásica). **10/10 OK**.

Beneficio colateral explícito para el candidato QPE (aparcado, no retomado esta sesión): este puente
ya deja verificado en la práctica que `circuit(n).adjoint()` es la QFT inversa que hace falta para
QPE, con la convención de signo correcta confirmada.

**Estado del repo al pausar**: commit `53a43a6` pusheado a `origin/master` (verificar con
`git fetch`+`git status` al retomar). Sin tocar (patrón habitual, ediciones del usuario en
paralelo): `Claude/ClaudeRevisionComplexArith.txt`; `src/TestComplex/TestQuantum_QFT01.java`
(renombrado `QFTcircuit`→`qftCircuit` + texto de resumen final); `src/TestComplex/TestFilter02.java`
(tocado, sin investigar); `src/TestComplex/TestQuantum_QFTBridge01.java` (el usuario añadió una
llamada `plotDFTAsync()` tras el commit, sin comprobar aún); `.claude/`/`Claude/Commands.txt`
siguen sin trackear; varios `.pdf`/`.html` sueltos en `quantum_doc/`, no tocados.

**Sin punto de retomada de trabajo en curso.** Candidato abierto para la próxima sesión: (B)
Estimación de Fase Cuántica (QPE) -- el uso genuino de la QFT (Shor, química cuántica), necesita
control-U elevado a potencias (nuevo) y la QFT inversa (`circuit(n).adjoint()`, ya verificada como
tal por este puente).

## Trigesimonovena sesión (19 agosto 2026) -- regla permanente de commit automático + revisión completa de `com.ipserc.arith.signal` + candidato QPE CERRADO (commits `8f71672`, `8d51943`, `b7461f0`)

Retomada leyendo el cierre de la sesión anterior (candidato QPE, sin empezar). Sesión con Claude
como implementador directo (sin modo tutor esta vez, a diferencia de la QFT), encadenó 4 bloques.

**Bloque 1 -- regla permanente nueva**: a petición explícita del usuario ("a partir de ahora haz
commit de mis cambios, si han compilado correctamente"), se adopta como regla PERMANENTE (no solo
de esta sesión): compilar el proyecto y, si compila limpio, commitear los cambios pendientes del
usuario sin esperar confirmación adicional cada vez -- coherente con el resto de permisos amplios
ya concedidos (tests, worktrees, commits locales). Si no compila, no se commitea. Aplicada de
inmediato sobre 4 ficheros que el usuario había dejado sin commitear en Eclipse en paralelo
(`TestFilter02.java` Sync→Async, `TestQuantum_QFT01.java` renombrado `QFTcircuit`→`qftCircuit`,
`TestQuantum_QFTBridge01.java` con `plotDFTAsync()` añadida, y el propio `ClaudeRevisionComplexArith.txt`)
-- compilado limpio, commit `8f71672`, pusheado a petición del usuario.

**Bloque 2 -- revisión completa de `com.ipserc.arith.signal`** (a petición explícita del usuario,
"revisa si sus métodos están correctamente definidos"), delegada a un agente de solo lectura sobre
las 4 clases del paquete (`Fourier.java`, `Sigfunc.java`, `Laplace.java`, `Z.java`). Hallazgos:

- **Bug confirmado por ejecución** (no solo lectura): `Sigfunc.ramp()`/`ramp0()` (Javadoc "triangle")
  en realidad generaban un diente de sierra discontinuo (salto de `2*y1` en cada periodo); `saw()`/
  `saw0()` (Javadoc "sawtooth") en realidad generaban un triángulo continuo -- los nombres estaban
  cruzados respecto a la forma de onda real.
- **Duplicación clara**: `Sigfunc.U(Complex,double)` == `Sigfunc.step(Complex,double)` cuerpo
  idéntico; `eval(Complex,e_operator,boolean)` triplicado idéntico en `Fourier`/`Laplace`/`Z`.
- **Sospechoso, sin confirmar como bug, dejado tal cual**: heurística de `offset` en
  `Fourier.serialize()/calc()` (compensa un desajuste matemático no justificado, solo cerca de un
  punto medio, sin verificar en más puntos); comparación `separator == ""`/`!= ""` por referencia en
  vez de `.equals()` en `Fourier`/`Laplace`/`Z` (funciona hoy porque siempre se pasa el literal
  interned, pero es frágil); `Fourier.plus/minus/convolution` sin validar tamaños entre señales
  (`plus`/`minus` fallan alto si `this.N>signal.N`, aceptable; pero dejan muestras sin inicializar en
  el caso contrario).
- **Ya auditado y correcto**: DFT/IDFT/FFT, filtros de Fourier (band-pass/delta/slope), DLT/IDLT de
  Laplace, DZT/IDZT/`calc()` de Z.

A petición del usuario, se arregló el bug confirmado y la duplicación de bajo riesgo (`U`/`step`) --
NO se tocó nada de lo "sospechoso sin confirmar" (queda como candidato aparte). Decisión tomada tras
comprobar TODOS los llamadores de `ramp`/`ramp0`/`saw`/`saw0` en el repo (ninguno depende de la forma
exacta, solo de acotación/periodicidad): se corrigió intercambiando los NOMBRES (no las fórmulas) para
que cada uno describa su comportamiento real, sin alias de compatibilidad. `U()` pasó a delegar en
`step()` (canónico, tiene familia de 3/4 argumentos). `Sigfunc VERSION` `1.3→1.4`. Recompilado y
verificado (bateria `ScratchSignalAudit01`/`ScratchSigfuncAudit01`, todo OK) antes de commitear.
Commit `8d51943`, pusheado a petición del usuario.

**Bloque 3 -- candidato QPE (Estimación de Fase Cuántica) CERRADO**: nueva clase permanente
`com.ipserc.arith.quantum.QPE` (`VERSION 1.0`) -- `circuit(t, U)` construye el circuito completo
sobre un registro de `t+1` qubits (registro de conteo de `t` qubits primero, qubit autovector al
final): Hadamard en el registro de conteo, controlled-`U^(2^(t-1-j))` desde cada qubit de conteo `j`
hacia el autovector (usa `MatrixComplex.power(int)`, ya existente, sobre `U` antes de pasarlo a
`Qubits.controlledGate(...)`), y QFT inversa (`QFT.circuit(t).adjoint()` extendida al espacio
completo vía `kroneckerprod` con `I_2`) sobre el registro de conteo. `countingProbabilities(t, U,
autovector)` aplica el circuito a `|0>^t ⊗ autovector` y devuelve las probabilidades marginales del
registro de conteo.

**Hallazgo real durante la construcción, verificado empíricamente (no solo razonado)**: el primer
intento emparejó el qubit de conteo `j` con la potencia `U^(2^j)` (orden "natural" ingenuo) -- la
matriz resultante era unitaria pero el índice de máxima probabilidad salía incorrecto (para `t=2`
daba `[0, 0.25, 0.5, 0.25]` en vez de concentrarse en `1`). Corregido invirtiendo el emparejamiento a
`U^(2^(t-1-j))`: el qubit de conteo MSB-first más significativo debe llevar la potencia MÁS ALTA. El
orden del `kroneckerprod` (QFT inversa a la izquierda, identidad del qubit autovector a la derecha,
porque el registro de conteo ocupa los primeros `t` qubits) resultó correcto a la primera.

**Verificación** -- `TestComplex/TestQuantum_QPE01.java` (nuevo, conservado): `U=Qubits.phaseGate(k0)`,
autovector `Qubits.ket1()` (autovalor `e^(2*pi*i/2^k0)`, fase `theta=1/2^k0`), con `t=k0` para que
`theta` sea exactamente representable en `t` bits (sin ambigüedad de redondeo, mismo criterio que se
usó para verificar la fase exacta de `QFT.circuit(n)|0...0>`). Casos `k0=t=2` (theta=1/4) y `k0=t=3`
(theta=1/8): ambos colapsan al índice esperado (`j=1`) con probabilidad EXACTAMENTE `1.0`, resto de
índices en `0`. Unitariedad de `circuit(t,U)` verificada en ambos casos (tolerancia `1e-9`).
**8/8 OK**, recompilado y ejecutado de forma independiente (no solo confiado del agente) antes de
commitear. También se corrigió, antes del commit, una inconsistencia en el Javadoc de la clase (un
comentario decía literalmente "el exponente es `2^j`, NO `2^(t-1-j)`" cuando el código ya usaba
`2^(t-1-j)` -- resto sin actualizar de la primera iteración fallida). Commit `b7461f0`, pusheado a
petición del usuario.

**Bloque 4 (este, el de cierre)**: memoria persistente actualizada (`complexarith_continuity_doc`,
`complexarith_quantum_package_notes`, y una memoria nueva, `feedback_commit_automatico_tras_compilar`,
para la regla permanente del Bloque 1); este documento actualizado.

**Estado del repo al pausar**: `master`==`origin/master`==`b7461f0`. Sin tocar (patrón habitual,
ediciones del usuario en paralelo): `Claude/ClaudeRevisionComplexArith.txt`;
`src/TestComplex/TestQuantum_QFTBridge01.java` (el usuario cambió el rango del bucle de `n=1..5` a
`n=10..15` tras el commit `8f71672` -- NO ejecutado como parte de la verificación de esta sesión por
el coste de matrices densas `2^15 x 2^15`, ver `[[complexarith_dense_matrix_perf_timeout]]`; solo
compilación comprobada); `.claude/`/`Claude/Commands.txt` siguen sin trackear; varios `.pdf`/`.html`
sueltos en `quantum_doc/`, no tocados.

**Sin punto de retomada de trabajo en curso.** Candidatos abiertos para la próxima sesión, ninguno
urgente:
1. Los 3 hallazgos "sospechosos sin confirmar" de `com.ipserc.arith.signal` (Bloque 2): heurística de
   `offset` en `Fourier.serialize()/calc()`; comparación `==`/`!=` en `separator` (Fourier/Laplace/Z);
   falta de validación de tamaños en `Fourier.plus/minus/convolution`. Y la duplicación de `eval()`
   triplicado en Fourier/Laplace/Z (limpieza, no bug).
2. `src/TestComplex/TestQuantum_QFTBridge01.java` con el rango `n=10..15` sin ejecutar/revisar
   (edición del usuario en paralelo).
3. `.claude/` y `Claude/Commands.txt` -- siguen sin trackear, sin investigar (candidato arrastrado
   muchísimas sesiones).
4. Con QFT + puente + QPE cerrados, no hay ningún candidato cuántico concreto pendiente dentro del
   Rol Física/Mecánica Cuántica -- cualquier siguiente paso (p.ej. Shor completo usando QPE, más
   candidatos de la doble rendija, u otra cosa) queda a que el usuario lo traiga.
5. Cualquier otra cosa que el usuario traiga.

## Cuadragésima sesión (23-24 agosto 2026) -- signal.java cerrado, 2 paquetes nuevos (`mechanics`, `vectorcalculus`, `rf`), 17 commits, pushed

Retomada leyendo el cierre de la Trigesimonovena sesión (los 3 hallazgos sospechosos de
`com.ipserc.arith.signal`, sin decidir). El usuario pidió resolverlos directamente. Sesión larga,
varios bloques encadenados, Claude como implementador directo en todos.

**Bloque 1 -- los 3 hallazgos de `signal.java` CERRADOS (commit `4a19c3a`)**: verificados por
ejecución con scratches dedicados antes de tocar nada (no conservados).
- **Bug real, más grave de lo sospechado**: `Fourier.calc()` reconstruía una parte imaginaria
  completamente espuria (con `cos(pi*z)` el residuo imaginario salía exactamente `sin(pi*z)`,
  magnitud hasta 1.0; con fase desplazada, hasta 1.25 de error) porque `series` solo integra
  `n=0..order` (nunca negativo) y `calc()` sumaba cada término entero en vez de solo su parte
  real (equivalente a añadir el conjugado en `-n`, válido para señal real por `C(-n)=conj(Cn)`).
  El término `n=0` además se duplicaba dos veces (una al guardarlo, otra en `calc()`) en vez de
  deshacer la primera. `setOffset()`/`isContinuous()` (que intentaban compensar con una constante
  evaluada en un único punto) no podían arreglarlo porque el error real varía con el punto --
  eliminados junto con el campo `offset`. Arreglado tomando `new Complex(term.rep(),0)` en vez de
  `term`, y dividiendo (no multiplicando) por 2 el término `n=0`. Verificado a precisión de
  máquina (`~1e-11`) en todo el dominio, función par, fase desplazada y media no nula.
- `separator == ""`/`!= ""` por referencia → `.equals("")` en los 9 sitios (3 cada una de
  Fourier/Laplace/Z).
- `Fourier.plus()`/`minus()`: ahora lanzan `IllegalArgumentException` si `signal.N != this.N`.
  `convolution()` revisado aparte y dejado tal cual -- sus índices ya están acotados de forma
  segura, el tamaño distinto entre señal y filtro es diseño válido, no bug.

**Bloque 2 -- verificación por ejecución de ediciones del usuario en paralelo** (commits `c8bdfbe`,
`d3c0c9d`), a petición explícita ("no excluyas los ficheros que modifico yo en las
recompilaciones"): `TestFilter02.java` (`samplefreq` 12000→24000 del usuario resultó impráctico,
24000 no es potencia de 2 y disparaba el camino O(n²) de la DFT, >70s por transformada -- cambiado
a 16384, la potencia de 2 más próxima, verificado bajar a milisegundos); `TestQuantum_QFTBridge01`
(rango `n=10..15`→`n=1..6`, verificado 12/12 OK). Lección de proceso guardada en
`[[feedback_verificar_ejecucion_cambios_usuario]]`.

**Bloque 3 -- análisis espectral en `Fourier`** (commits `b06c654`, `92e41f2`): `SpectralComponent`
(frecuencia/amplitud/fase), `getSpectralComponents()`/`(threshold)` (filtra y ordena
descendente), `plotSpectralComponentsSync/Async`. Verificado con señal de 2 tonos: picos exactos
en las frecuencias esperadas, proporción de amplitud correcta, orden descendente. `TestFilter02a`
lo ejercita sobre la señal FM real de `TestFilter02` (banda ancha, ~4800 componentes
significativas -- verificado que las que sobreviven a un filtro paso-banda caen todas dentro de
la banda esperada).

**Bloque 4 -- nuevo Rol Mecánica Clásica/Lagrangiana, `com.ipserc.arith.mechanics`** (8 commits):
a petición del usuario, "primero 1 [caso concreto] y después de probar 2 [motor genérico]",
luego "los pasos que has propuesto" (péndulo doble, Hamiltoniano, visualización), luego
"Acción" y "F=m·a". Detalle completo en `[[complexarith_mechanics_package_notes]]`, resumen:
- `HarmonicOscillator` (`d9477a0`): caso concreto derivado a mano, RK4 propio escrito desde cero
  (no existía ningún integrador de EDOs en el repo). 5/5 OK, trayectoria vs. analítica ~1e-11,
  energía conservada ~1e-13.
- `LagrangianSystem` (`fa3371f`): motor genérico de Euler-Lagrange por diferenciación numérica
  (diferencias finitas centradas, alternativa de autodiff/simbólico explicada y descartada con el
  usuario antes de construirlo). 6/6 OK en oscilador armónico, 2 osciladores acoplados y péndulo
  no lineal.
- `DoublePendulum` (`66c1485`): primer sistema con matriz de masas dependiente de `q` y términos
  de Coriolis genuinos -- nunca resuelto a mano en la clase de producción, solo en el test
  (resolución por Cramer). 3/3 OK, energía conservada en trayectoria caótica de 20000 pasos, más
  `plotTrajectorySync/Async`.
- `HamiltonianSystem` (`822fb5e`): transformada de Legendre + ecuaciones de Hamilton. 4/4 OK, `H`
  coincide con fórmulas de libro de texto a precisión de máquina, trayectoria cruzada con
  `LagrangianSystem`.
- `action()` en `LagrangianSystem` (`9af6c7f`): `S=∫L dt`, y verificación directa del principio de
  Hamilton -- primera variación nula en la trayectoria física, término de 2º orden escala
  EXACTAMENTE `4x` al doblar `eps` (curvatura cuadrática genuina). 3/3 OK.
- `NewtonianSystem` (`222dd76`): F=m·a, cierra el trío Newton/Lagrange/Hamilton. 5/5 OK, coincide
  con Lagrange para fuerza conservativa y reproduce caída libre con rozamiento (disipativa, caso
  que `LagrangianSystem` en este paquete no puede expresar) a precisión de máquina.

**Bloque 5 -- nuevo paquete `com.ipserc.arith.vectorcalculus`** (2 commits): a petición del
usuario ("crea el gradiente, la divergencia y el rotacional"), `VectorCalculus.gradient/
divergence/curl` (`695866c`, 6/6 OK, incluidas 2 identidades universales del cálculo vectorial --
`curl(grad)=0`/`div(curl)=0`, verificación más fuerte que casos concretos) y `laplacian()`
(`a3f5239`, "el operador Newtoniano" de teoría del potencial -- verificado que el potencial
newtoniano `1/r` es armónico fuera del origen). Detalle en
`[[complexarith_vectorcalculus_package_notes]]`.

**Bloque 6 -- nuevo Rol RF/Microondas, `com.ipserc.arith.rf`** (3 commits): a petición del
usuario, un filtro de guía de onda de RF modelado desde las ecuaciones de Maxwell (no desde
tablas de síntesis). Detalle en `[[complexarith_rf_package_notes]]`:
- `RectangularWaveguide` (`4081c3a`): modo TE10 derivado de Maxwell por separación de variables.
  Verificado que los campos cumplen Maxwell DE VERDAD -- `curl(E)=-mu*dH/dt`/`curl(H)=eps*dE/dt`
  con `VectorCalculus` (capstone que conecta ambos paquetes nuevos) y `div=0`, con una guía WR-90
  real, errores ~12 órdenes de magnitud por debajo de la escala física. 5/5 OK.
- `EvanescentModeFilter` (`46c40ed`): filtro paso banda genuino, resonador Fabry-Perot en guía de
  onda (barrera evanescente-cavidad-barrera evanescente) sobre la física de Maxwell, parámetros
  localizados por barrido numérico (no adivinados). 5/5 OK: sin pérdidas a `~1e-14`, resonancia
  con transmisión casi total, forma de paso banda asimétrica (física real, caracterizada antes de
  fijar el test).
- `TestRF_EvanescentFilter01` arreglado (`1df8161`, `fea7928`) tras cambios del usuario en la
  geometría de la barrera (`a2` probado en `0.5*a`, `0.17*a`, `0.25*a`): el barrido de resolución
  fija no encontraba resonancias muy estrechas (alta Q) -- se confirmó por ejecución que
  `EvanescentModeFilter` era correcto (el pico llega a `|S21|=1.0000000002` con búsqueda
  adaptativa) y se corrigió el TEST con `refinePeak()` (ventana decreciente, converge sea cual
  sea el ancho real del pico), verificado con los 3 valores de `a2`.

**Bloque 7 -- gestión de credenciales**: el `gh`/git push llevaban token de keyring expirado; el
usuario pegó un PAT nuevo en el chat para reautenticar. Se advirtió del riesgo de persistirlo en
texto plano (ya queda en el transcript local de la sesión de todas formas); el usuario pidió
guardarlo en memoria pese a la advertencia, luego cambió de opinión y se borró esa memoria --
la única guardada permanentemente es que `gh` quedó autenticado localmente como `ipserc`, sin el
token en sí.

**Estado del repo al cierre**: `master`==`origin/master`==`fea7928`, 17 commits de esta sesión
pusheados a petición del usuario. Sin tocar: `.claude/`/`Claude/Commands.txt` (sin trackear,
candidato arrastrado muchísimas sesiones); varios `.pdf`/`.html` sueltos en `quantum_doc/`.

**Sin punto de retomada de trabajo en curso.** Candidatos abiertos, ninguno urgente:
1. `com.ipserc.arith.mechanics`: doc de aprendizaje al estilo `quantum_doc/`; más sistemas
   (péndulo con soporte oscilante, cuerpo rígido); Noether/cantidades conservadas desde
   simetrías; disipación explícita (Rayleigh) en Hamilton/Newton.
2. `com.ipserc.arith.rf`: la opción 1 original (cavidades acopladas por iris, síntesis
   Chebyshev/Butterworth de manual) sigue disponible como comparación/alternativa si se retoma.
3. Duplicación `eval()` triplicado en `Fourier`/`Laplace`/`Z` (limpieza, no bug, arrastrada desde
   la Trigesimonovena sesión).
4. `.claude/`/`Claude/Commands.txt` sin trackear, sin investigar.
5. Cualquier otra cosa que el usuario traiga.

---

## Cuadragesimoprimera sesión (25 agosto 2026) -- `rf` ampliado (circular + síntesis clásica) + Shor completo, 7 commits, PUSHEADOS

Retomada leyendo `Claude/ComplexArithRev.md` (esta sección) y confirmando `HEAD==origin/master==
4d72c8a`. Dos cambios del usuario en paralelo verificados por ejecución y commiteados primero
(`TestRF_EvanescentFilter01`: `a2=0.25*a→0.45*a`, `nPoints=2000→2500`, commit `5d96b13`; luego una
tabla ASCII añadida por el usuario en el javadoc, commit `4705add`) -- ver
[[feedback_verificar_ejecucion_cambios_usuario]].

**Bloque 1 -- `com.ipserc.arith.rf` ampliado a guía circular** (a petición explícita: "¿se puede
analizar una guía circular con esto?"):
- `CircularWaveguide.java` (nueva, `VERSION 1.0→1.1`, commit `5914420`): modo TE11 (dominante
  circular) derivado de Maxwell igual que `RectangularWaveguide`/TE10, pero con separación de
  variables cilíndrica (`Hz=J1(kc·ρ)·cos(φ)·...` vía `Complex.besselJ`, ya existente en la
  librería) en vez de cartesiana. `kc=p'_11/a` localizado por BISECCIÓN sobre `J1'` (no
  hardcodeado), verificado contra el valor tabulado de referencia a `1e-9`. Verificado en
  `TestRF_MaxwellTE11_01` (nuevo, **7/7 OK**) con `VectorCalculus`, mismo patrón que el TE10:
  `curl(E)=-mu*dH/dt`, `curl(H)=eps*dE/dt`, `div(E)=div(H)=0`, muestreando varios radios Y
  ángulos (el TE11 depende de `phi`, a diferencia del TE10 rectangular).
- `WaveguideMode.java` (interfaz nueva, commit `d8e5ac6`): extrae la interfaz mínima que
  `EvanescentModeFilter` necesita (`propagationConstant`/`waveImpedanceTE`) para generalizar el
  filtro evanescente a CUALQUIER geometría sin duplicar la cascada ABCD.
  `RectangularWaveguide`/`CircularWaveguide` (`VERSION →1.1` ambas) la implementan sin cambio de
  comportamiento; `EvanescentModeFilter` (`VERSION 1.0→1.1`) generalizado para tomar
  `WaveguideMode` en su constructor. Verificado sin regresión (`TestRF_MaxwellTE10_01`,
  `TestRF_EvanescentFilter01`, `TestRF_MaxwellTE11_01`, **17/17 OK**) y con el filtro reutilizado
  literalmente sin cambios sobre guía circular en `TestRF_EvanescentFilterCircular01` (nuevo,
  **5/5 OK**).

**Bloque 2 -- filtro por síntesis clásica** (candidato aplazado varias sesiones, retomado a
petición explícita tras pedir que se explicara qué era):
`CoupledCavityFilter.java` (nueva, `VERSION 1.0`, commit `fffe404`): NO deriva de Maxwell, sino
del flujo de diseño de manual (Matthaei-Young-Jones/Pozar Sec. 8.6) -- prototipo Chebyshev paso
bajo (`chebyshevPrototype`, verificado A MANO contra la tabla estándar orden 3/0.5dB antes de
codificar) + inversores de impedancia + resonadores serie en cascada ABCD. **Hallazgo de diseño
real, no bug**: el modelo (pendiente de reactancia normalizada) es una aproximación de banda
estrecha -- el rizado medido converge al de diseño según `fbw→0` (verificado explícitamente en 5
anchos de banda), el test comprueba la CONVERGENCIA, no solo un umbral fijo. Verificado en
`TestRF_CoupledCavityFilter01` (nuevo, **12/12 OK**): prototipo contra tabla, sin pérdidas a
precisión de máquina, firma Chebyshev genuina (N picos de `|S21|` en banda), convergencia del
rizado, caída fuerte fuera de banda. `com.ipserc.arith.rf` cierra con **5 clases, 46/46 OK**.

**Bloque 3 -- Shor completo** (culmina la línea QFT→QPE de sesiones anteriores, a petición
explícita tras preguntar por dónde seguir en cuántica):
`Shor.java` (nueva, `VERSION 1.0`, commit `2e33f23`): `modularMultiplicationUnitary(a,N,m)`
(permutación unitaria `U_a|y>=|a*y mod N>`) + `findOrder(a,N,t)` (QPE + fracciones continuas +
verificación clásica) + `factor(N,a,t)`/`factor(N,t)` (postproceso estándar, con búsqueda
automática de `a`). Requirió generalizar infraestructura existente porque `U_a` actúa sobre un
registro de TRABAJO de varios qubits, no 1 solo: `Qubits.controlledBlockGate` (`VERSION
1.4→1.5`, generaliza `controlledGate` a un bloque contiguo, que ahora delega en ella -- DRY) y
`QPE.circuit(t,u,m)`/`countingProbabilities` (`VERSION 1.0→1.1`, generalizados a `m` qubits, los
overloads de 1 qubit delegan sin cambio de comportamiento, `TestQuantum_QPE01` reverificado
idéntico **8/8 OK**). Verificado en `TestQuantum_Shor01` (nuevo, **12/12 OK**) contra el ejemplo
canónico de manual (Nielsen & Chuang: `N=15, a=7`, orden `r=4`, elegido porque `r` divide `2^t`
exactamente -- distribución EXACTA del registro de conteo, no muestreo, test determinista).
`N=21` explorado y descartado del test formal por lentitud (dim~512, fuera del margen práctico de
`MatrixComplex` sin optimizar -- mismo límite ya conocido para Grover). `com.ipserc.arith.quantum`
cierra con **17 clases**, sin candidato cuántico pendiente.

**Estado del repo al cierre**: `master`==`origin/master`, 7 commits de esta sesión pusheados a
petición del usuario. Sin tocar: `.claude/`/`Claude/Commands.txt` (sin trackear, candidato
arrastrado); varios `.pdf`/`.html` sueltos en `quantum_doc/`.

**Sin punto de retomada de trabajo en curso.** Candidatos abiertos, ninguno urgente:
1. Dimensionado físico real del iris en `CoupledCavityFilter` (mapear cada `K` a un tamaño de
   apertura concreto -- requeriría full-wave EM o curvas empíricas, fuera del alcance actual).
2. `com.ipserc.arith.mechanics`: doc de aprendizaje al estilo `quantum_doc/`; más sistemas; Noether.
3. Duplicación `eval()` triplicado en `Fourier`/`Laplace`/`Z` (limpieza, no bug).
4. `.claude/`/`Claude/Commands.txt` sin trackear, sin investigar.
5. Cualquier otra cosa que el usuario traiga.

========================================================================================================================================
#
#	25/08/2026 (continuación) DIA 16 - TestQubitsOperations + bug real en opposite()
#
========================================================================================================================================

**Cuadragesimosegunda sesión (25 agosto 2026, continuación de la Cuadragesimoprimera el mismo
día)** -- corta, arrancada sin candidato pendiente (la sesión anterior había cerrado `rf` y
`quantum` del todo). El usuario pidió una batería nueva de pruebas sobre operadores de `Qubits`,
empezando por el más simple.

**`TestQubitsOperations.java`** (nuevo, `src/TestComplex/`): primer test con `Qubits.identity2()`
-- verifica que deja invariante `|0>`, `|1>` y el estado en superposición `|+>` (`ket0().plus(
ket1()).normalizeByCols()`), y que compone neutro con `pauliX()` por ambos lados. Commit inicial
`1342692`, **5/5 OK**.

**Bug real encontrado en `MatrixComplex.opposite()`** (vía `MatrixComplexUnary.opposite()`): al
extender el test con el estado `|->`, una llamada intermedia a `.opposite()` sobre un ket (vector
columna 2x1, NO cuadrado) lanzó `ArrayIndexOutOfBoundsException`. Causa raíz: el constructor de la
matriz resultado usaba `new MatrixComplex(colLen, rowLen)` en vez de `(rowLen, colLen)` --
filas/columnas invertidas, enmascarado SIEMPRE en matrices cuadradas (da igual el orden) pero
rompe en cualquier matriz no cuadrada. Revisados todos los llamadores existentes de
`MatrixComplex.opposite()` (no confundir con `Complex.opposite()`, clase distinta, no afectada):
todos pasan matrices cuadradas (`MatrixComplexFunctions` senh/cosh/logm), así que el bug llevaba
dormido desde siempre sin manifestarse -- el ket fue el primer caso no cuadrado que lo ejercitó.
Arreglado (commit `e65abcc`, `MatrixComplex.VERSION` `1.77→1.78`), verificado sin regresión en
matrices cuadradas (`TestMatrixComplex01`, 4x4) y con el propio `TestQubitsOperations` ampliado a
**7/7 OK** (añadidos `|->` = `ket0().minus(ket1()).normalizeByCols()` y la involución
`plus.opposite().opposite()==plus`).

**Aclaración conceptual pedida por el usuario, capturada en el test** (`|-> no sería
|+>.opposite()?`): NO -- `opposite()` niega ambas componentes por igual (fase global, `-|+>` es
físicamente el MISMO estado que `|+>`, un signo global no es observable), mientras que `|->`
requiere negar SOLO el coeficiente de `|1>` (lo que hace `pauliZ()` sobre `|+>`, no `opposite()`).
El código original del usuario (`ket0().plus(ket1()).normalizeByCols().opposite()`) calculaba
`-|+>`, no `|->` -- y de paso fue lo que reveló el bug del párrafo anterior. Comentario docente
añadido al test a petición del usuario (commit `759f953`).

**Proceso -- fix real de entorno**: detectado que `javac`/`gh` seguían sin quedar en el `PATH` de
shells no interactivas (`bash -lc ...`, como usa el Bash tool) pese al `export` ya añadido en
`.bashrc` la sesión del 14 de agosto -- causa: ese `export` vive DESPUÉS de un guard estándar
(`[[ "$-" != *i* ]] && return`, cerca del principio de `.bashrc`) que corta la ejecución para
shells no interactivas antes de llegar a él. Movido a `.bash_profile` (sin ese guard, se ejecuta
siempre en shells de login) -- pero el Bash tool de este entorno NO invoca una shell de login
(`shopt login_shell` off, sin `PS1`, `.bashrc`/`.bash_profile` no se cargan en absoluto), así que
el fix quedó verificado como correcto pero SIN efecto práctico en este Bash tool concreto:
sigue haciendo falta `export PATH="$PATH:/c/Program Files/Eclipse Adoptium/jdk-21.0.12.8-hotspot/bin"`
al principio de cada bloque de comandos que use `javac`/`java` en esta sesión. Ver
`[[complexarith_javac_path_and_scratch_setup]]` para el detalle actualizado.

**Estado del repo al cierre**: `master`==`origin/master` tras push de esta sesión (3 commits:
`1342692`, `e65abcc`, `759f953`). Sin tocar: `.claude/`/`Claude/Commands.txt` (sin trackear,
candidato arrastrado); varios `.pdf`/`.html` sueltos en `quantum_doc/`.

**Sin punto de retomada de trabajo en curso.** Candidatos abiertos, ninguno urgente:
1. `TestQubitsOperations.java` sigue abierto como batería viva -- el usuario puede seguir
   añadiendo tests de otros operadores de `Qubits` (Pauli-Y/Z, Hadamard, `bra`/`ket`, productos
   tensoriales) cuando retome.
2. Dimensionado físico real del iris en `CoupledCavityFilter` (arrastrado, ver sesión anterior).
3. `com.ipserc.arith.mechanics`: doc de aprendizaje al estilo `quantum_doc/`; más sistemas; Noether.
4. Duplicación `eval()` triplicado en `Fourier`/`Laplace`/`Z` (limpieza, no bug).
5. `.claude/`/`Claude/Commands.txt` sin trackear, sin investigar.
6. Confirmar que el fix de `.bash_profile` para `javac`/`gh` en PATH funciona en una sesión NUEVA
   de verdad del Bash tool (esta sesión solo pudo verificar que `.bash_profile` en sí es correcto,
   no que el Bash tool lo cargue) -- si sigue sin aplicarse, considerar pedir al usuario que
   confirme cómo inicializa su shell este Bash tool en concreto, o aceptar el `export` manual
   como coste fijo de cada sesión.
7. Cualquier otra cosa que el usuario traiga.

========================================================================================================================================
#
#	11/09/2026 DIA 17 - TestQubitsOperations, producto escalar bra/ket, overload de printLineText que faltaba
#
========================================================================================================================================

**Cuadragesimotercera sesión (11 septiembre 2026)** -- arrancada sin candidato pendiente de la
sesión anterior (Cuadragesimosegunda, cerrada y pusheada, `TestQubitsOperations` en 7/7 OK). El
usuario había seguido editando `TestQubitsOperations.java` y `ComplexBoxArt.java` en Eclipse en
paralelo, dejando el árbol de trabajo sin compilar al empezar esta sesión.

**Bug de compilación encontrado y arreglado**: `ComplexBoxArt.java` ganó (edición en paralelo del
usuario) un overload `printLineText(int,int,String,boolean,boolean)` -- linefeed opcional antes/
después de la línea, más un `default` en el switch de `printLineText` a 3 args que cae a
`lineText1`. Pero la fachada pública `Complex.java` no exponía el delegador correspondiente al
nuevo overload, y encima el test tenía una llamada suelta `System.out.println("...", true, false)`
(3 argumentos, no existe ese overload de `PrintStream`) que debía ser `Complex.printLineText(...)`.
Ambos arreglados: nuevo delegador `Complex.printLineText(int,int,String,boolean,boolean)` (commit
`506aa04`, `Complex.VERSION` `1.45→1.46`) y la llamada suelta corregida en el test. Verificado
recompilando el subárbol `complex`+`quantum`+el test (no el proyecto completo, que sigue con el
paquete `signal` roto por falta de `com.ipserc.chronometer` en el classpath de esta sesión -- ver
`[[complexarith_javac_path_and_scratch_setup]]`).

**Producto escalar de kets/bras con números complejos** (contenido de test, no bug de
infraestructura): el usuario amplió `TestQubitsOperations` con una sección nueva que explora cómo
se relacionan `bra`/`ket` al multiplicar por un escalar complejo -- confirmado empíricamente que
`ket(bra(ket0)*c) == ket0*c` requiere `bra0*conjugate(c)`, NO `bra0*c` (la relación bra↔ket
conjuga), documentado en el propio test con una sub-sección "Esto lo aclara todo". El usuario
siguió editando esta sección en paralelo TRAS mi primer commit de la sesión, aplicando el mismo
patrón de conjugación a la sub-sección `|02>`/`<02|` y simplificando checks redundantes (commit
`2c8122f`, verificado por ejecución antes de comitear: pasó de 24/31 a 25/28, con los 3 `FAIL`
restantes siendo los deliberados de la sub-sección "Esto lo aclara todo", parte de la exploración
del usuario, no bugs).

**Estado del repo al cierre**: `master`==`origin/master` (2 commits de esta sesión, `506aa04` y
`2c8122f`, pusheados a petición del usuario). Sin tocar: `.claude/`/`Claude/Commands.txt` (sin
trackear, candidato arrastrado desde hace varias sesiones); varios `.pdf`/`.html` sueltos en
`quantum_doc/`.

**Punto de retomada explícito para la próxima sesión**: `TestQubitsOperations.java` sigue siendo
batería viva, con 3 `FAIL` deliberados sin resolver en la sección "Esto lo aclara todo" (línea
`ket0Cnum == ket(bra0Cnum).conjugate()`, `ket0*cnum <--> bra0*cnum` sin conjugar, y
`ket0*cnum == ket(bra0)*cnum.conjugate`) -- el usuario los dejó ahí a propósito como contraejemplos
de la conjugación, no como bug a arreglar; si retoma esta sección, probablemente sea para seguir
explorando bra/ket con productos tensoriales o con `Qubits.hadamard()`/Pauli aplicados al
resultado, no para "arreglar" esos 3 `FAIL`.

**Candidatos abiertos, arrastrados, ninguno urgente**:
1. `TestQubitsOperations.java` como batería viva (ver punto de retomada explícito arriba).
2. Dimensionado físico real del iris en `CoupledCavityFilter` (arrastrado, varias sesiones).
3. `com.ipserc.arith.mechanics`: doc de aprendizaje al estilo `quantum_doc/`; más sistemas; Noether.
4. Duplicación `eval()` triplicado en `Fourier`/`Laplace`/`Z` (limpieza, no bug).
5. `.claude/`/`Claude/Commands.txt` sin trackear, sin investigar.
6. Cualquier otra cosa que el usuario traiga.

========================================================================================================================================
#
#	26/09/2026 DIA 18 - Qubits.measure(): primera medición estocástica del proyecto
#
========================================================================================================================================

**Cuadragesimocuarta sesión (26 septiembre 2026)** -- arrancada recuperando contexto tras un hueco
de 2 semanas. `git status` reveló 2 cambios sin comitear, remanentes de la Cuadragesimotercera
sesión: el log crudo "DIA 18" (mal numerado ya entonces, nombre reusado sin querer -- ver nota de
proceso más abajo) en `ClaudeRevisionComplexArith.txt`, y una corrección cosmética de un texto de
check en `TestQubitsOperations.java`. Verificados por ejecución (recompilando el subárbol
`complex`+`quantum`+`TestComplex`, batería en 25/28 OK, sin regresiones) y comiteados/pusheados
(`2405332`).

**Petición del usuario**: ejemplo de código para un circuito de 1 cúbit, puerta Hadamard para
superposición, y simular la medición 1000 veces. Repaso de todo `com.ipserc.arith.quantum`
(`Qubits`, `Decoherence`, `Grover`, `Shor`, etc.): **no existía ninguna utilidad de medición
ESTOCÁSTICA en todo el proyecto** -- todo lo que hay son estados/operadores exactos (valores
esperados, densidad, canales de Kraus deterministas), nunca una función que muestree un resultado
concreto contra `|amplitud|^2` (regla de Born). Escrito primero como test suelto
(`TestQubitMeasure01`, con la lógica de muestreo inline con `java.util.Random`), verificado
(~50/50 con Hadamard sobre `|0>`).

**Llevado a la factoría a petición explícita del usuario** (`Qubits.VERSION` `1.6→1.7`):
- `measure(MatrixComplex state, Random random)` -- colapsa un ket de **n** cúbits (no solo 1) a un
  único índice de la base computacional, generalizado vía el mismo patrón de muestreo por
  distribución acumulada; falla alto si `state` no es una columna o si el número de filas no es
  potencia de 2.
- `measure(MatrixComplex state, int shots, Random random)` -- histograma de `shots` medidas
  independientes, delegando en la de 1 disparo (sin duplicar la lógica de muestreo, mismo patrón
  DRY que ya se sigue en el resto del proyecto).

Verificado: estado puro `|101>` (3 cúbits, vía `kroneckerprod` de `ket1`/`ket0`/`ket1`) da 200/200
en el índice 5 correcto en 200 disparos; `shots<1` y un `state` no-columna (una bra) fallan alto
con mensaje claro; 1000 disparos sobre `(|0>+|1>)/sqrt(2)` dan ~50/50 estable en 3 ejecuciones.
`TestQubitMeasure01` reescrito para usar `Qubits.measure()` en vez de la lógica ad-hoc.

**Comiteado junto con 2 ediciones en paralelo del usuario** (commit `016f4bc`, ver nota de proceso):
`TestQubitsOperations.java` (`cnum2` ahora aleatorio vía `setComplexRandomRec(9)`, etiquetas de
`println` más descriptivas, formato de `printLineText`) y `MatrixComplex.println(caption)` (línea
en blanco extra tras el volcado) -- verificado por ejecución 3 veces, 25/28 estable con `cnum2`
aleatorio. Bump de `MatrixComplex.VERSION` `1.78→1.79` que faltó en ese commit, añadido después en
uno de seguimiento (`823b3dd`). El usuario siguió editando `TestQubitMeasure01.java` en paralelo
tras esto (`printf` con formato, `shots=523` en vez de 1000) -- verificado y comiteado (`8168ada`).

**Nota de proceso**: el `git add` que hice para revisar los ficheros nuevos (`Qubits.java` +
`TestQubitMeasure01.java`) quedó en el índice ANTES de revisar los 2 cambios en paralelo del
usuario; al comitear después con `git add <esos 2 ficheros> && git commit`, Git comiteó TODO lo que
ya estaba en el índice, no solo los 2 ficheros nombrados -- el resultado (`016f4bc`) mezcló la
feature nueva con las ediciones en paralelo del usuario bajo un mensaje que no menciona
`measure()`. No es incorrecto (todo verificado igual), pero menos atómico de lo ideal. Lección:
al revisar ediciones en paralelo del usuario, no dejar en el índice lo que ya se comiteará por
separado -- o bien comitear lo propio primero, o usar `git commit -- <paths>` en vez de
`git add && git commit` a secas.

**Estado del repo al cierre**: `master`==`origin/master` (4 commits de esta sesión: `2405332`,
`016f4bc`, `823b3dd`, `8168ada`, todos pusheados). Sin tocar: `.claude/`/`Claude/Commands.txt`
(sin trackear, candidato arrastrado desde hace varias sesiones); varios `.pdf`/`.html` sueltos en
`quantum_doc/`.

**Sin punto de retomada de trabajo en curso.** `Qubits.measure()` queda como primitiva nueva
disponible para cualquier candidato futuro que necesite muestreo (p.ej. verificar `BellTest`/GHZ
por histograma de disparos en vez de solo valores esperados exactos, o Grover/Shor con medición
real en vez de leer la amplitud directamente).

**Candidatos abiertos, arrastrados, ninguno urgente**:
1. `TestQubitsOperations.java`/`TestQubitMeasure01.java` como baterías vivas.
2. Dimensionado físico real del iris en `CoupledCavityFilter` (arrastrado, varias sesiones).
3. `com.ipserc.arith.mechanics`: doc de aprendizaje al estilo `quantum_doc/`; más sistemas; Noether.
4. Duplicación `eval()` triplicado en `Fourier`/`Laplace`/`Z` (limpieza, no bug).
5. `.claude/`/`Claude/Commands.txt` sin trackear, sin investigar.
6. Cualquier otra cosa que el usuario traiga.

**Cuadragesimoquinta sesión (27 septiembre 2026)** -- arrancada recuperando contexto de la
Cuadragesimocuarta (confirmado `HEAD==origin/master==35c24c9`, todo pusheado). Sesión entera
centrada en la notación de Dirac como texto (kets/bras) y en generalizar `TestQubitMeasure01.java`
más allá de 1 cúbit, con muchas idas y vueltas (el usuario editó el fichero en paralelo repetidas
veces entre cada intercambio, todas verificadas por ejecución antes de comitear). 10 commits
(`1649296`..`ff8f97d`), todos pusheados.

1. **Limpieza de arranque**: 2 cambios remanentes sin comitear (log crudo de cierre de la
   Cuadragesimocuarta + una refactorización del usuario de `TestQubitMeasure01.java` extrayendo
   `probabilidades_resultados()`/`realizar_medidas()` generalizadas a n cúbits) -- verificados por
   ejecución y comiteados por separado (`1649296`, `84d5874`).
2. **`Qubits.basisLabel(index,n)`/`basisLabel(state,index)`** (`Qubits.VERSION` `1.7→1.8`): string
   de Dirac de un estado de la base computacional ("|00>", "|01>"...), binario de `index` MSB
   primero con zero-padding a `n` dígitos -- el inverso de `ket(int... bits)`. Pedido a raíz de "un
   método que me dé la representación en string de un ket" (commit `6149fb8`).
3. **`Qubits.ketText()` → llevado de `TestQubitMeasure01` a la factoría** (el usuario había dejado
   un stub `ket_text(MatrixComplex)` vacío en el test, completado apoyándose en `basisLabel`) y
   luego **renombrado a `ketLabel()`** a petición del usuario, por consistencia con `basisLabel`
   (commits `83569b6`, `600d035`).
4. **`Qubits.braLabel(bra)`** (`VERSION` `1.9`): espejo de `ketLabel()` para bras, `"<101|"` en vez
   de `"|101>"` -- localiza la columna de amplitud 1 en la fila. De paso, extraído
   `zeroPaddedBinary(index,n,caller)` como helper privado compartido con `basisLabel` (sin cambio
   de comportamiento, verificado por regresión). Commit `a64c262`.
5. **`Qubits.qubitLabel(state)`** (`VERSION` `1.10`): despacha a `ketLabel()`/`braLabel()` según la
   forma (columna vs fila), para puntos de uso que manejan ambos genéricamente. Lanza ante el caso
   degenerado 1x1 (ambiguo) o cualquier forma que no sea vector. Commit `01af20e`.
6. **2 javadocs conceptuales añadidos** (`bra()` y `qubitLabel()`, sin cambio de comportamiento,
   sin bump de VERSION): a petición explícita del usuario, tras una pregunta suya sobre si "el ket
   es el objeto, el bra la herramienta para extraer información" es correcto -- respondida con el
   matiz de que el bra no es una herramienta de naturaleza distinta sino un vector del espacio
   dual, isomorfo por Riesz, que es justo lo que implementa `adjoint()`. Commits `096dba2`,
   `23a39bb`.
7. **`TestQubitMeasure01.java` generalizado a n cúbits, 3 iteraciones de refactorización del
   usuario en paralelo entre medias, todas verificadas por ejecución**:
   - Bug real encontrado y arreglado: el usuario había añadido un 3er caso
     (`Qubits.ket(1,1,0)`, 3 cúbits) pero `start_ket_circuit()` seguía aplicando la Hadamard fija
     2x2 directamente -- habría fallado por incompatibilidad de dimensiones. Arreglado con
     `hadamardTransform(n)` (mismo patrón `H⊗H⊗...⊗H` ya usado en `DeutschJozsa`/`QFT`/`QPE`),
     `nQubits` derivado de `theKet.rows()`, y las 2 funciones de impresión etiquetando cada fila
     con `Qubits.basisLabel()` en vez de `"|%d>"` a pelo (commit `f422c69`).
   - 2do bug real encontrado y arreglado: `nQubits` en `main()` solo se calculaba una vez (antes
     del 1er caso) y se reutilizaba tal cual en los 3 títulos -- el caso de 3 cúbits mostraba
     "H(x)1" en el texto en vez de "H(x)3" (cosmético, el cálculo real era correcto). Arreglado
     recalculando en cada caso (commit `1dfaad1`).
   - **4o caso con el estado GHZ**, en función separada `start_ghz_circuit()` (no un flag en
     `start_ket_circuit()`, decisión tomada tras plantear la alternativa al usuario): GHZ no se
     obtiene aplicando Hadamard a un ket de la base, ya viene entrelazado de `Qubits.ghz(n)`.
     Verificado: mide SOLO `|000>`/`|111>` (~50/50), 0% en el resto -- contraste claro con el caso
     de 3 cúbits vía Hadamard, que reparte uniformemente entre los 8 (commit `687e1a0`).
   - El usuario simplificó las firmas en paralelo (`start_ket_circuit`/`start_ghz_circuit` ya no
     reciben título/texto por parámetro, los calculan internamente) -- verificado sin regresión y
     comiteado (`ff8f97d`).

**Estado del repo al cierre**: `master`==`origin/master` (`ff8f97d`), árbol limpio salvo los
sueltos sin trackear de siempre (`.claude/`, `Claude/Commands.txt`, PDFs/HTML/DOCX de
`quantum_doc/` -- ahora incluye también `Computacion_Cuantica.docx` + su lock `~$...`, sin
investigar, probablemente trabajo del usuario en curso fuera de este repo de código).

**Sin punto de retomada de trabajo en curso.** `Qubits.basisLabel()`/`ketLabel()`/`braLabel()`/
`qubitLabel()` quedan disponibles como primitivas de formato para cualquier candidato futuro que
necesite imprimir estados con nombre (histogramas de más de 1 cúbit, `BellTest`/GHZ, etc.).
`TestQubitMeasure01.java` queda como batería viva y ya genérica para cualquier n.

**Candidatos abiertos, arrastrados, ninguno urgente**:
1. Dimensionado físico real del iris en `CoupledCavityFilter`.
2. `com.ipserc.arith.mechanics`: doc de aprendizaje al estilo `quantum_doc/`; más sistemas; Noether.
3. Duplicación `eval()` triplicado en `Fourier`/`Laplace`/`Z` (limpieza, no bug).
4. `.claude/`/`Claude/Commands.txt` sin trackear, sin investigar.
5. `quantum_doc/Computacion_Cuantica.docx` sin trackear, sin investigar (nuevo esta sesión).
6. Cualquier otra cosa que el usuario traiga.

## Cuadragesimosexta sesión (3-4 octubre 2026) — CERRADA Y PUSHEADA

Arrancada recuperando contexto (confirmado `HEAD==origin/master==924a4da`, con 1 commit local sin
pushear arrastrado del cierre de la Cuadragesimoquinta sesión: `e794cf7`). 4 commits nuevos
(`bae93c0`, `938d346`, `2e284b7`, `8fb33fd`), `HEAD==origin/master==8fb33fd` al cierre. Sesión
centrada en demostraciones didácticas de entrelazamiento/interferencia, cada una verificada por
ejecución antes de comitear, sin ningún FAIL.

1. **`TestQubitMeasure01` — 5º caso: correlación GHZ disparo a disparo** (commit `bae93c0`). A
   petición del usuario ("¿cómo puedo probar que cambiando el estado de un qubit el otro cambia
   también?"), nuevo método `verificar_correlacion_ghz(theKet, shots)`: mide el estado GHZ de 3
   qubits una medida a la vez (no el histograma agregado del 4º caso) y comprueba que los `n` bits
   del resultado salen siempre iguales en cada disparo individual. Verificado: 0 disparos mixtos
   en 3477 medidas, ~50/50 entre todo-ceros y todo-unos.
2. **`TestPhotonEntanglement01` nuevo** (commit `938d346`): lectura "fotónica" del par de Bell, sin
   ninguna clase nueva en el paquete — un fotón no tiene masa, así que su polarización cae en el
   mismo Hilbert 2D que un espín-1/2 (ya documentado en `quantum_doc/17_limites_y_extensiones.md`).
   Reetiqueta `|0>`/`|1>` como H/V y recorre los 3 experimentos EPR clásicos sobre
   `Qubits.bellPhiPlus()`: correlación perfecta disparo a disparo, correlación angular
   `E(a,b)=cos(a-b)` exacta, y violación de CHSH (`S=2.828427`, límite de Tsirelson).
3. **Corrección física importante, a petición del usuario**: tras ver el test, el usuario señaló
   que su conocimiento previo de la bibliografía siempre fue el caso ANTIcorrelacionado
   (`|HV>-|VH>`), no el correlacionado (`|HH>+|VV>`) que modelaba el punto 2. Ambos son estados de
   Bell físicamente válidos (Tipo I SPDC da el correlacionado, Tipo II el anticorrelacionado — el
   singlete `Psi-` es además el usado por el protocolo E91 de Ekert), y son localmente
   equivalentes (una Pauli-X sobre 1 solo fotón pasa de uno a otro). **`Qubits.bellPsiPlus()`/
   `bellPsiMinus()` añadidos** (`VERSION` `1.10→1.11`), y `TestPhotonEntanglement01` recableado a
   `bellPsiMinus()` (el singlete) — commit `2e284b7`. Verificado: anticorrelación perfecta (0
   "iguales" en 3477 medidas), `E(a,b)=-cos(a-b)` exacto (misma dependencia angular que `Phi+`,
   signo cambiado), CHSH `|S|=2.828427`. Sin regresión en `TestBell01` (sigue con `bellPhiPlus()`),
   12/12 OK.
4. **`TestBeamSplitter01` nuevo** (commit `8fb33fd`): Mach-Zehnder de 1 fotón, a petición del
   usuario ("¿cómo se implementaría un semiespejo con este modelo?"). Insight clave verificado por
   ejecución: un semiespejo 50/50 simétrico es el MISMO objeto matemático que `Qubits.hadamard()`
   (reusado tal cual, sin fábrica `beamSplitter()` separada), y el desfase de un brazo del
   interferómetro es `Qubits.phaseGate(k)` (el mismo gate que ya usa la QFT) — así que el circuito
   `H`-fase-`H` sobre 1 qubit de "camino" (no de polarización) reproduce el Mach-Zehnder completo
   SIN tocar `Qubits.java`. Verificado contra la fórmula cerrada `P(transmitido)=cos²(phi/2)`,
   `P(reflejado)=sin²(phi/2)` en 5 valores de `k` (0..4), a precisión de máquina, más los 2 casos
   extremos deterministas (`k=0`: 3477/3477 transmitido; `k=1`: 3477/3477 reflejado) — la firma de
   interferencia cuántica, frente al 50/50 fijo que daría un modelo clásico de probabilidades.

**Candidato abierto, explícitamente planteado y aplazado por el usuario**: el caso de **2 fotones
en el mismo semiespejo** (efecto Hong-Ou-Mandel) — ya NO es un qubit por fotón, necesita espacio de
Fock (números de ocupación, operadores creación/aniquilación), fuera del modelo qubit actual,
parecido en espíritu al candidato de la doble rendija ya aplazado (ver sección "Trigesimoctava
sesión"/`[[complexarith_quantum_doubleslit_candidate]]`). El usuario pidió implementar primero el
caso de 1 fotón (hecho, punto 4) y quedó pendiente decidir si se aborda HOM a continuación.

**Estado del repo al cierre**: `master`==`origin/master` (`8fb33fd`), árbol limpio salvo los
sueltos sin trackear de siempre (`.claude/`, `Claude/Commands.txt`, PDFs/HTML/DOCX de
`quantum_doc/`, sin cambios esta sesión).

**Punto de retomada EXACTO**: decidir si se implementa Hong-Ou-Mandel (2 fotones, requiere
diseñar/discutir el salto a espacio de Fock antes de escribir código — candidato grande, no
trivial) o se trae otra cosa. `Qubits.bellPsiPlus()`/`bellPsiMinus()` quedan disponibles para
cualquier candidato futuro que necesite los 4 estados de la base de Bell.

---

## Cuadragesimoséptima sesión (4 octubre 2026) — limpieza + lectura conceptual de `TestPhotonEntanglement01`, CERRADA Y PUSHEADA

Arrancada recuperando contexto (confirmado `HEAD==origin/master==a27cd24`). Sesión corta, sin
nuevas clases ni algoritmos — 2 commits de limpieza (`a62204e`, `48da9ac`) más una discusión
conceptual en profundidad sobre el propio `TestPhotonEntanglement01` (sin cambios de código, el
usuario decidió conservarlo tal cual). `HEAD==origin/master==48da9ac` al cierre, pusheado.

1. **Limpieza de arranque**: el árbol de trabajo traía 2 cambios sin comitear arrastrados de la
   Cuadragesimosexta sesión — comentarios aclaratorios del usuario sobre la aritmética de bits en
   `TestPhotonEntanglement01.java` (`resultado>>1`/`resultado&1`), y el log crudo de esa sesión
   pegado en `Claude/ClaudeRevisionComplexArith.txt`. Verificados por ejecución (recompilado
   `com.ipserc.arith` COMPLETO con `javac -cp classes` — usar `classes/` como semilla de solo 1
   fichero concreto da falsos positivos, ver `[[complexarith_classes_dir_stale_scratch_false_positive]]`
   — más los 4 tests vivos de `quantum`: `TestPhotonEntanglement01`, `TestBeamSplitter01`,
   `TestQubitMeasure01`, `TestBell01`, sin regresión) y comiteados por separado (no en el mismo
   commit, son cambios independientes sin relación entre sí).
2. **El usuario señaló el bucle de medición de `TestPhotonEntanglement01` como "un poco pegote"**:
   propuso que, como `fotonBesH` sale siempre `!fotonAesH`, bastaría con una sola variable y
   colapsar la rama `iguales`/`hv`/`vh` a solo `hv`/`vh`, atribuyendo la causa a "cómo se ha
   construido el decaimiento de la medida" (no al entrelazamiento). **Corrección aportada**: la
   aritmética de bits (`>>1`, `&1`) es genérica y NO garantiza por sí sola que los dos bits sean
   complementarios — de los 4 índices posibles de un par de 2 qubits, solo 2 (`HV`,`VH`) dan bits
   opuestos; los otros 2 (`HH`,`VV`) darían bits iguales. Que `measure()` nunca devuelva `HH`/`VV`
   es porque `bellPsiMinus()` tiene amplitud EXACTAMENTE cero ahí — una propiedad del estado
   entrelazado medido, no de la aritmética de índices. Más importante: la rama `iguales` con el
   `throw` que la sigue (línea ~75) es la comprobación fail-loud de esa propiedad física — si se
   sustituyera `fotonBesH` por `!fotonAesH`, `iguales` se volvería una tautología que SIEMPRE da 0,
   y el `throw` dejaría de poder dispararse nunca aunque `measure()` tuviera un bug real o el estado
   cambiara por error a `bellPhiPlus()`. El usuario aceptó la corrección y, además, pidió conservar
   los comentarios inline de la aritmética de bits ("siempre olvido lo que hacen esas
   operaciones") — **sin cambios en el código**, el fichero queda exactamente como estaba tras la
   Cuadragesimosexta sesión. Ver `[[feedback_invariantes_no_colapsar_en_tautologia]]` (memoria
   nueva de esta sesión) para la lección generalizada.
3. El usuario confirmó, en una pregunta de cierre, la lectura física correcta del fenómeno: en
   `bellPsiMinus()` lo único que decide el azar en cada disparo es cuál de los 2 pares de amplitud
   no nula (`HV` o `VH`, 50/50 exacto por tener igual módulo) sale — `HH`/`VV` no son "poco
   probables", son estrictamente irrealizables (amplitud cero, no entran en la distribución
   acumulada de `measure()`).

**Sin punto de retomada de trabajo en curso.** `TestPhotonEntanglement01.java` queda exactamente
como estaba, con sus comentarios de aritmética de bits conservados a petición explícita. El
candidato Hong-Ou-Mandel (2 fotones en el mismo semiespejo, ver
`[[complexarith_quantum_hom_candidate]]`) sigue abierto y aplazado, sin que esta sesión lo haya
tocado ni decidido.

---

## Cuadragesimoctava sesión (6-7 octubre 2026) — refactorización de nombres en `quantum`, CERRADA Y PUSHEADA

Arrancada recuperando contexto (confirmado `HEAD==origin/master==5514512`, con 1 commit local sin
pushear arrastrado: el log crudo de la Cuadragesimoséptima sesión, que se había quedado sin subir
pese a que su resumen en este mismo documento sí estaba pusheado). 2 commits de refactorización
(`3995c90`, `93879f0`), más el de limpieza de arranque (`2386c9f`). `HEAD==origin/master==93879f0`
a media sesión (pusheado), sesión EN CURSO, parada a petición del usuario con el refactor de
`Scratch*` recién cerrado.

1. **Limpieza de arranque**: el log crudo de la Cuadragesimoséptima sesión, en
   `ClaudeRevisionComplexArith.txt`, había quedado sin comitear aunque su resumen en este documento
   (commit `5514512`) ya estaba pusheado — inconsistencia detectada al recuperar contexto.
   Comiteado y pusheado con el mismo patrón de sesiones anteriores (commit `2386c9f`).
2. **Inventario de tests de `com.ipserc.arith.quantum`** a petición del usuario ("voy a
   refactorizar todos los test que tenemos de cuántica"): 9 `Test*`/`TestQuantum_*` + 22
   `Scratch*Audit01` en `src/TestComplex/` que referencian el paquete `quantum`. El usuario definió
   el criterio: todos pasan a llevar el prefijo `TestQuantum_`/`ScratchQuantum_` respectivamente
   — los 4 `Test*` que ya lo llevaban (`TestQuantum_QFT01`, `TestQuantum_QFTBridge01`,
   `TestQuantum_QPE01`, `TestQuantum_Shor01`) se dejan intactos.
3. **Renombrado de los 5 `Test*` restantes** (commit `3995c90`): `TestBeamSplitter01`,
   `TestBell01`, `TestPhotonEntanglement01`, `TestQubitMeasure01`, `TestQubitsOperations` →
   `TestQuantum_BeamSplitter01`, `TestQuantum_Bell01`, `TestQuantum_PhotonEntanglement01`,
   `TestQuantum_QubitMeasure01`, `TestQuantum_QubitsOperations` (fichero + clase pública, `git mv`
   para preservar el historial). Sin auto-referencias al nombre de clase dentro de ningún fichero.
   Verificado: compila limpio (`com.ipserc.arith.quantum` + los 9 tests); 7 de 9 ejecutados
   completos sin regresión (`TestQuantum_Bell01` 12/12, `TestQuantum_QFT01` 7/7, `TestQuantum_QPE01`
   8/8, `TestQuantum_Shor01` 12/12, más los 3 restantes sin batería numerada); `TestQuantum_
   QubitsOperations` 25/28 OK (los 3 fails son deliberados, ya documentados en la Cuadragesimotercera
   sesión); `TestQuantum_QFTBridge01` no verificable headless porque llama a
   `Fourier.plotDFTSync(...)`, que abre un plot síncrono — comportamiento preexistente sin relación
   con el renombrado, no perseguido más.
4. **Renombrado de los 22 `Scratch*Audit01`** (commit `93879f0`), mismo criterio, mismo patrón
   `git mv` + clase pública. Encontradas y actualizadas 8 referencias javadoc VIVAS (`{@code
   Scratch...Audit01}`, "verificado en...") en `BellTest.java`, `Decoherence.java` (4 veces),
   `Grover.java`, `NoisyDeutschJozsa.java`, `NoisyTeleportation.java`, `Teleportation.java` (2
   veces) y `TestQuantum_QFTBridge01.java` — distinguidas de las notas de VERSION/changelog
   (históricas, no se tocan) por ser punteros activos a un fichero que de otro modo quedaría roto.
   Verificado: compila limpio todo el conjunto (`quantum` + 22 `ScratchQuantum_*` + 9
   `TestQuantum_*`); smoke-test de 6 scratch representativos (`BasisLabelAudit01`,
   `BellTestNQubitAudit01`, `GroverAudit01`, `TeleportationAudit01`, `QubitsNAudit01`,
   `DensityMatrixAudit01`) sin regresión, excluido `BlochSphereAudit01` por ser el único que también
   plotea.
5. **Nota de proceso descubierta**: las compilaciones de este paquete dependen de 2 clases sin
   fuente en el repo, solo presentes en bytecode preexistente (`com.ipserc.chronometer.Chronometer`,
   usado por `Fourier`/`Laplace`/`Z` vía `signal`; `com.ipserc.arith.complex.ComplexParser`) — viven
   en `classes/`, hay que añadir ese directorio al classpath de verificación (`javac -cp classes`) y
   copiar su bytecode al mismo directorio de salida del build de scratch (el bug de `;` del Bash
   tool en classpaths multi-ruta, ya documentado, sigue vigente). También confirmado de nuevo que
   `javac -d` con ruta absoluta estilo Unix (`/tmp/...`) en este entorno puede "compilar sin error"
   y no generar ningún `.class` — hay que usar la ruta absoluta estilo Windows del scratchpad
   (`C:\cygwin64\tmp\...`) o una ruta relativa.

6. **Alcance confirmado por el usuario**: preguntado explícitamente si el refactor se extendía a
   nombres de clase dentro del propio paquete `com.ipserc.arith.quantum` o a `quantum_doc/`, el
   usuario confirmó que NO — "solo los tests y scratch por ahora, nada más". Refactorización
   DADA POR CERRADA con el alcance ya completado (9 `Test*` + 22 `Scratch*`, todos con el prefijo
   correcto, commits `3995c90`/`93879f0`/`f58b152`, pusheados).

**Sin punto de retomada de trabajo en curso.** El candidato Hong-Ou-Mandel
(`[[complexarith_quantum_hom_candidate]]`) sigue abierto y aplazado, sin tocar esta sesión.

---

## Cuadragesimonovena sesión (20-21 octubre 2026) — migración a Linux + efecto Hong-Ou-Mandel (`Fock.java`), CERRADA Y PUSHEADA

**Primera sesión en Linux.** Hasta la 48 todo se hizo en Windows (`C:\Users\josel\workspace-eclipse\complexarith_github`,
Git Bash/cygwin). Ahora el repo vive en `/home/ipserc/eclipse-workspace/complexarith_github`. Lo que en
este documento se dice de CRLF/`sed -i`, rutas `C:\cygwin64\tmp` para `javac -d` o el bug de `;` en
classpaths es específico de Windows y **no aplica aquí** (`.gitattributes` fija LF; `javac -d` con
`mktemp -d` funciona; classpath con `:`). Toolchain: `java`/`javac` 24, `gnuplot` presente. Sigue
siendo necesario `-cp classes` (y copiar `classes/com` al directorio de salida) porque
`com.ipserc.chronometer.Chronometer` y `com.ipserc.arith.complex.ComplexParser` solo existen como bytecode.
La memoria del proyecto de Claude Code tampoco se trajo de Windows: se recreó desde cero en Linux a
partir de este documento.

### 1. Estado del repo encontrado y saneado
- `master` local apuntaba a un commit de **2024** (`cece71a`, 313 commits) mientras `origin/master`
  estaba en `615d261` (814 commits): el árbol de trabajo se había copiado encima de un clon antiguo,
  así que `git status` mostraba cientos de "M" falsas. El contenido en disco coincidía con
  `origin/master` salvo restos con los nombres anteriores al refactor de la sesión 48 y un cambio sin
  comitear del usuario.
- `615d261` ("4. Simulacion de medidas en todos los casos.") es un **commit vacío**: el cambio que
  describe (bucle `k=0..5` en `TestQuantum_BeamSplitter01`) estaba en disco sin comitear.
- Arreglado (con aprobación del usuario): `git reset --mixed origin/master` (sin tocar ficheros); los
  restos (18 `Scratch*Audit01` de quantum, `TestBell01`, `TestQubitsOperations`, `ncPolynom.java`) se
  **movieron** (el clasificador de permisos bloqueó `rm`) a `/home/ipserc/complexarith_stale_backup_2026_1020/`
  tras verificar que eran idénticos o anteriores a sus versiones renombradas/borradas.
  `Eigenspace.java.(copia)` (v1.5, abril 2025) se **dejó** en su sitio: no coincide con ninguna versión
  del historial (111 líneas propias); decisión pendiente del usuario.
- Commit `be30847`: el cambio de `TestQuantum_BeamSplitter01` (k=0..5 en pasos 3 y 4, con la fase
  impresa), verificado por ejecución contra `cos²(phi/2)`.
- Commit `e280ed4`: `.gitattributes` tenía solo `* text eol=lf`, que obligaba a git a tratar
  binarios como texto (`doc.7z` aparecía modificado y se habría corrompido en el siguiente `add`).
  Añadidas reglas `binary` para 7z/zip/jar/class/odt/ods/docx/xlsx/pdf/imágenes. El blob de `doc.7z`
  estaba intacto.
- **Push bloqueado**: el credential helper de git apunta a `gh`, que no está instalado en Linux. Los
  commits de esta sesión están solo en local hasta que el usuario configure credenciales.

### 2. Efecto Hong-Ou-Mandel — candidato aplazado desde la Cuadragesimosexta sesión, CERRADO
El usuario eligió "implementa Claude" (no modo tutor) y alcance "bosones + dip" (fermiones aplazados).
- **`quantum/Fock.java`** nuevo (VERSION 1.0): espacio de Fock de `n` fotones en `m` modos con número
  fijo de fotones (dimensión `C(n+m-1,n)`, base de ocupaciones en orden lexicográfico descendente),
  `permanent()` por Ryser (`O(2^n n^2)`), `multiPhotonUnitary(U,n)` = `Phi_n(U)` por la fórmula de
  permanentes del boson sampling (`<s|Phi_n(U)|t> = Per(U[s,t])/sqrt(prod s_i! prod t_j!)`, convención
  `a†_j -> sum_i U_ij a†_i`, de modo que `Phi_1(U)=U`, igual que `Qubits` aplica `U` a un qubit de
  camino), con comprobación de unitariedad de entrada y de salida (fail-loud), y `measure()`.
  Decisión de diseño: número fijo de fotones en vez de Fock truncado + exponencial de operadores
  (exacto, sin truncamiento, y reutiliza la unitaria de 1 fotón ya existente).
- **`Qubits.java` 1.11 -> 1.12**: el muestreo de Born extraído de `measure()` a `bornSample()`
  package-private, reutilizado por `Fock.measure()` (la dimensión de Fock no es potencia de 2, que
  `Qubits.measure()` exige). Sin cambio de comportamiento.
- **`ScratchQuantum_FockAudit01`**: 9/9 OK con oráculos independientes (permanente contra `n!` y
  contra la suma literal sobre permutaciones; homomorfismo `Phi_n(UV)=Phi_n(U)Phi_n(V)`; estado HOM
  calculado a mano; rechazo de U no unitaria).
- **`TestQuantum_HongOuMandel01`**: `|1,1> -> (|2,0>-|0,2>)/√2`, `Per(H)=0`; 0 coincidencias en 3477
  disparos; comparación con fotones distinguibles (modelo de qubits, ~50 %); **dip** con 4 modos
  (camino x instante temprano/tardío), fotón 2 en `cos(α)|temprano>+sin(α)|tardío>`, semiespejo
  `H (x) I_2`: la probabilidad de coincidencia calculada en Fock coincide con `(1-cos²α)/2` hasta
  1e-12 en 9 puntos, sin introducir la fórmula a mano. Commit `478d64b`.
- Sin regresión: 7 `TestQuantum_*` + 5 `ScratchQuantum_*` ejecutados, todos exit 0, sin FAIL.
- **Corrección de física** (commit `74c1397`): al explicar al usuario "Per(H) = ½ − ½ = 0" se detectó
  que el Javadoc del test asignaba los signos al revés ("ambos transmitidos +½, ambos reflejados −½").
  Con la convención de `H` del código (el `-1` está en `b->b`) es "ninguno cruza: −½, los dos cruzan:
  +½". Reescrito en términos de "ninguno cruza / los dos cruzan" + suma de probabilidades
  (distinguibles, ½) frente a suma de amplitudes (idénticos, 0). **Lección**: no etiquetar los
  términos de una amplitud con nombres físicos ("transmitido/reflejado") sin comprobarlos contra la
  matriz concreta del código; la etiqueta "cruza/no cruza" se deriva directamente de los índices.

### 3. Documentación (a petición del usuario: "documenta todo")
- `quantum_doc/19_HongOuMandel.md` nuevo: explicación en palabras, permanentes, API de `Fock`,
  el dip, verificación, cómo ejecutarlo en Linux, límites (fermiones, más fotones, pérdidas).
- `quantum_doc/00_introduccion.md`: entrada en la tabla y en el árbol de lectura; "15 clases" -> 18.
- `quantum_doc/17_limites_y_extensiones.md`: el hueco "partículas idénticas" queda cubierto en su
  parte bosónica por `Fock` (nota de actualización + tabla + cierre).
- `README.md`: añadidos `Fock` y también `QFT`/`QPE`/`Shor`, que faltaban desde sus sesiones.

**Punto de retomada**: (1) configurar credenciales (`gh auth login` u otro) y hacer push de los commits
locales; (2) decisión sobre `Eigenspace.java.(copia)`, `LICENSE.md`, el `.odt` duplicado con `:` en
`Claude/Revisiones/` y el cambio solo-CRLF de `TestRoots.java.desktop`; (3) candidatos abiertos:
caso fermiónico en `Fock` (determinante, antiagrupamiento), HOM en multipuerto (3 fotones en la DFT
3x3), doble rendija (aplazado de antes). El usuario sigue haciendo preguntas de aprendizaje sobre HOM.

### 4. Cierre de la sesión — reglas, workflow en Linux y errores cometidos (para no repetirlos)

**Reglas vigentes confirmadas o aprendidas esta sesión** (además de todas las de sesiones anteriores):
- Responder en español. Regla permanente de la sesión 39: si compila limpio, comitear los cambios del
  usuario sin preguntar; si no compila, no comitear.
- Antes de tocar código en una fase nueva: resumen breve y esperar confirmación. Para decisiones de
  diseño reales (modo tutor o implementación directa, alcance), `AskUserQuestion` con la opción recomendada
  primero — así se decidió HOM.
- Subir `VERSION` (con release note en español) en cada clase tocada; **tomar la fecha con `date
  +"%Y_%m%d_%H%M"` ANTES de escribirla**, no inventarla y corregirla después (pasó con `Fock` 1.0).
- **Borrados: preferir mover a una carpeta de respaldo fuera del repo** (reversible) en vez de `rm`. El
  clasificador de permisos de Claude Code bloquea `rm` de ficheros sin trackear (irreversible), y además
  mover es lo correcto para material del usuario.
- **Antes de borrar o mover un "resto", comprobar que su contenido existe en otro sitio** (versión
  renombrada idéntica, o versión en el historial de git). Si no existe, NO tocarlo y preguntar.
- No tocar ficheros sin trackear que no son de la tarea (`Claude_Talks.txt`, `LICENSE.md`, el `.odt`
  duplicado, `Eigenspace.java.(copia)`) ni el cambio solo-CRLF de `TestRoots.java.desktop`.
- Comitear por separado la documentación pública (`quantum_doc/`, `README.md`) y los logs de
  continuidad (`Claude/`).
- Al cerrar una sesión: sección en este documento + entrada "DIA N" en el log crudo + memoria de
  Claude Code + commit + push.

**Workflow de compilación y verificación en Linux** (sustituye las recetas de Windows de este documento):
```bash
cd /home/ipserc/eclipse-workspace/complexarith_github
O=$(mktemp -d); cp -r classes/com $O/          # Chronometer y ComplexParser solo existen como bytecode
find src/com -name '*.java' > $O/s.txt
ls src/TestComplex/TestQuantum_*.java src/TestComplex/ScratchQuantum_*.java >> $O/s.txt
javac -nowarn -encoding UTF-8 -cp "$O:classes" -d $O @$O/s.txt
java -Djava.awt.headless=true -cp "$O:classes" TestComplex.ScratchQuantum_FockAudit01
```
Batería de regresión de `quantum` usada esta sesión (todas deben dar exit 0, sin `FAIL`):
`TestQuantum_QubitMeasure01`, `_Bell01` (12/12), `_PhotonEntanglement01`, `_BeamSplitter01`, `_QFT01`,
`_QPE01`, `_Shor01`, `_HongOuMandel01`, `ScratchQuantum_GroverAudit01` (9/9), `_TeleportationAudit01`
(9/9), `_DensityMatrixAudit01` (18/18), `_QubitsNAudit01` (16/16), `_DecoherenceAudit01` (10/10),
`_FockAudit01` (9/9). `TestQuantum_QFTBridge01` y `ScratchQuantum_BlochSphereAudit01` abren gráficos:
no se ejecutan sin pantalla.

**Comprobar el estado de git al retomar**: `git fetch` PRIMERO (en esta sesión `origin/master` avanzó
mientras se comparaba), y para comparar disco con un commit cuando el índice no es de fiar usar
`git archive <ref> | tar -x -C $T` + `diff -rq --strip-trailing-cr` — `git diff <ref>` con un índice
desfasado da recuentos de borrados engañosos (los ficheros sin trackear aparecen como borrados).

**Skills**: el proyecto no tiene skills propias de Claude Code; todo el procedimiento vive en este
documento y en la memoria. No se ha creado ninguna.

**Errores cometidos esta sesión** (todos detectados y corregidos antes de causar daño):
1. **Signos mal etiquetados en un Javadoc de física** (`TestQuantum_HongOuMandel01`): "transmitido +½,
   reflejado −½" cuando con la `H` del código es al revés. Corregido en `74c1397`. Lección: derivar las
   etiquetas de los índices de la matriz concreta ("ninguno cruza / los dos cruzan"), no de la intuición
   física.
2. **Se propuso borrar `Eigenspace.java.(copia)` como "resto" sin haber comprobado su contenido**; al
   comprobarlo resultó tener 111 líneas que no están en el historial. No se borró. Lección: la regla de
   "comprobar antes de borrar" se aplica antes de PROPONER el borrado, no solo antes de ejecutarlo.
3. **Intento de `rm`** de los restos, bloqueado por el clasificador; rehecho como `mv` a una carpeta de
   respaldo. Lección: proponer directamente mover a respaldo.
4. **Comparación inicial de git sin `git fetch`**: el primer análisis se hizo contra un `origin/master`
   ya desfasado (el usuario había subido `615d261` desde otro sitio). Lección: `git fetch` antes de
   diagnosticar el estado.
5. **`VERSION` de `Fock` escrita con una fecha inventada** y corregida después con `sed`. Lección: `date`
   primero.
6. Menor: una edición con `sed` sobre la memoria no encajó con el patrón a la primera (la línea no
   empezaba donde se suponía); verificar con `tail`/`grep` tras editar con `sed`.

**Push**: NO hecho. El credential helper HTTPS de `~/.gitconfig` apunta a `/usr/bin/gh`, que no está
instalado, y la única clave SSH (`~/.ssh/id_dsa_GitHub`, tipo `ssh-dss`) la rechaza GitHub (dejó de
aceptar DSA en 2022; `Permission denied (publickey)`). Opciones para el usuario: (a) `sudo apt install
gh && gh auth login`; (b) `ssh-keygen -t ed25519`, añadir la clave pública en GitHub y cambiar el remoto
a `git@github.com:ipserc/complexarith.git`. Hasta entonces todos los commits de esta sesión están solo en local.

> **Resuelto al cierre (21 oct 2026):** el usuario instaló `gh` (2.4.0) e hizo `gh auth login` (navegador). El remoto sigue en HTTPS y el helper `gh auth git-credential` ya funciona: push hecho `615d261..7426f0d` y siguientes. La subida de la clave DSA falló (HTTP 422, GitHub no acepta `ssh-dss`) y no hace falta. Ojo: `gh` quedó con `git_protocol ssh`, lo que solo afecta a `gh repo clone`/`gh` y requeriría una clave ed25519; para este repo, HTTPS + gh basta.

**SESIÓN CERRADA — punto de retomada EXACTO**:
1. ~~Push~~ hecho al cierre. Al retomar: `git fetch; git status -sb`.
2. Decisiones pendientes del usuario: `Eigenspace.java.(copia)`, `LICENSE.md`, el `.odt` con `:` en
   `Claude/Revisiones/`, `TestRoots.java.desktop` (solo CRLF), `Claude_Talks.txt` (nuevo, suyo), y borrar o
   no `/home/ipserc/complexarith_stale_backup_2026_1020/`.
3. El usuario estaba haciendo preguntas de aprendizaje sobre HOM; continuar por ahí si quiere.
4. Candidatos abiertos: fermiones en `Fock` (determinante: antiagrupamiento, 100 % de coincidencias), HOM en
   multipuerto (3 fotones en la DFT 3x3), doble rendija (aplazado de antes), ampliar
   `16_experimentos_guiados.md` con HOM (opcional).

## Quincuagésima sesión (23-24 octubre 2026) — fermiones en `Fock`, `phaseShift`, `beamSplitter(R)` y preguntas de HOM, CERRADA Y PUSHEADA

Arrancada con `git fetch; git status -sb`: `HEAD==origin/master==808a415`, sin commits pendientes; el
proyecto compila limpio en Linux y `ScratchQuantum_FockAudit01` daba 9/9. 5 commits nuevos más los
de cierre, todos pusheados al final.

### 1. Limpieza pedida por el usuario
- `src/com/ipserc/arith/matrixcomplex/Eigenspace.java.(copia)`: el usuario confirmó que era una copia
  suya y pidió borrarla. Borrada (`rm`, sin trackear: no hay commit).
- `/home/ipserc/complexarith_stale_backup_2026_1020/` (21 ficheros, fuera del repo): borrada a
  petición del usuario.
- Siguen pendientes de decisión: `LICENSE.md`, el `.odt` con `:` en `Claude/Revisiones/`, el cambio
  solo-CRLF de `TestRoots.java.desktop` y `Claude_Talks.txt` (del usuario, no tocar).

### 2. Preguntas de aprendizaje (sin código)
- **¿Por qué los fermiones salen siempre separados? ¿Pauli?** Sí, pero Pauli es consecuencia de la
  antisimetría: las dos maneras de acabar en coincidencia ("ninguno cruza" −½, "los dos cruzan" +½)
  se combinan con signo + para bosones (permanente, 0) y con signo − para fermiones (determinante,
  −1). Matiz del espín: el antiagrupamiento exige identidad también en el espín; en el singlete la
  parte de camino es simétrica y los electrones se agrupan.
- **¿Por qué `phaseGate` toma `int`?** `k` es el índice de la familia diádica `R_k` (ángulo
  `2π/2^k`) que necesita la QFT, no un ángulo. Llevó a `phaseShift` (punto 3).
- **`phaseShift(π/4)·H·foton`, ¿es un espejo a 22,5°?** No: es una diferencia de camino entre brazos
  (`ΔL = λφ/2π`), no un giro del espejo. Girar el espejo cambia la geometría y la reflectividad.
  Llevó a `beamSplitter(R)` (punto 5).
- **`beamSplitter(pi/4)·H·foton`**: Mach-Zehnder sin desfase con segundo divisor `R≈0,785`: 91,05 % /
  8,95 % (calculado con el código). **Error mío**: supuse que el usuario confundía reflectividad con
  ángulo y le hablé de una "trampa de unidades"; el usuario había usado π/4 a propósito como
  irracional cualquiera y sabía que era la reflectividad. Pedí disculpas. Lección abajo.
- **Semiespejo no a 45°**: 4 efectos — geometría (los haces dejan de solaparse, tolerancia ~`λ/w`,
  centésimas de grado: el dominante), reflectividad (Fresnel, lento), polarización (`R_s ≠ R_p`),
  longitud de camino (fase en MZ, retardo en HOM). El modelo de modos traduce todo a reflectividad,
  fase y distinguibilidad.
- **¿Qué es el dip?** El pozo en la curva coincidencias-frente-a-retardo de HOM (50 % lejos, 0 % en
  τ=0); su anchura es el tiempo de coherencia (~cientos de fs) y su profundidad certifica cuán
  idénticos son los fotones. Para fermiones es un pico.

### 3. `Qubits.phaseShift(double phi)` — commit `0684cfd`, `Qubits` 1.12 → 1.13
`diag(1, e^(iφ))` para cualquier ángulo real; falla alto ante NaN/infinito. `phaseGate(k)` delega en
`phaseShift(2π/2^k)`: verificado **bit a bit idéntico** al build anterior para k=0..30 (build de
referencia en `/tmp/qbase` + programa que vuelca `doubleToRawLongBits`). `TestQuantum_BeamSplitter01`
paso 5: Mach-Zehnder con π/3, 2π/3, π/√3, 1, e, −π/5 contra `cos²(φ/2)`, 6 OK.

### 4. Fermiones en `Fock` — commit `e52ec98`, `Fock` 1.0 → 1.1
Plan resumido al usuario y aprobado antes de tocar código.
- `fermionDimension(n,m)=C(m,n)`, `fermionBasis/fermionIndexOf/fermionKet` (ocupaciones 0/1, mismo
  orden lexicográfico descendente; un estado base es `a†_i1 a†_i2…|0>` con modos ascendentes, lo que
  fija el signo); falla alto ante `n>m` u ocupación 2 (Pauli).
- `determinant(A)` propio: Gauss con pivoteo parcial, sin redondeos (no se usa
  `MatrixComplex.determinant()` para evitar heurísticas).
- `multiFermionUnitary(U,n) = Λ_n(U)`, potencia exterior: `<s|Λ_n(U)|t> = det(U[s,t])`, sin
  factoriales; unitariedad comprobada a la entrada y a la salida.
- `ScratchQuantum_FockAudit01`: 6 casos nuevos, **15/15**: determinante contra la suma literal con
  signo (n=1..6) y matriz singular → 0 exacto; homomorfismo; `Λ_1(U)=U`; `det(H)=-1`; signo de
  intercambio con SWAP (−1 fermiones, +1 bosones); rechazo de Pauli.
- `TestQuantum_HongOuMandelFermiones01` nuevo: `|1,1> → −|1,1>`, 100 % coincidencias; con espín
  (4 modos camino×espín, `H ⊗ I₂`): mismo espín y triplete 100 %, **singlete 0 %**; pico
  `(1+cos²α)/2` hasta 1e-12 sin meter la fórmula en el cálculo.

### 5. `Qubits.beamSplitter(double reflectivity)` — commit `8e8ba87`, `Qubits` 1.13 → 1.14
Antes de implementarlo se discutió con el usuario si tenía sentido (lo que aporta / lo que no). Por
decisión del usuario el parámetro es la **reflectividad R**, no un ángulo:
`B(R) = [[√T, √R], [√R, −√T]]`, misma convención que `hadamard()` (`beamSplitter(0.5)` == `H` salvo
1 ULP: `√0.5` vs `1/√2`); falla alto fuera de [0,1] o NaN. Pasos nuevos, todos fail-loud a 1e-12:
- `TestQuantum_BeamSplitter01` paso 6: visibilidad del MZ `2RT/(R²+T²)`, 6 OK.
- `TestQuantum_HongOuMandel01` paso 5: `Per(B)=R−T`, `P=(T−R)²` en 11 valores; el dip solo llega a 0
  con R=½.
- `TestQuantum_HongOuMandelFermiones01` paso 5: `det(B)=−1` para toda R → P=1 siempre (exclusión, no
  interferencia afinada). Es el resultado más didáctico de la sesión.

### 6. Documentación — commits `41792fa`, `c9e085e`
`19_HongOuMandel.md` (secciones "HOM con fermiones" y "Divisor descompensado", API fermiónica,
verificación 15/15), `02_Qubits.md` (`phaseShift`/`phaseGate`, que no estaban documentadas, y
`beamSplitter`), `17_limites_y_extensiones.md`, `00_introduccion.md`, `README.md`.

### 7. Reglas, workflow y procedimientos usados (vigentes)
- Español; resumen de fase y esperar OK antes de tocar código (se hizo con los fermiones; con
  `phaseShift`/`beamSplitter` el usuario dio el OK sobre una propuesta concreta ya descrita).
- Regla permanente: si compila limpio, comitear; un commit para código+tests y otro aparte para la
  documentación pública; `Claude/` en su propio commit.
- `VERSION` + release note en español en cada clase tocada, con `date +"%Y_%m%d_%H%M"` ANTES.
- **Refactor sin cambio de comportamiento → verificación bit a bit** contra un build de referencia
  compilado antes del cambio (así se validó `phaseGate` → `phaseShift`).
- **Física nueva → comprobación contra fórmula cerrada fail-loud a 1e-12** dentro del propio test,
  sin introducir la fórmula en el cálculo; oráculos independientes en el audit (suma sobre
  permutaciones, homomorfismo de grupo).
- Regresión de `quantum` (15 programas, todos exit 0 y sin `FAIL`; ojo, las líneas de resumen "0
  FAIL" contienen la palabra: filtrar con `grep FAIL | grep -v " 0 FAIL"`):
  `TestQuantum_{QubitMeasure01,Bell01,PhotonEntanglement01,BeamSplitter01,QFT01,QPE01,Shor01,HongOuMandel01,HongOuMandelFermiones01}`
  y `ScratchQuantum_{Grover,Teleportation,DensityMatrix,QubitsN,Decoherence,Fock}Audit01`.
- Compilación en Linux: la receta de la sección 49 (`mktemp -d`, `cp -r classes/com`, `-cp "$O:classes"`).
- Ediciones de varias líneas: `python3` con `assert s.count(old)==1` antes de reemplazar (falla si el
  texto no es único) o la herramienta `Edit`; tras `sed`, verificar con `grep`.
- El usuario pega la conversación entera en `Claude/ClaudeRevisionComplexArith.txt` (estilo `❯`);
  no reescribir lo suyo, solo añadir al final.
- Skills: ninguna propia del proyecto; no se creó ninguna.

### 8. Errores de esta sesión
1. **Suponer una confusión del usuario que no existía** (`beamSplitter(pi/4)`): respondí con una
   "trampa de unidades" cuando el usuario había elegido π/4 a propósito. Lección: ante un valor
   llamativo, responder primero a lo que se pregunta (qué hace la expresión) y, como mucho, preguntar
   si el valor es intencionado; no sermonear.
2. Menor: en el paso 5 de `TestQuantum_HongOuMandel01` escribí "R=0 o R=1 (sin divisor)"; R=1 es un
   espejo perfecto. Corregido antes del commit ("transparente / espejo perfecto: cada fotón sigue un
   camino fijo").

**SESIÓN CERRADA — punto de retomada EXACTO**:
1. Al retomar: `git fetch; git status -sb`.
2. Pendientes de decisión del usuario: `LICENSE.md`, `.odt` con `:` en `Claude/Revisiones/`,
   `TestRoots.java.desktop` (solo CRLF), `Claude_Talks.txt`.
3. Última oferta abierta: un test que combine imperfecciones en Fock — dip temporal + mal solapamiento
   espacial + polarización con `R_s ≠ R_p` (4+ modos, divisor `B(R_s) ⊕ B(R_p)`).
4. Otros candidatos: HOM en multipuerto (3 fotones en la DFT 3×3), doble rendija, HOM en
   `16_experimentos_guiados.md`.

## Quincuagesimoprimera sesión (27 octubre 2026) — preguntas de aprendizaje sobre `TestQuantum_BeamSplitter01`, sin código, PAUSADA

Arrancada con `git fetch; git status -sb`: `HEAD==origin/master==a52c18e`, sin commits pendientes; el
proyecto compila limpio en Linux y `ScratchQuantum_FockAudit01` da 15/15. Sesión solo de preguntas:
ningún cambio de código ni de documentación pública. Fichero nuevo del usuario sin trackear:
`Claude/Prompts.txt` (1 línea: su prompt de cierre de sesión) — no tocado, pendiente de decisión.

### 1. Preguntas de aprendizaje sobre `TestQuantum_BeamSplitter01` (sin código)
- **"El fotón entra por el puerto |0> (camino transmitido)"**: el qubit es el CAMINO, no la
  polarización. Semiespejo a 45° con 2 entradas y 2 salidas; `|0>` = camino horizontal (el que
  "sigue recto"), `|1>` = vertical. `ket0()` = un único fotón enviado con certeza por la entrada 0, la
  entrada 1 vacía. "Transmitido" es solo el nombre de la etiqueta (antes del primer divisor aún no ha
  sido transmitido por nada). Laboratorio: fuente de fotones individuales anunciados (SPDC), detectores
  de clic en cada salida (lo que simula el paso 4).
- **¿Qué cambia con `foton = Qubits.ket1()`?** Ejecutada una COPIA temporal en `/tmp` (sed
  `ket0()`→`ket1()`, el repo no se tocó). Las salidas se intercambian: P(salida 0)=sin²(φ/2),
  P(salida 1)=cos²(φ/2) — franjas desplazadas media franja, porque `H|1>=(|0>−|1>)/√2` mete un π extra.
  Efectos en el test: pasos 3-4 calculan bien pero la línea "Formula" sale invertida; **paso 5: 6/6
  FAIL** (oráculo `cos²` fijo para la entrada |0>); **paso 6: 6/6 FAIL** con V=−1 (y NaN con R=0):
  con entrada |1>, P(salida 0)=2RT(1−cos φ) vale 0 en φ=0 para toda R → contraste total.
  **Hallazgo didáctico**: en un MZ con 2 divisores iguales descompensados una salida conserva
  siempre franjas perfectas (oscuridad total) y la otra pierde contraste `2RT/(R²+T²)`; el paso 6 solo
  mira la salida 0, que con `ket0()` es la "mala". Ojo: los FAIL del test solo se imprimen, el
  programa no sale con código ≠ 0.
- **Oferta aceptada para más tarde** ("Antes de construirlo bien, voy a seguir preguntando sobre
  este"): generalizar `TestQuantum_BeamSplitter01` a cualquier entrada — oráculo según el puerto
  (cos²/sin²) y visibilidad de LAS DOS salidas en el paso 6. NO implementado.
- **¿Dónde está el −1 de H y por qué?** En `Qubits.java:234`, `m.setItem(1, 1, -s)`: elemento (1,1)
  (columna = entrada, fila = salida; "entra por 1 y sale por 1"); también en `beamSplitter(R)`
  (`−√T`). Por qué: (1) unitariedad/conservación — con todo positivo las 2 columnas coinciden, se
  pierde información y la probabilidad total puede valer 2; columnas ortogonales exigen un signo o
  fase opuestos (lo que se refuerza en una salida se cancela en la otra); (2) físicamente, relaciones
  de Stokes r'=−r (salto de π al reflejar desde el medio de menor índice); (3) en la convención del
  código el −1 cae en una transmisión, no en una reflexión: es convención, multiplicar una salida por
  −1 es mover el cero de fase de su detector (inobservable). Invariante físico:
  (t·t')/(r·r') = −1 (H: 1·(−1)/(1·1); divisor simétrico `[[1,i],[i,1]]/√2`: 1·1/(i·i)). Dónde se
  nota: oscuridad total del MZ con φ=0, el desplazamiento cos²↔sin² con `ket1()`, y los signos ±½ de
  HOM (`Per(H)=0`). El usuario dijo que yo le había sugerido antes preguntar "¿por qué H tiene un −1 en
  la esquina?"; no aparece en el log crudo (`grep esquina`), se respondió sin discutirlo.

### 2. Reglas, workflow y procedimientos usados (vigentes, sin cambios respecto a la sesión 50)
- Español; tratar los valores/preguntas del usuario como deliberados y responder primero a lo
  preguntado.
- **Cuando el usuario dice "voy a seguir preguntando sobre este" / "antes de construirlo", NO tocar
  el repo**: responder y, si hace falta comprobar algo, hacerlo en una copia temporal fuera del repo
  (`mktemp -d` + sed sobre la copia + compilar junto a `src/com` con la receta de Linux).
- Para afirmar qué haría un cambio hipotético en un test, **ejecutarlo** en la copia temporal en vez
  de deducirlo: así salió el hallazgo de la salida con contraste perfecto.
- Compilación Linux: receta de la sección 49 (`mktemp -d`, `cp -r classes/com`, `-cp "$O:classes"`).
- Cierre: sección aquí + bloque "DIA N" al final del log crudo (solo añadir) + memoria + commit
  `Claude/` aparte + push. Sin skills propias del proyecto.

### 3. Errores de esta sesión
Ninguno detectado.

**SESIÓN PAUSADA — punto de retomada EXACTO**:
1. Al retomar: `git fetch; git status -sb`.
2. El usuario estaba haciendo preguntas sobre `TestQuantum_BeamSplitter01`; continuar por ahí.
3. Pendiente (aceptado, sin implementar): generalizar `TestQuantum_BeamSplitter01` a entrada |0> o
   |1> (oráculo cos²/sin² según el puerto, visibilidad de las dos salidas en el paso 6). Resumen de
   fase y OK antes de tocar código; `VERSION` no aplica (el test no tiene campo VERSION, comprobado).
4. Pendientes de decisión del usuario: `LICENSE.md`, `.odt` con `:` en `Claude/Revisiones/`,
   `TestRoots.java.desktop` (solo CRLF), `Claude_Talks.txt`, `Claude/Prompts.txt` (nuevo).
5. Candidatos: test Fock con imperfecciones combinadas (dip temporal + solapamiento espacial +
   `R_s ≠ R_p`), HOM 3 fotones en DFT 3×3, doble rendija, HOM en `16_experimentos_guiados.md`.

## Quincuagesimosegunda sesión (24 diciembre 2026) — revisión tras actualizar a Linux Mint 22, gnuplot, `adjugate()` y `.odt` dañado, CERRADA Y PUSHEADA

Arrancada con `git fetch; git status -sb`: al día con `origin`, con un cambio de comentario sin comitear.
El usuario actualizó el equipo a Linux Mint 22 (wilma) y pidió comprobar que todo funciona y actualizar
lo necesario. No se instaló ningún paquete.

### 1. Estado del equipo
Mint 22, gnuplot 6.0, git 2.43, `gh` 2.45 con sesión iniciada, Eclipse 4.40 (no se abrió), `java`/`javac`
por defecto 24.0.1 (sin soporte; hay OpenJDK 21 LTS instalado: cambiarlo es decisión del usuario).
Sin servicios fallidos ni paquetes pendientes según la caché de apt.

### 2. Cambios (todos comiteados y pusheados)
- `ac6743f`: nombre `TestQuantum_QubitMeasure01` en un comentario (cambio pendiente del árbol).
- `9668881` `SimpleGnuplot`: **las gráficas salían vacías en Linux**. `DEFAULT_TERMINAL` era
  `set terminal windows`; con gnuplot 6.0 deja el terminal en `unknown` y el `plot` no genera nada, sin
  error visible (Java no lee stderr). Ahora solo se emite en Windows. Verificado: PNG generado desde
  Java y guion de ventana con terminal `wxt` sin avisos. La ventana no se miró en pantalla.
- `4a6cf8a`: `matesJosete` y `Testproducts01` adaptados (`base(String)` → constructor desde cadena;
  `tensorprod` → `VectorComplex.tensorprod`, que no conjuga; datos reales, mismo resultado). **Todo
  `src/` compila sin errores.**
- `2fa3c25` `MatrixComplex` 1.80: **`adjugate()` daba resultados erróneos**. `MatrixComplexCharPoly.cofactor()`
  usaba `cofactors(fila,col)` (alterna signos dentro de la submatriz) en vez de `minor(fila,col)`.
  Auditoría temporal (no está en el repo): `A·adj = adj·A = det·I`, `det` por Leibniz, 1008 matrices
  2×2..6×6 reales y complejas: antes 999 fallos, después 0 (peor error relativo 2,8e-14).
- `c3461f3`: el `.odt` trackeado `Claude/Revisiones/Revisión_Técnica__Complex_java.odt` estaba
  **dañado** (zip ilegible); sustituido por la copia íntegra sin trackear (la del nombre con `:`, que
  sigue en disco). El resto de zip/odt/docx/xlsx/jar trackeados y `doc.7z` pasan la prueba de integridad.

Batería de `quantum` + `TestComplex01/07`, `TestGamma01`, `TestZeta01` (19 programas): sin FAIL.

### 3. Reglas, workflow y procedimientos
- Vigentes las de las sesiones 50-51 (español; resumen y OK antes de una fase nueva; `VERSION` con
  `date`; comitear si compila; push cuando el usuario lo pide o al cerrar sesión).
- Compilación Linux simplificada, ya sin excluir nada: `O=$(mktemp -d); cp -r classes/com $O/;
  javac -nowarn -encoding UTF-8 -cp "$O:classes" -d $O $(find src -name '*.java')`.
- Sin skills propias del proyecto.

### 4. Errores de esta sesión
1. Se lanzaron los tests tras un `javac` fallido: todos `exit=1` por falta de clases. Comprobar el
   código de `javac` antes de ejecutar nada.
2. Se dijo que el aviso de `set terminal windows` "no rompe nada" porque el guion seguía; faltaba
   probar un `plot` detrás, y no dibujaba nada. No dar un aviso por inocuo sin probar el efecto.
3. Se repitió "pendiente de tu decisión" con una lista de ficheros sin explicar qué había que decidir;
   el usuario tuvo que preguntar. Explicar cada pendiente con su opción recomendada.

**SESIÓN CERRADA — punto de retomada EXACTO**:
1. Al retomar: `git fetch; git status -sb`.
2. El usuario estaba preguntando sobre `TestQuantum_BeamSplitter01` (sesión 51). Aceptado y sin
   implementar: generalizarlo a entrada |0> o |1> y mostrar la visibilidad de las dos salidas.
3. Ficheros por decidir (recomendación entre paréntesis): `LICENSE.md` AGPL frente a `LICENSE` MIT
   (decide el usuario); `TestRoots.java.desktop`, enlace a un adjunto de Thunderbird (sacarlo del repo y
   dejarlo en disco); `Claude_Talks.txt` (no subir); `Claude/Prompts.txt` y `quantum_doc/Experimentos/`
   (opcionales); `.odt` con `:` (ya es redundante).
4. Candidatos: Fock con imperfecciones combinadas, HOM 3 fotones DFT 3×3, doble rendija, HOM en
   `16_experimentos_guiados.md`.

### 5. Después del cierre (mismo día): auditorías de gráficos en Linux
- El usuario pidió ver algo ejecutándose: `TestQuantum_QFTBridge01`, 12/12, abre 6 ventanas de gnuplot
  (comprobado que existen; el contenido no se miró).
- `3e631c5` y `75032c7`: cuatro auditorías fallaban en Linux porque sustituían gnuplot por un `.bat`
  (dos con rutas fijas `C:\cygwin64\...`). `ScratchQuantum_BlochSphereAudit01` lleva su propio
  sustituto `.sh`/`.bat` (12/12); las otras tres usan la clase nueva `TestComplex/GnuplotDecoy.java`:
  MultiPlot 7/7, PlotPower 24/24, NamedSeries 19/19. Las comprobaciones de `set terminal windows` ahora
  dependen de la plataforma. No probado en Windows.
- Ojo: que todo `src/` compile no significa que todos los programas de `TestComplex` se ejecuten en
  Linux; solo se ha ejecutado una parte.

El punto de retomada de arriba sigue vigente.

### 6. Cierre de la jornada
Resumen en `Claude/Resumen_2026_1224.md`. Nota del 24/12 añadida a `GuiaPlotting.md` (terminal de
gnuplot por plataforma). Todo `src/` compila al cierre. El proyecto no tiene `CLAUDE.md`, skills ni
workflows propios: las reglas viven en este documento y en la memoria. El punto de retomada no cambia.

---

*Última actualización de este bloque: sesión del 30-31 julio + 1 agosto 2026. Sección "Complex.java" (sesión 1-2) congelada tras el commit `72fd463`; sección "Mantenimiento de repositorio" añadida tras los commits `75c95a1` y `ef7bfc2` (tag `v1.0`); sección "Tercera sesión de revisión" añadida tras los commits `20a4bb3` y `a39f99a`; sección "Cuarta sesión de revisión" añadida tras los commits `a5d6a99`, `6131af8` y `bd1b3fd`; sección "Quinta sesión de revisión" añadida tras el commit `dccaf1f`; sección "Sexta sesión de revisión" (paso 1 + paso 2 + auditoría matemática) cerrada tras el commit `687b26a` — ver "CIERRE DE LA SEXTA SESIÓN" para el resumen completo. Sección "SÉPTIMA SESIÓN" (paso 3: migración Vector→VectorComplex + 4 features de propina + 18 arreglos sueltos preexistentes) cerrada tras los commits `15af1f2`..`1499cc2` (más el descarte de `.gitignore`). Sección "OCTAVA SESIÓN" (auditoría matemática de `MatrixComplex.java`) — 31 julio: los **6 hallazgos catalogados resueltos** (commits `cd49ced`/`83e396d`/`db4c912`/`2617010`/`f681881`/`43d26c0`/`d67e5aa`). Continuación 1 agosto: hallazgo colateral del hallazgo 6 resuelto (commit `2b20c68`); bloque EQUATION SYSTEMS auditado (5 hallazgos, sin fix); `VectorComplex.java` auditado por primera vez (6 hallazgos, sin fix); inventario de la pila sin trackear parcialmente hecho (`.gitignore` commit `e3fdd82`, resto pendiente). **Continuación 1 agosto (misma sesión, tras la pausa)**: punto 4 (inventario de sueltos) cerrado del todo, commit `599ca5b` — ver sección "Punto 4 — CERRADO" arriba. Auditoría de `VectorComplex.java` cerrada del todo (4 fases, commits `af54b98`/`2181bff`/`a06ec96`/`5c35ab7`) — ver sección "Auditoría de VectorComplex.java — CERRADA" arriba. Bloque EQUATION SYSTEMS de `MatrixComplex.java` cerrado del todo (5 hallazgos, commits `2b1bb18`/`063e1dd`/`d806520`/`4902f05`/`b1f53de`) — ver sección "Bloque EQUATION SYSTEMS — CERRADO" arriba. Riesgo residual de `Syseq.solution()` (aplazado al cerrar el Hallazgo 3) resuelto del todo a petición del usuario (commits `c662ead`/`0743c90`). `Jordan.java` retomado a petición del usuario: compilación arreglada + 2 bugs reales encontrados y verificados (commits `0f4d047`/`ded5582`), con una limitación de diseño (multiplicidad geométrica > 1) y un hallazgo colateral de robustez numérica del buscador de raíces documentados y aplazados a petición explícita del usuario. Últimos `System.exit()` del proyecto arreglados en `Polynom.java`/`geom/Plane.java` (commits `a09075b`/`0537f42`), incluyendo el que ya se sabía que podía matar la JVM vía `MatrixComplex.rank2()`. Sección "NOVENA SESIÓN"/"SESIÓN PAUSADA — 2 agosto" cerrada con `TestJordanAudit01` resuelto, `logm()` implementado (no conectado a `log()`), y el desbordamiento de Durand-Kerner resuelto en general vía `solveRobust()` — ver esas secciones para el detalle y la hoja de ruta QR-con-desplazamientos guardada. **Sección "DÉCIMA SESIÓN" abierta hoy tras el commit `f1a0743`** (Etapa 1: `Hessenbergfactor`), **continuada tras el commit `d760dcc`** (Etapa 2: `QRSchurfactor` sin desplazar, con un bug real de cancelación catastrófica encontrado y corregido también retroactivamente en `Hessenbergfactor`), **tras el commit `7cce96d`** (Etapa 3: desplazamiento de Wilkinson — resuelve el caso de módulo igual, mejora la precisión general a ~1e-15/1e-16) **y tras el commit `ad5d247`** (Etapa 4: `Eigenspace.eigenvaluesQR()`, comparación exhaustiva contra el motor por defecto — resultado mixto, sin ganancia sistemática, el motor por defecto NO se sustituye) **tras el commit `81b55c4`** (fallback real: `eigenval()` cae a `QRSchurfactor` solo si `solveRobust()` lanza excepción — confirmado con 5 matrices reales encontradas en una búsqueda acotada, rescatadas las 5) **y tras el commit `a8aff61`** (`Polynom.solve()`/`solve(double)` recableados a `solveRobust()`, arregla `TestPolynom02`/`TestRoots01`/`TestPolynomFromRoots01`) — con esto **las 4 etapas planificadas de la hoja de ruta QR-con-desplazamientos están completas**, más los dos hallazgos derivados aplicados. Sesión continuada tras `5e6f5c6` (`logm()` conectado a `log()`), `b139eb4`/`84c6dc5` (colgado de `logTaylor()` arreglado) y `3f8bc68`/`bc240f0` (reestructuración de `Polynom.java` completa, `PolynomFormat`+`PolynomPlot`). Candidato abierto que queda: `MatrixComplex.java`, su propio proyecto multi-sesión aparte, sin empezar — ver sección "Reestructuración arquitectónica..." arriba. **Sección "Undécima sesión" (30 julio-3 agosto 2026) cerrada con la reestructuración de `MatrixComplex.java` Etapas 1-2 completas** (`MatrixComplexFormat`/`MatrixComplexFunctions`, commits `626af10`/`c102ae5`/`cd355e1`). **Duodécima sesión (3 agosto 2026)**: retomada la hoja de ruta, decidido el desglose exacto de las 4 sub-fases de la Etapa 3 (EQUATION SYSTEMS) y completada la sub-fase A+B (`MatrixComplexEquationSystems`, commit `2fdb0f6`) — ver sección "Reestructuración de MatrixComplex.java — Etapa 3, sub-fase A+B completa" arriba para el detalle, incluido un hallazgo de entorno (truncado silencioso de `javac` en lotes grandes, con workaround documentado). **Decimotercera sesión (2 agosto 2026)**: completadas las sub-fases C (`MatrixComplexRank`, commits `031817e`/`a236024` — incluye la eliminación de 2 métodos muertos, uno con bucle infinito genuino preexistente), D (`MatrixComplexOrtho`, commit `13975af`) y E (`MatrixComplexKernel`, commit `4b31458`), cerrando la Etapa 3 entera — ver sección "Reestructuración de MatrixComplex.java — Etapa 3 CERRADA (sub-fases C, D, E)" arriba para el detalle completo. De propina, arreglado a fondo `gramSchmidtGauss()` (commit `2926149`): no solo crasheaba en matrices no cuadradas, sino que devolvía un resultado no ortogonal en ~43% de las matrices cuadradas normales por una interacción con el pivoteo parcial de `triangleUp()` (Octava sesión) — verificado 0/394 tras el fix en un barrido amplio. `MatrixComplex.VERSION` terminó en `1.45`. Candidato siguiente: Etapa 4 (`UNARY OPERATORS`, 867 líneas), sin empezar. **Decimocuarta sesión**: Etapa 4 completa (`MatrixComplexUnary`, commit `4f4acef`), incluido un `StackOverflowError` real de `adjunct(int[])` (recursión infinita, cero llamadores en todo el proyecto) encontrado y arreglado. **Decimoquinta sesión**: Etapa 5 completa (`MatrixComplexCharPoly`, commit `1078c9a`) — con esto se CIERRA del todo la hoja de ruta de reestructuración de `MatrixComplex.java` (Undécima a Decimoquinta sesión, 5 etapas); nota obsoleta de "limpieza de la pila sin trackear" corregida (cerrada desde el 1 de agosto); `Jordan.factorize()`/`factorize2()` fallan alto ante `P`/`J` que no reconstruyen la matriz (commit `4ef6d72`); `MatrixComplex.bestNumDecs()` techo bajado de 8 a 5 decimales, medido con un barrido de 75+63 casos antes de aplicar (commit `179bb56`). **Decimosexta sesión**: candidato de deflación de `Polynom` como señal de recuento de multiplicidad, diseñado y medido con el mismo rigor (barrido de 298+295 grupos) — mejora real en multiplicidad 3 pero con falsos positivos peores y más groseros que el baseline; DESCARTADO. Variante "doble señal" (bestNumDecs Y deflación) medida a continuación en la misma sesión — empata o empeora al baseline, sin reducir falsos positivos (ambas heurísticas fallan a la vez en gaps mínimos, no son independientes) — también DESCARTADA. Investigación de deflación cerrada del todo. Sesión continuada con QR-con-desplazamientos (plan `mutable-rolling-stardust.md`): la Etapa 5 (motor por defecto) medida contra los mismos casos — gana limpio en autovalor repetido real (precisión ~35-47× mejor, agrupamiento y falsos positivos también mejoran), pero empata en autovalor repetido complejo pese a la misma mejora de precisión. Diagnosticado el porqué: `bestNumDecs()` agrupa por redondeo por componente, que penaliza lo complejo el doble (parte real Y parte imaginaria deben caer del mismo lado del cubo). Medido un candidato de agrupamiento por DISTANCIA en vez de redondeo — con `tolFactor≈0.5-1` mejora o empata en TODAS las métricas a la vez (real, complejo y falsos positivos), cerrando el hueco real/complejo. Candidato real identificado con punto dulce (`tolFactor≈0.5-1`) — **implementado en la misma sesión** (`Eigenspace.VERSION` `1.9→1.10`): `QRSchurfactor` por defecto + agrupamiento por distancia (cadena, no ancla). Verificado contra la API real y una batería de 55 ficheros: 0 regresiones, 2 mejoras genuinas (`TestJordan02` pasa por primera vez en la historia del proyecto; `TestEigenV04` deja de crashear). A petición del usuario, revisada la comparación equivalente en `Diagfactor.java` — resultó ser código muerto (`isDiagonalizable__()`, cero llamadores, ya marcado deprecated en su Javadoc), borrado en vez de arreglado (`Diagfactor.VERSION` `1.3→1.4`), verificado con una batería de 33 ficheros sin discrepancias. Investigado además el `ArrayIndexOutOfBoundsException` colateral de `eigensolve()`: causa raíz en `nbrOfSolutions()` sobreestimando grados de libertad para un autovalor defectuoso impreciso; arreglo acotado en `setEigenvectors()` (falla alto con mensaje claro, mismo patrón que `Jordan.checkReconstruction()`, sin tocar el núcleo de `EQUATION SYSTEMS`) — `Eigenspace.VERSION` `1.10→1.11`, verificado sin regresiones reales en una batería de 55 ficheros. Confirmado que `vectorprod()` n-dimensional ya estaba hecho (sesión anterior, `vectorprodN()`). Retomado el techo de precisión para autovalores repetidos: bonus confirmado (`TestJordan01` pasa 4/5 casos, antes 1/5) y un candidato nuevo anotado sin investigar (autovector base degenerado en un bloque de Jordan simple de multiplicidad 2, 5º caso de `TestJordan01`) — sesión pausada a petición del usuario con ese candidato como punto exacto de retomada. **Decimoséptima sesión**: ese candidato investigado a fondo y cerrado — confirmado que la diferencia entre el autovalor real (`~1.9999999999999998`) y el exacto (`2.0`) es de solo medio ULP, y aun así basta para que `N=A-λI` sea genuinamente de rango completo (no un fallo de `rank()`), el mismo techo de precisión ya documentado llevado a su caso límite; verificado que `checkReconstruction()` (VERSION 1.4) ya lo atrapa correctamente y falla alto — sin cambios de código, solo documentación, a petición del usuario. Continuación de la misma sesión: retomado el candidato "layout `double[]`/Vector API" — reconocimiento inicial revela un candidato mucho más grande de lo asumido (`Complex` tiene 5 campos, no 2; bloqueador de compliance Java 1.8 para `jdk.incubator.vector`; ~13.700 líneas si se migra el layout de forma consistente) — decisión del usuario de empezar por la ganancia rápida: `MatrixComplex.times(MatrixComplex)` recableado a acumulación in-place vía `plusEq()` (mismo idioma ya usado en `ComplexFunctions.java`), ~5-15% más rápido y menos varianza por GC, verificado con una batería de 143 ficheros sin regresiones reales (2 mismatches aparentes trazados a timeout preexistente no relacionado en `determinantAdj()`). Continuación: mismo patrón aplicado a `MatrixComplexFunctions.sqrtTriangular()` (el único acumulador `Complex` genuino de ese fichero, el resto opera a nivel de matriz completa) — con una precaución extra (el acumulador arrancaba en `Complex.ZERO`, la constante compartida, cambiado a una instancia privada antes de usar `plusEq()` para no corromperla). Verificado con una batería de 55 ficheros sin regresiones reales; un mismatch aparente resultó ser un bug preexistente genuino en el propio fichero de test `TestTaylorSeries08.java` (NPE por falta de guard `isDiagonalizable()`, confirmado a tasa similar en ambos builds con 20 ejecuciones cada uno) — arreglado a petición del usuario. `MatrixComplex.VERSION` terminó la sesión en `1.50`. Candidato "ganancia rápida con `*Eq`" agotado en los acumuladores `Complex` sueltos identificados; sesión pausada a petición del usuario con dos caminos abiertos sin decidir: (A) diseñar un `*Eq` a nivel de `MatrixComplex` para los bucles de Taylor/Mercator (más grande, mismo espíritu), o (B) la decisión de infraestructura (compliance Java 1.8→16+/17+ para `jdk.incubator.vector`, bloqueante para SIMD real pero de mayor alcance que una clase) — ver "SESIÓN PAUSADA — Decimoséptima sesión, continuación" para el detalle completo y la lección de proceso sobre no fiarse de un recuento por grep para dimensionar alcance. **Vigesimoctava sesión (10-11 agosto)**: hoja de ruta de "nuevos instrumentos matemáticos" cerrada del todo (digamma/poligamma, erf/erfc, eta de Dirichlet, polilogaritmo, Bessel J/Y — commits `ea2b749`..`cce116c`), seguida de 2 bugs reales encontrados y arreglados en cadena (`Complex.isPureReal()`/`isPureImaginary()` excluían el cero, commit `ab7d061`; `MatrixComplexFunctions.exp()` devolvía matriz cero en vez de identidad para `exp(0)`, commit `8893d10`) — ver "SESIÓN PAUSADA — Vigesimoctava sesión" para el detalle. **Vigesimonovena sesión (11 agosto)**: documentación de la API generada de cero — Javadoc de los 42 ficheros de `com.ipserc.arith` traducido a inglés (commit `8dc0282`), los 89 errores de `javadoc` preexistentes arreglados (commit `d239f4d`), y 20 clases/tipos sin descripción real encontrados y corregidos tras un escaneo automatizado de todo el HTML generado (commits `faca474`/`c380786`) — `doc/` termina con 0 errores y 0 descripciones vacías en ~200 páginas. Ver "SESIÓN PAUSADA — Vigesimonovena sesión" para el detalle completo, la lección de proceso sobre cómo detectar descripciones vacías (no salen como error de `javadoc`), y los 2 candidatos abiertos sin urgencia para la próxima sesión. **Trigesimoprimera sesión (12 agosto 2026)**: limpieza de los 10 imports sin usar en `com.ipserc.arith` detectados con `ecj` (commit `053ed45`, herramienta nueva para el proyecto — ver la sección propia para dónde vive el jar standalone), seguida de un plan completo (sin implementar, PAUSADO por el usuario antes de aprobar) para nombrar las series de los plots a voluntad en vez de "Series N", cubriendo `SimpleGnuplot`/`MatrixComplexPlot`/`Fourier`/`Laplace`/`Z`/`Polynom`. Plan guardado en `C:\Users\josel\.claude\plans\quirky-wondering-yao.md` — ver "Trigesimoprimera sesión" arriba para el detalle completo y el punto exacto de retomada.*
