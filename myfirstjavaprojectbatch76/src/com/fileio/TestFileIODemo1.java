package com.fileio;

import java.io.File;
import java.io.IOException;

public class TestFileIODemo1 {

	public static void main(String[] args) throws IOException {

		System.out.println("mian method started ");
		File f = new File("C:\\Users\\srknt\\Srikanth Java\\test\\Hello1.txt");

		boolean status = f.createNewFile();

		System.out.println(f.canExecute());
		System.out.println(f.canRead());
		System.out.println(f.canWrite());

		if (status) {
			System.out.println("File has been created succussfully !!");
		} else {
			System.out.println("Something Went wrong ! !!");
		}
		
		f.delete();

		System.out.println("mian method ended ");
	}
}
