package gui.modern;

import com.mycompany.car_wash_management_system.Customers;
import com.mycompany.car_wash_management_system.Customers_Management;
import com.mycompany.car_wash_management_system.Wash_Order;
import com.mycompany.car_wash_management_system.Wash_Order_Management;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

/**
 * File handling for the Customers module.
 * Files_Management saves employees, services and orders only, so customers without orders
 * would be lost. This class keeps them in Customers.csv without touching Files_Management.
 */
public final class CustomerStore {

    private static final Path FILE = Path.of("Customers.csv");

    private CustomerStore() { }

    public static void load(Customers_Management cm, Wash_Order_Management orders) {
        if (Files.exists(FILE)) {
            try {
                List<String> lines = Files.readAllLines(FILE, StandardCharsets.UTF_8);
                for (int i = 1; i < lines.size(); i++) {
                    if (lines.get(i).isBlank()) continue;
                    String[] d = lines.get(i).split(",", -1);
                    if (d.length < 5) continue;
                    try {
                        Customers c = new Customers(d[1].trim(), d[2].trim(), d[3].trim(), d[4].trim(),
                                Integer.parseInt(d[0].trim()));
                        if (cm.Search_Customer_By_ID(c.getCustomer_ID()) == null) cm.Add_Customer(c);
                    } catch (RuntimeException skipBadRow) {
                        System.err.println("Skipped invalid Customers.csv row: " + lines.get(i));
                    }
                }
            } catch (IOException e) {
                System.err.println("Could not read Customers.csv: " + e.getMessage());
            }
        }
        // Customers that exist only inside orders (registered before this file existed)
        for (Wash_Order o : orders.Get_All_Orders()) {
            Customers c = o.getCustomer();
            if (cm.Search_Customer_By_ID(c.getCustomer_ID()) == null && !cm.Check_Duplicate_Phone(c.getPhone_No())) {
                cm.Add_Customer(c);
            }
        }
        cm.Set_Next_Customer_ID();
        for (Customers c : cm.Get_All_Customers()) syncOrders(c, orders);
    }

    public static void save(Customers_Management cm) throws IOException {
        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE.toFile()))) {
            pw.println("Customer_ID,Customer_Name,Phone_No,Car_Plat_No,Color");
            for (Customers c : cm.Get_All_Customers()) {
                pw.println(c.getCustomer_ID() + "," + c.getCustomer_Name() + "," + c.getPhone_No()
                        + "," + c.getCar_Plat_No() + "," + c.getColor());
            }
        }
    }

    /** Orders keep their own Customers object when loaded from file: copy edits into them (same ID). */
    public static void syncOrders(Customers c, Wash_Order_Management orders) {
        for (Wash_Order o : orders.Get_All_Orders()) {
            Customers oc = o.getCustomer();
            if (oc != c && oc.getCustomer_ID() == c.getCustomer_ID()) {
                oc.setCustomer_Name(c.getCustomer_Name());
                oc.setPhone_No(c.getPhone_No());
                oc.setCar_Plat_No(c.getCar_Plat_No());
                oc.setColor(c.getColor());
            }
        }
    }
}
