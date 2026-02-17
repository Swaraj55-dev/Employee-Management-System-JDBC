package com.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.model.Employee;

public class EmployeeDao {

	public static Connection getConnection() throws Exception {

		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/batch425", "root", "root");
		return con;

	}

	public void insertEmployee(Employee e) throws Exception {

		Connection con = getConnection();

		String sql = "insert into employee values(?,?,?,?,?,?,?,?,?,?)";

		PreparedStatement ps = con.prepareStatement(sql);

		ps.setInt(1, e.getId());
		ps.setString(2, e.getName());
		ps.setString(3, e.getEmail());
		ps.setString(4, e.getDepartment());
		ps.setDouble(5, e.getSalary());
		ps.setString(6, e.getDesignation());
		ps.setString(7, e.getCity());
		ps.setLong(8, e.getPhone());
		ps.setInt(9, e.getAge());
		ps.setString(10, e.getJoiningDate());

		int i = ps.executeUpdate();

		if (i > 0) {
			System.out.println("Employee Inserted Successfully");
		}

		con.close();
	}

	public void updateEmployee(int id, double salary) throws Exception {

	    Connection con = getConnection();

	    String sql = "update employee set salary=? where id=?";

	    PreparedStatement ps = con.prepareStatement(sql);

	    ps.setDouble(1, salary);
	    ps.setInt(2, id);

	    int i = ps.executeUpdate();

	    if (i > 0) {
	        System.out.println("Employee Updated Successfully");
	    } else {
	        System.out.println("Employee Not Found");
	    }

	    con.close();
	}

	public void deleteEmployee(int id) throws Exception {

	    Connection con = getConnection();

	    String sql = "delete from employee where id=?";

	    PreparedStatement ps = con.prepareStatement(sql);

	    ps.setInt(1, id);

	    int i = ps.executeUpdate();

	    if (i > 0) {
	        System.out.println("Employee Deleted Successfully");
	    } else {
	        System.out.println("Employee Not Found");
	    }

	    con.close();
	}
	public void fetchAllEmployees() throws Exception {

	    Connection con = getConnection();

	    String sql = "select * from employee";

	    PreparedStatement ps = con.prepareStatement(sql);

	    ResultSet rs = ps.executeQuery();

	    while (rs.next()) {

	        System.out.println("ID: " + rs.getInt("id"));
	        System.out.println("Name: " + rs.getString("name"));
	        System.out.println("Email: " + rs.getString("email"));
	        System.out.println("Department: " + rs.getString("department"));
	        System.out.println("Salary: " + rs.getDouble("salary"));
	        System.out.println("Designation: " + rs.getString("designation"));
	        System.out.println("City: " + rs.getString("city"));
	        System.out.println("Phone: " + rs.getLong("phone"));
	        System.out.println("Age: " + rs.getInt("age"));
	        System.out.println("Joining Date: " + rs.getString("joining_date"));
	        System.out.println("------------------------------");
	    }

	    con.close();
	}

}