package gui.modern;

import com.mycompany.car_wash_management_system.Customers;
import com.mycompany.car_wash_management_system.Services;
import com.mycompany.car_wash_management_system.Wash_Order;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class OrdersPage extends Page {
    private static final long serialVersionUID = 1L;

    private final DataTable table = new DataTable(
            new String[]{"#", "Customer", "Phone", "Plate", "Service", "Employee", "Price", "Date", "Status", "Payment"},
            Set.of("Status", "Payment"));
    private final JButton add = Theme.button("+ New order", Theme.Kind.PRIMARY);
    private final JButton start = Theme.button("Start wash", Theme.Kind.GHOST);
    private final JButton complete = Theme.button("Complete", Theme.Kind.GHOST);
    private final JButton cancel = Theme.button("Cancel order", Theme.Kind.DANGER);
    private final JButton pay = Theme.button("Mark as paid", Theme.Kind.GHOST);
    private final JButton delete = Theme.button("Delete", Theme.Kind.DANGER);

    public OrdersPage(AppContext ctx) {
        super(ctx);
        List<JComponent> buttons = new ArrayList<>();
        if (ctx.policy.canUpdateOrders()) { buttons.add(start); buttons.add(complete); buttons.add(pay); buttons.add(cancel); }
        if (ctx.policy.canDeleteOrders()) buttons.add(delete);
        if (ctx.policy.canCreateOrders()) buttons.add(add);
        add(toolbar(table, buttons.toArray(new JComponent[0])), BorderLayout.NORTH);
        add(table, BorderLayout.CENTER);

        table.onSelection(this::updateButtons);
        add.addActionListener(e -> newOrder());
        start.addActionListener(e -> update(Wash_Order.Wash_Status.IN_PROGRESS, "Start washing this car?"));
        complete.addActionListener(e -> update(Wash_Order.Wash_Status.COMPLETED, "Mark this order as completed?"));
        cancel.addActionListener(e -> update(Wash_Order.Wash_Status.CANCELLED, "Cancel this order?"));
        pay.addActionListener(e -> markPaid());
        delete.addActionListener(e -> deleteOrder());
        updateButtons();
    }

    @Override public String title() { return "Orders"; }

    @Override public String subtitle() {
        return ctx.policy.seesAllOrders() ? "All car wash orders" : "Orders you are handling";
    }

    @Override
    public void refresh() {
        List<Object[]> rows = new ArrayList<>();
        for (Wash_Order o : visibleOrders()) {
            Customers c = o.getCustomer();
            rows.add(new Object[]{o.getOrder_ID(), c.getCustomer_Name(), c.getPhone_No(), c.getCar_Plat_No(),
                    o.getService().getService_Name(), o.getEmployee().getName(), Ui.money(o.getOrder_Price()),
                    Ui.date(o.getOrder_Date()), o.getWash_status().name(), o.getPayment_status().name()});
        }
        table.setRows(rows);
        updateButtons();
    }

    private Wash_Order selected() {
        Object[] r = table.selected();
        return r == null ? null : ctx.orders.Search_Order_By_ID((Integer) r[0]);
    }

    private void updateButtons() {
        Wash_Order o = selected();
        Wash_Order.Wash_Status s = o == null ? null : o.getWash_status();
        start.setEnabled(s == Wash_Order.Wash_Status.WAITING);
        complete.setEnabled(s == Wash_Order.Wash_Status.IN_PROGRESS);
        cancel.setEnabled(s == Wash_Order.Wash_Status.WAITING || s == Wash_Order.Wash_Status.IN_PROGRESS);
        pay.setEnabled(o != null && s == Wash_Order.Wash_Status.COMPLETED
                && o.getPayment_status() == Wash_Order.Payment_Status.UNPAID);
        delete.setEnabled(o != null && o.getPayment_status() == Wash_Order.Payment_Status.UNPAID);
    }

    private void update(Wash_Order.Wash_Status next, String question) {
        Wash_Order o = selected();
        if (o == null || !Ui.confirm(this, question)) return;
        change(() -> o.Update_Wash_Status(next));
    }

    private void markPaid() {
        Wash_Order o = selected();
        if (o == null || !Ui.confirm(this, "Confirm that " + Ui.money(o.getOrder_Price()) + " was received?")) return;
        change(o::Update_Payment_Status);
    }

    private void deleteOrder() {
        Wash_Order o = selected();
        if (o == null || !Ui.confirm(this, "Delete order #" + o.getOrder_ID() + "? This cannot be undone.")) return;
        change(() -> ctx.orders.Delete_Order(o.getOrder_ID()));
    }

    private void newOrder() {
        if (ctx.services.Get_All_Services().isEmpty()) {
            Ui.info(this, "There are no services yet. Ask an admin to add services first.");
            return;
        }
        JTextField phone = Theme.field(16);
        JTextField name = Theme.field(16);
        JTextField plate = Theme.field(16);
        JTextField color = Theme.field(16);
        JComboBox<Services> service = new JComboBox<>(ctx.services.Get_All_Services().toArray(new Services[0]));
        service.setRenderer(new DefaultListCellRenderer() {
            private static final long serialVersionUID = 1L;
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean sel, boolean focus) {
                super.getListCellRendererComponent(list, value, index, sel, focus);
                if (value instanceof Services s) setText(s.getService_Name() + " - " + Ui.money(s.getPrice()));
                return this;
            }
        });
        JButton find = Theme.button("Find", Theme.Kind.GHOST);
        find.addActionListener(e -> {
            try {
                Customers c = ctx.customers.Search_Customer_By_Phone(Ui.text(phone));
                if (c == null) {
                    Ui.info(this, "New customer: fill in the details and he will be registered with the order.");
                } else {
                    name.setText(c.getCustomer_Name());
                    plate.setText(c.getCar_Plat_No());
                    color.setText(c.getColor());
                }
            } catch (RuntimeException ex) {
                Ui.error(this, ex);
            }
        });
        JPanel phoneRow = new JPanel(new BorderLayout(6, 0));
        phoneRow.add(phone, BorderLayout.CENTER);
        phoneRow.add(find, BorderLayout.EAST);

        JPanel form = Ui.form("Customer phone (11 digits)", phoneRow, "Customer name", name,
                "Car plate (3 digits)", plate, "Car color", color, "Service", service);

        boolean ok = Ui.formLoop(this, "New order", form, () -> {
            Ui.noComma(Ui.text(phone), Ui.text(name), Ui.text(plate), Ui.text(color));
            Customers c = ctx.customers.Search_Customer_By_Phone(Ui.text(phone)); // validates the phone
            if (c == null) {
                c = new Customers(Ui.text(name), Ui.text(phone), Ui.text(plate), Ui.text(color));
                ctx.customers.Add_Customer(c);
            } else {
                validateCustomer(Ui.text(name), Ui.text(phone), Ui.text(plate), Ui.text(color));
                ctx.customers.Edit_Customer(c.getCustomer_ID(), Ui.text(name), Ui.text(phone), Ui.text(plate), Ui.text(color));
                CustomerStore.syncOrders(c, ctx.orders);
            }
            Wash_Order order = new Wash_Order(c, (Services) service.getSelectedItem(), ctx.currentEmployee());
            ctx.orders.Add_Order(order);
        });
        if (ok) {
            ctx.saveQuietly(this);
            refresh();
        }
    }

    /** Checks every field first so a bad value cannot leave a customer half-updated. */
    static void validateCustomer(String name, String phone, String plate, String color) {
        if (name.isEmpty()) throw new IllegalArgumentException("Invalid Customer Name..");
        if (!phone.matches("\\d{11}")) throw new IllegalArgumentException("Invalid Phone Number (11 digits)..");
        if (!plate.matches("\\d{3}")) throw new IllegalArgumentException("Invalid Car Plate Number (3 digits)..");
        if (color.isEmpty()) throw new IllegalArgumentException("Invalid Car Color..");
    }
}
