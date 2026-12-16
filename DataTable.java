package gui.modern;

import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.util.List;
import java.util.Set;
import java.util.regex.Pattern;

/** Flat table with colored status badges, search filter and single selection. */
public class DataTable extends JScrollPane {
    private static final long serialVersionUID = 1L;

    private final transient DefaultTableModel model;
    private final JTable table;
    private final transient TableRowSorter<DefaultTableModel> sorter;

    public DataTable(String[] columns, Set<String> badgeColumns) {
        model = new DefaultTableModel(columns, 0) {
            private static final long serialVersionUID = 1L;
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        table = new JTable(model);
        sorter = new TableRowSorter<>(model);
        table.setRowSorter(sorter);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setRowHeight(38);
        table.setShowVerticalLines(false);
        table.setShowHorizontalLines(true);
        table.setGridColor(Theme.BORDER);
        table.setIntercellSpacing(new Dimension(0, 1));
        table.setFont(Theme.font(Font.PLAIN, 13f));
        table.setForeground(Theme.TEXT);
        table.setBackground(Theme.SURFACE);
        table.setSelectionBackground(Theme.ACCENT_BG);
        table.setSelectionForeground(Theme.TEXT);
        table.setFillsViewportHeight(true);

        JTableHeader header = table.getTableHeader();
        header.setReorderingAllowed(false);
        header.setPreferredSize(new Dimension(0, 36));
        header.setDefaultRenderer(new HeaderRenderer());

        DefaultTableCellRenderer text = new DefaultTableCellRenderer();
        text.setHorizontalAlignment(SwingConstants.LEFT);
        text.setBorder(BorderFactory.createEmptyBorder(0, 12, 0, 12));
        table.setDefaultRenderer(Object.class, text);
        table.setDefaultRenderer(Integer.class, text);

        for (int i = 0; i < columns.length; i++) {
            if (badgeColumns.contains(columns[i])) {
                table.getColumnModel().getColumn(i).setCellRenderer(new BadgeRenderer());
            }
        }
        setViewportView(table);
        setBorder(BorderFactory.createLineBorder(Theme.BORDER));
        getViewport().setBackground(Theme.SURFACE);
    }

    public void setRows(List<Object[]> rows) {
        model.setRowCount(0);
        for (Object[] r : rows) model.addRow(r);
    }

    /** The selected row's values (model order), or null when nothing is selected. */
    public Object[] selected() {
        int v = table.getSelectedRow();
        if (v < 0) return null;
        int m = table.convertRowIndexToModel(v);
        Object[] r = new Object[model.getColumnCount()];
        for (int i = 0; i < r.length; i++) r[i] = model.getValueAt(m, i);
        return r;
    }

    public void onSelection(Runnable r) {
        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) r.run();
        });
    }

    public void filter(String text) {
        if (text == null || text.isBlank()) sorter.setRowFilter(null);
        else sorter.setRowFilter(RowFilter.regexFilter("(?i)" + Pattern.quote(text.trim())));
    }

    private static class HeaderRenderer extends DefaultTableCellRenderer {
        private static final long serialVersionUID = 1L;
        HeaderRenderer() {
            setBorder(BorderFactory.createEmptyBorder(0, 12, 0, 12));
            setFont(Theme.font(Font.PLAIN, 12f));
            setForeground(Theme.MUTED);
            setOpaque(true);
        }
        @Override
        public Component getTableCellRendererComponent(JTable t, Object v, boolean s, boolean f, int r, int c) {
            super.getTableCellRendererComponent(t, v, false, false, r, c);
            setBackground(Theme.CARD_BG);
            setHorizontalAlignment(SwingConstants.LEFT);
            return this;
        }
    }

    private static class BadgeRenderer extends JPanel implements TableCellRenderer {
        private static final long serialVersionUID = 1L;
        private final Pill pill = new Pill();
        BadgeRenderer() {
            super(new FlowLayout(FlowLayout.LEFT, 12, 8));
            add(pill);
        }
        @Override
        public Component getTableCellRendererComponent(JTable t, Object v, boolean sel, boolean foc, int r, int c) {
            setBackground(sel ? t.getSelectionBackground() : t.getBackground());
            pill.set(v == null ? "" : v.toString());
            return this;
        }
    }

    private static class Pill extends JLabel {
        private static final long serialVersionUID = 1L;
        private Color bg = Theme.BLUE_BG;
        Pill() {
            setFont(Theme.font(Font.PLAIN, 12f));
            setBorder(BorderFactory.createEmptyBorder(2, 10, 2, 10));
            setOpaque(false);
        }
        void set(String value) {
            switch (value.toUpperCase()) {
                case "COMPLETED", "PAID" -> { bg = Theme.GREEN_BG; setForeground(Theme.GREEN_FG); }
                case "CANCELLED" -> { bg = Theme.RED_BG; setForeground(Theme.RED_FG); }
                case "UNPAID", "WAITING" -> { bg = Theme.AMBER_BG; setForeground(Theme.AMBER_FG); }
                default -> { bg = Theme.BLUE_BG; setForeground(Theme.BLUE_FG); }
            }
            String t = value.replace('_', ' ').toLowerCase();
            setText(t.isEmpty() ? t : Character.toUpperCase(t.charAt(0)) + t.substring(1));
        }
        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(bg);
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
            g2.dispose();
            super.paintComponent(g);
        }
    }
}
