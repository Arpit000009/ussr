<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ taglib prefix="s" uri="/struts-tags" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<h2>Login</h2>

<form action="login.action" method="post">
    <input type="text" name="user.username" placeholder="Username"/>
    <input type="password" name="user.password" placeholder="Password"/>
    
    <button type="submit">Login</button>
</form>

<script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>

<script>
$("#loginForm").submit(function(e) {
    e.preventDefault();

    $.ajax({
        url: "login.action",
        type: "POST",
        data: $("#loginForm").serialize(),

        success: function(res) {
            if (res.success) {
                alert("Login successful!");
                window.location.href = "index.jsp";
            } else {
                alert("Invalid username/password");
            }
        }
    });
});
</script>
</body>
</html>