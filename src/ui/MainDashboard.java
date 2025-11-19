package ui;

import javax.swing.*;
import java.awt.*;

public class MainDashboard extends JFrame {
    public MainDashboard() {
        super("Time Table Builder");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(400,200);
        setLocationRelativeTo(null);
        JPanel pnl=new JPanel(new GridLayout(2,2,10,10));
        JButton b1=new JButton("Manage Classrooms"), b2=new JButton("Manage Courses");
        JButton b3=new JButton("Manage Instructors"), b4=new JButton("View/Generate Timetable");
        pnl.add(b1); pnl.add(b2); pnl.add(b3); pnl.add(b4);
        add(pnl);
        b1.addActionListener(e->new ClassroomManagementFrame().setVisible(true));
        b2.addActionListener(e->new CourseManagementFrame().setVisible(true));
        b3.addActionListener(e->new InstructorManagementFrame().setVisible(true));
        b4.addActionListener(e->new TimetableBuilderFrame().setVisible(true));
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainDashboard().setVisible(true));
    }
}
