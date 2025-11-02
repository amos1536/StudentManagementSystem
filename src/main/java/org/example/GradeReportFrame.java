package org.example;
import javax.swing.*;
import java.sql.*;

public class GradeReportFrame extends JFrame {
    public GradeReportFrame() {
        setTitle("Grade Report");
        setSize(400, 300);
        JTextArea reportArea = new JTextArea(15, 30);
        add(new JScrollPane(reportArea));

        try (Connection conn = DBConnection.getConnection()) {
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM student");
            while (rs.next()) {
                reportArea.append(rs.getString("name") + " - " +
                        rs.getString("course") + " - Grade: " +
                        rs.getString("grade") + "\n");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        setVisible(true);
    }
}