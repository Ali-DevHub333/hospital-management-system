package ui.patients;

import models.Patient;
import services.HospitalService;
import ui.components.UITheme;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

public class PatientPanel extends JPanel {
    private final HospitalService service;
    private JTable table;
    private DefaultTableModel tableModel;
    private JTextField txtSearch;

    // Form fields
    private JTextField txtId, txtName, txtAge, txtPhone, txtAddress, txtBlood, txtDisease;
    private JComboBox<String> cmbGender, cmbStatus;
    private JLabel formTitle;
    private boolean editMode = false;
    private String editingId = null;

    private static final String[] COLS = {"ID","Name","Age","Gender","Blood","Disease","Room","Status","Bill ($)"};

    public PatientPanel(HospitalService service) {
        this.service = service;
        setBackground(UITheme.BG);
        setLayout(new BorderLayout(0, 0));
        build();
    }

    private void build() {
        add(UITheme.pageHeader("Patient Management", "Register, edit and track all patients"), BorderLayout.NORTH);

        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, buildForm(), buildTableSection());
        split.setDividerLocation(320);
        split.setDividerSize(1);
        split.setBorder(null);
        split.setBackground(UITheme.BG);
        add(split, BorderLayout.CENTER);

        refreshTable(service.getAllPatients());
    }

    // ── Left form panel ────────────────────────────────────────────────────────
    private JPanel buildForm() {
        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.setBackground(UITheme.WHITE);
        wrapper.setBorder(BorderFactory.createMatteBorder(0, 0, 0, 1, UITheme.BORDER));

        JPanel inner = new JPanel();
        inner.setLayout(new BoxLayout(inner, BoxLayout.Y_AXIS));
        inner.setBackground(UITheme.WHITE);
        inner.setBorder(new EmptyBorder(24, 24, 24, 24));

        formTitle = new JLabel("New Patient");
        formTitle.setFont(UITheme.font(Font.BOLD, 16));
        formTitle.setForeground(UITheme.TEXT_PRIMARY);
        formTitle.setAlignmentX(Component.LEFT_ALIGNMENT);
        inner.add(formTitle);
        inner.add(Box.createVerticalStrut(20));

        JPanel grid = new JPanel(new GridBagLayout());
        grid.setBackground(UITheme.WHITE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 0, 6, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1;

        txtId      = UITheme.textField(); txtId.setText("P00" + (service.getAllPatients().size()+1));
        txtName    = UITheme.textField();
        txtAge     = UITheme.textField();
        txtPhone   = UITheme.textField();
        txtAddress = UITheme.textField();
        txtBlood   = UITheme.textField();
        txtDisease = UITheme.textField();
        cmbGender  = UITheme.comboBox("Male","Female","Other");
        cmbStatus  = UITheme.comboBox("Active","Discharged");

        UITheme.addFormRow(grid, gbc, 0,  "Patient ID",    txtId);
        UITheme.addFormRow(grid, gbc, 1,  "Full Name",     txtName);
        UITheme.addFormRow(grid, gbc, 2,  "Age",           txtAge);
        UITheme.addFormRow(grid, gbc, 3,  "Gender",        cmbGender);
        UITheme.addFormRow(grid, gbc, 4,  "Phone",         txtPhone);
        UITheme.addFormRow(grid, gbc, 5,  "Address",       txtAddress);
        UITheme.addFormRow(grid, gbc, 6,  "Blood Group",   txtBlood);
        UITheme.addFormRow(grid, gbc, 7,  "Disease",       txtDisease);
        UITheme.addFormRow(grid, gbc, 8,  "Status",        cmbStatus);

        grid.setAlignmentX(Component.LEFT_ALIGNMENT);
        inner.add(grid);
        inner.add(Box.createVerticalStrut(20));

        JPanel btns = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        btns.setBackground(UITheme.WHITE);
        btns.setAlignmentX(Component.LEFT_ALIGNMENT);
        JButton saveBtn  = UITheme.primaryButton("Save Patient");
        JButton clearBtn = UITheme.ghostButton("Clear");
        saveBtn.addActionListener(e -> savePatient());
        clearBtn.addActionListener(e -> clearForm());
        btns.add(saveBtn); btns.add(clearBtn);
        inner.add(btns);

        JScrollPane sp = new JScrollPane(inner);
        sp.setBorder(null);
        wrapper.add(sp, BorderLayout.CENTER);
        return wrapper;
    }

    // ── Right table section ────────────────────────────────────────────────────
    private JPanel buildTableSection() {
        JPanel p = new JPanel(new BorderLayout(0, 0));
        p.setBackground(UITheme.BG);
        p.setBorder(new EmptyBorder(16, 16, 16, 16));

        // Search bar + buttons
        JPanel toolbar = new JPanel(new BorderLayout(12, 0));
        toolbar.setBackground(UITheme.BG);
        toolbar.setBorder(new EmptyBorder(0, 0, 12, 0));

        txtSearch = UITheme.textField();
        txtSearch.putClientProperty("JTextField.placeholderText", "Search patients...");
        txtSearch.addKeyListener(new KeyAdapter() {
            public void keyReleased(KeyEvent e) {
                String kw = txtSearch.getText().trim();
                refreshTable(kw.isEmpty() ? service.getAllPatients() : service.searchPatients(kw));
            }
        });
        toolbar.add(txtSearch, BorderLayout.CENTER);

        JPanel btnRow = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        btnRow.setBackground(UITheme.BG);
        JButton editBtn   = UITheme.ghostButton("Edit Selected");
        JButton deleteBtn = UITheme.dangerButton("Delete");
        JButton refreshBtn = UITheme.ghostButton("↻ Refresh");
        editBtn.addActionListener(e   -> editSelected());
        deleteBtn.addActionListener(e -> deleteSelected());
        refreshBtn.addActionListener(e -> refreshTable(service.getAllPatients()));
        btnRow.add(refreshBtn); btnRow.add(editBtn); btnRow.add(deleteBtn);
        toolbar.add(btnRow, BorderLayout.EAST);

        p.add(toolbar, BorderLayout.NORTH);

        // Table
        tableModel = new DefaultTableModel(COLS, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        table = new JTable(tableModel);
        UITheme.styleTable(table);

        // Color status column
        table.getColumnModel().getColumn(7).setCellRenderer(new DefaultTableCellRenderer() {
            public Component getTableCellRendererComponent(JTable t, Object v, boolean sel, boolean foc, int r, int c) {
                super.getTableCellRendererComponent(t, v, sel, foc, r, c);
                if (!sel) {
                    if ("Active".equals(v))     { setForeground(UITheme.SUCCESS); }
                    else                         { setForeground(UITheme.TEXT_MUTED); }
                }
                setBorder(new EmptyBorder(0, 14, 0, 14));
                setFont(UITheme.font(Font.BOLD, 12));
                return this;
            }
        });

        JScrollPane sp = UITheme.scrollPane(table);
        p.add(sp, BorderLayout.CENTER);
        return p;
    }

    private void refreshTable(List<Patient> list) {
        tableModel.setRowCount(0);
        for (Patient p : list) {
            tableModel.addRow(new Object[]{
                p.getId(), p.getName(), p.getAge(), p.getGender(),
                p.getBloodGroup(), p.getDisease(), p.getAssignedRoomId(),
                p.getStatus(), String.format("%.2f", p.calculateBill())
            });
        }
    }

    private void savePatient() {
        try {
            String id   = txtId.getText().trim();
            String name = txtName.getText().trim();
            if (id.isEmpty() || name.isEmpty()) { JOptionPane.showMessageDialog(this,"ID and Name are required."); return; }
            int age = Integer.parseInt(txtAge.getText().trim());

            Patient p = new Patient(id, name, age,
                (String) cmbGender.getSelectedItem(),
                txtPhone.getText().trim(), txtAddress.getText().trim(),
                txtBlood.getText().trim(), txtDisease.getText().trim());
            p.setStatus((String) cmbStatus.getSelectedItem());

            if (editMode && editingId != null) {
                service.updatePatient(editingId, p);
                JOptionPane.showMessageDialog(this, "Patient updated successfully.");
                editMode = false; editingId = null;
                formTitle.setText("New Patient");
            } else {
                service.addPatient(p);
                JOptionPane.showMessageDialog(this, "Patient added successfully.");
            }
            clearForm();
            refreshTable(service.getAllPatients());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Age must be a valid number.");
        }
    }

    private void editSelected() {
        int row = table.getSelectedRow();
        if (row < 0) { JOptionPane.showMessageDialog(this, "Please select a patient."); return; }
        String id = (String) tableModel.getValueAt(row, 0);
        Patient p = service.findPatientById(id);
        if (p == null) return;
        txtId.setText(p.getId()); txtId.setEditable(false);
        txtName.setText(p.getName()); txtAge.setText(String.valueOf(p.getAge()));
        cmbGender.setSelectedItem(p.getGender()); txtPhone.setText(p.getPhone());
        txtAddress.setText(p.getAddress()); txtBlood.setText(p.getBloodGroup());
        txtDisease.setText(p.getDisease()); cmbStatus.setSelectedItem(p.getStatus());
        editMode = true; editingId = id;
        formTitle.setText("Edit Patient");
    }

    private void deleteSelected() {
        int row = table.getSelectedRow();
        if (row < 0) { JOptionPane.showMessageDialog(this, "Please select a patient to delete."); return; }
        String id = (String) tableModel.getValueAt(row, 0);
        int confirm = JOptionPane.showConfirmDialog(this, "Delete patient " + id + "?", "Confirm", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            service.deletePatient(id);
            refreshTable(service.getAllPatients());
        }
    }

    private void clearForm() {
        txtId.setEditable(true);
        txtId.setText("P00" + (service.getAllPatients().size()+1));
        txtName.setText(""); txtAge.setText(""); txtPhone.setText("");
        txtAddress.setText(""); txtBlood.setText(""); txtDisease.setText("");
        cmbGender.setSelectedIndex(0); cmbStatus.setSelectedIndex(0);
        editMode = false; editingId = null; formTitle.setText("New Patient");
    }
}
