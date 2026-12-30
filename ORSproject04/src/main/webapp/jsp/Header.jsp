<%@page import="in.co.rays.proj04.ctl.ORSView"%>
<%@page import="in.co.rays.proj04.bean.UserBean"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Header Page</title>
</head>
<body>

	<%-- <%
	UserBean userBean = (UserBean) session.getAttribute("user");
	String welcomeMsg = "Hii, ";
	boolean isLogin = userBean != null;
	%>

	<%
	if (isLogin) {
	%>
	<h2><%=welcomeMsg + userBean.getFirstName()%></h2>
	<a href="<%=ORSView.ROLE_CTL%>">Add Role</a> |
	<a href="<%=ORSView.ROLE_LIST_CTL%>">Role List</a> |
	<%
	}
	%> --%>

	<a href="<%=ORSView.ROLE_CTL%>">Add Role</a> |
	<a href="<%=ORSView.ROLE_LIST_CTL%>">Role List</a> |
	<a href="<%=ORSView.WELCOME_CTL%>">Welcome</a> |
	<a href="<%=ORSView.USER_CTL%>">Add User</a> |
	<a href="<%=ORSView.USER_LIST_CTL%>">User List</a>|
	<a href="<%=ORSView.COLLEGE_CTL %>">Add College</a> |
	<a href="<%=ORSView.COLLEGE_LIST_CTL %>">College List</a> |
	<a href="<%=ORSView.STUDENT_CTL %>">Add Student</a> |
	
	
	<hr>
</body>
</html>