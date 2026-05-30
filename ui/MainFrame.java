package ui;

import services.HospitalService;
import ui.appointments.AppointmentPanel;
import ui.billing.BillingPanel;
import ui.components.UITheme;
import ui.dashboard.DashboardPanel;
import ui.diagnosis.DiagnosisPanel;
import ui.doctors.DoctorPanel;
import ui.hrm.HRMPanel;
import ui.medicalstore.MedicalStorePanel;
import ui.patients.PatientPanel;
import ui.prescription.PrescriptionPanel;
import ui.reports.ReportsPanel;
import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;

public class MainFrame extends JFrame {
    private final HospitalService service;
    private final String loggedUser;
    private JPanel contentPanel;
    private CardLayout cardLayout;
    private JPanel activeNavBtn = null;

    private static final String[][] NAV_ITEMS = {
        {"Dashboard",     "DASHBOARD"},
        {"Patients",      "PATIENTS"},
        {"Doctors",       "DOCTORS"},
        {"Appointments",  "APPOINTMENTS"},
        {"Diagnosis",     "DIAGNOSIS"},
        {"Prescriptions", "PRESCRIPTIONS"},
        {"Billing",       "BILLING"},
        {"Medical Store", "MEDSTORE"},
        {"HR Management", "HRM"},
        {"Reports",       "REPORTS"},
    };

