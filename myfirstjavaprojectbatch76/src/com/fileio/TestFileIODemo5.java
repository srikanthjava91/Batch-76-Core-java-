package com.fileio;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class TestFileIODemo5 {

	public static void main(String[] args) throws IOException {
		System.out.println("main method started ");

		FileWriter fw = new FileWriter("C:\\Users\\srknt\\Srikanth Java\\test\\sri1.txt");
		BufferedWriter bw = new BufferedWriter(fw);
		
		bw.write(40);
		bw.newLine();
		bw.write('Á');
		bw.newLine();
		bw.write('B');
		bw.flush();
		
		PrintWriter pw = new PrintWriter("C:\\Users\\srknt\\Srikanth Java\\test\\sri2.txt");
		pw.println("Hello Guys Good Morning !!");
		pw.println("Hello Guys Good Morning !!");
		pw.flush();

//		fw.write('A');
//		fw.write('\n');
//		fw.write(65);
//		fw.write('\n');
//		fw.write("Java is simple");
//		fw.write('\n');
//		fw.flush();

	}

}
