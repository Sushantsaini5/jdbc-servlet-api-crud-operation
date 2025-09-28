<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
    <h3>Welcome to login page</h3>
    
    <form action="loginUser" method="post">
    
	<label>USERMAIL:</label><br>
	<input type="text" placeholder="enter user email" name="email"><br>
	
	<label>USERPASSWORD:</label><br>
	<input type="text" placeholder="enter user password" name="password"><br>
	
	
	<input type="submit" value="LOGIN">
</form>
</body>
</html>