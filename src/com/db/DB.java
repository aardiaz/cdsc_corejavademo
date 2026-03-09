package com.db;

import java.sql.Connection;
import java.sql.DriverManager;

public class DB {
	
	public static Connection getDbCon() {
		
		try {
			
			Class.forName("com.mysql.cj.jdbc.Driver");
			// getConnection(url,un,psw)
			return  DriverManager.getConnection("jdbc:mysql://localhost:3306/cdscdb", "root", "1234");
			//return con;
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return null;
	}

}
