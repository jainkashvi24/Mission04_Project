<%@page import="in.co.rays.proj04.util.ServletUtility"%>
<%@page import="in.co.rays.proj04.bean.StudentBean"%>
<%@page import="java.util.Iterator"%>
<%@page import="java.util.List"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Student List View</title>
</head>
<body>
	<%
	List<StudentBean> list = ServletUtility.getList(request);
	int pageNo = ServletUtility.getPageNo(request);
	int pageSize = ServletUtility.getPageSize(request);
	int index = (pageNo - 1) * pageSize + 1;
	Iterator<StudentBean> it = list.iterator();
	%>

	<%@ include file="Header.jsp"%>

	<div align="center">

		<h1>Student List</h1>
		<h2 style="color: green"><%=ServletUtility.getSuccessMessage(request)%></h2>
		<h2 style="color: red"><%=ServletUtility.getErrorMessage(request)%></h2>

		<form action="<%=ORSView.STUDENT_LIST_CTL%>" method="post">
			<input type="hidden" name="pageNo" value="<%=pageNo%>">
			<table width="100%" border="1px">
				<tr>
					<th>Delete</th>
					<th>S No.</th>
					<th>First Name</th>
					<th>Last Name</th>
					<th>Date of Birth</th>
					<th>Gender</th>
					<th>Mobile No</th>
					<th>Email</th>
					<th>College Id</th>
					<th>College Name</th>
					<th>Edit</th>
				</tr>

				<%
				while (it.hasNext()) {
					StudentBean bean = it.next();
				%>

				<tr align="center">
					<td><input type="checkbox" name="ids"
						value="<%=bean.getId()%>"></td>
					<td><%=index++%></td>
					<td><%=bean.getFirstName()%></td>
					<td><%=bean.getLastName()%></td>
					<td><%=bean.getDob()%></td>
					<td><%=bean.getGender()%></td>
					<td><%=bean.getMobileNo()%></td>
					<td><%=bean.getEmail()%></td>
					<td><%=bean.getCollegeId()%></td>
					<td><%=bean.getCollegeName()%></td>
					<td><a href=#>Edit</a></td>
				</tr>

				<%
				}
				%>

			</table>
			<%@ include file="FooterList.jsp"%>
		</form>

	</div>

	<%@ include file="Footer.jsp"%>

</body>
</html>