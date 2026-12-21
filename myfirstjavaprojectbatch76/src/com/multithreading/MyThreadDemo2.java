package com.multithreading;

///Q) extends a Thread & implements a Runnable which process is better to create a Thread..? 
///ans : implements a Runnable is the best option, 
///because extends Threads will stop Inheritance benefits.
///

public class MyThreadDemo2 extends Test implements Runnable {

	public static void main(String[] args) {
		System.out.println("main method strated ");

		MyThreadDemo2 m = new MyThreadDemo2();
		Thread t = new Thread(m);
		t.start();

		for (int i = 0; i <= 10; i++) {
			System.out.println("main : " + i);
		}

		System.out.println("main method ended ");

	}
	
	public void run(int i) {
		System.out.println("Hello " + i);
	}

	@Override
	public void run() {
		for (int i = 0; i <= 10; i++) {
			System.out.println("run : " + i);
		}
	}
}
