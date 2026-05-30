package ui.dashboard;

import services.HospitalService;
import ui.components.UITheme;
import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.LinkedHashMap;
import java.util.Map;

public class DashboardPanel extends JPanel {
    private final HospitalService service;

    public DashboardPanel(HospitalService service) {
        this.service = service;
        setBackground(UITheme.BG);
        setLayout(new BorderLayout(0, 0));
        rebuild();
    }

    public void rebuild() {
        removeAll();
        add(UITheme.pageHeader("Dashboard",
            "Welcome back  ·  " + LocalDate.now().format(DateTimeFormatter.ofPattern("EEEE, d MMMM yyyy"))),
            BorderLayout.NORTH);

        JScrollPane sp = new JScrollPane(buildBody());
        sp.setBorder(null);
        sp.getViewport().setBackground(UITheme.BG);
        sp.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        add(sp, BorderLayout.CENTER);
        revalidate(); repaint();
    }

    private JPanel buildBody() {
        JPanel body = new JPanel();
        body.setLayout(new BoxLayout(body, BoxLayout.Y_AXIS));
        body.setBackground(UITheme.BG);
        body.setBorder(new EmptyBorder(24, 24, 24, 24));

        // ── Stat cards row ──────────────────────────────────────────────────
        JPanel stats = new JPanel(new GridLayout(1, 4, 16, 0));
        stats.setBackground(UITheme.BG);
        stats.setMaximumSize(new Dimension(Integer.MAX_VALUE, 100));
        stats.add(UITheme.statCard("Total Patients",    String.valueOf(service.getTotalPatients()),     UITheme.INFO));
        stats.add(UITheme.statCard("Total Doctors",     String.valueOf(service.getTotalDoctors()),      UITheme.TEAL));
        stats.add(UITheme.statCard("Appointments",      String.valueOf(service.getTotalAppointments()), UITheme.WARNING));
        stats.add(UITheme.statCard("Revenue",           "$" + String.format("%,.0f", service.getTotalRevenue()), UITheme.SUCCESS));
        body.add(stats);

        body.add(Box.createVerticalStrut(16));

        JPanel stats2 = new JPanel(new GridLayout(1, 4, 16, 0));
        stats2.setBackground(UITheme.BG);
        stats2.setMaximumSize(new Dimension(Integer.MAX_VALUE, 100));
        stats2.add(UITheme.statCard("Completed Apts",   String.valueOf(service.getCompletedAppointments()), UITheme.SUCCESS));
        stats2.add(UITheme.statCard("Cancelled Apts",   String.valueOf(service.getCancelledAppointments()), UITheme.DANGER));
        stats2.add(UITheme.statCard("Employees",        String.valueOf(service.getTotalEmployees()),         UITheme.INFO));
        stats2.add(UITheme.statCard("Low Stock Alerts", String.valueOf(service.getLowStockCount()),          UITheme.WARNING));
        body.add(stats2);

        body.add(Box.createVerticalStrut(24));

        // ── Two-column row: mini bar chart + recent patients ────────────────
        JPanel row2 = new JPanel(new GridLayout(1, 2, 16, 0));
        row2.setBackground(UITheme.BG);
        row2.setMaximumSize(new Dimension(Integer.MAX_VALUE, 320));
        row2.add(buildBarChart());
        row2.add(buildRecentPatients());
        body.add(row2);

        body.add(Box.createVerticalStrut(24));

        // ── Quick action cards ──────────────────────────────────────────────
        JLabel qTitle = new JLabel("QUICK ACTIONS");
        qTitle.setFont(UITheme.font(Font.BOLD, 10));
        qTitle.setForeground(UITheme.TEXT_MUTED);
        qTitle.setAlignmentX(Component.LEFT_ALIGNMENT);
        body.add(qTitle);
        body.add(Box.createVerticalStrut(10));

        JPanel qa = new JPanel(new GridLayout(1, 4, 16, 0));
        qa.setBackground(UITheme.BG);
        qa.setMaximumSize(new Dimension(Integer.MAX_VALUE, 90));
        qa.add(quickCard("New Patient",     UITheme.INFO,    "Register a new patient"));
        qa.add(quickCard("New Appointment", UITheme.TEAL,    "Schedule an appointment"));
        qa.add(quickCard("Prescription",    UITheme.WARNING, "Create prescription"));
        qa.add(quickCard("Reports",         UITheme.SUCCESS, "Generate reports"));
        body.add(qa);

        return body;
    }

