package com.exceptionhandling;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;

//WAP to read the content from file ..? 
public class TestChExDemo2 {

	public static void main(String[] args) throws IOException, InterruptedException {
		File f = new File("c:\\Users\\srknt\\Srikanth Java\\test\\srikanth.txt");

		// Unhandled exception type FileNotFoundException
		FileReader fr = new FileReader(f);

		int i = fr.read();// Reads a single character.
		while (i != -1) {
			System.out.print((char) i);
			Thread.sleep(500);// Unhandled exception type InterruptedException
			i = fr.read();
		}
	}
}
