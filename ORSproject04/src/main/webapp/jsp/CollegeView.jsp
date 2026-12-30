<%@page import="in.co.rays.proj04.ctl.ORSView"%>
<%@page import="in.co.rays.proj04.ctl.CollegeCtl"%>
<%@page import="in.co.rays.proj04.util.ServletUtility"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>College View</title>
</head>
<body>
	<%@include file="Header.jsp"%>
	<div align="center">
		<h1>Add College</h1>
		<h2 style="color: green"><%=ServletUtility.getSuccessMessage(request)%></h2>
		<h2 style="color: red"><%=ServletUtility.getErrorMessage(request)%></h2>
		<form action="<%=ORSView.COLLEGE_CTL%>" method="post">
			<table>
				<tr>
					<th>Name<font color="red">*</font></th>
					<td><input type="text" name="name" value=""
						placeholder="Enter name of College"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("name", request)%></td>
				</tr>
				<tr>
					<th>Address<font color="red">*</font></th>
					<td><input type="text" name="address" value=""
						placeholder="Enter Address of College"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("address", request)%></td>
				</tr>
				<tr>
					<th>State<font color="red">*</font></th>
					<td><input type="text" name="state" value=""
						placeholder="Enter state of College"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("state", request)%></td>
				</tr>
				<tr>
					<th>City<font color="red">*</font></th>
					<td><input type="text" name="city" value=""
						placeholder="Enter city of College "></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("city", request)%></td>
				</tr>
				<tr>
					<th>Phone No<font color="red">*</font></th>
					<td><input type="text" name="phoneNo" value=""
						placeholder="Enter phoneNo of College"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("phoneNo", request)%></td>
				</tr>

				<tr>
					<th></th>
					<td><input type="submit" name="operation"
						value="<%=CollegeCtl.OP_SAVE%>"></td>
				</tr>
			</table>

		</form>

	</div>
	<%@include file="Footer.jsp"%>
</body>
</html>