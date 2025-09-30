package com.assign1;


import java.io.IOException;
import java.util.regex.Pattern;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


@WebServlet(name = "RegistrationController", urlPatterns = { "/RegistrationController" })
public class RegistrationController extends HttpServlet {
private static final long serialVersionUID = 1L;


// Server-side regex (same rules as the form)
private static final Pattern USERID = Pattern.compile("^[0-9]{5,12}$");
private static final Pattern ZIP = Pattern.compile("^[0-9]{5}$");
private static final Pattern PASS = Pattern.compile("^[A-Za-z0-9$%&*]{8,10}$");


@Override
protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
req.setCharacterEncoding("UTF-8");


String userId = n(req.getParameter("userId"));
String name = n(req.getParameter("name"));
String country= n(req.getParameter("country"));
String zip = n(req.getParameter("zip"));
String password = n(req.getParameter("password"));


String error = null;
if (!USERID.matcher(userId).matches()) {
error = "User ID must be 5–12 digits only.";
} else if (name.length() == 0 || name.length() > 20) {
error = "Name must be 1–20 characters.";
} else if (country == null || country.isBlank()) {
error = "Country is required.";
} else if (!ZIP.matcher(zip).matches()) {
error = "Zip must be exactly 5 digits.";
} else if (!PASS.matcher(password).matches()) {
error = "Password must be 8–10 and only A–Z, a–z, 0–9, $, %, &, *.";
}


if (error != null) {
req.setAttribute("error", error);
req.getRequestDispatcher("registrationform.jsp").forward(req, resp);
return;
}


// Forward to result page (echo values safely)
req.setAttribute("userId", userId);
req.setAttribute("name", name);
req.setAttribute("country", country);
req.setAttribute("zip", zip);
// Never echo raw passwords in real apps; here just to show mapping
req.setAttribute("password", password);
req.getRequestDispatcher("result.jsp").forward(req, resp);
}


private String n(String s) { return s == null ? "" : s.trim(); }
}