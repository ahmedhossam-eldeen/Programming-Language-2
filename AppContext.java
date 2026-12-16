package gui.modern;

import com.mycompany.car_wash_management_system.*;

import java.awt.Component;
import java.io.IOException;

/** Everything the screens need: the core managers, the logged-in user and his permissions. */
public final class AppContext {

    public final Admin admin;
    public final Services_Management services;
    public final Wash_Order_Management orders;
    public final Files_Management files;
    public final Customers_Management customers = new Customers_Management();
    public final Reports reports;
    public final All_Employees user;
    public final AccessPolicy policy;

    public AppContext(Admin admin, Services_Management services, Wash_Order_Management orders,
                      Files_Management files, All_Employees user) {
        this.admin = admin;
        this.services = services;
        this.orders = orders;
        this.files = files;
        this.user = user;
        this.reports = new Reports(orders, services);
        this.policy = AccessPolicy.forRole(user.getRole());
        CustomerStore.load(customers, orders);
    }

    /** The logged-in user as an Employees object (needed to create orders), or null for admins. */
    public Employees currentEmployee() {
        return user instanceof Employees ? (Employees) user : null;
    }

    public void save() throws IOException {
        files.Save_All_Data();
        CustomerStore.save(customers);
    }

    /** Saves everything; on failure tells the user and returns false. */
    public boolean saveQuietly(Component parent) {
        try {
            save();
            return true;
        } catch (IOException ex) {
            Ui.error(parent, new IOException("The change was made but the data files could not be saved: " + ex.getMessage()));
            return false;
        }
    }

    public int ordersOfCustomer(int customerId) {
        int n = 0;
        for (Wash_Order o : orders.Get_All_Orders()) if (o.getCustomer().getCustomer_ID() == customerId) n++;
        return n;
    }

    public int ordersOfService(int serviceId) {
        int n = 0;
        for (Wash_Order o : orders.Get_All_Orders()) if (o.getService().getService_ID() == serviceId) n++;
        return n;
    }

    public int ordersOfEmployee(int employeeId) {
        int n = 0;
        for (Wash_Order o : orders.Get_All_Orders()) if (o.getEmployee().getEmployee_ID() == employeeId) n++;
        return n;
    }
}
