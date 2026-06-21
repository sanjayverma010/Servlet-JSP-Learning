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
String myname = (String) session.getAttribute("name_key");
%>

<h3>Welcome : <%= myname %></h3>

<a href=Home.jsp> Home</a> &nbsp;&nbsp;
<a href=About.jsp> About</a>
<a hearf=logout>logout</a>
</body>
</html>