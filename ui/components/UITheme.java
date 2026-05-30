package ui.components;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.*;

/**
 * Centralized design system – all colors, fonts, and component factories live here.
 * Inspired by modern medical-app aesthetics: deep navy + teal accents + clean white surfaces.
 */
public class UITheme {

    // ── Color palette ──────────────────────────────────────────────────────────
    public static final Color NAVY        = new Color(0x0F2847);
    public static final Color NAVY_LIGHT  = new Color(0x1A3A5C);
    public static final Color TEAL        = new Color(0x0EA5A0);
    public static final Color TEAL_LIGHT  = new Color(0x14B8B3);
    public static final Color TEAL_PALE   = new Color(0xE0F7F7);
    public static final Color WHITE       = Color.WHITE;
    public static final Color BG          = new Color(0xF1F5F9);
    public static final Color SIDEBAR_BG  = NAVY;
    public static final Color CARD_BG     = Color.WHITE;
    public static final Color BORDER      = new Color(0xE2E8F0);

    public static final Color SUCCESS     = new Color(0x22C55E);
    public static final Color SUCCESS_BG  = new Color(0xDCFCE7);
    public static final Color WARNING     = new Color(0xF59E0B);
    public static final Color WARNING_BG  = new Color(0xFEF3C7);
    public static final Color DANGER      = new Color(0xEF4444);
    public static final Color DANGER_BG   = new Color(0xFEE2E2);
    public static final Color INFO        = new Color(0x3B82F6);
    public static final Color INFO_BG     = new Color(0xEFF6FF);

    public static final Color TEXT_PRIMARY   = new Color(0x0F172A);
    public static final Color TEXT_SECONDARY = new Color(0x64748B);
    public static final Color TEXT_MUTED     = new Color(0x94A3B8);
    public static final Color TEXT_ON_DARK   = new Color(0xE2E8F0);

    // ── Fonts ──────────────────────────────────────────────────────────────────
    public static Font font(int style, float size) {
        return new Font("Segoe UI", style, (int) size);
    }
    public static final Font FONT_TITLE    = font(Font.BOLD,  22);
    public static final Font FONT_SUBTITLE = font(Font.PLAIN, 13);
    public static final Font FONT_LABEL    = font(Font.BOLD,  13);
    public static final Font FONT_VALUE    = font(Font.BOLD,  26);
    public static final Font FONT_BODY     = font(Font.PLAIN, 13);
    public static final Font FONT_SMALL    = font(Font.PLAIN, 11);
    public static final Font FONT_NAV      = font(Font.PLAIN, 13);
    public static final Font FONT_NAV_BOLD = font(Font.BOLD,  13);
    public static final Font FONT_TABLE_HEADER = font(Font.BOLD, 12);

