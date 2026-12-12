package com.fileio;

import java.io.File;
import java.io.IOException;

public class TestFileDemo2 {

	public static void main(String[] args) throws IOException {
		System.out.println("mian method started ");
		File f = new File("C:\\Users\\srknt\\Srikanth Java\\test\\Hello2.txt");

		System.out.println(f.getAbsolutePath());
		System.out.println(f.getCanonicalPath());
		
		System.out.println(f.getAbsoluteFile());
		System.out.println(f.getCanonicalFile());

		System.out.println(f.getFreeSpace());
		System.out.println(f.getTotalSpace());
		System.out.println(f.getUsableSpace());

		if (!f.exists()) {
			f.createNewFile();
			System.out.println("File Created ");
		} else {
			System.out.println("The Same file is already existed !!");
		}
	}

}
