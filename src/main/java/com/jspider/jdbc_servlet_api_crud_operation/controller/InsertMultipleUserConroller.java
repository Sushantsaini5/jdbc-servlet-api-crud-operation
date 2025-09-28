package com.jspider.jdbc_servlet_api_crud_operation.controller;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.jspider.jdbc_servlet_api_crud_operation.connection.JdbcConnection;
import com.jspider.jdbc_servlet_api_crud_operation.dto.User;

public class InsertMultipleUserConroller {
	public static void main(String[] args) {
		Connection connection = JdbcConnection.getJdbcConnection();

		User user1 = new User();

		user1.setId(254);
		user1.setName("abcd");
		user1.setEmail("abcd@gmail.com");
		user1.setPassword("123456@abcd");
		user1.setPhone(946782738);
		
		User user2 = new User();

		user2.setId(255);
		user2.setName("pqrs");
		user2.setEmail("pqrs@gmail.com");
		user2.setPassword("123456@pqrs");
		user2.setPhone(846782738);
		
		User user3 = new User();

		user3.setId(354);
		user3.setName("tuv");
		user3.setEmail("tuv@gmail.com");
		user3.setPassword("123456@tuv");
		user3.setPhone(746782738);

		String insertUserQuery = "insert into user(id,name,email,password,phone) values(?,?,?,?,?)";

		try {
			PreparedStatement ps = connection.prepareStatement(insertUserQuery);
			ps.setInt(1, user1.getId());
			ps.setString(2, user1.getName());
			ps.setString(3, user1.getEmail());
			ps.setString(4, user1.getPassword());
			ps.setLong(5, user1.getPhone());
			ps.addBatch();
			
			ps.setInt(1, user2.getId());
			ps.setString(2, user2.getName());
			ps.setString(3, user2.getEmail());
			ps.setString(4, user2.getPassword());
			ps.setLong(5, user2.getPhone());
			ps.addBatch();
			
			ps.setInt(1, user3.getId());
			ps.setString(2, user3.getName());
			ps.setString(3, user3.getEmail());
			ps.setString(4, user3.getPassword());
			ps.setLong(5, user3.getPhone());
			ps.addBatch();
			
			int []a=ps.executeBatch();
			
			System.out.println(a.length);

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}
