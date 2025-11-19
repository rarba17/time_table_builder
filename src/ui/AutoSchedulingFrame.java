package ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.BorderLayout;       // not java.awt.List!
import java.util.List;
import java.util.Collections;

import model.CourseComponent;
import model.Classroom;
import model.Session;
import service.DataManager;
import service.TimetableManager;






/**
 * Auto‑Scheduling Wizard:
 *  - Generate suggestions
 *  - Browse Next / Prev
 *  - Apply suggestion to master sessions
 */
public class AutoSchedulingFrame extends JFrame {
    private DefaultTableModel model;
    private JTable table;

    public AutoSchedulingFrame() {
        super("Auto‑Scheduling Wizard");
        setSize(800, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        model = new DefaultTableModel(
            new String[] { "Course", "Type", "Instructor", "Room", "Day", "Slot" },
            0
        );
        table = new JTable(model);
        refresh();

        JButton btnGen  = new JButton("Generate");
        JButton btnPrev = new JButton("Prev");
        JButton btnNext = new JButton("Next");
        JButton btnApply = new JButton("Apply");

        btnGen.addActionListener(e -> {
            // For now, fetch your components list from DataManager (you'll need to add this method)
            List<CourseComponent> comps = DataManager.getInstance().getCourseComponents();
            List<String> days  = List.of("Monday","Tuesday","Wednesday","Thursday","Friday");
            List<Integer> slots = List.of(1,2,3,4);
            List<String> rooms = DataManager.getInstance().getClassrooms()
                                     .stream().map(Classroom::getId).toList();

            TimetableManager.getInstance()
                .generateSuggestions(days, slots, comps, rooms);
            refresh();
        });

        btnPrev.addActionListener(e -> {
            TimetableManager.getInstance().prev();
            refresh();
        });

        btnNext.addActionListener(e -> {
            TimetableManager.getInstance().next();
            refresh();
        });

        btnApply.addActionListener(e -> {
            TimetableManager.getInstance().clear();
            for (Session s : TimetableManager.getInstance().currentSuggestion()) {
                TimetableManager.getInstance().addSession(s);
            }
            refresh();
        });

        JPanel p = new JPanel();
        p.add(btnGen);
        p.add(btnPrev);
        p.add(btnNext);
        p.add(btnApply);

        add(new JScrollPane(table), BorderLayout.CENTER);
        add(p, BorderLayout.SOUTH);
    }

    private void refresh() {
        model.setRowCount(0);
        for (Session s : TimetableManager.getInstance().currentSuggestion()) {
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

