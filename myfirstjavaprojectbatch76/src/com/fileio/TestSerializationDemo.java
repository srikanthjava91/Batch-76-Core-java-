package com.fileio;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.Serializable;

class Employee implements Serializable {

	private static final long serialVersionUID = 1L;
	String username = "Ram";
	transient String password = "charan123";

}

public class TestSerializationDemo {

	public static void main(String[] args) throws IOException {
		System.out.println("main method started !!");

		Employee emp1 = new Employee();

		File f = new File("C:\\Users\\srknt\\Srikanth Java\\test\\Employee.ser");
		FileOutputStream fos = new FileOutputStream(f);
		try (ObjectOutputStream oos = new ObjectOutputStream(fos)) {
			oos.writeObject(emp1);
		}
	}
}
