package com.nit.hk.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Test01_Connection {
	public static void main(String[] args) 
			throws ClassNotFoundException, 
				SQLException {

//1. Loading Oracle driver into JVM	
Class.forName("oracle.jdbc.driver.OracleDriver");
	System.out.println("Driver is loaded");
	
//2. Creating connection to DB
	Connection con = DriverManager.getConnection(
				"jdbc:oracle:thin:@localhost:1521:orcl", 
				"eswar", 
				"eswar");

	System.out.println("Connection is established");
	
//3. Printing connection object class name	
	System.out.println("con: " + con);
	
//4. Closing connection 
	con.close();

}//main close
}//class close



