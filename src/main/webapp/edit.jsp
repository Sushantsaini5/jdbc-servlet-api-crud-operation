<%@page import="jakarta.servlet.http.HttpSession"%>
<%@page import="com.jspider.jdbc_servlet_api_crud_operation.dao.UserDao"%>
<%@page import="com.jspider.jdbc_servlet_api_crud_operation.dto.User"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

	<%
		int id=Integer.parseInt(request.getParameter("id"));
	
	    User user=new UserDao().getUserByIdDao(id);
	    
	    HttpSession httpSession=request.getSession();
	    
	    Object object=httpSession.getAttribute("userSession");
	    
	    if(object!=null){
	    
	%>

	<form action="userEdit" method="get">
	
		<label>USERID:</label><br>
		<input type="text" name="id" value="<%=user.getId()%>" readonly="readonly"><br>
		<label>USERNAME:</label><br>
		<input type="text"  name="name" value="<%=user.getName()%>"><br>
		
		<label>USEREMAIL:</label><br>
		<input type="text"  name="email" value="<%=user.getEmail()%>"><br>
		
		<label>USERPASSWORD:</label><br>
		<input type="password" name="password" value="<%=user.getPassword()%>"><br>
		
		<label>USERPHONE:</label><br>
		<input type="tel"  name="phone" value="<%=user.getPhone()%>"><br>
		
		<input type="submit" value="UPDATE">
	
	</form>
	<%}else{ %>
	
	<%
	   response.getWriter().write("<html><body><h3 style='color:red'>please login your session has expired</h3></body></html>");
	   request.getRequestDispatcher("login.jsp").include(request, response);
	%>
	<%} %>
	
	
</body>
</html>
