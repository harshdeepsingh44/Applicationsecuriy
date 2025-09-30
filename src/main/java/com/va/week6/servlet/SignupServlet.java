package com.va.week6.servlet;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import com.va.week6.dao.StudentDao;
import com.va.week6.model.Student;

@WebServlet(name = "SignupServlet", urlPatterns = {"/SignupServlet"})
public class SignupServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private StudentDao studentDao;

    @Override
    public void init() {
        studentDao = new StudentDao();
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        req.setCharacterEncoding("UTF-8");

       
        String username      = req.getParameter("username");
        String userEmail     = req.getParameter("userEmail");
        String password      = req.getParameter("password");
        String preferredName = req.getParameter("preferredName");
        String address       = req.getParameter("address");
        String userId        = req.getParameter("userId");
        String name          = req.getParameter("name");
        String country       = req.getParameter("country");
        String zipCode       = req.getParameter("zipCode");

       
        if (isBlank(username) || isBlank(userEmail) || isBlank(password) || isBlank(name)) {
            req.setAttribute("err", "Please fill required fields");
         
            req.getRequestDispatcher("registrationform.jsp").forward(req, resp);
            return;
        }

        Student s = new Student();
        s.setUsername(username);
        s.setUserEmail(userEmail);
        s.setPassword(password); 
        s.setPreferredName(preferredName);
        s.setAddress(address);
        s.setUserId(userId);
        s.setName(name);
        s.setCountry(country);
        s.setZipCode(zipCode);

        try {
            int rows = studentDao.registerStudent(s);
            if (rows > 0) {
                resp.sendRedirect("signup-success.jsp");
            } else {
                req.setAttribute("err", "Insert returned 0 rows");
                req.getRequestDispatcher("signup-fail.jsp").forward(req, resp);
            }
        } catch (Exception e) {
            e.printStackTrace();
            req.setAttribute("err", e.getClass().getSimpleName() + ": " + e.getMessage());
            req.getRequestDispatcher("signup-fail.jsp").forward(req, resp);
        }
    }

    private static boolean isBlank(String x) {
        return x == null || x.trim().isEmpty();
    }
}
