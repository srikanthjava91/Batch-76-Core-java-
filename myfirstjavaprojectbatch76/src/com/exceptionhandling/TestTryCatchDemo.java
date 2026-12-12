package com.exceptionhandling;

public class TestTryCatchDemo {

	public static void main(String[] args) {

		try {
			try {
				System.out.println("A");
				throw new NullPointerException();
			} catch (ArithmeticException e) {
				System.out.println("B");
			} finally {
				System.out.println("C");
			}
		} catch (NullPointerException e) {
			System.out.println("D");
		} finally {
			System.out.println("E");
		}

//		try {
//			System.out.println("in try ");
		////			System.out.println(10 / 0);
//			String s = "one";
//			int i = Integer.parseInt(s);
//			System.out.println(i);
//		}

//		catch (Exception e) {
//			System.out.println("in EX");
//		}

//		catch (ArithmeticException e) {
//			System.out.println("in Ar Ex");
//		}

	}

}
