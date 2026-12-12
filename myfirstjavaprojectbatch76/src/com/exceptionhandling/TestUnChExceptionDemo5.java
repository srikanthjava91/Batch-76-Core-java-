package com.exceptionhandling;

import java.util.InputMismatchException;
import java.util.Scanner;

public class TestUnChExceptionDemo5 {

	public static void main(String[] args) {

		System.out.println("main method started");

		try {
			Scanner sc = new Scanner(System.in);
			System.out.println("Enter a number : ");
			int a = sc.nextInt();// 10

			System.out.println("Enter b number : ");
			int b = sc.nextInt();// 0

			int c = a / b;// 5

			System.out.println("Welcome !!");
			System.out.println("Enter a name ");
			sc.nextLine();
			String name = sc.nextLine();// Srikanth
			System.out.println(name.charAt(c));// n
		} catch (ArithmeticException | StringIndexOutOfBoundsException | InputMismatchException ae) {
			System.err.println("In Ex ");
			System.err.println(ae.getMessage());
		}

//		catch (ArithmeticException ae) {
//			System.err.println("In AE ");
//		} catch (StringIndexOutOfBoundsException se) {
//			System.err.println("In SIE");
//		} catch (Exception se) {
//			System.err.println("In E");
//		}

//		When you keep Exception catch on the top, we will get below CE.
//		Unreachable catch block for ArithmeticException. 
//		It is already handled by the catch block for Exception

		System.out.println("main method ended");

	}

}
