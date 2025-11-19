package ui;

import model.Classroom;

import javax.swing.*;
import java.awt.*;

public class ClassroomDialog extends JDialog {
    private JTextField txtId       = new JTextField(10);
    private JTextField txtCap      = new JTextField(5);
    private JCheckBox chkAV        = new JCheckBox("AV");
    private JCheckBox chkComp      = new JCheckBox("Computers");
    private JCheckBox chkLab       = new JCheckBox("Lab");
    private boolean confirmed;

    public ClassroomDialog(Frame owner, String title) {
        super(owner, title, true);
        setLayout(new GridLayout(5, 2, 5, 5));

        add(new JLabel("ID:"));        add(txtId);
        add(new JLabel("Capacity:"));  add(txtCap);
        add(chkAV);                    add(chkComp);
        add(chkLab);

        JButton btnOk     = new JButton("OK");
        JButton btnCancel = new JButton("Cancel");
        btnOk.addActionListener(e -> { confirmed = true; dispose(); });
        btnCancel.addActionListener(e -> dispose());

        add(btnOk);
        add(btnCancel);

        pack();
        setLocationRelativeTo(owner);
    }

    /** Populate dialog fields from an existing Classroom */
    public void setClassroom(Classroom c) {
        txtId.setText(c.getId());
        txtCap.setText(String.valueOf(c.getCapacity()));
        chkAV.setSelected(c.hasAV());
        chkComp.setSelected(c.hasComputers());
        chkLab.setSelected(c.isLab());
    }

    /** Build a Classroom from the dialog inputs */
    public Classroom getClassroom() {
        return new Classroom(
            txtId.getText(),
            Integer.parseInt(txtCap.getText()),
            chkAV.isSelected(),
            chkComp.isSelected(),
            chkLab.isSelected()
        );
    }

    public boolean isConfirmed() {
        return confirmed;
    }
}

