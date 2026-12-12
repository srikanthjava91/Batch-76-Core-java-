package com.exceptionhandling;

import java.util.Scanner;

public class TestDemo1 {

	public static void main(String[] args) throws AmayakException  {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter age : ");
		int age = sc.nextInt();

		if (age > 18) {
			System.out.println("Congrtulations Your eligible Voting or Driving !!");
		}else {
			throw new AmayakException("Babu chitti niku inka time undi ra !!");
		}
		
		System.out.println("hello");

	}
}
