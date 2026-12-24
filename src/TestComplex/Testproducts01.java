package TestComplex;

import com.ipserc.arith.matrixcomplex.MatrixComplex;
import com.ipserc.arith.vectorcomplex.VectorComplex;

public class Testproducts01 {

	public Testproducts01() {

	}

	public static void main(String[] args) {
		MatrixComplex aMat = new MatrixComplex(1,4);
		MatrixComplex bMat = new MatrixComplex(1,3);
		MatrixComplex resultMat;
		
		aMat.initMatrixRandomInt(4);
		bMat.initMatrixRandomInt(4);
		resultMat = new VectorComplex(aMat).tensorprod(new VectorComplex(bMat));
		resultMat.println("tensorprod");
		resultMat = aMat.kroneckerprod(bMat);
		resultMat.println("kroneckerprod");
		
		

	}

}
