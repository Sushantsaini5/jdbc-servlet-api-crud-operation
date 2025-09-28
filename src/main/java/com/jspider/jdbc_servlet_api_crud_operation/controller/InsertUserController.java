package com.jspider.jdbc_servlet_api_crud_operation.controller;

import com.jspider.jdbc_servlet_api_crud_operation.dao.UserDao;
import com.jspider.jdbc_servlet_api_crud_operation.dto.User;

public class InsertUserController {
   public static void main(String[] args) {
	   System.out.println("main method executeing");
	   
		UserDao dao=new UserDao();
		
		User user=new User();
		
		user.setId(1254);
		user.setName("xyz");
		user.setEmail("xyz@gmail.com");
		user.setPassword("123456@xyz");
		user.setPhone(936782738);
		
		User user2= dao.saveUserDao(user);
		if(user2!=null) {
			System.out.println("data saved!!!!!!");
		}else {
			System.out.println("something went wrong");
		}
   }
}
