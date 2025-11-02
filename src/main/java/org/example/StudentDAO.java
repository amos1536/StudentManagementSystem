package org.example;
import java.sql.*;

public class StudentDAO {
    public static void addStudent(Student s) {
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "INSERT INTO student (name, department, course, grade, attendance) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, s.name);
            stmt.setString(2, s.department);
            stmt.setString(3, s.course);
            stmt.setString(4, s.grade);
            stmt.setInt(5, s.attendance);
            stmt.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}