    private JPanel buildBarChart() {
        JPanel card = UITheme.card(new BorderLayout(0, 12));
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(UITheme.BORDER, 1),
            new EmptyBorder(20, 20, 20, 20)));

        JLabel title = new JLabel("Appointment Overview");
        title.setFont(UITheme.font(Font.BOLD, 14));
        title.setForeground(UITheme.TEXT_PRIMARY);
        card.add(title, BorderLayout.NORTH);

        // Custom bar chart panel
        Map<String,Integer> data = new LinkedHashMap<>();
        data.put("Scheduled",  service.getTotalAppointments() - service.getCompletedAppointments() - service.getCancelledAppointments());
        data.put("Completed",  service.getCompletedAppointments());
        data.put("Cancelled",  service.getCancelledAppointments());

        Color[] colors = { UITheme.INFO, UITheme.SUCCESS, UITheme.DANGER };

        JPanel chart = new JPanel() {
            @Override protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                int w = getWidth(), h = getHeight();
                int maxVal = data.values().stream().mapToInt(Integer::intValue).max().orElse(1);
                if (maxVal == 0) maxVal = 1;
                int barW = (w - 80) / data.size() - 20;
                int i = 0;
                int x = 40;
                for (Map.Entry<String,Integer> e : data.entrySet()) {
                    int barH = (int)((double) e.getValue() / maxVal * (h - 60));
                    int y = h - 40 - barH;
                    g2.setColor(colors[i % colors.length]);
                    g2.fillRoundRect(x, y, barW, barH, 6, 6);
                    g2.setFont(UITheme.font(Font.PLAIN, 11));
                    g2.setColor(UITheme.TEXT_SECONDARY);
                    g2.drawString(e.getKey(), x, h - 20);
                    g2.setFont(UITheme.font(Font.BOLD, 12));
                    g2.setColor(UITheme.TEXT_PRIMARY);
                    g2.drawString(String.valueOf(e.getValue()), x + barW/2 - 5, y - 6);
                    x += barW + 40;
                    i++;
                }
                // baseline
                g2.setColor(UITheme.BORDER);
                g2.drawLine(20, h - 40, w - 20, h - 40);
            }
        };
        chart.setBackground(UITheme.WHITE);
        card.add(chart, BorderLayout.CENTER);
        return card;
    }

    private JPanel buildRecentPatients() {
        JPanel card = UITheme.card(new BorderLayout(0, 12));
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(UITheme.BORDER, 1),
            new EmptyBorder(20, 20, 20, 20)));

        JLabel title = new JLabel("Recent Patients");
        title.setFont(UITheme.font(Font.BOLD, 14));
        title.setForeground(UITheme.TEXT_PRIMARY);
        card.add(title, BorderLayout.NORTH);

        JPanel list = new JPanel();
        list.setLayout(new BoxLayout(list, BoxLayout.Y_AXIS));
        list.setBackground(UITheme.WHITE);

        service.getAllPatients().stream().limit(5).forEach(p -> {
            JPanel row = new JPanel(new BorderLayout(12, 0));
            row.setBackground(UITheme.WHITE);
            row.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, UITheme.BORDER));
            row.setMaximumSize(new Dimension(Integer.MAX_VALUE, 54));

            // Avatar circle
            JPanel avatar = new JPanel() {
                @Override protected void paintComponent(Graphics g) {
                    Graphics2D g2 = (Graphics2D) g.create();
                    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                    g2.setColor(UITheme.TEAL_PALE);
                    g2.fillOval(0, 0, 36, 36);
                    g2.setFont(UITheme.font(Font.BOLD, 13));
                    g2.setColor(UITheme.TEAL);
                    FontMetrics fm = g2.getFontMetrics();
                    String init = p.getInitials();
                    g2.drawString(init, (36 - fm.stringWidth(init))/2, 36/2 + fm.getAscent()/2 - 2);
                    g2.dispose();
                }
            };
            avatar.setPreferredSize(new Dimension(36, 36));
            avatar.setBackground(UITheme.WHITE);

            JPanel info = new JPanel(new GridLayout(2, 1));
            info.setBackground(UITheme.WHITE);
            JLabel name = new JLabel(p.getName());
            name.setFont(UITheme.font(Font.BOLD, 13));
            name.setForeground(UITheme.TEXT_PRIMARY);
            JLabel dis = new JLabel(p.getDisease() + "  ·  " + p.getBloodGroup());
            dis.setFont(UITheme.FONT_SMALL);
            dis.setForeground(UITheme.TEXT_SECONDARY);
            info.add(name); info.add(dis);

            JLabel status = new JLabel(p.getStatus());
            status.setFont(UITheme.font(Font.BOLD, 11));
            status.setForeground(UITheme.SUCCESS);

            row.add(avatar, BorderLayout.WEST);
            row.add(info, BorderLayout.CENTER);
            row.add(status, BorderLayout.EAST);

            JPanel rowWrap = new JPanel(new BorderLayout());
            rowWrap.setBackground(UITheme.WHITE);
            rowWrap.setBorder(new EmptyBorder(8, 0, 8, 0));
            rowWrap.add(row);
            list.add(rowWrap);
        });

        card.add(list, BorderLayout.CENTER);
        return card;
    }

    private JPanel quickCard(String title, Color color, String sub) {
        JPanel card = new JPanel(new BorderLayout(0, 6));
        card.setBackground(UITheme.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(UITheme.BORDER, 1),
            new EmptyBorder(16, 18, 16, 18)));
        card.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        card.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent e) { card.setBackground(UITheme.BG); }
            public void mouseExited(java.awt.event.MouseEvent e)  { card.setBackground(UITheme.WHITE); }
        });

        JLabel t = new JLabel(title);
        t.setFont(UITheme.font(Font.BOLD, 13));
        t.setForeground(color);
        card.add(t, BorderLayout.NORTH);

        JLabel s = new JLabel(sub);
        s.setFont(UITheme.FONT_SMALL);
        s.setForeground(UITheme.TEXT_MUTED);
        card.add(s, BorderLayout.CENTER);

        return card;
    }
}
