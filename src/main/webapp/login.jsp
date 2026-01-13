<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Login</title>
</head>
<body>
<jsp:useBean id="ad" scope="session" class="beans.ActiveDirectoryBean" />
<jsp:useBean id="emailProc" scope="session" class="beans.EmailProcess" />

<%
    String username = request.getParameter("username");
    String password = request.getParameter("password");

    if (ad.connectToAD(username, password)) {
%>
        Subscription Form<br>
        <form method="POST" action="subscribe.jsp">
            Cell Phone: <input type="text" name="cellphone"><br>
            Email: <input type="text" name="email"><br>
            <input type="hidden" name="username" value="<%= username %>">
            <input type="submit" value="SUBSCRIBE">
        </form>
<%
    } else {
%>
        Authentication failed. Please try again.
<%
    }
%>
</body>
</html>
