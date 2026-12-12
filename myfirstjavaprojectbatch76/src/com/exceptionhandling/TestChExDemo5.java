package com.exceptionhandling;

import java.io.File;
import java.io.IOException;

public class TestChExDemo5 {

	void main(String[] args) throws Exception {
		System.out.println("main method started !!");
		hello();
	}

	void hello() throws IOException {
		File f = new File("C:\\Users\\srknt\\Srikanth Java\\test\\123.txt");
		f.createNewFile();
	}
}
