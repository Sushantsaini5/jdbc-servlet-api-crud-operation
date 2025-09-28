package com.jspider.jdbc_servlet_api_crud_operation.ui.controller;

import java.io.IOException;

import com.jspider.jdbc_servlet_api_crud_operation.dao.UserDao;

import jakarta.servlet.GenericServlet;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet(value = "/delete")
public class DeleteUserController extends HttpServlet {
	 @Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
		
		HttpSession httpSession=req.getSession();
		
		Object object=httpSession.getAttribute("userSession");
		
		int id=Integer.parseInt(req.getParameter("id"));
		
		UserDao userDao=new UserDao();
		
		boolean b=userDao.deleteUserByIdDao(id);
		
		if(b && object!=null) {
			System.out.println("delete user id is : "+id);
			
			req.getRequestDispatcher("display.jsp").forward(req, resp);
		}else {
			resp.getWriter().write("<html><body><h3 style='color:red'>please login your session has expired</h3></body></html>");
			   req.getRequestDispatcher("login.jsp").include(req, resp);
		}
	}
}
