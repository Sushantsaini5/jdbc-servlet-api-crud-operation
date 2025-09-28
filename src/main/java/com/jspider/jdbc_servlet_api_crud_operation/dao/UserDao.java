package com.jspider.jdbc_servlet_api_crud_operation.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.jspider.jdbc_servlet_api_crud_operation.connection.JdbcConnection;
import com.jspider.jdbc_servlet_api_crud_operation.dto.User;

public class UserDao {

	Connection connection = JdbcConnection.getJdbcConnection();

	public User saveUserDao(User user) {

		String insertUserQuery = "insert into user(id,name,email,password,phone) values(?,?,?,?,?)";

		try {
			PreparedStatement ps = connection.prepareStatement(insertUserQuery);
			ps.setInt(1, user.getId());
			ps.setString(2, user.getName());
			ps.setString(3, user.getEmail());
			ps.setString(4, user.getPassword());
			ps.setLong(5, user.getPhone());

			int a = ps.executeUpdate();
			return a != 0 ? user : null;
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return null;
		}
	}
	
	public List<User> saveMultipleUserDao(List<User> users){
		String insertUserQuery = "insert into user(id,name,email,password,phone) values(?,?,?,?,?)";
		try {
			PreparedStatement ps= connection.prepareStatement(insertUserQuery);
			
			for (User user : users) {
				ps.setInt(1, user.getId());
				ps.setString(2, user.getName());
				ps.setString(3, user.getEmail());
				ps.setString(4, user.getPassword());
				ps.setLong(5, user.getPhone());
				ps.addBatch();
			}
			ps.executeBatch();
			
			return users;
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return null;
		}
	}
	
	public User updateUserDao(User user) {

		String updateUserQuery = "update user set name=?,email=?,password=?,phone=? where id=?";

		try {
			PreparedStatement ps = connection.prepareStatement(updateUserQuery);
			ps.setInt(5, user.getId());
			ps.setString(1, user.getName());
			ps.setString(2, user.getEmail());
			ps.setString(3, user.getPassword());
			ps.setLong(4, user.getPhone());

			int a = ps.executeUpdate();
			return a != 0 ? user : null;
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return null;
		}
	}
	

	public List<User> getAllUserDao() {
		String displayAllUserQuery = "select * from user";
		try {
			PreparedStatement ps = connection.prepareStatement(displayAllUserQuery);

			ResultSet resultSet = ps.executeQuery();
			List<User> users= new ArrayList<>();
			while (resultSet.next()) {
				int id = resultSet.getInt("id");
				String name = resultSet.getString("name");
				String email = resultSet.getString("email");
				long phone = resultSet.getLong("phone");
				
				User user=new User();
				user.setId(id);
				user.setName(name);
				user.setEmail(email);
				user.setPhone(phone);
				
				users.add(user);
			}
			return users;
			
		} catch (SQLException e) {
			e.printStackTrace();
			return null;
		}

	}
	public User getUserByEmailDao(String email) {

		String getUserByEmailQuery = "Select email,password from user where email=?";

		try {
			PreparedStatement ps = connection.prepareStatement(getUserByEmailQuery);

			ps.setString(1, email);

			ResultSet resultSet = ps.executeQuery();

			if (resultSet.next()) {

//				String dbEmail = resultSet.getString("email");
				String password = resultSet.getString("password");

				User user = new User();

				user.setEmail(email);
				user.setPassword(password);

				return user;
			} else {

				return null;
			}

		} catch (SQLException e) {
			e.printStackTrace();
			return null;
		}
	}
	
	public User getUserByIdDao(int userId) {

		String getUserByIdQuery = "Select * from user where id=?";

		try {
			PreparedStatement ps = connection.prepareStatement(getUserByIdQuery);

			ps.setInt(1, userId);

			ResultSet resultSet = ps.executeQuery();

			if (resultSet.next()) {
				
				int id = resultSet.getInt("id");
				String name = resultSet.getString("name");
				String email = resultSet.getString("email");
				long phone = resultSet.getLong("phone");
				String password = resultSet.getString("password");

				User user = new User();
				
				user.setId(id);
				user.setName(name);
				user.setEmail(email);
				user.setPassword(password);
				user.setPhone(phone);

				return user;
			} else {

				return null;
			}

		} catch (SQLException e) {
			e.printStackTrace();
			return null;
		}
	}
	
	
	public boolean deleteUserByIdDao(int id) {
		String deleteUserByIdQuery = "delete from user where id=?";
		try {
			PreparedStatement ps = connection.prepareStatement(deleteUserByIdQuery);
			
			ps.setInt(1, id);
			
			
			return ps.executeUpdate()!=0?true:false;
			
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

}
