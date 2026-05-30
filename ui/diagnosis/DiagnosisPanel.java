package ui.diagnosis;

import models.*;
import services.HospitalService;
import ui.components.UITheme;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.*;
import java.awt.*;
import java.time.LocalDate;

public class DiagnosisPanel extends JPanel {
    private final HospitalService service;
    private JTable table;
    private DefaultTableModel tableModel;
    private JComboBox<String> cmbPatient,cmbDoctor;
    private JTextField txtReport,txtTest,txtResult,txtNext,txtCharge,txtDate;
    private static final String[] COLS={"Diag ID","Patient","Doctor","Test","Result","Date","Charges"};

    public DiagnosisPanel(HospitalService service){
        this.service=service; setBackground(UITheme.BG); setLayout(new BorderLayout()); build();
    }
    private void build(){
        add(UITheme.pageHeader("Diagnosis","Record patient diagnoses and test results"),BorderLayout.NORTH);
        JSplitPane split=new JSplitPane(JSplitPane.HORIZONTAL_SPLIT,buildForm(),buildTableSection());
        split.setDividerLocation(320); split.setDividerSize(1); split.setBorder(null);
        add(split,BorderLayout.CENTER); refreshCombos(); refreshTable();
    }
    private JPanel buildForm(){
        JPanel wrapper=new JPanel(new BorderLayout());
        wrapper.setBackground(UITheme.WHITE);
        wrapper.setBorder(BorderFactory.createMatteBorder(0,0,0,1,UITheme.BORDER));
        JPanel inner=new JPanel(); inner.setLayout(new BoxLayout(inner,BoxLayout.Y_AXIS));
        inner.setBackground(UITheme.WHITE); inner.setBorder(new EmptyBorder(24,24,24,24));
        JLabel t=new JLabel("New Diagnosis"); t.setFont(UITheme.font(Font.BOLD,16));
        t.setForeground(UITheme.TEXT_PRIMARY); t.setAlignmentX(Component.LEFT_ALIGNMENT);
        inner.add(t); inner.add(Box.createVerticalStrut(20));
        JPanel grid=new JPanel(new GridBagLayout()); grid.setBackground(UITheme.WHITE);
        GridBagConstraints gbc=new GridBagConstraints();
        gbc.insets=new Insets(6,0,6,8); gbc.fill=GridBagConstraints.HORIZONTAL; gbc.weightx=1;
        cmbPatient=new JComboBox<>(); cmbDoctor=new JComboBox<>();
        txtReport=UITheme.textField(); txtTest=UITheme.textField(); txtResult=UITheme.textField();
        txtNext=UITheme.textField(); txtCharge=UITheme.textField();
        txtDate=UITheme.textField(); txtDate.setText(LocalDate.now().toString());
        UITheme.addFormRow(grid,gbc,0,"Patient",cmbPatient);
        UITheme.addFormRow(grid,gbc,1,"Doctor",cmbDoctor);
        UITheme.addFormRow(grid,gbc,2,"Diagnosis Report",txtReport);
        UITheme.addFormRow(grid,gbc,3,"Test Name",txtTest);
        UITheme.addFormRow(grid,gbc,4,"Test Result",txtResult);
        UITheme.addFormRow(grid,gbc,5,"Next Appointment",txtNext);
        UITheme.addFormRow(grid,gbc,6,"Charges ($)",txtCharge);
        UITheme.addFormRow(grid,gbc,7,"Date",txtDate);
        grid.setAlignmentX(Component.LEFT_ALIGNMENT); inner.add(grid); inner.add(Box.createVerticalStrut(20));
        JPanel btns=new JPanel(new FlowLayout(FlowLayout.LEFT,8,0));
        btns.setBackground(UITheme.WHITE); btns.setAlignmentX(Component.LEFT_ALIGNMENT);
        JButton addBtn=UITheme.primaryButton("Save Diagnosis"); JButton ref=UITheme.ghostButton("↻ Refresh");
        addBtn.addActionListener(e->addDiagnosis()); ref.addActionListener(e->{refreshCombos();refreshTable();});
        btns.add(addBtn); btns.add(ref); inner.add(btns);
        JScrollPane sp=new JScrollPane(inner); sp.setBorder(null);
        wrapper.add(sp,BorderLayout.CENTER); return wrapper;
    }
    private JPanel buildTableSection(){
        JPanel p=new JPanel(new BorderLayout()); p.setBackground(UITheme.BG); p.setBorder(new EmptyBorder(16,16,16,16));
        tableModel=new DefaultTableModel(COLS,0){public boolean isCellEditable(int r,int c){return false;}};
        table=new JTable(tableModel); UITheme.styleTable(table);
        p.add(UITheme.scrollPane(table),BorderLayout.CENTER); return p;
    }
    private void refreshCombos(){
        cmbPatient.removeAllItems(); cmbDoctor.removeAllItems();
        service.getAllPatients().forEach(p->cmbPatient.addItem(p.getId()+" - "+p.getName()));
        service.getAllDoctors().forEach(d->cmbDoctor.addItem(d.getId()+" - "+d.getName()));
    }
    private void addDiagnosis(){
        try{
            if(cmbPatient.getItemCount()==0) return;
            String[] ps=((String)cmbPatient.getSelectedItem()).split(" - ",2);
            String[] ds=((String)cmbDoctor.getSelectedItem()).split(" - ",2);
            String diagId="DG"+System.currentTimeMillis()%10000;
            LocalDate next=txtNext.getText().trim().isEmpty()?null:LocalDate.parse(txtNext.getText().trim());
            Diagnosis d=new Diagnosis(diagId,ps[0],ps[1],ds[0],ds[1],
                LocalDate.parse(txtDate.getText().trim()),txtReport.getText().trim(),
                txtTest.getText().trim(),txtResult.getText().trim(),next,
                Double.parseDouble(txtCharge.getText().trim()));
            service.addDiagnosis(d); refreshTable();
            JOptionPane.showMessageDialog(this,"Diagnosis saved: "+diagId);
        }catch(Exception ex){JOptionPane.showMessageDialog(this,"Error: "+ex.getMessage());}
    }
    private void refreshTable(){
        tableModel.setRowCount(0);
        for(Diagnosis d:service.getAllDiagnoses()){
            tableModel.addRow(new Object[]{d.getDiagnosisId(),d.getPatientName(),d.getDoctorName(),
                d.getTestName(),d.getTestResult(),d.getDiagnosisDate(),
                String.format("%.2f",d.getCharges())});
        }
    }
}
