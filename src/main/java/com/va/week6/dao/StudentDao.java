package com.va.week6.dao;
import java.sql.*;
import com.va.week6.model.Student;

public class StudentDao {
  private static final String JDBC_URL = "jdbc:mysql://localhost:3306/week6?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
  private static final String JDBC_USER = "root";
  private static final String JDBC_PASS = "123456";

  private static final String INSERT_USERS_SQL =
    "INSERT INTO student (username, user_email, password, preferred_name, address, user_id, name, country, zip_code) " +
    "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

  public int registerStudent(Student s) throws ClassNotFoundException, SQLException {
    Class.forName("com.mysql.cj.jdbc.Driver");
    try(Connection conn = DriverManager.getConnection(JDBC_URL, JDBC_USER, JDBC_PASS);
        PreparedStatement ps = conn.prepareStatement(INSERT_USERS_SQL)) {
      ps.setString(1, s.getUsername());
      ps.setString(2, s.getUserEmail());
      ps.setString(3, s.getPassword());
      ps.setString(4, s.getPreferredName());
      ps.setString(5, s.getAddress());
      ps.setString(6, s.getUserId());
      ps.setString(7, s.getName());
      ps.setString(8, s.getCountry());
      ps.setString(9, s.getZipCode());
      System.out.println("[DAO] " + ps);
      return ps.executeUpdate();
    }
  }
}
