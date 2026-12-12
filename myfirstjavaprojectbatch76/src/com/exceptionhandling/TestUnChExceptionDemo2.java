package com.exceptionhandling;

public class TestUnChExceptionDemo2 {

	public static void main(String[] args) {

		System.out.println("main method started ");
		try {
			System.out.println("In try ");
			System.out.println(10 / 0);
			System.out.println("Good Day ");
//			No exception of type Object can be thrown; 
//			an exception type must be a subclass of Throwable
		} catch (Throwable e) {
			System.out.println("in catch ");
		}
		System.out.println("main method ended ");

	}

}
