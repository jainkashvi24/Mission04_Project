<%@page import="in.co.rays.proj04.util.ServletUtility"%>
<%@page import="in.co.rays.proj04.util.DataUtility"%>
<%@page import="in.co.rays.proj04.ctl.SubjectCtl"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Subject View</title>
</head>
<body>
	<%@ include file="Header.jsp"%>

	<div align="center">
		<h1>Add Subject</h1>
		<h2 style="color: green"><%=ServletUtility.getSuccessMessage(request)%></h2>
		<h2 style="color: red"><%=ServletUtility.getErrorMessage(request)%></h2>
		<form action="<%=ORSView.SUBJECT_CTL%>" method="post">

			<table>

				<tr>
					<th>Subject Name<font color="red">*</font></th>
					<td><input type="text" name="name" value=""
						placeholder="Enter Subject Name"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("name", request)%></td>
				</tr>
				<tr>
					<th>Course Id<font color="red">*</font></th>
					<td><input type="text" name="courseId" value=""
						placeholder="Enter Course Id"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("courseId", request)%></td>
				</tr>
				<tr>
					<th>Course Name<font color="red">*</font></th>
					<td><input type="text" name="courseName" value=""
						placeholder="Enter Course Name"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("courseName", request)%></td>
				</tr>
				<tr>
					<th>Description<font color="red">*</font></th>
					<td><input type="text" name="description" value=""
						placeholder="Enter Subject Description"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("description", request)%></td>
				</tr>

				<tr>
					<th></th>
					<td><input type="submit" name="operation"
						value="<%=SubjectCtl.OP_SAVE%>"></td>
				</tr>

			</table>

		</form>

	</div>

	<%@ include file="Footer.jsp"%>
</body>
</html>