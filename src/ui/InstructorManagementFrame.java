package ui;

import model.Instructor;
import service.DataManager;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.File;

public class InstructorManagementFrame extends JFrame {
    private DefaultTableModel model;
    private JTable table;
    public InstructorManagementFrame(){
        super("Instructor Management"); setSize(600,300); setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        model=new DefaultTableModel(new String[]{"ID","Name","Dept"},0);
        table=new JTable(model); refresh();
        JPanel top=new JPanel();
        JButton add=new JButton("Add"), edit=new JButton("Edit"), del=new JButton("Delete");
        JButton imp=new JButton("Import CSV"), exp=new JButton("Export CSV");
        top.add(add); top.add(edit); top.add(del); top.add(imp); top.add(exp);
        add(top,BorderLayout.NORTH); add(new JScrollPane(table),BorderLayout.CENTER);
        add.addActionListener(e->{ InstructorDialog dlg=new InstructorDialog(this,"Add Instructor"); dlg.setVisible(true);
            if(dlg.isConfirmed()){ DataManager.getInstance().addInstructor(dlg.getInstructor()); refresh(); }});
        edit.addActionListener(e->{ int r=table.getSelectedRow(); if(r<0)return;
            Instructor i=DataManager.getInstance().getInstructors().get(r);
            InstructorDialog dlg=new InstructorDialog(this,"Edit Instructor"); dlg.setInstructor(i); dlg.setVisible(true);
            if(dlg.isConfirmed()){ DataManager.getInstance().getInstructors().set(r,dlg.getInstructor()); refresh(); }});
        del.addActionListener(e->{ int r=table.getSelectedRow(); if(r<0)return;
            DataManager.getInstance().removeInstructor(DataManager.getInstance().getInstructors().get(r)); refresh(); });
        imp.addActionListener(e->{ JFileChooser fc=new JFileChooser(); if(fc.showOpenDialog(this)==JFileChooser.APPROVE_OPTION) try{
                DataManager.getInstance().loadInstructors(fc.getSelectedFile()); refresh(); }catch(Exception ex){ JOptionPane.showMessageDialog(this,ex.getMessage());}});
        exp.addActionListener(e->{ JFileChooser fc=new JFileChooser(); if(fc.showSaveDialog(this)==JFileChooser.APPROVE_OPTION) try{
                DataManager.getInstance().saveInstructors(fc.getSelectedFile()); }catch(Exception ex){ JOptionPane.showMessageDialog(this,ex.getMessage());}});
    }
    private void refresh(){ model.setRowCount(0); for(Instructor i: DataManager.getInstance().getInstructors()){
            model.addRow(new Object[]{i.getId(),i.getName(),i.getDepartment()});
        }}
}

