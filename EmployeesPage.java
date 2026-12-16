package gui.modern;

import com.mycompany.car_wash_management_system.All_Employees;
import com.mycompany.car_wash_management_system.All_Employees.Employee_Role;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/** Admin only: add, edit and delete employees (uses the Admin class methods). */
public class EmployeesPage extends Page {
    private static final long serialVersionUID = 1L;

    private final DataTable table = new DataTable(
            new String[]{"ID", "Name", "Phone", "Role", "Username"}, Set.of("Role"));
    private final JButton add = Theme.button("+ Add employee", Theme.Kind.PRIMARY);
    private final JButton edit = Theme.button("Edit", Theme.Kind.GHOST);
    private final JButton delete = Theme.button("Delete", Theme.Kind.DANGER);

    public EmployeesPage(AppContext ctx) {
        super(ctx);
        add(toolbar(table, edit, delete, add), BorderLayout.NORTH);
        add(table, BorderLayout.CENTER);
        table.onSelection(this::updateButtons);
        add.addActionListener(e -> addEmployee());
        edit.addActionListener(e -> editEmployee());
        delete.addActionListener(e -> deleteEmployee());
        updateButtons();
    }

    @Override public String title() { return "Employees"; }

    @Override public String subtitle() { return "Team members, roles and login accounts"; }

    @Override
    public void refresh() {
        List<Object[]> rows = new ArrayList<>();
        for (All_Employees e : ctx.admin.Get_All_Employees()) {
            // The password column is intentionally never displayed.
            rows.add(new Object[]{e.getEmployee_ID(), e.getName(), e.getPhone_No(), e.getRole().name(), e.getUsername()});
        }
        table.setRows(rows);
        updateButtons();
    }

    private All_Employees selected() {
        Object[] r = table.selected();
        if (r == null) return null;
        for (All_Employees e : ctx.admin.Get_All_Employees()) {
            if (e.getEmployee_ID() == (Integer) r[0]) return e;
        }
        return null;
    }

    private void updateButtons() {
        boolean has = table.selected() != null;
        edit.setEnabled(has);
        delete.setEnabled(has);
    }

    private int nextId() {
        int max = 0;
        for (All_Employees e : ctx.admin.Get_All_Employees()) max = Math.max(max, e.getEmployee_ID());
        return max + 1;
    }

    private static void validate(String name, String phone, String username, String password, boolean passwordRequired) {
        if (name.isEmpty()) throw new IllegalArgumentException("Invalid Name..");
        if (!phone.matches("\\d{11}")) throw new IllegalArgumentException("Invalid Phone Number (11 digits)..");
        if (username.isEmpty()) throw new IllegalArgumentException("Invalid username..");
        if ((passwordRequired || !password.isEmpty()) && password.length() < 8) {
            throw new IllegalArgumentException("Password Must Be 8 Characters Or More");
        }
    }

    private void addEmployee() {
        JTextField id = Theme.field(18), name = Theme.field(18), phone = Theme.field(18), user = Theme.field(18);
        JPasswordField pass = Theme.passwordField(18);
        id.setText(String.valueOf(nextId()));
        JPanel form = Ui.form("Employee ID", id, "Name", name, "Phone (11 digits)", phone,
                "Username", user, "Password (8+ chars)", pass);
        boolean ok = Ui.formLoop(this, "Add employee", form, () -> {
            String password = new String(pass.getPassword());
            Ui.noComma(Ui.text(name), Ui.text(phone), Ui.text(user), password);
            validate(Ui.text(name), Ui.text(phone), Ui.text(user), password, true);
            int eid = Ui.parseInt(Ui.text(id), "Employee ID");
            ctx.admin.Add_Employee(Ui.text(name), Ui.text(phone), eid, Employee_Role.EMPLOYEE, Ui.text(user), password);
        });
        if (ok) { ctx.saveQuietly(this); refresh(); }
    }

    private void editEmployee() {
        All_Employees e = selected();
        if (e == null) return;
        JTextField id = Theme.field(18), name = Theme.field(18), phone = Theme.field(18), user = Theme.field(18);
        JPasswordField pass = Theme.passwordField(18);
        id.setText(String.valueOf(e.getEmployee_ID()));
        name.setText(e.getName());
        phone.setText(e.getPhone_No());
        user.setText(e.getUsername());
        JPanel form = Ui.form("Employee ID", id, "Name", name, "Phone (11 digits)", phone,
                "Username", user, "New password (leave empty to keep)", pass);
        boolean ok = Ui.formLoop(this, "Edit employee", form, () -> {
            String password = new String(pass.getPassword());
            Ui.noComma(Ui.text(name), Ui.text(phone), Ui.text(user), password);
            validate(Ui.text(name), Ui.text(phone), Ui.text(user), password, false);
            int newId = Ui.parseInt(Ui.text(id), "Employee ID");
            if (newId <= 0) throw new IllegalArgumentException("Invalid Employee ID..");
            // The role is kept as it is: changing it would turn an object of one class into another role.
            ctx.admin.Update_Employee(Ui.text(name), Ui.text(phone), e.getEmployee_ID(), newId,
                    e.getRole(), Ui.text(user), password);
        });
        if (ok) { ctx.saveQuietly(this); refresh(); }
    }

    private void deleteEmployee() {
        All_Employees e = selected();
        if (e == null) return;
        if (e.getRole() == Employee_Role.ADMIN) {
            Ui.info(this, "Admin accounts cannot be deleted from here.");
            return;
        }
        if (e.getEmployee_ID() == ctx.user.getEmployee_ID()) {
            Ui.info(this, "You cannot delete the account you are logged in with.");
            return;
        }
        if (ctx.ordersOfEmployee(e.getEmployee_ID()) > 0) {
            Ui.info(this, "This employee has orders, so he cannot be deleted "
                    + "(the data files could not be loaded again). Edit his data instead.");
            return;
        }
        if (!Ui.confirm(this, "Delete employee " + e.getName() + "?")) return;
        change(() -> ctx.admin.Delete_Employee(e.getEmployee_ID()));
    }
}
