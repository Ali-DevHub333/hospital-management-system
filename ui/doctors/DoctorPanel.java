package ui.doctors;

import models.*;
import services.HospitalService;
import ui.components.UITheme;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;

public class DoctorPanel extends JPanel {
    private final HospitalService service;
    private JTable table;
    private DefaultTableModel tableModel;

    private JTextField txtId, txtName, txtAge, txtPhone, txtAddress,
                        txtSpec, txtDept, txtFee, txtExtra;
    private JComboBox<String> cmbGender, cmbType, cmbAvail;
    private JLabel lblExtra;
    private static final String[] COLS = {"ID","Name","Type","Specialization","Department","Fee ($)","Availability"};

    public DoctorPanel(HospitalService service) {
        this.service = service;
        setBackground(UITheme.BG);
        setLayout(new BorderLayout());
        build();
    }

    private void build() {
        add(UITheme.pageHeader("Doctor Management", "Manage doctors and their specializations"), BorderLayout.NORTH);

        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, buildForm(), buildTableSection());
        split.setDividerLocation(330);
        split.setDividerSize(1);
        split.setBorder(null);
        add(split, BorderLayout.CENTER);
        refreshTable();
    }

    private JPanel buildForm() {
        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.setBackground(UITheme.WHITE);
        wrapper.setBorder(BorderFactory.createMatteBorder(0, 0, 0, 1, UITheme.BORDER));

        JPanel inner = new JPanel();
        inner.setLayout(new BoxLayout(inner, BoxLayout.Y_AXIS));
        inner.setBackground(UITheme.WHITE);
        inner.setBorder(new EmptyBorder(24, 24, 24, 24));

        JLabel title = new JLabel("Add Doctor");
        title.setFont(UITheme.font(Font.BOLD, 16));
        title.setForeground(UITheme.TEXT_PRIMARY);
        title.setAlignmentX(Component.LEFT_ALIGNMENT);
        inner.add(title);
        inner.add(Box.createVerticalStrut(20));

        JPanel grid = new JPanel(new GridBagLayout());
        grid.setBackground(UITheme.WHITE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 0, 6, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1;

        txtId      = UITheme.textField(); txtId.setText("D00"+(service.getAllDoctors().size()+1));
        txtName    = UITheme.textField();
        txtAge     = UITheme.textField();
        cmbGender  = UITheme.comboBox("Male","Female","Other");
        txtPhone   = UITheme.textField();
        txtAddress = UITheme.textField();
        txtSpec    = UITheme.textField();
        txtDept    = UITheme.textField();
        txtFee     = UITheme.textField();
        cmbType    = UITheme.comboBox("General","Surgeon","Specialist");
        cmbAvail   = UITheme.comboBox("Available","Busy","On Leave");
        lblExtra   = new JLabel("Surgical Specialty");
        lblExtra.setFont(UITheme.FONT_LABEL);
        lblExtra.setForeground(UITheme.TEXT_SECONDARY);
        txtExtra   = UITheme.textField();

        UITheme.addFormRow(grid, gbc, 0,  "Doctor ID",         txtId);
        UITheme.addFormRow(grid, gbc, 1,  "Full Name",         txtName);
        UITheme.addFormRow(grid, gbc, 2,  "Age",               txtAge);
        UITheme.addFormRow(grid, gbc, 3,  "Gender",            cmbGender);
        UITheme.addFormRow(grid, gbc, 4,  "Phone",             txtPhone);
        UITheme.addFormRow(grid, gbc, 5,  "Address",           txtAddress);
        UITheme.addFormRow(grid, gbc, 6,  "Specialization",    txtSpec);
        UITheme.addFormRow(grid, gbc, 7,  "Department",        txtDept);
        UITheme.addFormRow(grid, gbc, 8,  "Consultation Fee",  txtFee);
        UITheme.addFormRow(grid, gbc, 9,  "Type",              cmbType);
        UITheme.addFormRow(grid, gbc, 10, "Availability",      cmbAvail);
        UITheme.addFormRow(grid, gbc, 11, "Extra Field",       txtExtra);

        cmbType.addActionListener(e -> {
            String t = (String)cmbType.getSelectedItem();
            if ("Surgeon".equals(t))      lblExtra.setText("Surgical Specialty");
            else if ("Specialist".equals(t)) lblExtra.setText("Sub-Specialty");
            else                           { lblExtra.setText("(not needed)"); txtExtra.setText(""); }
        });

        grid.setAlignmentX(Component.LEFT_ALIGNMENT);
        inner.add(grid);
        inner.add(Box.createVerticalStrut(20));

        JPanel btns = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        btns.setBackground(UITheme.WHITE);
        btns.setAlignmentX(Component.LEFT_ALIGNMENT);
        JButton saveBtn  = UITheme.primaryButton("Add Doctor");
        JButton clearBtn = UITheme.ghostButton("Clear");
        saveBtn.addActionListener(e -> addDoctor());
        clearBtn.addActionListener(e -> clearForm());
        btns.add(saveBtn); btns.add(clearBtn);
        inner.add(btns);

        JScrollPane sp = new JScrollPane(inner);
        sp.setBorder(null);
        wrapper.add(sp, BorderLayout.CENTER);
        return wrapper;
    }

    private JPanel buildTableSection() {
        JPanel p = new JPanel(new BorderLayout());
        p.setBackground(UITheme.BG);
        p.setBorder(new EmptyBorder(16, 16, 16, 16));

        JPanel toolbar = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        toolbar.setBackground(UITheme.BG);
        toolbar.setBorder(new EmptyBorder(0, 0, 12, 0));
        JButton deleteBtn  = UITheme.dangerButton("Delete");
        JButton refreshBtn = UITheme.ghostButton("↻ Refresh");
        deleteBtn.addActionListener(e -> deleteSelected());
        refreshBtn.addActionListener(e -> refreshTable());
        toolbar.add(refreshBtn); toolbar.add(deleteBtn);
        p.add(toolbar, BorderLayout.NORTH);

        tableModel = new DefaultTableModel(COLS, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        table = new JTable(tableModel);
        UITheme.styleTable(table);

        // Color avail column
        table.getColumnModel().getColumn(6).setCellRenderer(new DefaultTableCellRenderer() {
            public Component getTableCellRendererComponent(JTable t, Object v, boolean sel, boolean foc, int r, int c) {
                super.getTableCellRendererComponent(t, v, sel, foc, r, c);
                if (!sel) {
                    if ("Available".equals(v)) setForeground(UITheme.SUCCESS);
                    else if ("Busy".equals(v)) setForeground(UITheme.WARNING);
                    else                       setForeground(UITheme.DANGER);
                }
                setBorder(new EmptyBorder(0,14,0,14));
                setFont(UITheme.font(Font.BOLD, 12));
                return this;
            }
        });

        p.add(UITheme.scrollPane(table), BorderLayout.CENTER);
        return p;
    }

    private void addDoctor() {
        try {
            String id   = txtId.getText().trim();
            String name = txtName.getText().trim();
            if (id.isEmpty()||name.isEmpty()) { JOptionPane.showMessageDialog(this,"ID and Name required."); return; }
            int age = Integer.parseInt(txtAge.getText().trim());
            double fee = Double.parseDouble(txtFee.getText().trim());
            String type = (String)cmbType.getSelectedItem();

            Doctor d;
            if ("Surgeon".equals(type)) {
                d = new Surgeon(id,name,age,(String)cmbGender.getSelectedItem(),
                    txtPhone.getText(),txtAddress.getText(),txtSpec.getText(),txtDept.getText(),fee,txtExtra.getText());
            } else if ("Specialist".equals(type)) {
                d = new Specialist(id,name,age,(String)cmbGender.getSelectedItem(),
                    txtPhone.getText(),txtAddress.getText(),txtSpec.getText(),txtDept.getText(),fee,txtExtra.getText());
            } else {
                d = new GeneralDoctor(id,name,age,(String)cmbGender.getSelectedItem(),
                    txtPhone.getText(),txtAddress.getText(),txtSpec.getText(),txtDept.getText(),fee);
            }
            d.setAvailability((String)cmbAvail.getSelectedItem());
            service.addDoctor(d);
            refreshTable();
            clearForm();
            JOptionPane.showMessageDialog(this,"Doctor added successfully.");
        } catch (NumberFormatException ex) { JOptionPane.showMessageDialog(this,"Age and Fee must be numbers."); }
    }

    private void deleteSelected() {
        int row = table.getSelectedRow();
        if (row<0) { JOptionPane.showMessageDialog(this,"Select a doctor first."); return; }
        String id = (String)tableModel.getValueAt(row,0);
        if (JOptionPane.showConfirmDialog(this,"Delete doctor "+id+"?","Confirm",JOptionPane.YES_NO_OPTION)==JOptionPane.YES_OPTION) {
            service.deleteDoctor(id);
            refreshTable();
        }
    }

    private void refreshTable() {
        tableModel.setRowCount(0);
        for (Doctor d : service.getAllDoctors()) {
            tableModel.addRow(new Object[]{
                d.getId(),d.getName(),d.getDoctorType(),
                d.getSpecialization(),d.getDepartment(),
                String.format("%.0f",d.getConsultationFee()),d.getAvailability()
            });
        }
    }

    private void clearForm() {
        txtId.setText("D00"+(service.getAllDoctors().size()+1));
        txtName.setText(""); txtAge.setText(""); txtPhone.setText("");
        txtAddress.setText(""); txtSpec.setText(""); txtDept.setText(""); txtFee.setText(""); txtExtra.setText("");
        cmbGender.setSelectedIndex(0); cmbType.setSelectedIndex(0); cmbAvail.setSelectedIndex(0);
    }
}