    public MainFrame(HospitalService service, String loggedUser) {
        this.service    = service;
        this.loggedUser = loggedUser;
        setTitle("Hospital Management System V4");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1280, 800);
        setMinimumSize(new Dimension(1100, 700));
        setLocationRelativeTo(null);
        try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); } catch(Exception ignored){}
        buildUI();
        setVisible(true);
    }

    private void buildUI() {
        JPanel root = new JPanel(new BorderLayout());
        root.add(buildSidebar(),  BorderLayout.WEST);
        root.add(buildContent(),  BorderLayout.CENTER);
        setContentPane(root);
    }

    // ── Sidebar ────────────────────────────────────────────────────────────────
    private JPanel buildSidebar() {
        JPanel sidebar = new JPanel(new BorderLayout());
        sidebar.setBackground(UITheme.NAVY);
        sidebar.setPreferredSize(new Dimension(220, 0));

        // Logo area
        JPanel logo = new JPanel(new BorderLayout());
        logo.setBackground(new Color(0x0A1F3A));
        logo.setBorder(new EmptyBorder(20, 20, 20, 20));
        logo.setPreferredSize(new Dimension(220, 80));
        JLabel logoLbl = new JLabel("<html><b style='font-size:22px;color:#0EA5A0;'>+</b> <span style='color:white;font-size:14px;'><b>MediCare</b></span></html>");
        logo.add(logoLbl, BorderLayout.CENTER);
        sidebar.add(logo, BorderLayout.NORTH);

        // Nav items
        JPanel nav = new JPanel();
        nav.setLayout(new BoxLayout(nav, BoxLayout.Y_AXIS));
        nav.setBackground(UITheme.NAVY);
        nav.setBorder(new EmptyBorder(12, 0, 12, 0));

        for (String[] item : NAV_ITEMS) {
            JPanel btn = createNavButton(item[0], item[1]);
            nav.add(btn);
        }
        nav.add(Box.createVerticalGlue());

        JScrollPane navScroll = new JScrollPane(nav);
        navScroll.setBorder(null);
        navScroll.setBackground(UITheme.NAVY);
        navScroll.getViewport().setBackground(UITheme.NAVY);
        navScroll.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        sidebar.add(navScroll, BorderLayout.CENTER);

        // User info at bottom
        JPanel userPanel = new JPanel(new BorderLayout(10, 0));
        userPanel.setBackground(new Color(0x0A1F3A));
        userPanel.setBorder(new EmptyBorder(14, 16, 14, 16));

        JPanel avatar = new JPanel() {
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(UITheme.TEAL);
                g2.fillOval(0, 0, 36, 36);
                g2.setFont(UITheme.font(Font.BOLD, 14));
                g2.setColor(Color.WHITE);
                String init = loggedUser.substring(0, Math.min(2, loggedUser.length())).toUpperCase();
                FontMetrics fm = g2.getFontMetrics();
                g2.drawString(init, (36 - fm.stringWidth(init))/2, 36/2 + fm.getAscent()/2 - 2);
                g2.dispose();
            }
        };
        avatar.setPreferredSize(new Dimension(36, 36));
        avatar.setOpaque(false);

        JLabel uName = new JLabel("<html><b style='color:white;'>" + loggedUser.split("\\(")[0].trim() + "</b><br><small style='color:#64748B;'>Administrator</small></html>");
        uName.setFont(UITheme.font(Font.PLAIN, 12));

        userPanel.add(avatar, BorderLayout.WEST);
        userPanel.add(uName, BorderLayout.CENTER);

        JButton logoutBtn = new JButton("⏏");
        logoutBtn.setFont(UITheme.font(Font.PLAIN, 16));
        logoutBtn.setForeground(new Color(0x64748B));
        logoutBtn.setContentAreaFilled(false);
        logoutBtn.setBorderPainted(false);
        logoutBtn.setFocusPainted(false);
        logoutBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        logoutBtn.setToolTipText("Logout");
        logoutBtn.addActionListener(e -> {
            int c = JOptionPane.showConfirmDialog(this, "Logout?", "Confirm", JOptionPane.YES_NO_OPTION);
            if (c == JOptionPane.YES_OPTION) { dispose(); System.exit(0); }
        });
        userPanel.add(logoutBtn, BorderLayout.EAST);
        sidebar.add(userPanel, BorderLayout.SOUTH);

        return sidebar;
    }

    private JPanel createNavButton(String label, String card) {
        JPanel btn = new JPanel(new BorderLayout());
        btn.setBackground(UITheme.NAVY);
        btn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 44));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setBorder(new EmptyBorder(0, 0, 0, 0));

        JLabel lbl = new JLabel("  " + label);
        lbl.setFont(UITheme.FONT_NAV);
        lbl.setForeground(new Color(0x94A3B8));
        lbl.setBorder(new EmptyBorder(0, 20, 0, 0));
        btn.add(lbl, BorderLayout.CENTER);

        // Left accent bar (hidden by default)
        JPanel accent = new JPanel();
        accent.setPreferredSize(new Dimension(4, 0));
        accent.setBackground(UITheme.TEAL);
        accent.setVisible(false);
        btn.add(accent, BorderLayout.WEST);

        btn.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                setActiveNav(btn, lbl, accent);
                cardLayout.show(contentPanel, card);
            }
            public void mouseEntered(MouseEvent e) {
                if (activeNavBtn != btn) { btn.setBackground(UITheme.NAVY_LIGHT); }
            }
            public void mouseExited(MouseEvent e) {
                if (activeNavBtn != btn) { btn.setBackground(UITheme.NAVY); }
            }
        });

        // First item auto-selected
        if ("DASHBOARD".equals(card)) {
            setActiveNav(btn, lbl, accent);
        }
        return btn;
    }

    private void setActiveNav(JPanel btn, JLabel lbl, JPanel accent) {
        // Reset previous
        if (activeNavBtn != null) {
            activeNavBtn.setBackground(UITheme.NAVY);
            // Find and reset its components
            for (Component c : activeNavBtn.getComponents()) {
                if (c instanceof JLabel) { ((JLabel)c).setForeground(new Color(0x94A3B8)); ((JLabel)c).setFont(UITheme.FONT_NAV); }
                if (c instanceof JPanel) { c.setVisible(false); }
            }
        }
        activeNavBtn = btn;
        btn.setBackground(new Color(0x1E3A5F));
        lbl.setForeground(Color.WHITE);
        lbl.setFont(UITheme.FONT_NAV_BOLD);
        accent.setVisible(true);
    }

    // ── Content area ───────────────────────────────────────────────────────────
    private JPanel buildContent() {
        cardLayout  = new CardLayout();
        contentPanel = new JPanel(cardLayout);
        contentPanel.setBackground(UITheme.BG);

        contentPanel.add(new DashboardPanel(service),     "DASHBOARD");
        contentPanel.add(new PatientPanel(service),       "PATIENTS");
        contentPanel.add(new DoctorPanel(service),        "DOCTORS");
        contentPanel.add(new AppointmentPanel(service),   "APPOINTMENTS");
        contentPanel.add(new DiagnosisPanel(service),     "DIAGNOSIS");
        contentPanel.add(new PrescriptionPanel(service),  "PRESCRIPTIONS");
        contentPanel.add(new BillingPanel(service),       "BILLING");
        contentPanel.add(new MedicalStorePanel(service),  "MEDSTORE");
        contentPanel.add(new HRMPanel(service),           "HRM");
        contentPanel.add(new ReportsPanel(service),       "REPORTS");

        cardLayout.show(contentPanel, "DASHBOARD");
        return contentPanel;
    }
}
