package com.nit.hk.servlets;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Test04_CreatingSequence {
public static void main(String[] args) throws SQLException, ClassNotFoundException {
	//loading driver
	Class.forName("oracle.jdbc.driver.OracleDriver");
	System.out.println("Driver is loaded");
	//Establish connnetion
	Connection con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:orcl","eswar","eswar");
	System.out.println("connection is estabhished");
	//creating statements
	Statement stmt=con.createStatement();
	System.out.println("statement is created");
	//4. Preparing queries to create sequences
	StringBuilder courseTableSeqQueryBuilder = new StringBuilder(); 	
	courseTableSeqQueryBuilder.append("CREATE SEQUENCE course4_seq\n");
	courseTableSeqQueryBuilder.append("START WITH 41\n");              
	courseTableSeqQueryBuilder.append("INCREMENT BY 1");          

	String studentTableSeqQuery =
			"""
			CREATE SEQUENCE student4_seq
			START WITH 41
			INCREMENT BY 1
			"""; 
	//5. executing queries
	stmt.execute(courseTableSeqQueryBuilder.toString());
	System.out.println("Course_Seq is created");
	
	stmt.execute(studentTableSeqQuery);
	System.out.println("Student_Seq is created");
	
	//6.closing connection
	stmt.close();
	con.close();
	
}

	
}
