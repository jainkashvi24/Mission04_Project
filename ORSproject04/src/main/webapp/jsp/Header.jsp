<%@page import="in.co.rays.proj04.ctl.ORSView"%>
<%@page import="in.co.rays.proj04.bean.UserBean"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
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
	<hr>
</body>
</html>