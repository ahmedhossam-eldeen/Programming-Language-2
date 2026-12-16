package gui.modern;

import com.mycompany.car_wash_management_system.Customers;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class CustomersPage extends Page {
    private static final long serialVersionUID = 1L;

    private final DataTable table = new DataTable(
            new String[]{"ID", "Name", "Phone", "Plate", "Color", "Orders"}, Set.of());
    private final JButton add = Theme.button("+ Add customer", Theme.Kind.PRIMARY);
    private final JButton edit = Theme.button("Edit", Theme.Kind.GHOST);
    private final JButton delete = Theme.button("Delete", Theme.Kind.DANGER);

    public CustomersPage(AppContext ctx) {
        super(ctx);
        List<JComponent> buttons = new ArrayList<>();
        if (ctx.policy.canEditCustomers()) { buttons.add(edit); }
        if (ctx.policy.canDeleteCustomers()) buttons.add(delete);
        if (ctx.policy.canEditCustomers()) buttons.add(add);
        add(toolbar(table, buttons.toArray(new JComponent[0])), BorderLayout.NORTH);
        add(table, BorderLayout.CENTER);

        table.onSelection(this::updateButtons);
        add.addActionListener(e -> addCustomer());
        edit.addActionListener(e -> editCustomer());
        delete.addActionListener(e -> deleteCustomer());
        updateButtons();
    }

    @Override public String title() { return "Customers"; }

    @Override public String subtitle() { return "Registered customers and their cars"; }

    @Override
    public void refresh() {
        List<Object[]> rows = new ArrayList<>();
        for (Customers c : ctx.customers.Get_All_Customers()) {
            rows.add(new Object[]{c.getCustomer_ID(), c.getCustomer_Name(), c.getPhone_No(), c.getCar_Plat_No(),
                    c.getColor(), ctx.ordersOfCustomer(c.getCustomer_ID())});
        }
        rows.sort((a, b) -> Integer.compare((Integer) b[0], (Integer) a[0]));
        table.setRows(rows);
        updateButtons();
    }

    private Customers selected() {
        Object[] r = table.selected();
        return r == null ? null : ctx.customers.Search_Customer_By_ID((Integer) r[0]);
    }

    private void updateButtons() {
        boolean has = table.selected() != null;
        edit.setEnabled(has);
        delete.setEnabled(has);
    }

    private void addCustomer() {
        JTextField name = Theme.field(18), phone = Theme.field(18), plate = Theme.field(18), color = Theme.field(18);
        JPanel form = Ui.form("Name", name, "Phone (11 digits)", phone, "Car plate (3 digits)", plate, "Car color", color);
        boolean ok = Ui.formLoop(this, "Add customer", form, () -> {
            Ui.noComma(Ui.text(name), Ui.text(phone), Ui.text(plate), Ui.text(color));
            OrdersPage.validateCustomer(Ui.text(name), Ui.text(phone), Ui.text(plate), Ui.text(color));
            ctx.customers.Add_Customer(new Customers(Ui.text(name), Ui.text(phone), Ui.text(plate), Ui.text(color)));
        });
        if (ok) { ctx.saveQuietly(this); refresh(); }
    }

    private void editCustomer() {
        Customers c = selected();
        if (c == null) return;
        JTextField name = Theme.field(18), phone = Theme.field(18), plate = Theme.field(18), color = Theme.field(18);
        name.setText(c.getCustomer_Name());
        phone.setText(c.getPhone_No());
        plate.setText(c.getCar_Plat_No());
        color.setText(c.getColor());
        JPanel form = Ui.form("Name", name, "Phone (11 digits)", phone, "Car plate (3 digits)", plate, "Car color", color);
        boolean ok = Ui.formLoop(this, "Edit customer #" + c.getCustomer_ID(), form, () -> {
            Ui.noComma(Ui.text(name), Ui.text(phone), Ui.text(plate), Ui.text(color));
            OrdersPage.validateCustomer(Ui.text(name), Ui.text(phone), Ui.text(plate), Ui.text(color));
            ctx.customers.Edit_Customer(c.getCustomer_ID(), Ui.text(name), Ui.text(phone), Ui.text(plate), Ui.text(color));
            CustomerStore.syncOrders(c, ctx.orders);
        });
        if (ok) { ctx.saveQuietly(this); refresh(); }
    }

    private void deleteCustomer() {
        Customers c = selected();
        if (c == null) return;
        if (ctx.ordersOfCustomer(c.getCustomer_ID()) > 0) {
            Ui.info(this, "This customer has orders, so he cannot be deleted (order history must stay complete).");
            return;
        }
        if (!Ui.confirm(this, "Delete customer " + c.getCustomer_Name() + "?")) return;
        change(() -> ctx.customers.Delete_Customer(c.getCustomer_ID()));
    }
}
