package gui.modern;

import com.mycompany.car_wash_management_system.All_Employees;
import com.mycompany.car_wash_management_system.Employees;
import com.mycompany.car_wash_management_system.Services;
import com.mycompany.car_wash_management_system.Wash_Order;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/** Admin only: every figure here comes from the Reports class. */
public class ReportsPage extends Page {
    private static final long serialVersionUID = 1L;

    private final JLabel revenue = new JLabel("0");
    private final JLabel totalOrders = new JLabel("0");
    private final JLabel waiting = new JLabel("0");
    private final JLabel inProgress = new JLabel("0");
    private final JLabel completed = new JLabel("0");
    private final JLabel cancelled = new JLabel("0");
    private final JLabel dailyRevenue = new JLabel("-");
    private final JTextField dateField = Theme.field(10);

    private final DataTable perEmployee = new DataTable(new String[]{"ID", "Employee", "Orders"}, Set.of());
    private final DataTable currentServices = new DataTable(new String[]{"ID", "Service", "Price", "Duration"}, Set.of());
    private final DataTable daily = new DataTable(
            new String[]{"#", "Customer", "Service", "Employee", "Price", "Status", "Payment"},
            Set.of("Status", "Payment"));

    public ReportsPage(AppContext ctx) {
        super(ctx);
        JPanel cards = new JPanel(new GridLayout(1, 6, 12, 0));
        cards.setOpaque(false);
        cards.add(Ui.statCard("Total revenue (paid)", revenue));
        cards.add(Ui.statCard("Total orders", totalOrders));
        cards.add(Ui.statCard("Waiting", waiting));
        cards.add(Ui.statCard("In progress", inProgress));
        cards.add(Ui.statCard("Completed", completed));
        cards.add(Ui.statCard("Cancelled", cancelled));
        add(cards, BorderLayout.NORTH);

        JPanel left = new JPanel(new GridLayout(2, 1, 0, 14));
        left.setOpaque(false);
        left.add(Ui.titled("Orders per employee", perEmployee));
        left.add(Ui.titled("Current services", currentServices));

        JPanel dailyBar = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        dailyBar.setOpaque(false);
        dateField.setText(LocalDate.now().toString());
        JButton show = Theme.button("Show day", Theme.Kind.PRIMARY);
        show.addActionListener(e -> showDay());
        JLabel dayLabel = new JLabel("Date (yyyy-MM-dd)");
        dayLabel.setForeground(Theme.MUTED);
        dailyRevenue.setFont(Theme.font(Font.BOLD, 14f));
        dailyBar.add(dayLabel);
        dailyBar.add(dateField);
        dailyBar.add(show);
        dailyBar.add(new JLabel("   Revenue:"));
        dailyBar.add(dailyRevenue);
        JPanel right = new JPanel(new BorderLayout(0, 8));
        right.setOpaque(false);
        right.add(dailyBar, BorderLayout.NORTH);
        right.add(daily, BorderLayout.CENTER);

        JPanel center = new JPanel(new GridLayout(1, 2, 14, 0));
        center.setOpaque(false);
        center.add(left);
        center.add(Ui.titled("Daily report", right));
        add(center, BorderLayout.CENTER);
    }

    @Override public String title() { return "Reports"; }

    @Override public String subtitle() { return "Revenue, order statistics and daily activity"; }

    @Override
    public void refresh() {
        revenue.setText(Ui.money(ctx.reports.Calculate_Total_Revenue()));
        totalOrders.setText(String.valueOf(ctx.reports.Calculate_Total_Orders()));
        waiting.setText(String.valueOf(ctx.reports.Calculate_Orders_By_Status(Wash_Order.Wash_Status.WAITING)));
        inProgress.setText(String.valueOf(ctx.reports.Calculate_Orders_By_Status(Wash_Order.Wash_Status.IN_PROGRESS)));
        completed.setText(String.valueOf(ctx.reports.Calculate_Orders_By_Status(Wash_Order.Wash_Status.COMPLETED)));
        cancelled.setText(String.valueOf(ctx.reports.Calculate_Orders_By_Status(Wash_Order.Wash_Status.CANCELLED)));

        List<Object[]> emp = new ArrayList<>();
        for (All_Employees e : ctx.admin.Get_All_Employees()) {
            if (e instanceof Employees) {
                emp.add(new Object[]{e.getEmployee_ID(), e.getName(), ctx.reports.Orders_Per_Employee(e.getEmployee_ID())});
            }
        }
        perEmployee.setRows(emp);

        List<Object[]> srv = new ArrayList<>();
        for (Services s : ctx.reports.Get_Current_Services()) {
            srv.add(new Object[]{s.getService_ID(), s.getService_Name(), Ui.money(s.getPrice()), s.getDuration() + " min"});
        }
        currentServices.setRows(srv);
        showDay();
    }

    private void showDay() {
        LocalDate day;
        try {
            day = LocalDate.parse(Ui.text(dateField));
        } catch (DateTimeParseException ex) {
            Ui.error(this, new IllegalArgumentException("Please write the date like 2026-12-15."));
            return;
        }
        dailyRevenue.setText(Ui.money(ctx.reports.Calculate_Daily_Revenue(day)));
        List<Object[]> rows = new ArrayList<>();
        for (Wash_Order o : ctx.reports.Get_Orders_By_Date(day)) {
            rows.add(new Object[]{o.getOrder_ID(), o.getCustomer().getCustomer_Name(), o.getService().getService_Name(),
                    o.getEmployee().getName(), Ui.money(o.getOrder_Price()),
                    o.getWash_status().name(), o.getPayment_status().name()});
        }
        daily.setRows(rows);
    }
}
