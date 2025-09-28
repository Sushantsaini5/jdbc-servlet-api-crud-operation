package com.jspider.jdbc_servlet_api_crud_operation.controller;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import com.jspider.jdbc_servlet_api_crud_operation.dao.UserDao;
import com.jspider.jdbc_servlet_api_crud_operation.dto.User;

public class InsertMultipleUserController1 {
	public static void main(String[] args) {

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
		
		List<User> users=new ArrayList<>(Arrays.asList(user1, user2, user3));
		
		List<User> users2=new UserDao().saveMultipleUserDao(users);
		if(users2!=null) {
			System.out.println("Data Inserted Successfully");
		}else {
			System.out.println("Something went wrong....");
		}
		

	}
}
