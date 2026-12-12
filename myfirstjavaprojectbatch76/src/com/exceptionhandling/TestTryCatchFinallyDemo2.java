package com.exceptionhandling;

public class TestTryCatchFinallyDemo2 {

	public static void main(String[] args) {
		System.out.println("main method started ");
		System.out.println(hello());

	}

	static int hello() {
		try {
			System.out.println("in try !");
			System.out.println(10 / 0);
			return 111;
		} catch (Exception e) {
			System.out.println("in catch !");
			return 222;
		} finally {
			return 333;
		}
	}
}
