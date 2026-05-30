package ui.appointments;

import models.*;
import services.HospitalService;
import ui.components.UITheme;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import java.time.*;
import java.time.format.*;
import java.util.List;

public class AppointmentPanel extends JPanel {
    private final HospitalService service;
    private JTable table;
    private DefaultTableModel tableModel;
    private JComboBox<String> cmbPatient, cmbDoctor;
    private JTextField txtDate, txtTime, txtReason, txtNotes;
    private static final String[] COLS = {"Apt ID","Patient","Doctor","Date","Time","Reason","Status"};
    private static final DateTimeFormatter DATE_FMT = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    private static final DateTimeFormatter TIME_FMT = DateTimeFormatter.ofPattern("HH:mm");

    public AppointmentPanel(HospitalService service) {
        this.service = service;
        setBackground(UITheme.BG);
        setLayout(new BorderLayout());
        build();
    }

    private void build() {
        add(UITheme.pageHeader("Appointment Management","Schedule and manage patient appointments"), BorderLayout.NORTH);
        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, buildForm(), buildTableSection());
        split.setDividerLocation(310); split.setDividerSize(1); split.setBorder(null);
        add(split, BorderLayout.CENTER);
        refreshCombos(); refreshTable();
    }

    private JPanel buildForm() {
        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.setBackground(UITheme.WHITE);
        wrapper.setBorder(BorderFactory.createMatteBorder(0,0,0,1,UITheme.BORDER));
        JPanel inner = new JPanel();
        inner.setLayout(new BoxLayout(inner, BoxLayout.Y_AXIS));
        inner.setBackground(UITheme.WHITE);
        inner.setBorder(new EmptyBorder(24,24,24,24));

        JLabel title = new JLabel("Schedule Appointment");
        title.setFont(UITheme.font(Font.BOLD,16)); title.setForeground(UITheme.TEXT_PRIMARY);
        title.setAlignmentX(Component.LEFT_ALIGNMENT);
        inner.add(title); inner.add(Box.createVerticalStrut(20));

        JPanel grid = new JPanel(new GridBagLayout());
        grid.setBackground(UITheme.WHITE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6,0,6,8); gbc.fill = GridBagConstraints.HORIZONTAL; gbc.weightx=1;

        cmbPatient = new JComboBox<>(); cmbDoctor = new JComboBox<>();
        txtDate    = UITheme.textField(); txtDate.setText(LocalDate.now().plusDays(1).format(DATE_FMT));
        txtTime    = UITheme.textField(); txtTime.setText("10:00");
        txtReason  = UITheme.textField();
        txtNotes   = UITheme.textField();

        UITheme.addFormRow(grid, gbc, 0, "Patient",  cmbPatient);
        UITheme.addFormRow(grid, gbc, 1, "Doctor",   cmbDoctor);
        UITheme.addFormRow(grid, gbc, 2, "Date (YYYY-MM-DD)", txtDate);
        UITheme.addFormRow(grid, gbc, 3, "Time (HH:MM)",      txtTime);
        UITheme.addFormRow(grid, gbc, 4, "Reason",   txtReason);
        UITheme.addFormRow(grid, gbc, 5, "Notes",    txtNotes);
        grid.setAlignmentX(Component.LEFT_ALIGNMENT);
        inner.add(grid); inner.add(Box.createVerticalStrut(20));

        JPanel btns = new JPanel(new FlowLayout(FlowLayout.LEFT, 8,0));
        btns.setBackground(UITheme.WHITE); btns.setAlignmentX(Component.LEFT_ALIGNMENT);
        JButton schedBtn = UITheme.primaryButton("Schedule");
        JButton compBtn  = UITheme.ghostButton("Mark Complete");
        JButton cancBtn  = UITheme.dangerButton("Cancel Apt");
        schedBtn.addActionListener(e -> schedule());
        compBtn.addActionListener(e  -> changeStatus("complete"));
        cancBtn.addActionListener(e  -> changeStatus("cancel"));
        btns.add(schedBtn); btns.add(compBtn); btns.add(cancBtn);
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
        JButton refreshBtn = UITheme.ghostButton("↻ Refresh");
        refreshBtn.addActionListener(e -> { refreshCombos(); refreshTable(); });
        toolbar.add(refreshBtn); p.add(toolbar, BorderLayout.NORTH);

        tableModel = new DefaultTableModel(COLS, 0) { public boolean isCellEditable(int r,int c){ return false; }};
        table = new JTable(tableModel);
        UITheme.styleTable(table);
        table.getColumnModel().getColumn(6).setCellRenderer(new DefaultTableCellRenderer(){
            public Component getTableCellRendererComponent(JTable t,Object v,boolean s,boolean f,int r,int c){
                super.getTableCellRendererComponent(t,v,s,f,r,c);
                if (!s) { if("Completed".equals(v)) setForeground(UITheme.SUCCESS);
                    else if("Cancelled".equals(v)) setForeground(UITheme.DANGER);
                    else setForeground(UITheme.WARNING); }
                setBorder(new EmptyBorder(0,14,0,14)); setFont(UITheme.font(Font.BOLD,12)); return this;
            }
        });
        p.add(UITheme.scrollPane(table), BorderLayout.CENTER);
        return p;
    }

    private void refreshCombos() {
        cmbPatient.removeAllItems(); cmbDoctor.removeAllItems();
        service.getAllPatients().forEach(p -> cmbPatient.addItem(p.getId()+" - "+p.getName()));
        service.getAllDoctors().forEach(d  -> cmbDoctor.addItem(d.getId()+" - "+d.getName()));
    }

    private void schedule() {
        try {
            if (cmbPatient.getItemCount()==0||cmbDoctor.getItemCount()==0) { JOptionPane.showMessageDialog(this,"No patients/doctors available."); return; }
            String[] ps = ((String)cmbPatient.getSelectedItem()).split(" - ",2);
            String[] ds = ((String)cmbDoctor.getSelectedItem()).split(" - ",2);
            LocalDate date = LocalDate.parse(txtDate.getText().trim(), DATE_FMT);
            LocalTime time = LocalTime.parse(txtTime.getText().trim(), TIME_FMT);
            Appointment apt = new Appointment(ps[0],ps[1],ds[0],ds[1],
                    LocalDateTime.of(date,time), txtReason.getText().trim(), txtNotes.getText().trim());
            service.addAppointment(apt);
            refreshTable();
            JOptionPane.showMessageDialog(this,"Appointment scheduled: "+apt.getAppointmentId());
        } catch(Exception ex) { JOptionPane.showMessageDialog(this,"Error: "+ex.getMessage()); }
    }

    private void changeStatus(String action) {
        int row = table.getSelectedRow();
        if (row<0) { JOptionPane.showMessageDialog(this,"Select an appointment."); return; }
        String id = (String)tableModel.getValueAt(row,0);
        if ("complete".equals(action)) service.completeAppointment(id);
        else                           service.cancelAppointment(id);
        refreshTable();
    }

    private void refreshTable() {
        tableModel.setRowCount(0);
        for (Appointment a : service.getAllAppointments()) {
            tableModel.addRow(new Object[]{
                a.getAppointmentId(), a.getPatientName(), a.getDoctorName(),
                a.getDateTime().format(DATE_FMT), a.getDateTime().format(TIME_FMT),
                a.getReason(), a.getStatus()
            });
        }
    }
}
