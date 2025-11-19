package ui;

import model.Classroom;
import model.CourseComponent;
import model.Session;
import service.TimetableManager;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class AssignSessionDialog extends JDialog {
    private boolean ok;
    private JComboBox<String> cmbCourseComp, cmbRoom, cmbDay, cmbSlot;

    /**
     * @param owner  parent frame
     * @param comps  list of defined CourseComponent objects (must be non‐empty)
     * @param rooms  list of Classroom objects (must be non‐empty)
     */
    public AssignSessionDialog(Frame owner,
                               List<CourseComponent> comps,
                               List<Classroom> rooms)
    {
        super(owner, "Assign Session", true);

        // Basic guard: never open if no data to choose
        if (comps == null || comps.isEmpty()) {
            JOptionPane.showMessageDialog(owner,
                "No course components defined!\n"
              + "Define components under Manage Courses first.",
                "Cannot Assign Session",
                JOptionPane.WARNING_MESSAGE);
            dispose();
            return;
        }
        if (rooms == null || rooms.isEmpty()) {
            JOptionPane.showMessageDialog(owner,
                "No classrooms defined!\n"
              + "Add classrooms under Manage Classrooms first.",
                "Cannot Assign Session",
                JOptionPane.WARNING_MESSAGE);
            dispose();
            return;
        }

        setLayout(new GridLayout(5, 2, 5, 5));

        // Component ComboBox
        String[] compItems = comps.stream()
            .map(cc -> cc.getCourseCode() + " - " + cc.getType())
            .toArray(String[]::new);
        cmbCourseComp = new JComboBox<>(compItems);
        cmbCourseComp.setSelectedIndex(0);
        add(new JLabel("Component:"));
        add(cmbCourseComp);

        // Room ComboBox
        String[] roomItems = rooms.stream()
            .map(Classroom::getId)
            .toArray(String[]::new);
        cmbRoom = new JComboBox<>(roomItems);
        cmbRoom.setSelectedIndex(0);
        add(new JLabel("Room:"));
        add(cmbRoom);

        // Day ComboBox
        String[] days = { "Monday", "Tuesday", "Wednesday", "Thursday", "Friday" };
        cmbDay = new JComboBox<>(days);
        cmbDay.setSelectedIndex(0);
        add(new JLabel("Day:"));
        add(cmbDay);

        // Slot ComboBox
        String[] slots = { "1", "2", "3", "4" };
        cmbSlot = new JComboBox<>(slots);
        cmbSlot.setSelectedIndex(0);
        add(new JLabel("Slot:"));
        add(cmbSlot);

        // Buttons
        JButton bAssign = new JButton("Assign");
        JButton bCancel = new JButton("Cancel");
        add(bAssign);
        add(bCancel);

        // Assign action
        bAssign.addActionListener(e -> {
            int idx = cmbCourseComp.getSelectedIndex();
            CourseComponent cc = comps.get(idx);

            Session s = new Session(
                cc.getCourseCode(),
                cc.getType(),
                cc.getInstructorId(),
                (String) cmbRoom.getSelectedItem(),
                (String) cmbDay.getSelectedItem(),
                cmbSlot.getSelectedIndex() + 1
            );

            // Attempt to add; show conflict if it fails
            if (TimetableManager.getInstance().addSession(s)) {
                ok = true;
                dispose();
            } else {
                JOptionPane.showMessageDialog(this,
                    "Conflict detected! Room or instructor already booked.",
                    "Assignment Failed",
                    JOptionPane.ERROR_MESSAGE);
            }
        });

        // Cancel
        bCancel.addActionListener(e -> dispose());

        pack();
        setLocationRelativeTo(owner);
    }

    /** @return true if assignment succeeded (Assign button) */
    public boolean isOk() {
        return ok;
    }
}

