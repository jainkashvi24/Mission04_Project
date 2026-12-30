<%@page import="in.co.rays.proj04.util.ServletUtility"%>
<%@page import="in.co.rays.proj04.util.DataUtility"%>
<%@page import="in.co.rays.proj04.ctl.UserCtl"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>User View</title>
</head>
<body>
	<%@ include file="Header.jsp"%>

	<div align="center">
		<h1>Add User</h1>
		<h2 style="color: green"><%=ServletUtility.getSuccessMessage(request)%></h2>
		<h2 style="color: red"><%=ServletUtility.getErrorMessage(request)%></h2>
		<form action="<%=ORSView.USER_CTL%>" method="post">

			<table>

				<tr>
					<th>First Name<font color="red">*</font></th>
					<td><input type="text" name="firstName" value=""
						placeholder="enter First Name"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("firstName", request)%></td>
				</tr>

				<tr>
					<th>Last Name<font color="red">*</font></th>
					<td><input type="text" name="lastName" value=""
						placeholder="enter Last Name"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("lastName", request)%></td>
				</tr>

				<tr>
					<th>Login<font color="red">*</font></th>
					<td><input type="email" name="login" value=""
						placeholder="enter email"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("login", request)%></td>
				</tr>

				<tr>
					<th>Password<font color="red">*</font></th>
					<td><input type="password" name="password" value=""
						placeholder="enter password"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("password", request)%></td>
				</tr>

				<tr>
					<th>Date of Birth<font color="red">*</font></th>
					<td><input type="date" name="dob" value=""></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("dob", request)%></td>
				</tr>

				<tr>
					<th>Mobile No<font color="red">*</font></th>
					<td><input type="text" name="mobileNo" value=""></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("mobileNo", request)%></td>
				</tr>

				<tr>
					<th>Role<font color="red">*</font></th>
					<td><select name="roleId">
							<option value="">---------select---------</option>
							<option value="1">Admin</option>
							<option value="2">Student</option>
							<option value="3">College</option>
							<option value="4">Faculty</option>
							<option value="5">KIOSK</option>
					</select></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("roleId", request)%></td>
				</tr>

				<tr>
					<th>Gender<font color="red">*</font></th>
					<td><select name="gender">
							<option value="">---------select----------</option>
							<option value="Male">Male</option>
							<option value="Female">Female</option>
					</select></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("gender", request)%></td>
				</tr>


				<tr>
					<th></th>
					<td><input type="submit" name="operation"
						value="<%=UserCtl.OP_SAVE%>"></td>
				</tr>

			</table>

		</form>

	</div>

	<%@ include file="Footer.jsp"%>
</body>
</html>