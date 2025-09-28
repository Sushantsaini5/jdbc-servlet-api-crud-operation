package com.jspider.jdbc_servlet_api_crud_operation.ui.controller;

import java.io.IOException;
import java.io.PrintWriter;

import com.jspider.jdbc_servlet_api_crud_operation.dao.UserDao;
import com.jspider.jdbc_servlet_api_crud_operation.dto.User;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.Servlet;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;

public class InsertUserController implements Servlet{

	@Override
	public void init(ServletConfig config) throws ServletException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public ServletConfig getServletConfig() {
		// TODO Auto-generated method stub
		return null;
	}
	

	@Override
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {
		// TODO Auto-generated method stub
		int id=Integer.parseInt(req.getParameter("id"));
		String name=req.getParameter("name");
		String email=req.getParameter("email");
		String password=req.getParameter("password");
		long phone=Long.parseLong(req.getParameter("phone"));
		
		User user=new User();
		user.setId(id);
		user.setName(name);
		user.setEmail(email);
		user.setPassword(password);
		user.setPhone(phone);
		
		System.out.println(user);
		
		UserDao userDao=new UserDao();
		
		User user2=userDao.saveUserDao(user);
		
		PrintWriter printWriter=res.getWriter();
		
		printWriter.write("<html><body>");
		
		if(user2!=null) {
			System.out.println("registered....");
			printWriter.write("<h3 style='color:green'>Registered </h3>");
			RequestDispatcher  dispatcher =req.getRequestDispatcher("login.jsp");
			//dispatcher.forward(req, res);
			dispatcher.include(req, res);
		}else {
			System.out.println("not registered....");
			printWriter.write("<h3 style='color:red'>not registered</h3>");
			RequestDispatcher  dispatcher =req.getRequestDispatcher("register.jsp");
			//dispatcher.forward(req, res);
			dispatcher.include(req, res);
			
		}
		
		printWriter.write("</body></html>");
		
		System.out.println("service method of user insert controller");
		
	}

	@Override
	public String getServletInfo() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void destroy() {
		// TODO Auto-generated method stub
		
	}

}
