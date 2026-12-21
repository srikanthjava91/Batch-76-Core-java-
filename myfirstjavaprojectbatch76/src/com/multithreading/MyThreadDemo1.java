package com.multithreading;

public class MyThreadDemo1 extends Thread {

	public static void main(String[] args) {
		System.out.println("main method started ");
		Thread.currentThread().setPriority(5);
		
		MyThreadDemo1 m = new MyThreadDemo1();

		///start() Causes this thread to begin execution; 
		///the Java Virtual Machine calls the run method of this thread.
		///
		m.setDaemon(true);
		m.start();
//		m.start();

		for (int i = 0; i <= 100; i++) {
			System.out.println("main " + i);
		}

		System.out.println("main method ended ");
	}

//	@Override
//	public void start() {
//		System.out.println("start method called !!");
//	}

	@Override
	public void run() {
		Thread.currentThread().setPriority(MAX_PRIORITY);
		Thread.currentThread().setName("Vcube-1");
		System.out.println(Thread.currentThread());

		for (int i = 0; i <= 100; i++) {
			System.out.println("run " + i);
		}
	}

}
