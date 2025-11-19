package ui;
import model.CourseComponent;import javax.swing.*;import java.awt.*;
public class CourseComponentDialog extends JDialog{
    private JComboBox<String> cmbCourse,cmbType;
    private JTextField txtHours=new JTextField(3),txtInstr=new JTextField(5);
    private boolean ok;
    public CourseComponentDialog(Frame o,String title, java.util.List<String> courses){super(o,title,true);
        setLayout(new GridLayout(4,2,5,5)); add(new JLabel("Course:")); cmbCourse=new JComboBox<>(courses.toArray(new String[0]));add(cmbCourse);
        add(new JLabel("Type:")); cmbType=new JComboBox<>(new String[]{"Lecture","Lab"});add(cmbType);
        add(new JLabel("Sessions:"));add(txtHours);
        add(new JLabel("Instructor ID:"));add(txtInstr);
        JButton b1=new JButton("OK"),b2=new JButton("Cancel"); b1.addActionListener(e->{ok=true;dispose();});b2.addActionListener(e->dispose());add(b1);add(b2);
        pack();setLocationRelativeTo(o);
    }
    public boolean isOk(){return ok;}
    public CourseComponent getComponent(){return new CourseComponent(
        cmbCourse.getItemAt(cmbCourse.getSelectedIndex()),
        cmbType.getItemAt(cmbType.getSelectedIndex()),
        Integer.parseInt(txtHours.getText()),
        txtInstr.getText()
    );}
}
