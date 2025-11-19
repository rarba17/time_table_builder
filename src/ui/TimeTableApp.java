package ui;

import model.Classroom;
import service.DataManager;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.File;

public class TimeTableApp {
    private JFrame frame;
    private JTable table;
    private DefaultTableModel model;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TimeTableApp().createAndShow());
    }

    private void createAndShow() {
        frame = new JFrame("Classroom Management");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 300);
        frame.setLocationRelativeTo(null);

        model = new DefaultTableModel(new String[]{"ID", "Capacity", "AV", "Computers", "Lab"}, 0);
        table = new JTable(model);
        refresh();

        JButton btnAdd    = new JButton("Add");
        JButton btnEdit   = new JButton("Edit");
        JButton btnDelete = new JButton("Delete");
        JButton btnImp    = new JButton("Import CSV");
        JButton btnExp    = new JButton("Export CSV");

        btnAdd.addActionListener(e -> {
            ClassroomDialog dlg = new ClassroomDialog(frame, "Add Classroom");
            dlg.setVisible(true);
            if (dlg.isConfirmed()) {
                DataManager.getInstance().addClassroom(dlg.getClassroom());
                refresh();
            }
        });

        btnEdit.addActionListener(e -> {
            int r = table.getSelectedRow();
            if (r < 0) return;
            Classroom c = DataManager.getInstance().getClassrooms().get(r);
            ClassroomDialog dlg = new ClassroomDialog(frame, "Edit Classroom");
            dlg.setClassroom(c);
            dlg.setVisible(true);
            if (dlg.isConfirmed()) {
                DataManager.getInstance().getClassrooms().set(r, dlg.getClassroom());
                refresh();
            }
        });

        btnDelete.addActionListener(e -> {
            int r = table.getSelectedRow();
            if (r < 0) return;
            DataManager.getInstance().removeClassroom(DataManager.getInstance().getClassrooms().get(r));
            refresh();
        });

        btnImp.addActionListener(e -> {
            JFileChooser fc = new JFileChooser();
            if (fc.showOpenDialog(frame) == JFileChooser.APPROVE_OPTION) {
                try {
                    DataManager.getInstance().loadClassrooms(fc.getSelectedFile());
                    refresh();
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(frame, ex.getMessage());
                }
            }
        });

        btnExp.addActionListener(e -> {
            JFileChooser fc = new JFileChooser();
            if (fc.showSaveDialog(frame) == JFileChooser.APPROVE_OPTION) {
                try {
                    DataManager.getInstance().saveClassrooms(fc.getSelectedFile());
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(frame, ex.getMessage());
                }
            }
        });

        JPanel pnlButtons = new JPanel();
        pnlButtons.add(btnAdd);
        pnlButtons.add(btnEdit);
        pnlButtons.add(btnDelete);
        pnlButtons.add(btnImp);
        pnlButtons.add(btnExp);

        frame.add(new JScrollPane(table), BorderLayout.CENTER);
        frame.add(pnlButtons, BorderLayout.SOUTH);
        frame.setVisible(true);
    }

    /** Reloads the JTable from the DataManager */
    private void refresh() {
        model.setRowCount(0);
        for (Classroom c : DataManager.getInstance().getClassrooms()) {
            model.addRow(new Object[]{
                c.getId(),
                c.getCapacity(),
                c.hasAV()       ? "yes" : "no",
                c.hasComputers()? "yes" : "no",
                c.isLab()       ? "yes" : "no"
            });
        }
    }
}

