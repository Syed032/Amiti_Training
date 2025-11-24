<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@page isELIgnored="false" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

<h1 style="text-center">Welcome to your login credentials...</h1>
<h1>My name is ${user.name}</h1>
<h2>and my email address is ${user.email }</h2>
<h3>and my password is ${user.pass }</h3>
</body>
</html>




<%-- <%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@page isELIgnored="false" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

<h1 style="text-center">Welcome to your login credentials...</h1>
<h1>My name is ${user.name}</h1>
<h2>and my email address is ${user.email }</h2>
<h3>and my password is ${user.pass }</h3>
</body>
</html> --%>






<%-- <%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@page isELIgnored="false" %>   Enables Expression Language (EL) for JSP

<!-- 
    >>> Topic: Displaying Model Data on JSP using Expression Language (EL)
    >>> This JSP receives data from Spring MVC Controller using Model attributes
-->

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Success Page - Form Data</title>
</head>
<body>

<!-- >>> Displaying values sent from Controller (name, email, password) -->
<h1>Welcome to your login credentials...</h1>
<h1>My name is ${name}</h1>
<h2>and my email address is ${email }</h2>
<h3>and my password is ${password }</h3>

</body>
</html>
 --%>