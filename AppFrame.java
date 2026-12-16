package gui.modern;

import javax.swing.*;
import java.awt.*;
import java.util.LinkedHashMap;
import java.util.Map;

/** Main window: sidebar (only the sections this role may open) + the selected page. */
public class AppFrame extends JFrame {
    private static final long serialVersionUID = 1L;

    private final transient AppContext ctx;
    private final CardLayout cards = new CardLayout();
    private final JPanel content = new JPanel(cards);
    private final transient Map<String, Page> pages = new LinkedHashMap<>();
    private final transient Map<String, NavButton> nav = new LinkedHashMap<>();
    private final JLabel title = new JLabel();
    private final JLabel subtitle = new JLabel();

    public AppFrame(AppContext ctx) {
        super("Car Wash Management System");
        this.ctx = ctx;
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1200, 740);
        setMinimumSize(new Dimension(1000, 620));
        setLocationRelativeTo(null);

        pages.put("Dashboard", new DashboardPage(ctx));
        pages.put("Orders", new OrdersPage(ctx));
        pages.put("Customers", new CustomersPage(ctx));
        pages.put("Services", new ServicesPage(ctx));
        if (ctx.policy.canManageEmployees()) pages.put("Employees", new EmployeesPage(ctx));
        if (ctx.policy.canViewReports()) pages.put("Reports", new ReportsPage(ctx));

        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(Theme.BG);
        root.add(buildSidebar(), BorderLayout.WEST);
        root.add(buildMain(), BorderLayout.CENTER);
        setContentPane(root);
        show("Dashboard");
    }

    private JComponent buildSidebar() {
        JPanel side = new JPanel();
        side.setLayout(new BoxLayout(side, BoxLayout.Y_AXIS));
        side.setBackground(Theme.SURFACE);
        side.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 0, 1, Theme.BORDER),
                BorderFactory.createEmptyBorder(20, 14, 16, 14)));
        side.setPreferredSize(new Dimension(214, 0));

        JLabel brand = new JLabel("Car Wash");
        brand.setFont(Theme.font(Font.BOLD, 18f));
        brand.setForeground(Theme.TEXT);
        brand.setBorder(BorderFactory.createEmptyBorder(0, 10, 20, 0));
        brand.setAlignmentX(Component.LEFT_ALIGNMENT);
        side.add(brand);

        for (String p : pages.keySet()) {
            NavButton b = new NavButton(p);
            b.addActionListener(e -> show(p));
            nav.put(p, b);
            side.add(b);
            side.add(Box.createVerticalStrut(4));
        }
        side.add(Box.createVerticalGlue());

        JLabel who = new JLabel("<html>" + ctx.user.getName() + "<br><span style='color:#6B7280'>"
                + ctx.policy.roleName() + "</span></html>");
        who.setFont(Theme.font(Font.PLAIN, 13f));
        who.setForeground(Theme.TEXT);
        who.setBorder(BorderFactory.createEmptyBorder(0, 10, 10, 0));
        who.setAlignmentX(Component.LEFT_ALIGNMENT);
        side.add(who);

        NavButton logout = new NavButton("Log out");
        logout.addActionListener(e -> logout());
        side.add(logout);
        return side;
    }

    private JComponent buildMain() {
        JPanel main = new JPanel(new BorderLayout(0, 16));
        main.setBackground(Theme.BG);
        main.setBorder(BorderFactory.createEmptyBorder(22, 26, 22, 26));

        JPanel titles = new JPanel();
        titles.setOpaque(false);
        titles.setLayout(new BoxLayout(titles, BoxLayout.Y_AXIS));
        title.setFont(Theme.font(Font.BOLD, 22f));
        title.setForeground(Theme.TEXT);
        subtitle.setFont(Theme.font(Font.PLAIN, 13f));
        subtitle.setForeground(Theme.MUTED);
        titles.add(title);
        titles.add(subtitle);
        main.add(titles, BorderLayout.NORTH);

        content.setOpaque(false);
        for (Map.Entry<String, Page> e : pages.entrySet()) content.add(e.getValue(), e.getKey());
        main.add(content, BorderLayout.CENTER);
        return main;
    }

    private void show(String name) {
        Page page = pages.get(name);
        page.refresh();
        cards.show(content, name);
        title.setText(page.title());
        subtitle.setText(page.subtitle());
        nav.forEach((n, b) -> b.setSelectedPage(n.equals(name)));
    }

    private void logout() {
        dispose();
        new gui.Car_Wash_Management_System(ctx.admin, ctx.services, ctx.orders, ctx.files).setVisible(true);
    }

    private static class NavButton extends JButton {
        private static final long serialVersionUID = 1L;
        private boolean selected;

        NavButton(String text) {
            super(text);
            setContentAreaFilled(false);
            setBorderPainted(false);
            setFocusPainted(false);
            setHorizontalAlignment(LEFT);
            setFont(Theme.font(Font.PLAIN, 14f));
            setBorder(BorderFactory.createEmptyBorder(10, 12, 10, 12));
            setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            setAlignmentX(Component.LEFT_ALIGNMENT);
            setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));
            setForeground(Theme.MUTED);
        }

        void setSelectedPage(boolean s) {
            selected = s;
            setForeground(s ? Theme.ACCENT : Theme.MUTED);
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            if (selected) {
                g2.setColor(Theme.ACCENT_BG);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
            } else if (getModel().isRollover()) {
                g2.setColor(Theme.CARD_BG);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
            }
            g2.dispose();
            super.paintComponent(g);
        }
    }
}
