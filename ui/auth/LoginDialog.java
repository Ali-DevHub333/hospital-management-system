package ui.auth;

import services.HospitalService;
import models.User;
import ui.components.UITheme;
import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.*;

public class LoginDialog extends JDialog {
    private JTextField     txtUsername;
    private JPasswordField txtPassword;
    private JLabel         statusLabel;
    private boolean        authenticated = false;
    private String         loggedUsername;
    private HospitalService service;

    public LoginDialog(JFrame parent) {
        super(parent, "Login", true);
        service = new HospitalService();
        setUndecorated(true);
        setSize(900, 580);
        setLocationRelativeTo(parent);
        setResizable(false);

        JPanel root = new JPanel(new BorderLayout()) {
            @Override protected void paintComponent(Graphics g) {
                super.paintComponent(g);
            }
        };
        root.setBackground(UITheme.WHITE);
        // Rounded window border
        root.setBorder(BorderFactory.createLineBorder(UITheme.BORDER, 1));

        root.add(buildLeftPanel(), BorderLayout.WEST);
        root.add(buildRightPanel(), BorderLayout.CENTER);

        add(root);
    }

    private JPanel buildLeftPanel() {
        JPanel p = new JPanel(new BorderLayout()) {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                GradientPaint gp = new GradientPaint(0, 0, UITheme.NAVY,
                        0, getHeight(), new Color(0x0A1F3A));
                g2.setPaint(gp);
                g2.fillRect(0, 0, getWidth(), getHeight());

                // Decorative circles
                g2.setColor(new Color(14, 165, 160, 30));
                g2.fillOval(-60, -60, 280, 280);
                g2.setColor(new Color(14, 165, 160, 20));
                g2.fillOval(getWidth()-120, getHeight()-120, 260, 260);
                g2.dispose();
            }
        };
        p.setPreferredSize(new Dimension(360, 580));
        p.setBorder(new EmptyBorder(60, 48, 60, 48));

        JPanel inner = new JPanel();
        inner.setLayout(new BoxLayout(inner, BoxLayout.Y_AXIS));
        inner.setOpaque(false);

        // Cross / plus icon made with text
        JLabel cross = new JLabel("+");
        cross.setFont(UITheme.font(Font.BOLD, 64));
        cross.setForeground(UITheme.TEAL);
        cross.setAlignmentX(Component.LEFT_ALIGNMENT);
        inner.add(cross);

        inner.add(Box.createVerticalStrut(20));

        JLabel title = new JLabel("<html>Hospital<br>Management<br>System</html>");
        title.setFont(UITheme.font(Font.BOLD, 28));
        title.setForeground(UITheme.WHITE);
        title.setAlignmentX(Component.LEFT_ALIGNMENT);
        inner.add(title);

        inner.add(Box.createVerticalStrut(16));

        JLabel sub = new JLabel("<html><font color='#94A3B8'>Advanced patient care<br>& administration platform</font></html>");
        sub.setFont(UITheme.font(Font.PLAIN, 14));
        sub.setAlignmentX(Component.LEFT_ALIGNMENT);
        inner.add(sub);

        inner.add(Box.createVerticalGlue());

