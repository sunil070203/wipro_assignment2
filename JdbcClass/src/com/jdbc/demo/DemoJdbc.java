package com.jdbc.demo;

import java.sql.*;

public class DemoJdbc {
	public static void main(String[] args) {
		try {
			
			Class.forName("com.mysql.jdbc.Driver");
			Connection connect = DriverManager.getConnection("jdbc:mysql://localhost:3306/databasename","root","password");
			Statement st = connect.createStatement();
			
			st.executeQuery("select * from branch");
			
			ResultSet
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
