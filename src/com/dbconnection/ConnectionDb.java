package com.dbconnection;

import java.sql.*;

public class ConnectionDb {

	static Connection con = null;
	public static Connection getConnect(){
		try{
			Class.forName("com.mysql.jdbc.Driver");
			con = DriverManager.getConnection("jdbc:mysql://localhost:4306/mybank", "root", "");
			System.out.println(" Database is connected !");
		}
		catch(Exception e){
			e.printStackTrace();
			System.out.println("Error....");
		}
		return con;
	}
}
