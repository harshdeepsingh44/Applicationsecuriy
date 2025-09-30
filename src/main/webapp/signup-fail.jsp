<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!doctype html>
<html><head><meta charset="utf-8"><title>Signup failed</title></head>
<body>
  <h2>Signup failed ❌</h2>
  <p style="color:#b00;">
    <% String err = (String) request.getAttribute("err");
       if (err != null) out.print(err); else out.print("No error message available."); %>
  </p>
  <a href="registration.jsp">Back to form</a>
</body></html>
