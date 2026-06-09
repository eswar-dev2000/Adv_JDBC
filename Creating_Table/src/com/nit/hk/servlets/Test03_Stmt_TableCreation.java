package com.nit.hk.servlets;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Test03_Stmt_TableCreation {
	public static void main(String[] args) 
			throws ClassNotFoundException, SQLException {
			
		//1. Loading DB driver
			Class.forName("oracle.jdbc.driver.OracleDriver");
			System.out.println("Driver is loaded");
			
		//2. Establishing connection
			Connection con = DriverManager.getConnection(
						"jdbc:oracle:thin:@localhost:1521:orcl",
						"eswar", "eswar");
			System.out.println("Connection is created");
			
		//3. Creating Statement object
			Statement stmt = con.createStatement();
			System.out.println("Statement is created");
			
		//4. Preparing queries for tables creation 
			String courseTableQuery = 	
					"CREATE TABLE course111(\n" 					+
					"	course_id	NUMBER(4)	PRIMARY KEY,\n"		+
					"	course_name	VARCHAR2(50)	UNIQUE NOT NULL,\n"	+
					"	course_fee	Number(7,2)\n"				+	
					")";

			String studentTableQuery =
					"""
					CREATE TABLE student111(
					   sid		NUMBER(4)	PRIMARY KEY,
					   sname	VARCHAR2(20)	      NOT NULL,
					   course_id	NUMBER(4)	REFERENCES Course(course_id),
					   fee		NUMBER(7,2)	
					)
					"""; //Java 15v new features Text blocks (""" """)
					
		//5. Executing above queries
			stmt.execute(courseTableQuery);
			System.out.println("Course table is created");
			
			stmt.execute(studentTableQuery);
			System.out.println("Student table is created");
			
		//6.closing connection
			stmt.close();
			con.close();
			System.out.println("connections are closed");
		}
	}

