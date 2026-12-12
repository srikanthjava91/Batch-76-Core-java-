package com.exceptionhandling;

import java.util.Scanner;

public class TestThrowDemo1 {

	public static void main(String[] args) {
		System.out.println("main method started ");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number : ");
		int a = sc.nextInt();

		System.out.println("Enter b number : ");
		int b = sc.nextInt();

		if(b!=0) {
			System.out.println(a / b);
		}else {
			throw new ArithmeticException("Arey Dont send Zero's rey ");
//			System.out.println();
		}

		System.out.println("main method ended !! ");
	}
}
