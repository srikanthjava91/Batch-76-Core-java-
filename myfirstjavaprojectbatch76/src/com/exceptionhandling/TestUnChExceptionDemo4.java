package com.exceptionhandling;

public class TestUnChExceptionDemo4 {

	public static void main(String[] args) {

		System.out.println("main method strated ");
		int[] arr = new int[4];

		try {
			arr[0] = 10;
			arr[1] = 20;
			arr[2] = 30;
			arr[3] = 40;
			arr[4] = 50;
		
		}catch(IndexOutOfBoundsException e) {
			System.err.println(e.toString());
		}

		for (int a : arr) {
			System.out.println(a);
		}

		System.out.println("main method ended ");
	}

}
