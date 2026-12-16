package gui.modern;

import javax.swing.*;
import javax.swing.text.JTextComponent;
import java.awt.*;

/** Colors, fonts and flat custom-painted widgets used by the whole GUI. */
public final class Theme {

    public static final Color BG        = new Color(0xF5F6F8);
    public static final Color SURFACE   = Color.WHITE;
    public static final Color BORDER    = new Color(0xE5E7EB);
    public static final Color TEXT      = new Color(0x111827);
    public static final Color MUTED     = new Color(0x6B7280);
    public static final Color ACCENT    = new Color(0x2563EB);
    public static final Color ACCENT_BG = new Color(0xEFF6FF);
    public static final Color CARD_BG   = new Color(0xF3F4F6);

    public static final Color GREEN_BG = new Color(0xDCFCE7), GREEN_FG = new Color(0x166534);
    public static final Color RED_BG   = new Color(0xFEE2E2), RED_FG   = new Color(0x991B1B);
    public static final Color AMBER_BG = new Color(0xFEF3C7), AMBER_FG = new Color(0x92400E);
    public static final Color BLUE_BG  = new Color(0xDBEAFE), BLUE_FG  = new Color(0x1E40AF);

    public enum Kind { PRIMARY, GHOST, DANGER }

    private Theme() { }

    public static Font font(int style, float size) {
        return new Font("Segoe UI", style, 12).deriveFont(style, size);
    }

    /** Uses FlatLaf if it is on the classpath (optional), otherwise the system look and feel. */
    public static void install() {
        try {
            Class.forName("com.formdev.flatlaf.FlatLightLaf").getMethod("setup").invoke(null);
            return;
        } catch (Throwable ignored) {
            // FlatLaf not available
        }
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {
            // keep default
        }
    }

    public static class RoundedPanel extends JPanel {
        private static final long serialVersionUID = 1L;
        private final int arc;
        private final Color fill;
        private final Color line;

        public RoundedPanel(LayoutManager lm, int arc, Color fill, Color line) {
            super(lm);
            this.arc = arc;
            this.fill = fill;
            this.line = line;
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(fill);
            g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, arc, arc);
            if (line != null) {
                g2.setColor(line);
                g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, arc, arc);
            }
            g2.dispose();
            super.paintComponent(g);
        }
    }

    public static JButton button(String text, Kind kind) {
        final Color fg = kind == Kind.PRIMARY ? Color.WHITE : kind == Kind.DANGER ? RED_FG : TEXT;
        JButton b = new JButton(text) {
            private static final long serialVersionUID = 1L;

            @Override
            public void setEnabled(boolean e) {
                super.setEnabled(e);
                setForeground(e ? fg : new Color(0x9CA3AF));
            }

            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                boolean hot = getModel().isRollover();
                Color base;
                if (!isEnabled()) base = kind == Kind.PRIMARY ? new Color(0xE5E7EB) : SURFACE;
                else if (kind == Kind.PRIMARY) base = hot ? new Color(0x374151) : TEXT;
                else base = hot ? CARD_BG : SURFACE;
                g2.setColor(base);
                g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 10, 10);
                if (kind != Kind.PRIMARY) {
                    g2.setColor(kind == Kind.DANGER && isEnabled() ? new Color(0xFCA5A5) : BORDER);
                    g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 10, 10);
                }
                g2.dispose();
                super.paintComponent(g);
            }
        };
        b.setContentAreaFilled(false);
        b.setBorderPainted(false);
        b.setFocusPainted(false);
        b.setOpaque(false);
        b.setForeground(fg);
        b.setFont(font(Font.PLAIN, 13f));
        b.setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 16));
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return b;
    }

    public static void styleField(JTextComponent f) {
        f.setFont(font(Font.PLAIN, 13f));
        f.setForeground(TEXT);
        f.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER),
                BorderFactory.createEmptyBorder(7, 10, 7, 10)));
    }

    public static JTextField field(int columns) {
        JTextField f = new JTextField(columns);
        styleField(f);
        return f;
    }

    public static JPasswordField passwordField(int columns) {
        JPasswordField f = new JPasswordField(columns);
        styleField(f);
        return f;
    }
}
