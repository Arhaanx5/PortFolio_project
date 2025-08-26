<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Admin Login</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/admin_login.css">
</head>
<body>
<div class="login-card">
    <h1>Admin Login</h1>
    ${error}
    <form action="${pageContext.request.contextPath}/admin/login" method="post">
        <input type="text" name="username" placeholder="Username" required>
        <input type="password" name="password" placeholder="Password" required>
        <button type="submit">Login</button>
    </form>
    <a href="${pageContext.request.contextPath}/admin/forgotPassword">Forgot Password?</a>
</div>
</body>
</html>
