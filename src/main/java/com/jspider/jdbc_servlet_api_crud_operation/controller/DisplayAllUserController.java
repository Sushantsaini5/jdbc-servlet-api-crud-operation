package com.jspider.jdbc_servlet_api_crud_operation.controller;

import java.util.List;

import com.jspider.jdbc_servlet_api_crud_operation.dao.UserDao;
import com.jspider.jdbc_servlet_api_crud_operation.dto.User;

public class DisplayAllUserController {
	public static void main(String[] args) {
		UserDao userDao=new UserDao();
		
		List<User> users= userDao.getAllUserDao();
		if(!users.isEmpty()) {
			for (User user : users) {
				System.out.println(user);
			}
			
		}else {
			System.out.println("no data present");
		}
	}
}
