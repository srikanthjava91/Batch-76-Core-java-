package com.multithreading;

class JThread1 extends Thread {
	@Override
	public void run() {
		int sum = 0;
		for (int i = 0; i <= 50; i++) {
			System.out.println("J1 Thread : " + i);
			sum = sum + i;
		}
		System.out.println("Sum of JThread1 : " + sum);
	}

}

class JThread2 extends Thread {
	@Override
	public void run() {
		int sum = 0;
		for (int i = 51; i <= 100; i++) {
			System.out.println("J2 Thread : " + i);
			sum = sum + i;
		}
		System.out.println("Sum of JThread2 : " + sum);
	}

}

class JThread3 extends Thread {

	JThread2 j2;

	JThread3(JThread2 j2) {
		this.j2 = j2;
	}

	@Override
	public void run() {
		int sum = 0;
		for (int i = 101; i <= 150; i++) {

			if (i == 125) {
				try {
					j2.join();
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
			}

			System.out.println("J3 Thread : " + i);
			sum = sum + i;
		}
		System.out.println("Sum of JThread3 : " + sum);
	}

}

public class MyThreadDemo6 {

	public static void main(String[] args) {
		System.out.println("main method started ");

		JThread1 j1 = new JThread1();
		JThread2 j2 = new JThread2();
		JThread3 j3 = new JThread3(j2);

		j1.start();
		j2.start();
		j3.start();
	}
}
