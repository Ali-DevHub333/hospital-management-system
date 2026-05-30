package ui.hrm;

import models.Employee;
import services.HospitalService;
import ui.components.UITheme;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import java.time.LocalDate;

public class HRMPanel extends JPanel {
    private final HospitalService service;
    private JTable table;
    private DefaultTableModel tableModel;
    private JTextField txtId,txtName,txtAge,txtGender,txtPhone,txtAddress,txtDept,txtDesig,txtSalary,txtAttend,txtJoinDate;
    private static final String[] COLS = {"Emp ID","Name","Age","Designation","Department","Salary","Attendance %","Net Salary","Status"};

    public HRMPanel(HospitalService service) {
        this.service = service;
        setBackground(UITheme.BG);
        setLayout(new BorderLayout());
        build();
    }

    private void build() {
        add(UITheme.pageHeader("Human Resource Management","Manage employees, salaries and attendance"), BorderLayout.NORTH);
        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, buildForm(), buildTableSection());
        split.setDividerLocation(330); split.setDividerSize(1); split.setBorder(null);
        add(split, BorderLayout.CENTER);
        refreshTable();
    }

    private JPanel buildForm() {
        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.setBackground(UITheme.WHITE);
        wrapper.setBorder(BorderFactory.createMatteBorder(0,0,0,1,UITheme.BORDER));
        JPanel inner = new JPanel();
        inner.setLayout(new BoxLayout(inner, BoxLayout.Y_AXIS));
        inner.setBackground(UITheme.WHITE);
        inner.setBorder(new EmptyBorder(24,24,24,24));

        JLabel t = new JLabel("Add Employee"); t.setFont(UITheme.font(Font.BOLD,16));
        t.setForeground(UITheme.TEXT_PRIMARY); t.setAlignmentX(Component.LEFT_ALIGNMENT);
        inner.add(t); inner.add(Box.createVerticalStrut(20));

        JPanel grid = new JPanel(new GridBagLayout()); grid.setBackground(UITheme.WHITE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6,0,6,8); gbc.fill=GridBagConstraints.HORIZONTAL; gbc.weightx=1;

        txtId       = UITheme.textField(); txtId.setText("E00"+(service.getAllEmployees().size()+1));
        txtName     = UITheme.textField();
        txtAge      = UITheme.textField();
        txtGender   = UITheme.textField();
        txtPhone    = UITheme.textField();
        txtAddress  = UITheme.textField();
        txtDesig    = UITheme.textField();
        txtDept     = UITheme.textField();
        txtSalary   = UITheme.textField();
        txtAttend   = UITheme.textField(); txtAttend.setText("100");
        txtJoinDate = UITheme.textField(); txtJoinDate.setText(LocalDate.now().toString());

        UITheme.addFormRow(grid,gbc,0,"Employee ID",  txtId);
        UITheme.addFormRow(grid,gbc,1,"Full Name",    txtName);
        UITheme.addFormRow(grid,gbc,2,"Age",          txtAge);
        UITheme.addFormRow(grid,gbc,3,"Gender",       txtGender);
        UITheme.addFormRow(grid,gbc,4,"Phone",        txtPhone);
        UITheme.addFormRow(grid,gbc,5,"Address",      txtAddress);
        UITheme.addFormRow(grid,gbc,6,"Designation",  txtDesig);
        UITheme.addFormRow(grid,gbc,7,"Department",   txtDept);
        UITheme.addFormRow(grid,gbc,8,"Salary (PKR)", txtSalary);
        UITheme.addFormRow(grid,gbc,9,"Attendance %", txtAttend);
        UITheme.addFormRow(grid,gbc,10,"Join Date",   txtJoinDate);
        grid.setAlignmentX(Component.LEFT_ALIGNMENT);
        inner.add(grid); inner.add(Box.createVerticalStrut(20));

        JPanel btns = new JPanel(new FlowLayout(FlowLayout.LEFT,8,0));
        btns.setBackground(UITheme.WHITE); btns.setAlignmentX(Component.LEFT_ALIGNMENT);
        JButton addBtn   = UITheme.primaryButton("Add Employee");
        JButton clearBtn = UITheme.ghostButton("Clear");
        addBtn.addActionListener(e -> addEmployee());
        clearBtn.addActionListener(e -> clearForm());
        btns.add(addBtn); btns.add(clearBtn);
        inner.add(btns);

        JScrollPane sp = new JScrollPane(inner); sp.setBorder(null);
        wrapper.add(sp, BorderLayout.CENTER);
        return wrapper;
    }

    private JPanel buildTableSection() {
        JPanel p = new JPanel(new BorderLayout());
        p.setBackground(UITheme.BG); p.setBorder(new EmptyBorder(16,16,16,16));

        JPanel toolbar = new JPanel(new FlowLayout(FlowLayout.RIGHT,8,0));
        toolbar.setBackground(UITheme.BG); toolbar.setBorder(new EmptyBorder(0,0,12,0));
        JButton deleteBtn  = UITheme.dangerButton("Delete");
        JButton refreshBtn = UITheme.ghostButton("↻ Refresh");
        JButton payrollBtn = UITheme.primaryButton("Payroll Summary");
        deleteBtn.addActionListener(e  -> deleteSelected());
        refreshBtn.addActionListener(e -> refreshTable());
        payrollBtn.addActionListener(e -> showPayrollSummary());
        toolbar.add(payrollBtn); toolbar.add(refreshBtn); toolbar.add(deleteBtn);
        p.add(toolbar, BorderLayout.NORTH);

        tableModel = new DefaultTableModel(COLS,0){ public boolean isCellEditable(int r,int c){ return false; }};
        table = new JTable(tableModel);
        UITheme.styleTable(table);
        p.add(UITheme.scrollPane(table), BorderLayout.CENTER);
        return p;
    }

    private void addEmployee() {
        try {
            Employee e = new Employee(
                txtId.getText().trim(), txtName.getText().trim(),
                Integer.parseInt(txtAge.getText().trim()), txtGender.getText().trim(),
                txtPhone.getText().trim(), txtAddress.getText().trim(),
                txtDesig.getText().trim(), txtDept.getText().trim(),
                LocalDate.parse(txtJoinDate.getText().trim()),
                Double.parseDouble(txtSalary.getText().trim()),
                Double.parseDouble(txtAttend.getText().trim()));
            service.addEmployee(e);
            refreshTable(); clearForm();
            JOptionPane.showMessageDialog(this,"Employee added.");
        } catch(Exception ex){ JOptionPane.showMessageDialog(this,"Error: "+ex.getMessage()); }
    }

    private void deleteSelected() {
        int row = table.getSelectedRow();
        if(row<0){ JOptionPane.showMessageDialog(this,"Select an employee."); return; }
        String id = (String)tableModel.getValueAt(row,0);
        if(JOptionPane.showConfirmDialog(this,"Delete employee "+id+"?","Confirm",JOptionPane.YES_NO_OPTION)==JOptionPane.YES_OPTION){
            service.deleteEmployee(id); refreshTable();
        }
    }

    private void showPayrollSummary() {
        double total = service.getAllEmployees().stream().mapToDouble(Employee::getNetSalary).sum();
        StringBuilder sb = new StringBuilder("=== Monthly Payroll Summary ===\n\n");
        for(Employee e : service.getAllEmployees()){
            sb.append(String.format("%-20s | %-15s | Net: PKR %,.0f (%.0f%%)\n",
                e.getName(), e.getDesignation(), e.getNetSalary(), e.getAttendancePercent()));
        }
        sb.append(String.format("\n%-20s | %-15s | Net: PKR %,.0f","TOTAL","","",total));
        JTextArea ta = new JTextArea(sb.toString());
        ta.setFont(UITheme.font(Font.PLAIN,13)); ta.setEditable(false);
        JOptionPane.showMessageDialog(this, new JScrollPane(ta), "Payroll Summary", JOptionPane.INFORMATION_MESSAGE);
    }

    private void refreshTable() {
        tableModel.setRowCount(0);
        for(Employee e : service.getAllEmployees()){
            tableModel.addRow(new Object[]{
                e.getEmployeeId(), e.getName(), e.getAge(),
                e.getDesignation(), e.getDepartment(),
                String.format("%,.0f", e.getSalary()),
                String.format("%.1f%%", e.getAttendancePercent()),
                String.format("%,.0f", e.getNetSalary()),
                e.getStatus()
            });
        }
    }

    private void clearForm() {
        txtId.setText("E00"+(service.getAllEmployees().size()+1));
        txtName.setText(""); txtAge.setText(""); txtGender.setText(""); txtPhone.setText("");
        txtAddress.setText(""); txtDesig.setText(""); txtDept.setText("");
        txtSalary.setText(""); txtAttend.setText("100"); txtJoinDate.setText(LocalDate.now().toString());
    }
}
