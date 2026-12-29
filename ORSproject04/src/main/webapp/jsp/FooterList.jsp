<%@page import="java.util.List"%>
<%@page import="in.co.rays.proj04.ctl.BaseCtl"%>
<%@page import="in.co.rays.proj04.util.ServletUtility"%>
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
	int pn = ServletUtility.getPageNo(request);
	List l = ServletUtility.getList(request);
	%>

	<table width="100%">

		<tr>

			<td><input type="submit" name="operation"
				<%=pn == 1 ? "disabled" : ""%> value="<%=BaseCtl.OP_PREVIOUS%>"></td>

			<td align="center"><input type="submit" name="operation"
				value="<%=BaseCtl.OP_DELETE%>"></td>

			<td align="right"><input type="submit" name="operation"
				<%=l.size() < 10 ? "disabled" : ""%> value="<%=BaseCtl.OP_NEXT%>"></td>

		</tr>

	</table>

</body>
</html>