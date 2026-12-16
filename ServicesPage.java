package gui.modern;

import com.mycompany.car_wash_management_system.Services;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class ServicesPage extends Page {
    private static final long serialVersionUID = 1L;

    private final DataTable table = new DataTable(new String[]{"ID", "Service", "Price", "Duration"}, Set.of());
    private final JButton add = Theme.button("+ Add service", Theme.Kind.PRIMARY);
    private final JButton edit = Theme.button("Edit", Theme.Kind.GHOST);
    private final JButton delete = Theme.button("Delete", Theme.Kind.DANGER);

    public ServicesPage(AppContext ctx) {
        super(ctx);
        List<JComponent> buttons = new ArrayList<>();
        if (ctx.policy.canManageServices()) { buttons.add(edit); buttons.add(delete); buttons.add(add); }
        add(toolbar(table, buttons.toArray(new JComponent[0])), BorderLayout.NORTH);
        add(table, BorderLayout.CENTER);

        table.onSelection(this::updateButtons);
        add.addActionListener(e -> addService());
        edit.addActionListener(e -> editService());
        delete.addActionListener(e -> deleteService());
        updateButtons();
    }

    @Override public String title() { return "Services"; }

    @Override public String subtitle() {
        return ctx.policy.canManageServices() ? "Manage wash packages and prices" : "Available services and prices";
    }

    @Override
    public void refresh() {
        List<Object[]> rows = new ArrayList<>();
        for (Services s : ctx.services.Get_All_Services()) {
            rows.add(new Object[]{s.getService_ID(), s.getService_Name(), Ui.money(s.getPrice()), s.getDuration() + " min"});
        }
        table.setRows(rows);
        updateButtons();
    }

    private Services selected() {
        Object[] r = table.selected();
        return r == null ? null : ctx.services.Service_Search_Using_ID((Integer) r[0]);
    }

    private void updateButtons() {
        boolean has = table.selected() != null;
        edit.setEnabled(has);
        delete.setEnabled(has);
    }

    private int nextId() {
        int max = 0;
        for (Services s : ctx.services.Get_All_Services()) max = Math.max(max, s.getService_ID());
        return max + 1;
    }

    private static void validate(String name, double price, int duration) {
        if (name.isEmpty()) throw new IllegalArgumentException("Invalid Service Name!");
        if (price <= 0) throw new IllegalArgumentException("Price must be greater than zero.");
        if (duration <= 0) throw new IllegalArgumentException("Duration must be greater than zero.");
    }

    private void addService() {
        JTextField name = Theme.field(18), price = Theme.field(18), duration = Theme.field(18);
        JPanel form = Ui.form("Service name", name, "Price (EGP)", price, "Duration (minutes)", duration);
        boolean ok = Ui.formLoop(this, "Add service", form, () -> {
            Ui.noComma(Ui.text(name));
            double p = Ui.parseDouble(Ui.text(price), "Price");
            int d = Ui.parseInt(Ui.text(duration), "Duration");
            validate(Ui.text(name), p, d);
            ctx.services.Add_Services(Ui.text(name), p, d, nextId());
        });
        if (ok) { ctx.saveQuietly(this); refresh(); }
    }

    private void editService() {
        Services s = selected();
        if (s == null) return;
        JTextField name = Theme.field(18), price = Theme.field(18), duration = Theme.field(18);
        name.setText(s.getService_Name());
        price.setText(String.valueOf(s.getPrice()));
        duration.setText(String.valueOf(s.getDuration()));
        JPanel form = Ui.form("Service name", name, "Price (EGP)", price, "Duration (minutes)", duration);
        boolean ok = Ui.formLoop(this, "Edit service #" + s.getService_ID(), form, () -> {
            Ui.noComma(Ui.text(name));
            double p = Ui.parseDouble(Ui.text(price), "Price");
            int d = Ui.parseInt(Ui.text(duration), "Duration");
            validate(Ui.text(name), p, d);
            ctx.services.Edit_Services(Ui.text(name), p, d, s.getService_ID());
        });
        if (ok) { ctx.saveQuietly(this); refresh(); }
    }

    private void deleteService() {
        Services s = selected();
        if (s == null) return;
        if (ctx.ordersOfService(s.getService_ID()) > 0) {
            Ui.info(this, "This service is used by existing orders, so it cannot be deleted "
                    + "(the data files could not be loaded again). Edit it instead.");
            return;
        }
        if (!Ui.confirm(this, "Delete service \"" + s.getService_Name() + "\"?")) return;
        change(() -> ctx.services.Delete_Services(s.getService_ID()));
    }
}
