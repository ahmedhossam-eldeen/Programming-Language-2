package gui.modern;

import com.mycompany.car_wash_management_system.Wash_Order;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.*;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/** Base class of every screen. Subclasses fill the table(s) in refresh(). */
public abstract class Page extends JPanel {
    private static final long serialVersionUID = 1L;

    protected final transient AppContext ctx;

    protected Page(AppContext ctx) {
        super(new BorderLayout(0, 14));
        this.ctx = ctx;
        setOpaque(false);
    }

    public abstract String title();

    public abstract String subtitle();

    /** Reloads the data shown by this page. */
    public abstract void refresh();

    /** Orders this user may see (admins: all, employees: only their own), newest first. */
    protected List<Wash_Order> visibleOrders() {
        List<Wash_Order> list = new ArrayList<>();
        for (Wash_Order o : ctx.orders.Get_All_Orders()) {
            if (ctx.policy.seesAllOrders() || o.getEmployee().getEmployee_ID() == ctx.user.getEmployee_ID()) {
                list.add(o);
            }
        }
        list.sort(Comparator.comparingInt(Wash_Order::getOrder_ID).reversed());
        return list;
    }

    /** Search box on the left, action buttons on the right. */
    protected JPanel toolbar(DataTable table, JComponent... buttons) {
        JPanel bar = new JPanel(new BorderLayout());
        bar.setOpaque(false);

        JTextField search = Theme.field(22);
        search.setToolTipText("Search in the table");
        search.putClientProperty("JTextField.placeholderText", "Search...");
        search.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) { table.filter(search.getText()); }
            public void removeUpdate(DocumentEvent e) { table.filter(search.getText()); }
            public void changedUpdate(DocumentEvent e) { table.filter(search.getText()); }
        });
        JPanel left = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        left.setOpaque(false);
        left.add(search);
        bar.add(left, BorderLayout.WEST);

        JPanel right = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        right.setOpaque(false);
        for (JComponent b : buttons) right.add(b);
        bar.add(right, BorderLayout.EAST);
        return bar;
    }

    /** Runs a change, saves all data files and reloads the page. Errors are shown, never thrown. */
    protected void change(Ui.Action action) {
        try {
            action.run();
        } catch (Exception ex) {
            Ui.error(this, ex);
            return;
        }
        ctx.saveQuietly(this);
        refresh();
    }
}
