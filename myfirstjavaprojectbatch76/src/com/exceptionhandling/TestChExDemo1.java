package com.exceptionhandling;

import java.io.File;
import java.io.IOException;

public class TestChExDemo1 {

	public static void main(String[] args) throws IOException {
		System.out.println("main method started !!");

		File f = new File("c:\\Users\\srknt\\Srikanth Java\\test\\srikanth.txt");
		boolean status = f.createNewFile();
		
		if (status)
			System.out.println("file has been created successfully !");
		else
			System.out.println("Something went wrong !");
		

		System.out.println("main method ended !!");

	}
}
