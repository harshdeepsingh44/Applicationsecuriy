<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>


<link rel="stylesheet" href="<c:url value='styles.css'/>">

<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <title>Submission Result</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/styles.css">
</head>
<body>
  <main class="main-card" style="position:static; max-width:700px; margin:40px auto;">
    <h1>Submitted Details</h1>

    <c:if test="${not empty error}">
      <p style="color:#b00020; font-weight:700;"><c:out value="${error}"/></p>
      <p><a href="${pageContext.request.contextPath}/registrationform.jsp">Go back</a></p>
    </c:if>

    <c:if test="${empty error}">
      <ul>
        <li><strong>User ID:</strong> <c:out value="${userId}"/></li>
        <li><strong>Name:</strong> <c:out value="${name}"/></li>
        <li><strong>Country:</strong> <c:out value="${country}"/></li>
        <li><strong>Zip:</strong> <c:out value="${zip}"/></li>
        <c:if test="${not empty password}">
          <li><strong>Password:</strong> <c:out value="${password}"/></li>
        </c:if>
      </ul>

      <p class="help">
        Values are escaped via <code>&lt;c:out&gt;</code> to prevent XSS in the output.
      </p>
      <p><a href="${pageContext.request.contextPath}/registrationform.jsp">Back to form</a></p>
    </c:if>
  </main>
</body>
</html>
