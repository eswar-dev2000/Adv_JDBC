package com.nit.hk.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Student111 {
	public static void main(String[] args) throws SQLException, ClassNotFoundException {
		Class.forName("oracle.jdbc.driver.OracleDriver");
		System.out.println("Driver is loaded ");
		Connection  con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:orcl", "eswar", "eswar");
		System.out.println("connection is succeess");
		Statement stmt=con.createStatement();
//		
		stmt.executeUpdate("""
			    insert into student111(sid,sname,course_id,fee)
			    values(student111_seq.nextval,'eswar',1,5000)
			""");
		stmt.executeUpdate("""
				insert into student111(sid,sname,course_id,fee)
				values(student111_seq.nextval,'ram',2,4000)
				""");
		

				stmt.close();
				con.close();
	}

}

