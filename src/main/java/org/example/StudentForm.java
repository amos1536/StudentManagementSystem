package org.example;
import javax.swing.*;

public class StudentForm extends JFrame {
    JTextField nameField = new JTextField(15);
    JTextField deptField = new JTextField(15);
    JTextField courseField = new JTextField(15);
    JTextField gradeField = new JTextField(5);
    JTextField attendanceField = new JTextField(5);
    JButton saveBtn = new JButton("Save");

    public StudentForm() {
        setTitle("Student Form");
        setSize(300, 300);
        setLayout(new java.awt.FlowLayout());

        add(new JLabel("Name:")); add(nameField);
        add(new JLabel("Department:")); add(deptField);
        add(new JLabel("Course:")); add(courseField);
        add(new JLabel("Grade:")); add(gradeField);
        add(new JLabel("Attendance:")); add(attendanceField);
        add(saveBtn);

        saveBtn.addActionListener(e -> {
            Student s = new Student(
                    nameField.getText(),
                    deptField.getText(),
                    courseField.getText(),
                    gradeField.getText(),
                    Integer.parseInt(attendanceField.getText())
            );
            StudentDAO.addStudent(s);
            JOptionPane.showMessageDialog(this, "Student added!");
        });

        setVisible(true);
    }
}