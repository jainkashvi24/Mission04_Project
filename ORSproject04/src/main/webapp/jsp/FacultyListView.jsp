<%@page import="in.co.rays.proj04.bean.FacultyBean"%>
<%@page import="java.util.Iterator"%>
<%@page import="in.co.rays.proj04.util.ServletUtility"%>
<%@page import="java.util.List"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

	<%
	List<FacultyBean> list = ServletUtility.getList(request);
	int pageNo = ServletUtility.getPageNo(request);
	int pageSize = ServletUtility.getPageSize(request);
	int index = (pageNo - 1) * pageSize + 1;
	Iterator<FacultyBean> it = list.iterator();
	%>

	<%@ include file="Header.jsp"%>

	<div align="center">

		<h1>Faculty List</h1>
		<h2 style="color: green"><%=ServletUtility.getSuccessMessage(request)%></h2>
		<h2 style="color: red"><%=ServletUtility.getErrorMessage(request)%></h2>

		<form action="<%=ORSView.FACULTY_LIST_CTL%>" method="post">
			<input type="hidden" name="pageNo" value="<%=pageNo%>">
			<table width="100%" border="1px">
				<tr>
					<th>Delete</th>
					<th>S No.</th>
					<th>First Name</th>
					<th>Last Name</th>
					<th>DOB</th>
					<th>Gender</th>
					<th>MobileNo</th>
					<th>Email</th>
					<th>College Id</th>
					<th>College Name</th>
					<th>Course Id</th>
					<th>Course Name</th>
					<th>Subject Id</th>
					<th>Subject Name</th>
				</tr>

				<%
				while (it.hasNext()) {
					FacultyBean bean = it.next();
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
					<td><%=bean.getCourseId()%></td>
					<td><%=bean.getCourseName()%></td>
					<td><%=bean.getSubjectId()%></td>
					<td><%=bean.getSubjectName()%></td>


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