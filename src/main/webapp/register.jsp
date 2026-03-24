<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="s" uri="/struts-tags" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Register User</title>

<script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>

</head>
<body>

<div>
    <h2>Register</h2>

    <form id="registerForm">
        <input type="text" name="user.username" placeholder="Username" required/>

<input type="password" id="password" name="user.password" placeholder="Password" required/>
        
        <input type="password" id="confirmPassword" name="confirmPassword" placeholder="Confirm Password" required/>
        
        <button type="submit">Register</button>
        
        <button type="button" onclick="window.location.href='login.jsp'">
        Go to Login
    </button>
    </form>
</div>

<script>
$("#registerForm").submit(function(e) {
    e.preventDefault();

    let pass = $("#password").val();
    let confirmPass = $("#confirmPassword").val();

    if (pass !== confirmPass) {
        alert("Passwords do not match!");
        return;
    }

    $.ajax({
        url: "register.action",
        type: "POST",
        data: $("#registerForm").serialize(),
        dataType: "json",

        success: function(res) {
            if (res.success) {
                alert("Registered successfully!");
                window.location.href = "login.jsp";
            } else {
                alert("Registration failed!");
            }
        },
        error: function() {
            alert("Server error occurred!");
        }
    });
});
</script>

</body>
</html>