package org.ictkerala.employee;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Employee {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		String url="jdbc:mysql://localhost:3306/practice_schema";
		String username="root"; 
		String password="Vava@2207"; 
		
		Class.forName("com.mysql.cj.jdbc.Driver");

			Connection conn=DriverManager.getConnection(url,username,password);
			System.out.println("connection succesful");
			
			Statement stmnt=conn.createStatement();
//			String SelectSql="SELECT * FROM employee_table";
//			ResultSet rs= stmnt.executeQuery(SelectSql);
			String SelectSql="SELECT * FROM employee_table WHERE emp_id=4";
			ResultSet rs= stmnt.executeQuery(SelectSql);
			 
//			String insertSql="INSERT INTO employee_table(emp_id,emp_name,dept_id,salary,join_date) VALUES(4,'Anu joseph',101,5000,'7 june 2020')";	
//			int rowInsert=stmnt.executeUpdate(insertSql);
//			System.out.println("insertion secceful");
//			
			
			int id;
			String name;
			int dept_id;
			int salary;
			String join_date;
			while(rs.next()) {
				
				 
				id=rs.getInt("emp_id"); // the bracket value is types acording to the table from sql
				name=rs.getString("emp_name");
				dept_id=rs.getInt("dept_id");
				salary=rs.getInt("salary");
				join_date=rs.getString("join_date");
				System.out.println("ID:" +id+ ",NAme:" +name+ ",DeptId:" +dept_id+ ",Salary" +salary+ ",JOIN date:" +join_date);
				
			}
			rs.close();
			conn.close();
			stmnt.close();
			System.out.println("connection cloased");

	}

}
