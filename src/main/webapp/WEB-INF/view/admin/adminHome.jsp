<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Admin Home</title>
<style>
/* Container */
.admin-home-container {
    margin: 50px auto;
    max-width: 800px;
    padding: 30px;
    background: #fff;
    border: 1px solid #ddd;
    border-radius: 12px;
    box-shadow: 0 2px 8px rgba(0,0,0,0.1);
    text-align: center;
    font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
    -webkit-font-smoothing: antialiased;
    -moz-osx-font-smoothing: grayscale;
}

/* Heading */
.admin-home-container h1 {
    font-size: 28px;
    font-weight: 700;
    color: #000;
    margin-bottom: 30px;
}

/* Links / Buttons */
.admin-home-container a {
    display: inline-block;
    margin: 10px 20px;
    padding: 10px 20px;
    font-size: 16px;
    font-weight: 600;
    color: #fff;
    background-color: #3498db;
    text-decoration: none;
    border-radius: 8px;
    transition: all 0.3s ease;
}

.admin-home-container a:hover {
    background-color: #2980b9;
    transform: scale(1.05);
    box-shadow: 0 2px 6px rgba(0,0,0,0.2);
}
</style>
</head>
<body>
<div class="admin-home-container">
    <h1>Admin Home</h1>
    <a href="${pageContext.request.contextPath}/admin/readAllContact">Read Contacts</a>
     <a href="${pageContext.request.contextPath}/admin/addService">Add Services</a>
     <a href="${pageContext.request.contextPath}/client/services">Services</a>
    <a href="${pageContext.request.contextPath}/client/contact">Contact</a>
</div>
</body>
</html>
