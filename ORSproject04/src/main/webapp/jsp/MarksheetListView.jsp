<%@page import="in.co.rays.proj04.bean.MarksheetBean"%>
<%@page import="in.co.rays.proj04.util.ServletUtility"%>
<%@page import="java.util.Iterator"%>
<%@page import="java.util.List"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Mark Sheet List View</title>
</head>
<body>
	<%
	List<MarksheetBean> list = ServletUtility.getList(request);
	int pageNo = ServletUtility.getPageNo(request);
	int pageSize = ServletUtility.getPageSize(request);
	int index = (pageNo - 1) * pageSize + 1;
	Iterator<MarksheetBean> it = list.iterator();
	%>

	<%@ include file="Header.jsp"%>

	<div align="center">

		<h1>MarkSheet List</h1>
		<h2 style="color: green"><%=ServletUtility.getSuccessMessage(request)%></h2>
		<h2 style="color: red"><%=ServletUtility.getErrorMessage(request)%></h2>

		<form action="<%=ORSView.MARKSHEET_LIST_CTL%>" method="post">
			<input type="hidden" name="pageNo" value="<%=pageNo%>">
			<table width="100%" border="1px">
				<tr>
					<th>Delete</th>
					<th>S No.</th>
					<th>Roll No</th>
					<th>Student Id</th>
					<th>Name</th>
					<th>Physics</th>
					<th>Chemistry</th>
					<th>Maths</th>
					<th>Total</th>
					<th>Percentage</th>
					<th>Result</th>
					<th>Edit</th>
				</tr>

				<%
				while (it.hasNext()) {
					MarksheetBean bean = it.next();
					int total = (bean.getPhysics() + bean.getChemistry() + bean.getMaths());
					double percentage = ((total) / 3);
				%>

				<tr align="center">
					<td><input type="checkbox" name="ids"
						value="<%=bean.getId()%>"></td>
					<td><%=index++%></td>
					<td><%=bean.getRollNo()%></td>
					<td><%=bean.getStudentId()%></td>
					<td><%=bean.getName()%></td>
					<td><%=bean.getPhysics()%></td>
					<td><%=bean.getChemistry()%></td>
					<td><%=bean.getMaths()%></td>
					<td><%=total%></td>
					<td><%=percentage + "%"%></td>
					<td>
						<%
						if (bean.getPhysics() >= 33 && bean.getChemistry() >= 33 && bean.getMaths() >= 33) {
						%> <span style="color: green"><%="Pass"%></span> <%
 } else {
 %> <span style="color: red"><%="Fail"%></span> <%
 }
 %>
					</td>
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