package com.multithreading;

public class MyThreadDemo4 extends Thread {

	public static void main(String[] args) {
		System.out.println("main method started ");

		MyThreadDemo4 m = new MyThreadDemo4();
//		m.setDaemon(true);
		m.start();
		m.interrupt();

		for (int i = 0; i <= 3; i++) {
			System.out.println("main : " + i);
		}
		System.out.println("main method ended ");
	}

	@Override
	public void run() {
		System.out.println("run method strated ");
		for (int i = 0; i <= 3; i++) {
			System.out.println("run : " + i);
//			Thread.yield();
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				System.err.println("Got intrrupted !!");
				e.printStackTrace();
			}
		}

		System.out.println("run method ended ");
	}
}
