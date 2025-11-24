<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Home Page</title>
</head>
<body>
<h1>This is Home Page</h1>
<h2>Called by HomeController</h2>

<%
String name = (String) request.getAttribute("name");
Integer id = (Integer) request.getAttribute("id"); // fixed 'Id' → 'id'
List<String> friends = (List<String>) request.getAttribute("friends");
%>

<h1>My name is <%= name %></h1>
<h2>My Company id is <%= id %></h2>

<h3>My Friends List:</h3>
<%
for(String s : friends) {
	out.println(s + "<br>");
}
%>

</body>
</html>
