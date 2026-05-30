package ui.medicalstore;

import models.Medicine;
import services.HospitalService;
import ui.components.UITheme;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import java.time.LocalDate;

public class MedicalStorePanel extends JPanel {
    private final HospitalService service;
    private JTable table;
    private DefaultTableModel tableModel;
    private JTextField txtId,txtName,txtCat,txtMfg,txtQty,txtUnit,txtSell,txtExpiry;
    private static final String[] COLS={"ID","Name","Category","Manufacturer","Stock","Unit Price","Sell Price","Expiry","Status"};

    public MedicalStorePanel(HospitalService service){
        this.service=service; setBackground(UITheme.BG); setLayout(new BorderLayout()); build();
    }
    private void build(){
        add(UITheme.pageHeader("Medical Store","Inventory management and medicine tracking"),BorderLayout.NORTH);
        JSplitPane split=new JSplitPane(JSplitPane.HORIZONTAL_SPLIT,buildForm(),buildTableSection());
        split.setDividerLocation(310); split.setDividerSize(1); split.setBorder(null);
        add(split,BorderLayout.CENTER); refreshTable();
    }
    private JPanel buildForm(){
        JPanel wrapper=new JPanel(new BorderLayout());
        wrapper.setBackground(UITheme.WHITE);
        wrapper.setBorder(BorderFactory.createMatteBorder(0,0,0,1,UITheme.BORDER));
        JPanel inner=new JPanel(); inner.setLayout(new BoxLayout(inner,BoxLayout.Y_AXIS));
        inner.setBackground(UITheme.WHITE); inner.setBorder(new EmptyBorder(24,24,24,24));
        JLabel t=new JLabel("Add Medicine"); t.setFont(UITheme.font(Font.BOLD,16));
        t.setForeground(UITheme.TEXT_PRIMARY); t.setAlignmentX(Component.LEFT_ALIGNMENT);
        inner.add(t); inner.add(Box.createVerticalStrut(20));
        JPanel grid=new JPanel(new GridBagLayout()); grid.setBackground(UITheme.WHITE);
        GridBagConstraints gbc=new GridBagConstraints();
        gbc.insets=new Insets(6,0,6,8); gbc.fill=GridBagConstraints.HORIZONTAL; gbc.weightx=1;
        txtId=UITheme.textField(); txtId.setText("M00"+(service.getAllMedicines().size()+1));
        txtName=UITheme.textField(); txtCat=UITheme.textField(); txtMfg=UITheme.textField();
        txtQty=UITheme.textField(); txtUnit=UITheme.textField(); txtSell=UITheme.textField();
        txtExpiry=UITheme.textField(); txtExpiry.setText(LocalDate.now().plusYears(2).toString());
        UITheme.addFormRow(grid,gbc,0,"Medicine ID",txtId);
        UITheme.addFormRow(grid,gbc,1,"Name",txtName);
        UITheme.addFormRow(grid,gbc,2,"Category",txtCat);
        UITheme.addFormRow(grid,gbc,3,"Manufacturer",txtMfg);
        UITheme.addFormRow(grid,gbc,4,"Quantity",txtQty);
        UITheme.addFormRow(grid,gbc,5,"Unit Price",txtUnit);
        UITheme.addFormRow(grid,gbc,6,"Selling Price",txtSell);
        UITheme.addFormRow(grid,gbc,7,"Expiry (YYYY-MM-DD)",txtExpiry);
        grid.setAlignmentX(Component.LEFT_ALIGNMENT); inner.add(grid); inner.add(Box.createVerticalStrut(20));
        JPanel btns=new JPanel(new FlowLayout(FlowLayout.LEFT,8,0));
        btns.setBackground(UITheme.WHITE); btns.setAlignmentX(Component.LEFT_ALIGNMENT);
        JButton addBtn=UITheme.primaryButton("Add Medicine"); JButton clrBtn=UITheme.ghostButton("Clear");
        addBtn.addActionListener(e->addMedicine()); clrBtn.addActionListener(e->clearForm());
        btns.add(addBtn); btns.add(clrBtn); inner.add(btns);
        JScrollPane sp=new JScrollPane(inner); sp.setBorder(null);
        wrapper.add(sp,BorderLayout.CENTER); return wrapper;
    }
    private JPanel buildTableSection(){
        JPanel p=new JPanel(new BorderLayout()); p.setBackground(UITheme.BG); p.setBorder(new EmptyBorder(16,16,16,16));
        JPanel toolbar=new JPanel(new FlowLayout(FlowLayout.RIGHT,8,0));
        toolbar.setBackground(UITheme.BG); toolbar.setBorder(new EmptyBorder(0,0,12,0));
        JButton del=UITheme.dangerButton("Delete"); JButton ref=UITheme.ghostButton("↻ Refresh");
        del.addActionListener(e->deleteSelected()); ref.addActionListener(e->refreshTable());
        toolbar.add(ref); toolbar.add(del); p.add(toolbar,BorderLayout.NORTH);
        tableModel=new DefaultTableModel(COLS,0){public boolean isCellEditable(int r,int c){return false;}};
        table=new JTable(tableModel); UITheme.styleTable(table);
        table.getColumnModel().getColumn(8).setCellRenderer(new DefaultTableCellRenderer(){
            public Component getTableCellRendererComponent(JTable t,Object v,boolean s,boolean f,int r,int c){
                super.getTableCellRendererComponent(t,v,s,f,r,c);
                if(!s){if("Low Stock".equals(v))setForeground(UITheme.DANGER);
                    else if("Expired".equals(v))setForeground(UITheme.DANGER);
                    else setForeground(UITheme.SUCCESS);}
                setBorder(new EmptyBorder(0,14,0,14)); setFont(UITheme.font(Font.BOLD,12)); return this;}});
        p.add(UITheme.scrollPane(table),BorderLayout.CENTER); return p;
    }
    private void addMedicine(){
        try{
            Medicine m=new Medicine(txtId.getText().trim(),txtName.getText().trim(),txtCat.getText().trim(),
                txtMfg.getText().trim(),Integer.parseInt(txtQty.getText().trim()),
                Double.parseDouble(txtUnit.getText().trim()),Double.parseDouble(txtSell.getText().trim()),
                LocalDate.parse(txtExpiry.getText().trim()));
            service.addMedicine(m); refreshTable(); clearForm();
            JOptionPane.showMessageDialog(this,"Medicine added.");
        }catch(Exception ex){JOptionPane.showMessageDialog(this,"Error: "+ex.getMessage());}
    }
    private void deleteSelected(){
        int row=table.getSelectedRow();
        if(row<0){JOptionPane.showMessageDialog(this,"Select a medicine."); return;}
        String id=(String)tableModel.getValueAt(row,0);
        if(JOptionPane.showConfirmDialog(this,"Delete "+id+"?","Confirm",JOptionPane.YES_NO_OPTION)==JOptionPane.YES_OPTION){
            service.deleteMedicine(id); refreshTable();}
    }
    private void refreshTable(){
        tableModel.setRowCount(0);
        for(Medicine m:service.getAllMedicines()){
            String status=m.isExpired()?"Expired":m.isLowStock()?"Low Stock":"In Stock";
            tableModel.addRow(new Object[]{m.getMedicineId(),m.getMedicineName(),m.getCategory(),
                m.getManufacturer(),m.getQuantityInStock(),
                String.format("%.2f",m.getUnitPrice()),String.format("%.2f",m.getSellingPrice()),
                m.getExpiryDate(),status});
        }
    }
    private void clearForm(){
        txtId.setText("M00"+(service.getAllMedicines().size()+1));
        txtName.setText(""); txtCat.setText(""); txtMfg.setText(""); txtQty.setText("");
        txtUnit.setText(""); txtSell.setText(""); txtExpiry.setText(LocalDate.now().plusYears(2).toString());
    }
}
