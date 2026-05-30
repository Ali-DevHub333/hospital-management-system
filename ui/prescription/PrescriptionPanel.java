package ui.prescription;

import models.*;
import services.HospitalService;
import ui.components.UITheme;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import java.time.LocalDate;

public class PrescriptionPanel extends JPanel {
    private final HospitalService service;
    private JTable table;
    private DefaultTableModel tableModel;
    private JComboBox<String> cmbPatient,cmbDoctor,cmbMedicine;
    private JTextField txtDosage,txtDays,txtQty,txtCost,txtDiscount,txtDate;
    private static final String[] COLS={"Rx ID","Patient","Doctor","Medicine","Dosage","Days","Qty","Net Cost","Date"};

    public PrescriptionPanel(HospitalService service){
        this.service=service; setBackground(UITheme.BG); setLayout(new BorderLayout()); build();
    }
    private void build(){
        add(UITheme.pageHeader("Prescriptions","Issue and track patient prescriptions"),BorderLayout.NORTH);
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
        JLabel t=new JLabel("New Prescription"); t.setFont(UITheme.font(Font.BOLD,16));
        t.setForeground(UITheme.TEXT_PRIMARY); t.setAlignmentX(Component.LEFT_ALIGNMENT);
        inner.add(t); inner.add(Box.createVerticalStrut(20));
        JPanel grid=new JPanel(new GridBagLayout()); grid.setBackground(UITheme.WHITE);
        GridBagConstraints gbc=new GridBagConstraints();
        gbc.insets=new Insets(6,0,6,8); gbc.fill=GridBagConstraints.HORIZONTAL; gbc.weightx=1;
        cmbPatient=new JComboBox<>(); cmbDoctor=new JComboBox<>(); cmbMedicine=new JComboBox<>();
        txtDosage=UITheme.textField(); txtDays=UITheme.textField(); txtQty=UITheme.textField();
        txtCost=UITheme.textField(); txtDiscount=UITheme.textField(); txtDiscount.setText("0");
        txtDate=UITheme.textField(); txtDate.setText(LocalDate.now().toString());
        UITheme.addFormRow(grid,gbc,0,"Patient",cmbPatient);
        UITheme.addFormRow(grid,gbc,1,"Doctor",cmbDoctor);
        UITheme.addFormRow(grid,gbc,2,"Medicine",cmbMedicine);
        UITheme.addFormRow(grid,gbc,3,"Dosage",txtDosage);
        UITheme.addFormRow(grid,gbc,4,"Duration (days)",txtDays);
        UITheme.addFormRow(grid,gbc,5,"Quantity",txtQty);
        UITheme.addFormRow(grid,gbc,6,"Unit Cost",txtCost);
        UITheme.addFormRow(grid,gbc,7,"Discount %",txtDiscount);
        UITheme.addFormRow(grid,gbc,8,"Date",txtDate);
        grid.setAlignmentX(Component.LEFT_ALIGNMENT); inner.add(grid); inner.add(Box.createVerticalStrut(20));
        JPanel btns=new JPanel(new FlowLayout(FlowLayout.LEFT,8,0));
        btns.setBackground(UITheme.WHITE); btns.setAlignmentX(Component.LEFT_ALIGNMENT);
        JButton addBtn=UITheme.primaryButton("Issue Prescription"); JButton ref=UITheme.ghostButton("↻ Refresh");
        addBtn.addActionListener(e->addPrescription()); ref.addActionListener(e->{refreshCombos();refreshTable();});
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
        cmbPatient.removeAllItems(); cmbDoctor.removeAllItems(); cmbMedicine.removeAllItems();
        service.getAllPatients().forEach(p->cmbPatient.addItem(p.getId()+" - "+p.getName()));
        service.getAllDoctors().forEach(d->cmbDoctor.addItem(d.getId()+" - "+d.getName()));
        service.getAllMedicines().forEach(m->cmbMedicine.addItem(m.getMedicineId()+" - "+m.getMedicineName()));
    }
    private void addPrescription(){
        try{
            if(cmbPatient.getItemCount()==0){JOptionPane.showMessageDialog(this,"No patients."); return;}
            String[] ps=((String)cmbPatient.getSelectedItem()).split(" - ",2);
            String[] ds=((String)cmbDoctor.getSelectedItem()).split(" - ",2);
            String[] ms=((String)cmbMedicine.getSelectedItem()).split(" - ",2);
            String rxId="RX"+System.currentTimeMillis()%10000;
            Prescription rx=new Prescription(rxId,ps[0],ps[1],ds[0],ds[1],"",ms[1],
                txtDosage.getText().trim(),Integer.parseInt(txtDays.getText().trim()),
                Integer.parseInt(txtQty.getText().trim()),Double.parseDouble(txtCost.getText().trim()),
                Double.parseDouble(txtDiscount.getText().trim()),LocalDate.parse(txtDate.getText().trim()));
            service.addPrescription(rx); refreshTable();
            JOptionPane.showMessageDialog(this,"Prescription issued: "+rxId);
        }catch(Exception ex){JOptionPane.showMessageDialog(this,"Error: "+ex.getMessage());}
    }
    private void refreshTable(){
        tableModel.setRowCount(0);
        for(Prescription rx:service.getAllPrescriptions()){
            tableModel.addRow(new Object[]{rx.getPrescriptionId(),rx.getPatientName(),rx.getDoctorName(),
                rx.getMedicineName(),rx.getDosage(),rx.getDurationDays(),rx.getQuantity(),
                String.format("%.2f",rx.getNetCost()),rx.getPrescribedDate()});
        }
    }
}
