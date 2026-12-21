package com.multithreading;

///Java does not support multiple Inheritance, 
///If we extends Thread class, we will be missing one of the concept of oops.
///Which is Inheritance 
public class TestThreadDemo1 extends Thread {

	public static void main(String[] args) {
		System.out.println(Thread.currentThread());

		System.out.println("main method started ");
		TestThreadDemo1 t1 = new TestThreadDemo1();
		t1.start();

		for (int i = 0; i <= 10; i++) {
			System.out.println("main : " + i);
		}

		System.out.println("main method ended ");

	}

	@Override
	public void run() {
		System.out.println(Thread.currentThread());
		System.out.println("Hello ");
		for (int i = 0; i <= 10; i++) {
			System.out.println("run : " + i);
		}

	}

}
