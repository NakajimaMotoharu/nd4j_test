package com.nakajima.main;

import org.nd4j.linalg.api.ndarray.INDArray;
import org.nd4j.linalg.factory.Nd4j;

public class Main {
	static {
		loadNd4j();
	}

	public static void main(String[] args) {

		int n = 1024 * 8;

		INDArray A = Nd4j.create(createRandomMatrix(n));
		INDArray B = Nd4j.create(createRandomMatrix(n));

		long st = System.currentTimeMillis();
		A.mmul(B);
		long en = System.currentTimeMillis();

		System.out.println(en - st);
	}

	public static double[][] createRandomMatrix(int n){
		double[][] mat = new double[n][n];

		for (int i = 0; i < n; i++){
			for (int j = 0; j < n; j++){
				mat[i][j] = Math.random();
			}
		}

		return mat;
	}

	public static void loadNd4j(){
		INDArray A = Nd4j.create(new double[][]{{1}});
		INDArray B = Nd4j.create(new double[][]{{1}});
		A.mmul(B);
	}
}