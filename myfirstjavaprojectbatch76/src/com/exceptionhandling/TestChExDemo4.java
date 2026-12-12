package com.exceptionhandling;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class TestChExDemo4 {

	public static void main(String[] args) {

		System.out.println("main method started");

		// Step 1: Load the Driver class
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
			return;
		}

		// Step 2: Try-With-Resources
		try (Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/sbdata", "root", "root");
				Statement st = con.createStatement();
				ResultSet rs = st.executeQuery("select * from employee");)

		{

			while (rs.next()) {

				System.out.println(rs.getInt(1));
				System.out.println(rs.getString(2));
				System.out.println(rs.getString(3));
				System.out.println(rs.getInt(4));

				System.out.println("--------------------");
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		System.out.println("main method ended");
	}
}
