package com.nit.hk.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Student_RowsUpdate {
	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		//loading driver
		Class.forName("oracle.jdbc.driver.OracleDriver");
		System.out.println("driver is loaded");
		//establishing connection
		Connection con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:orcl","eswar","eswar");
		System.out.println("Connection is established");
		//creating statements
		Statement stmt=con.createStatement();
		//updating rows
		
			int rowsUpadated=0;
			rowsUpadated+=stmt.executeUpdate("""
					update student111 set sname='ESWAR ADIKE' where course_id=2
					""");
			stmt.close();
			con.close();
	}

}
