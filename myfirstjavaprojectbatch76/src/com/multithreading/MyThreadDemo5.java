package com.multithreading;

public class MyThreadDemo5 {

	public static void main(String[] args) throws InterruptedException  {
		System.out.println("main method started ");
		System.out.println("RED : Stop");
		Thread.sleep(5000);

		System.out.println("Orange : Ready to go");
		Thread.sleep(5000);

		System.out.println("Green : GO");
		Thread.sleep(5000);

		System.out.println("main method ended ");

	}

}
