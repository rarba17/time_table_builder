package ui;

import model.Course;
import model.CourseComponent;
import ui.CourseComponentDialog;    // your existing dialog
import service.DataManager;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.File;
import java.util.List;

public class CourseManagementFrame extends JFrame {
    private DefaultTableModel model;
    private JTable table;

    public CourseManagementFrame() {
        super("Course Management");
        setSize(600, 300);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // --- Table setup ---
        model = new DefaultTableModel(
            new String[]{ "Code", "Name", "TotStud", "Lecs", "Labs" },
            0
        );
        table = new JTable(model);
        refresh();

        // --- Top panel: Add/Edit/Delete + Import/Export ---
        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton btnAdd = new JButton("Add");
        JButton btnEdit = new JButton("Edit");
        JButton btnDel = new JButton("Delete");
        JButton btnImp = new JButton("Import CSV");
        JButton btnExp = new JButton("Export CSV");
        top.add(btnAdd);
        top.add(btnEdit);
        top.add(btnDel);
        top.add(btnImp);
        top.add(btnExp);
        add(top, BorderLayout.NORTH);

        // --- Center: the courses table ---
        add(new JScrollPane(table), BorderLayout.CENTER);

        // --- Bottom panel: Add Components button ---
        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton btnAddComponents = new JButton("Add Components");
        bottom.add(btnAddComponents);
        add(bottom, BorderLayout.SOUTH);

        // ===== Button listeners =====

        // Add Course
        btnAdd.addActionListener(e -> {
            CourseDialog dlg = new CourseDialog(this, "Add Course");
            dlg.setVisible(true);
            if (dlg.isConfirmed()) {
                DataManager.getInstance().addCourse(dlg.getCourse());
                refresh();
            }
        });

        // Edit Course
        btnEdit.addActionListener(e -> {
            int r = table.getSelectedRow();
            if (r < 0) return;
            Course c = DataManager.getInstance().getCourses().get(r);
            CourseDialog dlg = new CourseDialog(this, "Edit Course");
            dlg.setCourse(c);
            dlg.setVisible(true);
            if (dlg.isConfirmed()) {
                DataManager.getInstance().getCourses().set(r, dlg.getCourse());
                refresh();
            }
        });

        // Delete Course
        btnDel.addActionListener(e -> {
            int r = table.getSelectedRow();
            if (r < 0) return;
            Course toDelete = DataManager.getInstance().getCourses().get(r);
            DataManager.getInstance().removeCourse(toDelete);
            refresh();
        });

        // Import CSV
        btnImp.addActionListener(e -> {
            JFileChooser fc = new JFileChooser();
            if (fc.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
                try {
                    DataManager.getInstance().loadCourses(fc.getSelectedFile());
                    refresh();
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(this, ex.getMessage());
                }
            }
        });

        // Export CSV
        btnExp.addActionListener(e -> {
            JFileChooser fc = new JFileChooser();
            if (fc.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
                try {
                    DataManager.getInstance().saveCourses(fc.getSelectedFile());
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(this, ex.getMessage());
                }
            }
        });

        // ===== Add Components listener (wired to your existing CourseComponentDialog) =====
        btnAddComponents.addActionListener(e -> {
            int r = table.getSelectedRow();
            if (r < 0) {
                JOptionPane.showMessageDialog(this, "Please select a course first.");
                return;
            }
            // Grab the CourseCode from column‑0
            String courseCode = (String) model.getValueAt(r, 0);

            // Launch your dialog, passing just this one code
            CourseComponentDialog dlg = new CourseComponentDialog(
                this,
                "Add Component for " + courseCode,
                List.of(courseCode)
            );
            dlg.setVisible(true);

            if (dlg.isOk()) {
                CourseComponent cc = dlg.getComponent();
                DataManager.getInstance().addCourseComponent(cc);
                JOptionPane.showMessageDialog(this,
                    "Added component:\n"
                  + "  Course: "    + cc.getCourseCode() + "\n"
                  + "  Type: "      + cc.getType()       + "\n"
                  + "  Sessions: "  + cc.getHours()      + "\n"
                  + "  Instructor: "+ cc.getInstructorId()
                );
            }
        });
    }

    /** Reloads the JTable from DataManager */
    private void refresh() {
        model.setRowCount(0);
        for (Course c : DataManager.getInstance().getCourses()) {
            model.addRow(new Object[]{
                c.getCode(),
                c.getName(),
                c.getTotStudents(),
                c.getLectures(),
                c.getLabs()
            });
        }
    }
}

