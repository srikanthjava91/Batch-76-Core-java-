package com.exceptionhandling;

public class TestTryCatchFinallyDemo1 {

	public static void main(String[] args) {
		System.out.println("mian method strated !!");

		try {
			System.out.println("in try ");
//			System.out.println(10.5 / 0.0);//Infinity
//			System.out.println(10.5 / 0);//Infinity
//			System.out.println(0 / 0);// AE : / by zero
//			System.out.println(0.0 / 0.0);//NaN
			System.out.println(0 / 0.0);
			System.out.println("Hello");
			System.exit(10);
		}

		catch (ArithmeticException e) {
			System.err.println("in catch ");
			System.err.println(e.getMessage());
		} catch (Exception e) {
			System.err.println("in catch ");
			System.err.println(e.getMessage());
		}

		finally {
			System.out.println("in finally !!");
		}

		System.out.println("mian method ended !!");

	}

}
