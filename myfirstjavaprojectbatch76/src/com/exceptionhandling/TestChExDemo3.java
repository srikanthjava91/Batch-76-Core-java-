package com.exceptionhandling;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class TestChExDemo3 {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		System.out.println("main method started ");

		Connection con = null;
		Statement st = null;
		ResultSet rs = null;

		try {
//	Step 1: Load the Driver class 
			Class.forName("com.mysql.cj.jdbc.Driver");

//	Step2: Establish the Connection 
//	getConnection() -> Attempts to establish a connection to the given database URL.
//	Connection : A connection (session) with a specific database. 
//	SQL statements are executed and results are returned within the context of a connection.
			con = DriverManager.getConnection("jdbc:mysql://localhost:3306/sbdata", "root", "root");

			// createStatement()--> Creates a Statement object for sending SQL statements to
			// the database.
			// Statement --> The object used for executing a static SQL statement and
			// returning the results it produces.
			st = con.createStatement();

			String sql = "select * from employee";
			rs = st.executeQuery(sql);

			while (rs.next()) {
				System.out.println(rs.getInt(1));
				System.out.println(rs.getString(2));
				System.out.println(rs.getString(3));
				System.out.println(rs.getInt(4));
				System.out.println("--------------------");
			}

		} finally {
			if (con != null) {
				con.close();
			}
			
			if (rs != null) {
				rs.close();
			}
			
			if (st != null) {
				st.close();
			}
		}

	}
}
