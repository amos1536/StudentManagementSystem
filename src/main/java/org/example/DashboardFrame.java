package org.example;
import javax.swing.*;

public class DashboardFrame extends JFrame {
    public DashboardFrame() {
        setTitle("Dashboard");
        setSize(400, 200);
        setLayout(new java.awt.FlowLayout());

        JButton studentBtn = new JButton("Manage Students");
        JButton reportBtn = new JButton("Generate Reports");

        studentBtn.addActionListener(e -> new StudentForm());
        reportBtn.addActionListener(e -> new GradeReportFrame());

        add(studentBtn);
        add(reportBtn);

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }
}