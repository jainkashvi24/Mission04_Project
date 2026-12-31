<%@page import="java.util.Iterator"%>
<%@page import="in.co.rays.proj04.util.ServletUtility"%>
<%@page import="in.co.rays.proj04.bean.CourseBean"%>
<%@page import="java.util.List"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Course List View</title>
</head>
<body>

	<%
	List<CourseBean> list = ServletUtility.getList(request);
	int pageNo = ServletUtility.getPageNo(request);
	int pageSize = ServletUtility.getPageSize(request);
	int index = (pageNo - 1) * pageSize + 1;
	Iterator<CourseBean> it = list.iterator();
	%>

	<%@ include file="Header.jsp"%>

	<div align="center">

		<h1>Course List</h1>
		<h2 style="color: green"><%=ServletUtility.getSuccessMessage(request)%></h2>
		<h2 style="color: red"><%=ServletUtility.getErrorMessage(request)%></h2>

		<form action="<%=ORSView.COURSE_LIST_CTL%>" method="post">
			<input type="hidden" name="pageNo" value="<%=pageNo%>">
			<table width="100%" border="1px">
				<tr>
					<th>Delete</th>
					<th>S No.</th>
					<th>Name</th>
					<th>Duration</th>
					<th>Description</th>
					<th>Edit</th>
				</tr>

				<%
				while (it.hasNext()) {
					CourseBean bean = it.next();
				%>

				<tr align="center">
					<td><input type="checkbox" name="ids"
						value="<%=bean.getId()%>"></td>
					<td><%=index++%></td>
					<td><%=bean.getName()%></td>
					<td><%=bean.getDuration()%></td>
					<td><%=bean.getDescription()%></td>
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