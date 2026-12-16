package gui.modern;

import com.mycompany.car_wash_management_system.Wash_Order;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class DashboardPage extends Page {
    private static final long serialVersionUID = 1L;

    private final JLabel total = new JLabel("0");
    private final JLabel revenue = new JLabel("0");
    private final JLabel active = new JLabel("0");
    private final JLabel unpaid = new JLabel("0");
    private final DataTable recent = new DataTable(
            new String[]{"#", "Customer", "Plate", "Service", "Price", "Status", "Payment"},
            Set.of("Status", "Payment"));

    public DashboardPage(AppContext ctx) {
        super(ctx);
        boolean all = ctx.policy.seesAllOrders();
        JPanel stats = new JPanel(new GridLayout(1, 4, 14, 0));
        stats.setOpaque(false);
        stats.add(Ui.statCard(all ? "Total orders" : "My orders", total));
        stats.add(Ui.statCard(all ? "Revenue (paid)" : "My revenue (paid)", revenue));
        stats.add(Ui.statCard("In progress / waiting", active));
        stats.add(Ui.statCard("Unpaid", unpaid));
        add(stats, BorderLayout.NORTH);
        add(Ui.titled("Recent orders", recent), BorderLayout.CENTER);
    }

    @Override public String title() { return "Dashboard"; }

    @Override public String subtitle() { return "Welcome back, " + ctx.user.getName(); }

    @Override
    public void refresh() {
        List<Wash_Order> list = visibleOrders();
        double rev = 0;
        int act = 0, unp = 0;
        for (Wash_Order o : list) {
            if (o.getPayment_status() == Wash_Order.Payment_Status.PAID) rev += o.getOrder_Price();
            Wash_Order.Wash_Status s = o.getWash_status();
            if (s == Wash_Order.Wash_Status.WAITING || s == Wash_Order.Wash_Status.IN_PROGRESS) act++;
            if (o.getPayment_status() == Wash_Order.Payment_Status.UNPAID && s != Wash_Order.Wash_Status.CANCELLED) unp++;
        }
        if (ctx.policy.seesAllOrders()) { // admins: use the Reports module
            total.setText(String.valueOf(ctx.reports.Calculate_Total_Orders()));
            revenue.setText(Ui.money(ctx.reports.Calculate_Total_Revenue()));
        } else {
            total.setText(String.valueOf(list.size()));
            revenue.setText(Ui.money(rev));
        }
        active.setText(String.valueOf(act));
        unpaid.setText(String.valueOf(unp));

        List<Object[]> rows = new ArrayList<>();
        for (Wash_Order o : list.subList(0, Math.min(8, list.size()))) {
            rows.add(new Object[]{o.getOrder_ID(), o.getCustomer().getCustomer_Name(), o.getCustomer().getCar_Plat_No(),
                    o.getService().getService_Name(), Ui.money(o.getOrder_Price()),
                    o.getWash_status().name(), o.getPayment_status().name()});
        }
        recent.setRows(rows);
    }
}
