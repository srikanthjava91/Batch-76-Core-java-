package com.java8features01;

interface In4 {
	int sqrt(int i);
}

public class TestJ8Demo4 {

	public static void main(String[] args) {

		In4 i = (a) -> {
			int sqr = a * a;
			return sqr;
		};

		System.out.println(i.sqrt(10));

	}

}
