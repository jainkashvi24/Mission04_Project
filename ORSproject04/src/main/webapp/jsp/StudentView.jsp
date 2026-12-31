<%@page import="in.co.rays.proj04.ctl.StudentCtl"%>
<%@page import="in.co.rays.proj04.util.ServletUtility"%>
<%@page import="in.co.rays.proj04.ctl.ORSView"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Student View</title>
</head>
<body>
<%@include file="Header.jsp" %>
	<div align="center">
		<h1>Add Student</h1>
		<h2 style="color: green"><%=ServletUtility.getSuccessMessage(request)%></h2>
		<h2 style="color: red"><%=ServletUtility.getErrorMessage(request)%></h2>

		<form action="<%=ORSView.STUDENT_CTL%>" method="post">
			<table>
				<tr>
					<th>First Name</th>
					<td><input type="text" name="firstName" value=""
						placeholder="Enter First Name"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("firstName", request)%></td>
				</tr>
				<tr>
					<th>Last Name</th>
					<td><input type="text" name="lastName" value=""
						placeholder="Enter Last Name"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("lastName", request)%></td>
				</tr>
				<tr>
					<th>Date of Birth</th>
					<td><input type="date" name="dob" value=""></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("dob", request)%></td>
				</tr>
				<tr>
					<th>Gender</th>
					<td><input type="text" name="gender" value=""
						placeholder="Enter Gender"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("gender", request)%></td>
				</tr>
				<tr>
					<th>Mobile No</th>
					<td><input type="text" name="mobileNo" value=""
						placeholder="Enter Mobile No"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("mobileNo", request)%></td>
				</tr>
				<tr>
					<th>Email</th>
					<td><input type="email" name="email" value=""
						placeholder="Enter Email"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("email", request)%></td>
				</tr>
				<tr>
					<th>College Id</th>
					<td><input type="text" name="collegeId" value=""
						placeholder="Enter College Id"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("collegeId", request)%></td>
				</tr>
				<tr>
					<th>College Name</th>
					<td><input type="text" name="collegeName" value=""
						placeholder="Enter College Name"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("collegeName", request)%></td>
				</tr>
				<tr>
					<th></th>
					<td><input type="submit" name="operation"
						value="<%=StudentCtl.OP_SAVE%>"></td>
				</tr>


			</table>
		</form>
	</div>
<%@include file="Footer.jsp" %>
</body>
</html>