package com.nit.hk.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Test07_Stmt_DeleteRows {
	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		Class.forName("oracle.jdbc.driver.OracleDriver");
		Connection con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:orcl","eswar","eswar");
		Statement stmt=con.createStatement();
		int rowsDeleted=0;
		rowsDeleted=
		stmt.executeUpdate("""
				delete from student111 where sname='eswar'
				
				""");
		System.out.println("successfully deleted");
	}

}