        // Demo credentials hint
        JPanel hint = new JPanel();
        hint.setLayout(new BoxLayout(hint, BoxLayout.Y_AXIS));
        hint.setOpaque(false);
        hint.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(255,255,255,30), 1),
            new EmptyBorder(14, 16, 14, 16)));
        JLabel hintTitle = new JLabel("Demo Credentials");
        hintTitle.setFont(UITheme.font(Font.BOLD, 11));
        hintTitle.setForeground(new Color(0x94A3B8));
        hint.add(hintTitle);
        hint.add(Box.createVerticalStrut(6));
        for (String line : new String[]{"admin / admin123", "doctor / doctor123", "receptionist / rec123"}) {
            JLabel l = new JLabel(line);
            l.setFont(UITheme.font(Font.PLAIN, 12));
            l.setForeground(UITheme.TEAL_LIGHT);
            hint.add(l);
        }
        inner.add(hint);
        p.add(inner, BorderLayout.CENTER);
        return p;
    }

    private JPanel buildRightPanel() {
        JPanel p = new JPanel(new GridBagLayout());
        p.setBackground(UITheme.WHITE);

        JPanel form = new JPanel();
        form.setLayout(new BoxLayout(form, BoxLayout.Y_AXIS));
        form.setBackground(UITheme.WHITE);
        form.setBorder(new EmptyBorder(0, 60, 0, 60));
        form.setPreferredSize(new Dimension(540, 480));

        // Close button top-right
        JButton closeBtn = new JButton("✕");
        closeBtn.setFont(UITheme.font(Font.PLAIN, 14));
        closeBtn.setForeground(UITheme.TEXT_MUTED);
        closeBtn.setContentAreaFilled(false);
        closeBtn.setBorderPainted(false);
        closeBtn.setFocusPainted(false);
        closeBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        closeBtn.addActionListener(e -> { authenticated = false; dispose(); System.exit(0); });

        JPanel topBar = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
        topBar.setBackground(UITheme.WHITE);
        topBar.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));
        topBar.add(closeBtn);
        form.add(topBar);
        form.add(Box.createVerticalStrut(20));

        JLabel welcome = new JLabel("Welcome back");
        welcome.setFont(UITheme.font(Font.BOLD, 28));
        welcome.setForeground(UITheme.TEXT_PRIMARY);
        welcome.setAlignmentX(Component.LEFT_ALIGNMENT);
        form.add(welcome);

        JLabel sub2 = new JLabel("Sign in to your account");
        sub2.setFont(UITheme.FONT_SUBTITLE);
        sub2.setForeground(UITheme.TEXT_SECONDARY);
        sub2.setAlignmentX(Component.LEFT_ALIGNMENT);
        form.add(sub2);

        form.add(Box.createVerticalStrut(32));

        // Username
        JLabel uLabel = new JLabel("Username");
        uLabel.setFont(UITheme.FONT_LABEL);
        uLabel.setForeground(UITheme.TEXT_SECONDARY);
        uLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        form.add(uLabel);
        form.add(Box.createVerticalStrut(6));
        txtUsername = UITheme.textField();
        txtUsername.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));
        txtUsername.setAlignmentX(Component.LEFT_ALIGNMENT);
        txtUsername.putClientProperty("JTextField.placeholderText", "Enter username");
        form.add(txtUsername);

        form.add(Box.createVerticalStrut(18));

        // Password
        JLabel pLabel = new JLabel("Password");
        pLabel.setFont(UITheme.FONT_LABEL);
        pLabel.setForeground(UITheme.TEXT_SECONDARY);
        pLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        form.add(pLabel);
        form.add(Box.createVerticalStrut(6));
        txtPassword = UITheme.passwordField();
        txtPassword.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));
        txtPassword.setAlignmentX(Component.LEFT_ALIGNMENT);
        form.add(txtPassword);

        form.add(Box.createVerticalStrut(8));

        // Status
        statusLabel = new JLabel(" ");
        statusLabel.setFont(UITheme.font(Font.PLAIN, 12));
        statusLabel.setForeground(UITheme.DANGER);
        statusLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        form.add(statusLabel);

        form.add(Box.createVerticalStrut(22));

        // Login button
        JButton loginBtn = UITheme.primaryButton("Sign In  →");
        loginBtn.setAlignmentX(Component.LEFT_ALIGNMENT);
        loginBtn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 46));
        loginBtn.addActionListener(e -> doLogin());
        form.add(loginBtn);

        txtPassword.addActionListener(e -> doLogin());
        txtUsername.addActionListener(e -> txtPassword.requestFocus());

        p.add(form);
        return p;
    }

    private void doLogin() {
        String u = txtUsername.getText().trim();
        String pw = new String(txtPassword.getPassword());
        if (u.isEmpty() || pw.isEmpty()) {
            statusLabel.setText("Please enter username and password.");
            return;
        }
        User user = service.authenticateUser(u, pw);
        if (user != null) {
            loggedUsername = user.getFullName() + " (" + user.getRole() + ")";
            authenticated = true;
            dispose();
        } else {
            statusLabel.setText("Invalid credentials. Please try again.");
            txtPassword.setText("");
        }
    }

    public boolean isAuthenticated() { return authenticated; }
    public String  getUsername()     { return loggedUsername; }
}
