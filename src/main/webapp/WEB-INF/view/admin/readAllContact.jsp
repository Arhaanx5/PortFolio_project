<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Read Contacts</title>

    <!-- External CSS (same file used across your project) -->
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

<div class="read-contacts-container">
    <h1>All Contacts</h1>

    <div class="read-contacts-card">
        <table class="read-contacts-table">
            <thead>
                <tr>
                    <th>ID</th>
                    <th>Name</th>
                    <th>Email</th>
                    <th>Subject</th>
                    <th>Message</th>
                    <th>Date</th>
                    <th>Action</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="contact" items="${contactData}">
                    <tr>
                        <td>${contact.id}</td>
                        <td>${contact.name}</td>
                        <td>${contact.email}</td>
                        <td>${contact.subject}</td>
                        <td>${contact.message}</td>
                        <td>${contact.date}</td>
                        <td>
                            <a href="${pageContext.request.contextPath}/admin/deleteContactById?id=${contact.id}"
                               class="btn btn-danger"
                               onclick="return confirm('Are you sure you want to delete this contact?');">
                               Delete
                            </a>
                        </td>

                    </tr>
                </c:forEach>
            </tbody>
           </div>
            <div class="home-link-container">
                   <a href="${pageContext.request.contextPath}/admin/home" class="btn-home">🏠 Home</a>
               </div>
           </div><br>
        </table>
    </div>


</body>
</html>
