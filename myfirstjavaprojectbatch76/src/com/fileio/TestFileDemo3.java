package com.fileio;

import java.io.File;
import java.io.IOException;

public class TestFileDemo3 {

	public static void main(String[] args) throws IOException {

		File f1 = new File("C:\\Users\\srknt\\Srikanth Java\\test\\sri5");
		f1.mkdir();

		File f2 = new File(f1, "hello.txt");
		f2.createNewFile();

		System.out.println("--------------------------------------");
		File f = new File("C:\\Users\\srknt\\Srikanth Java\\Images");
		int count = 0;

		String[] names = f.list();
		for (String name : names) {
			System.out.println(name);
			count++;
		}

		System.out.println("The total files from a folder : " + count);

	}

}
