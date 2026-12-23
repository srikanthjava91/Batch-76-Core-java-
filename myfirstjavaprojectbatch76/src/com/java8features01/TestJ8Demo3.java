package com.java8features01;

public class TestJ8Demo3 {

	public static void main(String[] args) {

		Runnable m = () -> {
			for (int i = 0; i <= 10; i++) {
				System.out.println("run : " + i);
			}
		};

		Thread t = new Thread(m);
		t.start();

		for (int i = 0; i <= 10; i++) {
			System.out.println("main : " + i);
		}
	}

}
