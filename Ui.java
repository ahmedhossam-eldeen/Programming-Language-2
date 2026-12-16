package gui.modern;

import javax.swing.*;
import javax.swing.text.JTextComponent;
import java.awt.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public final class Ui {

    private static final DateTimeFormatter DT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    private Ui() { }

    @FunctionalInterface
    public interface Action { void run() throws Exception; }

    public static String date(LocalDateTime d) { return d == null ? "" : d.format(DT); }

    public static String money(double v) {
        String n = v == Math.rint(v) ? String.format(Locale.US, "%,.0f", v) : String.format(Locale.US, "%,.2f", v);
        return n + " EGP";
    }

    public static void error(Component parent, Throwable t) {
        String m = t.getMessage();
        if (m == null || m.isBlank()) m = t.getClass().getSimpleName();
        JOptionPane.showMessageDialog(parent, m, "Cannot complete the action", JOptionPane.WARNING_MESSAGE);
    }

    public static void info(Component parent, String message) {
        JOptionPane.showMessageDialog(parent, message, "Car Wash", JOptionPane.INFORMATION_MESSAGE);
    }

    public static boolean confirm(Component parent, String message) {
        return JOptionPane.showConfirmDialog(parent, message, "Please confirm",
                JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE) == JOptionPane.YES_OPTION;
    }

    public static boolean formLoop(Component parent, String title, JComponent form, Action action) {
        while (true) {
            int r = JOptionPane.showConfirmDialog(parent, form, title,
                    JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
            if (r != JOptionPane.OK_OPTION) return false;
            try {
                action.run();
                return true;
            } catch (Exception ex) {
                error(parent, ex);
            }
        }
    }

    public static JPanel form(Object... pairs) {
        JPanel p = new JPanel(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(5, 6, 5, 6);
        c.anchor = GridBagConstraints.WEST;
        for (int i = 0; i < pairs.length; i += 2) {
            c.gridy = i / 2;
            c.gridx = 0;
            c.weightx = 0;
            c.fill = GridBagConstraints.NONE;
            JLabel l = new JLabel((String) pairs[i]);
            l.setFont(Theme.font(Font.PLAIN, 13f));
            l.setForeground(Theme.MUTED);
            p.add(l, c);
            c.gridx = 1;
            c.weightx = 1;
            c.fill = GridBagConstraints.HORIZONTAL;
            p.add((JComponent) pairs[i + 1], c);
        }
        return p;
    }

    public static String text(JTextComponent f) { return f.getText().trim(); }

    public static int parseInt(String s, String label) {
        try {
            return Integer.parseInt(s.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(label + " must be a whole number.");
        }
    }

    public static double parseDouble(String s, String label) {
        try {
            return Double.parseDouble(s.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(label + " must be a number.");
        }
    }

    public static void noComma(String... values) {
        for (String v : values) {
            if (v != null && (v.contains(",") || v.contains("\n") || v.contains("\r"))) {
                throw new IllegalArgumentException(
                        "Commas and line breaks are not allowed (they would corrupt the CSV data files).");
            }
        }
    }

    public static JComponent titled(String title, JComponent body) {
        JPanel p = new JPanel(new BorderLayout(0, 8));
        p.setOpaque(false);
        JLabel l = new JLabel(title);
        l.setFont(Theme.font(Font.BOLD, 14f));
        l.setForeground(Theme.TEXT);
        p.add(l, BorderLayout.NORTH);
        p.add(body, BorderLayout.CENTER);
        return p;
    }

    public static JComponent statCard(String label, JLabel value) {
        Theme.RoundedPanel card = new Theme.RoundedPanel(new BorderLayout(0, 4), 14, Theme.SURFACE, Theme.BORDER);
        card.setBorder(BorderFactory.createEmptyBorder(14, 16, 14, 16));
        JLabel l = new JLabel(label);
        l.setFont(Theme.font(Font.PLAIN, 12f));
        l.setForeground(Theme.MUTED);
        value.setFont(Theme.font(Font.BOLD, 21f));
        value.setForeground(Theme.TEXT);
        card.add(l, BorderLayout.NORTH);
        card.add(value, BorderLayout.CENTER);
        return card;
    }
}
