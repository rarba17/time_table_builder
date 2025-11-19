package ui;

import model.Instructor;

import javax.swing.*;
import java.awt.*;

public class InstructorDialog extends JDialog {
    private JTextField txtId = new JTextField(10);
    private JTextField txtName = new JTextField(15);
    private JTextField txtDept = new JTextField(10);
    private boolean confirmed;

    public InstructorDialog(Frame owner, String title) {
        super(owner, title, true);
        setLayout(new GridLayout(4,2,5,5));
        add(new JLabel("ID:")); add(txtId);
        add(new JLabel("Name:")); add(txtName);
        add(new JLabel("Dept:")); add(txtDept);
        JButton ok=new JButton("OK"), cancel=new JButton("Cancel");
        ok.addActionListener(e->{confirmed=true; dispose();});
        cancel.addActionListener(e->dispose());
        add(ok); add(cancel);
        pack(); setLocationRelativeTo(owner);
    }

    public void setInstructor(Instructor i) {
        txtId.setText(i.getId()); txtName.setText(i.getName()); txtDept.setText(i.getDepartment());
    }

    public Instructor getInstructor() {
        return new Instructor(
            txtId.getText(), txtName.getText(), txtDept.getText()
        );
    }

    public boolean isConfirmed() { return confirmed; }
}

