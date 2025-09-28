package com.jspider.jdbc_servlet_api_crud_operation.controller;

import com.jspider.jdbc_servlet_api_crud_operation.dao.UserDao;
import com.jspider.jdbc_servlet_api_crud_operation.dto.User;

public class LoginUserController {
	public static void main(String[] args) {
		UserDao dao = new UserDao();
		User user = dao.getUserByEmailDao("abc@gmail.com");
		String userPass = "123456@abc";

		if (user != null) {
			if (user.getPassword().equals(userPass)) {
				System.out.println("user logged in successfully");
			}else {
				System.out.println("password is wrong");
			}
		}else {
			System.out.println("email is wrong");
		}

	}

}
