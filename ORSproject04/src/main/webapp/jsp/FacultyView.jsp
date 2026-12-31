<%@page import="in.co.rays.proj04.util.ServletUtility"%>
<%@page import="in.co.rays.proj04.util.DataUtility"%>
<%@page import="in.co.rays.proj04.ctl.FacultyCtl"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Faculty View</title>
</head>
<body>
	<%@ include file="Header.jsp"%>

	<div align="center">
		<h1>Add Faculty</h1>
		<h2 style="color: green"><%=ServletUtility.getSuccessMessage(request)%></h2>
		<h2 style="color: red"><%=ServletUtility.getErrorMessage(request)%></h2>
		<form action="<%=ORSView.FACULTY_CTL%>" method="post">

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
					<th>Date of Birth<font color="red">*</font></th>
					<td><input type="date" name="dob" value=""></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("dob", request)%></td>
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
					<th>Mobile No<font color="red">*</font></th>
					<td><input type="text" name="mobileNo" value=""></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("mobileNo", request)%></td>
				</tr>

				<tr>
					<th>Email<font color="red">*</font></th>
					<td><input type="email" name="email" value=""
						placeholder="enter email"></td>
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
					<th>Subject Id</th>
					<td><input type="text" name="subjectId" value=""
						placeholder="Enter Subject Id"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("subjectId", request)%></td>
				</tr>
				<tr>
					<th>Subject Name</th>
					<td><input type="text" name="subjectName" value=""
						placeholder="Enter Subject Name"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("subjectName", request)%></td>
				</tr>


				<tr>
					<th></th>
					<td><input type="submit" name="operation"
						value="<%=FacultyCtl.OP_SAVE%>"></td>
				</tr>

			</table>

		</form>

	</div>

	<%@ include file="Footer.jsp"%>
</body>
</html>