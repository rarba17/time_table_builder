package ui;

import model.Session;
import model.Classroom;
import service.DataManager;
import service.TimetableManager;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.BorderLayout;
import java.util.List;

public class TimetableBuilderFrame extends JFrame {
    private DefaultTableModel model;
    private JTable table;

    public TimetableBuilderFrame() {
        super("Timetable Builder");
        setSize(800, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        // Columns: Course | Type | Instructor | Room | Day | Slot
        model = new DefaultTableModel(
            new String[]{ "Course", "Type", "Instructor", "Room", "Day", "Slot" },
            0
        );
        table = new JTable(model);
        refreshTable();

        JButton btnAssign = new JButton("Assign Session");
        JButton btnLoad   = new JButton("Load");
        JButton btnSave   = new JButton("Save");

        btnAssign.addActionListener(e -> {
            // ensure components & rooms exist
            if (DataManager.getInstance().getCourseComponents().isEmpty()) {
                JOptionPane.showMessageDialog(this,
                    "No course components defined!\n"
                  + "Define them under Manage Courses → Add Components first.",
                    "Cannot Assign",
                    JOptionPane.WARNING_MESSAGE);
                return;
            }
            if (DataManager.getInstance().getClassrooms().isEmpty()) {
                JOptionPane.showMessageDialog(this,
                    "No classrooms defined!\n"
                  + "Add them under Manage Classrooms first.",
                    "Cannot Assign",
                    JOptionPane.WARNING_MESSAGE);
                return;
            }

            AssignSessionDialog dlg = new AssignSessionDialog(
                this,
                DataManager.getInstance().getCourseComponents(),
                DataManager.getInstance().getClassrooms()
            );
            dlg.setVisible(true);
            if (dlg.isOk()) {
                refreshTable();
            }
        });

        btnLoad.addActionListener(e -> {
            JFileChooser fc = new JFileChooser();
            if (fc.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
                try {
                    TimetableManager.getInstance()
                        .loadSessions(fc.getSelectedFile());
                    refreshTable();
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(this, ex.getMessage());
                }
            }
        });

        btnSave.addActionListener(e -> {
            JFileChooser fc = new JFileChooser();
            if (fc.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
                try {
                    TimetableManager.getInstance()
                        .saveSessions(fc.getSelectedFile());
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(this, ex.getMessage());
                }
            }
        });

        JPanel btnPanel = new JPanel();
        btnPanel.add(btnAssign);
        btnPanel.add(btnLoad);
        btnPanel.add(btnSave);

        add(new JScrollPane(table), BorderLayout.CENTER);
        add(btnPanel, BorderLayout.SOUTH);
    }

    private void refreshTable() {
        model.setRowCount(0);
        List<Session> sessions = TimetableManager.getInstance().getSessions();
        for (Session s : sessions) {
            model.addRow(new Object[]{
                s.getCourseCode(),
                s.getComponentType(),
                s.getInstructorId(),
                s.getClassroomId(),
                s.getDay(),
                s.getSlot()
            });
        }
    }
}

