package com.exceptionhandling;

public class TestUnChExceptionDemo3 {

	public static void main(String[] args) {
		String s1 = "Java";
		System.out.println(s1.length());// 4
		
		try {
			String s4 = null;
			// null . dot any operation is NPE
			System.out.println(s4.length());// NullPointerException
		} catch (Exception e) {
			System.err.println("in catch !!");
//			System.err.println(e.getMessage());//Description
//			e.printStackTrace();// Name + Description + Location
			System.err.println(e.toString());// Name + Description
			System.err.println(e);////Name + Description
		}

		String s2 = "Srikanth";
		System.out.println(s2.charAt(4));// a

		String s3 = "null";
		System.out.println(s3.length());// 4

	}

}
