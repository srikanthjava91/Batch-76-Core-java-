package com.java8features01;

@FunctionalInterface
interface In2 {
	public abstract int add(int i, int j);
}

public class TestJ8Demo2 {

	public static void main(String[] args) {

		In2 i1 = (i, j) -> {
			int sum = i + j;
			return sum;
		};

		int sum = i1.add(100, 200);
		System.out.println("sum of two numbers : " + sum);
	}

}
