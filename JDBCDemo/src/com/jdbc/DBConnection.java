package com.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
	public static Connection getConnection() {
		
		Connection conn = null;
		try {
			//Load MySQL driver
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			//Connect Database
			 conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc_demo","root","");
	         System.out.println("Database Connected Successfully");
		}catch (Exception e) {
			e.printStackTrace();
		}
		return conn;
	}
}
