package com.exceptionhandling;

import java.util.InputMismatchException;
import java.util.Scanner;

public class TestUnChExceptionDemo1 {

	public static void main(String[] args) {

		System.out.println("main method staretd ");
		Scanner sc = new Scanner(System.in);

		try {
			System.out.println("Enter a number : ");
			int a = sc.nextInt();

			System.out.println("Enter another number : ");
			int b = sc.nextInt();

			System.out.println("in try ");
			System.out.println(a / b);
		} catch (ArithmeticException | InputMismatchException e) {
			System.out.println("SOmething went wrong !");
			e.printStackTrace();
		}

		System.out.println("Hello guys, Have a nice day !!");
		System.out.println("Hello guys, Have a nice day !!");
		System.out.println("Hello guys, Have a nice day !!");
		System.out.println("Hello guys, Have a nice day !!");
		System.out.println("Hello guys, Have a nice day !!");

		System.out.println("main method ended ");

	}
}
