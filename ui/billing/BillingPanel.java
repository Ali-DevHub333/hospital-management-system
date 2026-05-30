package ui.billing;

import models.*;
import services.HospitalService;
import ui.components.UITheme;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import java.time.LocalDate;

public class BillingPanel extends JPanel {
    private final HospitalService service;
    private JTable table;
    private DefaultTableModel tableModel;
    private JComboBox<String> cmbPatient,cmbMethod,cmbType;
    private JTextField txtAmt,txtCheque,txtDeposit,txtDate;
    private static final String[] COLS={"Pay ID","Patient","Amount","Type","Method","Date","Status"};

    public BillingPanel(HospitalService service){
        this.service=service; setBackground(UITheme.BG); setLayout(new BorderLayout()); build();
    }
    private void build(){
        add(UITheme.pageHeader("Billing & Payments","Process payments and view billing history"),BorderLayout.NORTH);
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
        JLabel t=new JLabel("Add Payment"); t.setFont(UITheme.font(Font.BOLD,16));
        t.setForeground(UITheme.TEXT_PRIMARY); t.setAlignmentX(Component.LEFT_ALIGNMENT);
        inner.add(t); inner.add(Box.createVerticalStrut(20));
        JPanel grid=new JPanel(new GridBagLayout()); grid.setBackground(UITheme.WHITE);
        GridBagConstraints gbc=new GridBagConstraints();
        gbc.insets=new Insets(6,0,6,8); gbc.fill=GridBagConstraints.HORIZONTAL; gbc.weightx=1;
        cmbPatient=new JComboBox<>();
        cmbType=UITheme.comboBox("Consultation","Surgery","Medicine","Diagnosis","Room","Other");
        cmbMethod=UITheme.comboBox("Cash","Card","Cheque","Bank Transfer");
        txtAmt=UITheme.textField(); txtCheque=UITheme.textField(); txtDeposit=UITheme.textField();
        txtDate=UITheme.textField(); txtDate.setText(LocalDate.now().toString());
        UITheme.addFormRow(grid,gbc,0,"Patient",cmbPatient);
        UITheme.addFormRow(grid,gbc,1,"Payment Type",cmbType);
        UITheme.addFormRow(grid,gbc,2,"Amount ($)",txtAmt);
        UITheme.addFormRow(grid,gbc,3,"Method",cmbMethod);
        UITheme.addFormRow(grid,gbc,4,"Cheque No.",txtCheque);
        UITheme.addFormRow(grid,gbc,5,"Deposit Date",txtDeposit);
        UITheme.addFormRow(grid,gbc,6,"Payment Date",txtDate);
        grid.setAlignmentX(Component.LEFT_ALIGNMENT); inner.add(grid); inner.add(Box.createVerticalStrut(20));

        // Bill calculator button
        JButton calcBtn=UITheme.ghostButton("Calculate Patient Bill");
        calcBtn.setAlignmentX(Component.LEFT_ALIGNMENT);
        calcBtn.addActionListener(e->calculateBill());
        inner.add(calcBtn); inner.add(Box.createVerticalStrut(12));

        JPanel btns=new JPanel(new FlowLayout(FlowLayout.LEFT,8,0));
        btns.setBackground(UITheme.WHITE); btns.setAlignmentX(Component.LEFT_ALIGNMENT);
        JButton addBtn=UITheme.primaryButton("Record Payment"); JButton ref=UITheme.ghostButton("↻ Refresh");
        addBtn.addActionListener(e->addPayment()); ref.addActionListener(e->{refreshCombos();refreshTable();});
        btns.add(addBtn); btns.add(ref); inner.add(btns);
        JScrollPane sp=new JScrollPane(inner); sp.setBorder(null);
        wrapper.add(sp,BorderLayout.CENTER); return wrapper;
    }
    private JPanel buildTableSection(){
        JPanel p=new JPanel(new BorderLayout()); p.setBackground(UITheme.BG); p.setBorder(new EmptyBorder(16,16,16,16));
        JPanel toolbar=new JPanel(new FlowLayout(FlowLayout.RIGHT,8,0));
        toolbar.setBackground(UITheme.BG); toolbar.setBorder(new EmptyBorder(0,0,12,0));
        JLabel rev=new JLabel("Total Revenue: $"+String.format("%,.2f",service.getTotalRevenue()));
        rev.setFont(UITheme.font(Font.BOLD,14)); rev.setForeground(UITheme.SUCCESS);
        toolbar.add(rev); p.add(toolbar,BorderLayout.NORTH);
        tableModel=new DefaultTableModel(COLS,0){public boolean isCellEditable(int r,int c){return false;}};
        table=new JTable(tableModel); UITheme.styleTable(table);
        table.getColumnModel().getColumn(6).setCellRenderer(new DefaultTableCellRenderer(){
            public Component getTableCellRendererComponent(JTable t,Object v,boolean s,boolean f,int r,int c){
                super.getTableCellRendererComponent(t,v,s,f,r,c);
                if(!s){if("Paid".equals(v))setForeground(UITheme.SUCCESS); else setForeground(UITheme.WARNING);}
                setBorder(new EmptyBorder(0,14,0,14)); setFont(UITheme.font(Font.BOLD,12)); return this;}});
        p.add(UITheme.scrollPane(table),BorderLayout.CENTER); return p;
    }
    private void refreshCombos(){
        cmbPatient.removeAllItems();
        service.getAllPatients().forEach(p->cmbPatient.addItem(p.getId()+" - "+p.getName()));
    }
    private void calculateBill(){
        if(cmbPatient.getItemCount()==0) return;
        String id=((String)cmbPatient.getSelectedItem()).split(" - ")[0];
        Patient p=service.findPatientById(id);
        if(p!=null) JOptionPane.showMessageDialog(this,p.getBillDetails(),"Bill Details",JOptionPane.INFORMATION_MESSAGE);
    }
    private void addPayment(){
        try{
            if(cmbPatient.getItemCount()==0) return;
            String[] ps=((String)cmbPatient.getSelectedItem()).split(" - ",2);
            String payId="PAY"+System.currentTimeMillis()%100000;
            String method=(String)cmbMethod.getSelectedItem();
            LocalDate dep=null;
            if(!txtDeposit.getText().trim().isEmpty()) dep=LocalDate.parse(txtDeposit.getText().trim());
            Payment pay=new Payment(payId,ps[0],ps[1],LocalDate.parse(txtDate.getText().trim()),
                Double.parseDouble(txtAmt.getText().trim()),(String)cmbType.getSelectedItem(),
                method,txtCheque.getText().trim(),dep,"Cheque".equals(method)?"Pending":"Paid");
            service.addPayment(pay); refreshTable();
            JOptionPane.showMessageDialog(this,"Payment recorded: "+payId);
        }catch(Exception ex){JOptionPane.showMessageDialog(this,"Error: "+ex.getMessage());}
    }
    private void refreshTable(){
        tableModel.setRowCount(0);
        for(Payment pay:service.getAllPayments()){
            tableModel.addRow(new Object[]{pay.getPaymentId(),pay.getPatientName(),
                String.format("%.2f",pay.getAmount()),pay.getPaymentType(),
                pay.getPaymentMethod(),pay.getPaymentDate(),pay.getStatus()});
        }
    }
}
