package ui;

import model.Classroom;
import service.DataManager;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.File;

public class ClassroomManagementFrame extends JFrame {
    private DefaultTableModel model;
    private JTable table;

    public ClassroomManagementFrame() {
        super("Classroom Management");
        setSize(600,300); setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        model=new DefaultTableModel(new String[]{"ID","Capacity","AV","Computers","Lab"},0);
        table=new JTable(model);
        refresh();

        JPanel top=new JPanel();
        JButton add=new JButton("Add"), edit=new JButton("Edit"), del=new JButton("Delete");
        JButton imp=new JButton("Import CSV"), exp=new JButton("Export CSV");
        top.add(add); top.add(edit); top.add(del); top.add(imp); top.add(exp);

        add(top, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);

        add.addActionListener(e->{
            ClassroomDialog dlg=new ClassroomDialog(this,"Add Classroom");
            dlg.setVisible(true);
            if(dlg.isConfirmed()){ DataManager.getInstance().addClassroom(dlg.getClassroom()); refresh(); }
        });
        edit.addActionListener(e->{
            int r=table.getSelectedRow(); if(r<0)return;
            Classroom c=DataManager.getInstance().getClassrooms().get(r);
            ClassroomDialog dlg=new ClassroomDialog(this,"Edit Classroom"); dlg.setClassroom(c); dlg.setVisible(true);
            if(dlg.isConfirmed()){ DataManager.getInstance().getClassrooms().set(r,dlg.getClassroom()); refresh(); }
        });
        del.addActionListener(e->{int r=table.getSelectedRow(); if(r<0)return;
            DataManager.getInstance().removeClassroom(DataManager.getInstance().getClassrooms().get(r)); refresh();});
        imp.addActionListener(e->{ JFileChooser fc=new JFileChooser(); if(fc.showOpenDialog(this)==JFileChooser.APPROVE_OPTION) try{
                DataManager.getInstance().loadClassrooms(fc.getSelectedFile()); refresh();
            }catch(Exception ex){ JOptionPane.showMessageDialog(this,ex.getMessage());}});
        exp.addActionListener(e->{ JFileChooser fc=new JFileChooser(); if(fc.showSaveDialog(this)==JFileChooser.APPROVE_OPTION) try{
                DataManager.getInstance().saveClassrooms(fc.getSelectedFile());
            }catch(Exception ex){ JOptionPane.showMessageDialog(this,ex.getMessage());}});
    }

    private void refresh(){
        model.setRowCount(0);
        for(Classroom c: DataManager.getInstance().getClassrooms()){
            model.addRow(new Object[]{c.getId(),c.getCapacity(),c.hasAV()?"yes":"no",c.hasComputers()?"yes":"no",c.isLab()?"yes":"no"});
        }
    }
}

