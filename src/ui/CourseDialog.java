package ui;

import model.Course;

import javax.swing.*;
import java.awt.*;

public class CourseDialog extends JDialog {
    private JTextField txtCode = new JTextField(10);
    private JTextField txtName = new JTextField(15);
    private JTextField txtTot = new JTextField(5);
    private JTextField txtLecs = new JTextField(3);
    private JTextField txtLabs = new JTextField(3);
    private boolean confirmed;

    public CourseDialog(Frame owner, String title) {
        super(owner, title, true);
        setLayout(new GridLayout(6,2,5,5));
        add(new JLabel("Code:")); add(txtCode);
        add(new JLabel("Name:")); add(txtName);
        add(new JLabel("Total Students:")); add(txtTot);
        add(new JLabel("Lectures:")); add(txtLecs);
        add(new JLabel("Labs:")); add(txtLabs);
        JButton ok = new JButton("OK"), cancel = new JButton("Cancel");
        ok.addActionListener(e->{confirmed=true; dispose();});
        cancel.addActionListener(e->dispose());
        add(ok); add(cancel);
        pack(); setLocationRelativeTo(owner);
    }

    public void setCourse(Course c) {
        txtCode.setText(c.getCode()); txtName.setText(c.getName());
        txtTot.setText(String.valueOf(c.getTotStudents()));
        txtLecs.setText(String.valueOf(c.getLectures()));
        txtLabs.setText(String.valueOf(c.getLabs()));
    }

    public Course getCourse() {
        return new Course(
            txtCode.getText(), txtName.getText(),
            Integer.parseInt(txtTot.getText()),
            Integer.parseInt(txtLecs.getText()),
            Integer.parseInt(txtLabs.getText())
        );
    }

    public boolean isConfirmed() { return confirmed; }
}

