<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Subscribe</title>
</head>
<body>

<jsp:useBean id="emailProc" scope="session" class="beans.EmailProcess" />

<%
String username = request.getParameter("username");
String cellphone = request.getParameter("cellphone");
String email = request.getParameter("email");

boolean sent = emailProc.sendSubscriptionEmail(username, cellphone, email);
%>

<% if (sent) { %>
    Subscription completed.<br>
    Username: <%= username %><br>
    Email: <%= email %><br>
    Cell Phone: <%= cellphone %><br>
<% } else { %>
    Subscription failed.<br>
<% } %>

</body>
</html>