    // ── Reusable border ────────────────────────────────────────────────────────
    public static Border cardBorder() {
        return BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER, 1),
            new EmptyBorder(0, 0, 0, 0));
    }
    public static Border padding(int v, int h) { return new EmptyBorder(v, h, v, h); }
    public static Border padding(int t, int r, int b, int l) { return new EmptyBorder(t,l,b,r); }

    // ── Card panel ─────────────────────────────────────────────────────────────
    public static JPanel card(LayoutManager lm) {
        JPanel p = new JPanel(lm);
        p.setBackground(CARD_BG);
        p.setBorder(cardBorder());
        return p;
    }

    // ── Section header ─────────────────────────────────────────────────────────
    public static JPanel pageHeader(String title, String subtitle) {
        JPanel p = new JPanel(new BorderLayout(0, 4));
        p.setBackground(CARD_BG);
        p.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0, 0, 1, 0, BORDER),
            new EmptyBorder(18, 24, 18, 24)));

        JLabel lbl = new JLabel(title);
        lbl.setFont(FONT_TITLE);
        lbl.setForeground(TEXT_PRIMARY);
        p.add(lbl, BorderLayout.WEST);

        if (subtitle != null && !subtitle.isEmpty()) {
            JLabel sub = new JLabel(subtitle);
            sub.setFont(FONT_SUBTITLE);
            sub.setForeground(TEXT_SECONDARY);
            p.add(sub, BorderLayout.SOUTH);
        }
        return p;
    }

    // ── Stat card ──────────────────────────────────────────────────────────────
    public static JPanel statCard(String label, String value, Color accent) {
        JPanel card = new JPanel(new BorderLayout(0, 8));
        card.setBackground(CARD_BG);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0, 4, 0, 0, accent),
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER, 1),
                new EmptyBorder(16, 20, 16, 20))));

        JLabel valLbl = new JLabel(value);
        valLbl.setFont(FONT_VALUE);
        valLbl.setForeground(accent);
        card.add(valLbl, BorderLayout.CENTER);

        JLabel lblLbl = new JLabel(label.toUpperCase());
        lblLbl.setFont(font(Font.BOLD, 10));
        lblLbl.setForeground(TEXT_MUTED);
        card.add(lblLbl, BorderLayout.SOUTH);

        return card;
    }

    // ── Primary button ─────────────────────────────────────────────────────────
    public static JButton primaryButton(String text) {
        JButton btn = new JButton(text) {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getModel().isPressed() ? TEAL_LIGHT : (getModel().isRollover() ? TEAL_LIGHT : TEAL));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 8, 8);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        btn.setFont(font(Font.BOLD, 13));
        btn.setForeground(WHITE);
        btn.setContentAreaFilled(false);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setBorder(new EmptyBorder(9, 22, 9, 22));
        btn.setOpaque(false);
        return btn;
    }

    // ── Danger button ──────────────────────────────────────────────────────────
    public static JButton dangerButton(String text) {
        JButton btn = new JButton(text) {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getModel().isPressed() ? new Color(0xDC2626) : (getModel().isRollover() ? new Color(0xDC2626) : DANGER));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 8, 8);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        btn.setFont(font(Font.BOLD, 13));
        btn.setForeground(WHITE);
        btn.setContentAreaFilled(false);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setBorder(new EmptyBorder(9, 22, 9, 22));
        btn.setOpaque(false);
        return btn;
    }

    // ── Ghost button ───────────────────────────────────────────────────────────
    public static JButton ghostButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(font(Font.PLAIN, 13));
        btn.setForeground(TEXT_SECONDARY);
        btn.setContentAreaFilled(false);
        btn.setBorderPainted(true);
        btn.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER, 1),
            new EmptyBorder(8, 18, 8, 18)));
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e)  { btn.setBackground(BG); btn.setOpaque(true); }
            public void mouseExited(MouseEvent e)   { btn.setOpaque(false); }
        });
        return btn;
    }

    // ── Styled text field ──────────────────────────────────────────────────────
    public static JTextField textField() {
        JTextField f = new JTextField();
        styleInput(f);
        return f;
    }

    public static JComboBox<String> comboBox(String... items) {
        JComboBox<String> c = new JComboBox<>(items);
        c.setFont(FONT_BODY);
        c.setBackground(WHITE);
        c.setForeground(TEXT_PRIMARY);
        c.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER, 1),
            new EmptyBorder(4, 6, 4, 6)));
        c.setPreferredSize(new Dimension(c.getPreferredSize().width, 36));
        return c;
    }

    public static JPasswordField passwordField() {
        JPasswordField f = new JPasswordField();
        styleInput(f);
        return f;
    }

    private static void styleInput(JTextField f) {
        f.setFont(FONT_BODY);
        f.setForeground(TEXT_PRIMARY);
        f.setBackground(WHITE);
        f.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER, 1),
            new EmptyBorder(8, 12, 8, 12)));
        f.setPreferredSize(new Dimension(f.getPreferredSize().width, 36));
        f.addFocusListener(new FocusAdapter() {
            public void focusGained(FocusEvent e) {
                f.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(TEAL, 1),
                    new EmptyBorder(8, 12, 8, 12)));
            }
            public void focusLost(FocusEvent e) {
                f.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(BORDER, 1),
                    new EmptyBorder(8, 12, 8, 12)));
            }
        });
    }

    // ── Form field row (label + input) ─────────────────────────────────────────
    public static void addFormRow(JPanel panel, GridBagConstraints gbc, int row,
                                   String labelText, JComponent input) {
        gbc.gridx = 0; gbc.gridy = row; gbc.weightx = 0;
        gbc.anchor = GridBagConstraints.WEST;
        JLabel lbl = new JLabel(labelText);
        lbl.setFont(FONT_LABEL);
        lbl.setForeground(TEXT_SECONDARY);
        lbl.setBorder(new EmptyBorder(0,0,0,12));
        panel.add(lbl, gbc);

        gbc.gridx = 1; gbc.weightx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        panel.add(input, gbc);
    }

    // ── Beautiful JTable styling ────────────────────────────────────────────────
    public static void styleTable(JTable table) {
        table.setFont(FONT_BODY);
        table.setRowHeight(40);
        table.setShowGrid(false);
        table.setIntercellSpacing(new Dimension(0, 0));
        table.setBackground(WHITE);
        table.setForeground(TEXT_PRIMARY);
        table.setSelectionBackground(TEAL_PALE);
        table.setSelectionForeground(TEXT_PRIMARY);
        table.setFillsViewportHeight(true);
        table.setGridColor(BORDER);
        table.getTableHeader().setReorderingAllowed(false);

        JTableHeader header = table.getTableHeader();
        header.setFont(FONT_TABLE_HEADER);
        header.setBackground(new Color(0xF8FAFC));
        header.setForeground(TEXT_SECONDARY);
        header.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, BORDER));
        header.setPreferredSize(new Dimension(header.getWidth(), 44));

        // Alternating row colors via custom renderer
        table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable t, Object value,
                    boolean selected, boolean focused, int row, int col) {
                super.getTableCellRendererComponent(t, value, selected, focused, row, col);
                if (!selected) {
                    setBackground(row % 2 == 0 ? WHITE : new Color(0xFAFBFC));
                    setForeground(TEXT_PRIMARY);
                }
                setBorder(new EmptyBorder(0, 14, 0, 14));
                setFont(FONT_BODY);
                return this;
            }
        });
    }

    // ── Scrollpane styling ─────────────────────────────────────────────────────
    public static JScrollPane scrollPane(Component view) {
        JScrollPane sp = new JScrollPane(view);
        sp.setBorder(BorderFactory.createLineBorder(BORDER, 1));
        sp.getViewport().setBackground(WHITE);
        sp.setBackground(WHITE);
        return sp;
    }

    // ── Status badge ───────────────────────────────────────────────────────────
    public static JLabel badge(String text, Color fg, Color bg) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(font(Font.BOLD, 11));
        lbl.setForeground(fg);
        lbl.setBackground(bg);
        lbl.setOpaque(true);
        lbl.setBorder(new EmptyBorder(3, 10, 3, 10));
        return lbl;
    }

    // ── Section divider label ──────────────────────────────────────────────────
    public static JLabel sectionLabel(String text) {
        JLabel lbl = new JLabel(text.toUpperCase());
        lbl.setFont(font(Font.BOLD, 10));
        lbl.setForeground(TEXT_MUTED);
        lbl.setBorder(new EmptyBorder(16, 0, 6, 0));
        return lbl;
    }
}
