<%@page import="in.co.rays.proj04.util.ServletUtility"%>
<%@page import="in.co.rays.proj04.util.DataUtility"%>
<%@page import="in.co.rays.proj04.ctl.MarksheetCtl"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>MarkSheet View</title>
</head>
<body>
	<%@ include file="Header.jsp"%>

	<div align="center">
		<h1>Add Mark Sheet</h1>
		<h2 style="color: green"><%=ServletUtility.getSuccessMessage(request)%></h2>
		<h2 style="color: red"><%=ServletUtility.getErrorMessage(request)%></h2>
		<form action="<%=ORSView.MARKSHEET_CTL%>" method="post">

			<table>
				<tr>
					<th>Roll No<font color="red">*</font></th>
					<td><input type="text" name="rollNo" value=""
						placeholder="Enter RollNo"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("rollNo", request)%></td>
				</tr>
				<tr>
					<th>Student Id<font color="red">*</font></th>
					<td><input type="text" name="studentId" value=""
						placeholder="Enter Student Id"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("studentId", request)%></td>
				</tr>

				<tr>
					<th>Name<font color="red">*</font></th>
					<td><input type="text" name="name" value=""
						placeholder="Enter Student Name"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("name", request)%></td>
				</tr>
				<tr>
					<th>Physics<font color="red">*</font></th>
					<td><input type="text" name="physics" value=""
						placeholder="Enter Physics Marks"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("physics", request)%></td>
				</tr>
				<tr>
					<th>Chemistry<font color="red">*</font></th>
					<td><input type="text" name="chemistry" value=""
						placeholder="Enter Chemistry Marks"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("chemistry", request)%></td>
				</tr>
				<tr>
					<th>Maths<font color="red">*</font></th>
					<td><input type="text" name="maths" value=""
						placeholder="Enter Maths Marks"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("maths", request)%></td>
				</tr>


				<tr>
					<th></th>
					<td><input type="submit" name="operation"
						value="<%=MarksheetCtl.OP_SAVE%>"></td>
				</tr>

			</table>

		</form>

	</div>

	<%@ include file="Footer.jsp"%>
</body>
</html>