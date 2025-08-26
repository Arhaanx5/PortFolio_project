<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Add Services</title>

<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/addServiceStyle.css">

</head>
<body>
<div class="service-form-container">
    <h1>Add Service</h1>

    <!-- ✅ Show msg just below heading -->
    <c:if test="${not empty msg}">
        <div class="form-msg">
            ${msg}
        </div>
    </c:if>
    <c:if test="${not empty errormsg}">
    <div class="form-error-msg">
        <i class="fa fa-times-circle"></i> ${errormsg}
    </div>
</c:if>
 
         <div class="form-error-msg">
        <i class="fa fa-times-circle"></i>  ${result}
    </div>
    <form action="${pageContext.request.contextPath}/admin/addService" 
          method="post" enctype="multipart/form-data" class="service-form">

        <!-- Title error -->
        <c:forEach var="err" items="${errors}">
            <c:if test="${err.field=='title'}">
                <div class="error-message">
                    <i class="fa fa-exclamation-circle"></i> ${err.defaultMessage}
                </div>
            </c:if>
        </c:forEach>
        <input type="text" name="title" placeholder="Enter Title" class="form-input">

        <!-- Description error -->
        <c:forEach var="err" items="${errors}">
            <c:if test="${err.field=='discription'}">
                <div class="error-message">
                    <i class="fa fa-exclamation-circle"></i> ${err.defaultMessage}
                </div>
            </c:if>
        </c:forEach>
        <textarea name="discription" class="form-textarea" placeholder="Enter Description"></textarea>

        <!-- File Upload -->
        <input type="file" name="ServiceFile" class="form-file">

        <!-- Submit -->
        <button type="submit" class="submit-btn">Submit</button>
    </form>
</div>
</body>
</html>
