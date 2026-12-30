<%@page import="java.util.Iterator"%>
<%@page import="in.co.rays.proj04.util.ServletUtility"%>
<%@page import="in.co.rays.proj04.bean.CollegeBean"%>
<%@page import="java.util.List"%>

<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>College View</title>
</head>
<body>
	<%
	List<CollegeBean> list = ServletUtility.getList(request);
	int pageNo = ServletUtility.getPageNo(request);
	int pageSize = ServletUtility.getPageSize(request);
	int index = (pageNo - 1) * pageSize + 1;
	Iterator<CollegeBean> it = list.iterator();
	%>
	<%@ include file="Header.jsp"%>
	<div align="center">
		<h1>College List</h1>
		<h2 style="color: green"><%=ServletUtility.getSuccessMessage(request)%></h2>
		<h2 style="color: red"><%=ServletUtility.getErrorMessage(request)%></h2>
		<form>
			<table border=1px width=100%>
				<tr>
					<th>Delete</th>
					<th>S No</th>
					<th>College Name</th>
					<th>Address</th>
					<th>State</th>
					<th>City</th>
					<th>Phone No</th>
					<th>Edit</th>
				</tr>

				<%
				while (it.hasNext()) {
					CollegeBean bean = it.next();
				%>

				<tr align="center">
					<td><input type="checkbox" name="ids"
						value="<%=bean.getId()%>"></td>
					<td><%=index++%></td>
					<td><%=bean.getName()%></td>
					<td><%=bean.getAddress()%></td>
					<td><%=bean.getState()%></td>
					<td><%=bean.getCity()%></td>
					<td><%=bean.getPhoneNo()%></td>
					<td><a href=#>Edit</a></td>
				</tr>

				<%
				}
				%>

			</table>
			<%@ include file="FooterList.jsp"%>
		</form>
	</div>
	<%@include file="Footer.jsp"%>
</body>
</html>