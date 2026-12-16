package gui.modern;

import com.mycompany.car_wash_management_system.All_Employees.Employee_Role;

/**
 * What a role is allowed to see and do in the GUI (abstraction + polymorphism:
 * the screens only ask the policy, they never check the role themselves).
 */
public interface AccessPolicy {
    String roleName();
    boolean canManageEmployees();
    boolean canManageServices();
    boolean canViewReports();
    boolean canCreateOrders();
    boolean canUpdateOrders();
    boolean canDeleteOrders();
    boolean canEditCustomers();
    boolean canDeleteCustomers();
    boolean seesAllOrders();

    static AccessPolicy forRole(Employee_Role role) {
        return role == Employee_Role.ADMIN ? new AdminPolicy() : new EmployeePolicy();
    }
}

/** Admin: manages staff, services, customers and reports; supervises orders but does not wash. */
class AdminPolicy implements AccessPolicy {
    public String roleName() { return "Admin"; }
    public boolean canManageEmployees() { return true; }
    public boolean canManageServices() { return true; }
    public boolean canViewReports() { return true; }
    public boolean canCreateOrders() { return false; }
    public boolean canUpdateOrders() { return false; }
    public boolean canDeleteOrders() { return true; }
    public boolean canEditCustomers() { return true; }
    public boolean canDeleteCustomers() { return true; }
    public boolean seesAllOrders() { return true; }
}

/** Employee: creates and updates his own orders, registers customers, views services. */
class EmployeePolicy implements AccessPolicy {
    public String roleName() { return "Employee"; }
    public boolean canManageEmployees() { return false; }
    public boolean canManageServices() { return false; }
    public boolean canViewReports() { return false; }
    public boolean canCreateOrders() { return true; }
    public boolean canUpdateOrders() { return true; }
    public boolean canDeleteOrders() { return false; }
    public boolean canEditCustomers() { return true; }
    public boolean canDeleteCustomers() { return false; }
    public boolean seesAllOrders() { return false; }
}
