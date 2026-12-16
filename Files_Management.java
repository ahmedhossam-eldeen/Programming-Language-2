package com.mycompany.car_wash_management_system;

import java.io.File;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.time.LocalDateTime;
import java.io.FileNotFoundException;
import com.mycompany.car_wash_management_system.All_Employees.Employee_Role;

public class Files_Management {

// Main Attributes    
    private Admin admin;
    private Services_Management services;
    private Wash_Order_Management orders;

    // File Creation
    public void File_Creation(String file_name) throws IOException {
        File file = new File(file_name);
        System.out.println(file.getAbsolutePath());
        if (!file.exists()) {
            file.createNewFile();
        }
    }

    public void Create_Data_Files() throws IOException {
        File_Creation("Orders.csv");
        File_Creation("Services.csv");
        File_Creation("Employees.csv");
    }
    
    public Files_Management(Admin admin, Services_Management services,Wash_Order_Management orders) { 
          if (admin == null || services == null || orders == null) {
            throw new IllegalArgumentException("Invalid Input..");
        }
        this.admin = admin;
        this.services = services;
        this.orders = orders;
    }

    public void Load_Employees(String file_name) throws FileNotFoundException, IOException {
        try (BufferedReader br = new BufferedReader(new FileReader(file_name))) {
            br.readLine();
            String result;
            while ((result = br.readLine()) != null) {
                if (result.trim().isEmpty()) {
                    continue;
                }
                String[] data = result.split(",", -1);
                if (data.length != 6) {
                    throw new IllegalArgumentException("Invalid Employee Data");
                }
                int Employee_ID = Integer.parseInt(data[0]);
                String Name = data[1];
                String Phone_No = data[2];
                Employee_Role role = Employee_Role.valueOf(data[3]);
                String username = data[4];
                String password = data[5];
                All_Employees employee;
                if (role == Employee_Role.ADMIN) {
                 employee = new Admin(Name, Phone_No, Employee_ID,role, services, username, password);
                } 
                    else if (role == Employee_Role.EMPLOYEE) {
                    employee = new Employees(Name, Phone_No, Employee_ID,role, services, username, password);
                    } 
                  else {
                    throw new IllegalArgumentException("Invalid Employee Role");
                  }
                admin.Check_Employee_Exsistance(employee);
            }
        }
    }

    public void Save_Services() throws IOException {
        try (PrintWriter pw = new PrintWriter(new FileWriter("Services.csv"))) {
            pw.println("Service_ID,Service_Name,Price,Duration");
            for (Services s : services.Get_All_Services()) {
                pw.println(s.getService_ID() + ","+ s.getService_Name() + ","+ s.getPrice() + ","+ s.getDuration());
            }
        }
    }

    public void Load_Services() throws IOException {
        try (BufferedReader br = new BufferedReader(new FileReader("Services.csv"))) {
            br.readLine();
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }
                String[] data = line.split(",");
                int id = Integer.parseInt(data[0]);
                String name = data[1];
                double price = Double.parseDouble(data[2]);
                int duration = Integer.parseInt(data[3]);
                services.Add_Services(name, price, duration, id);
            }
        }
    }

    public void Save_Orders() throws IOException {
        File file = new File("Orders.csv");
        System.out.println("\nSaving Orders To:");
        System.out.println(file.getAbsolutePath());
        try (PrintWriter pw = new PrintWriter(new FileWriter(file))) {
            pw.println("Order_ID,Customer_ID,Customer_Name,Phone_No,"+ "Car_Plat_No,Color,Service_ID,Employee_ID,"+ "Order_Price,Order_Date,Wash_Status,Payment_Status");
            for (Wash_Order o : orders.Get_All_Orders()) {
                Customers c = o.getCustomer();
                System.out.println("\nSaving Order ID: " + o.getOrder_ID());
                System.out.println("Wash Status: " + o.getWash_status());
                System.out.println("Payment Status: " + o.getPayment_status());
                pw.println(o.getOrder_ID() + ","+ c.getCustomer_ID() + ","+ c.getCustomer_Name() + ","+ c.getPhone_No() + ","+ c.getCar_Plat_No() + ","+ c.getColor() + ","+ o.getService().getService_ID() + ","+ o.getEmployee().getEmployee_ID() + ","+ o.getOrder_Price() + ","+ o.getOrder_Date() + ","+ o.getWash_status() + ","+ o.getPayment_status());
            }
        }
        System.out.println("\nOrders Saved Successfully!");
    }

//AI Generated
    public void Load_Orders() throws IOException {
        try (BufferedReader br = new BufferedReader(new FileReader("Orders.csv"))) {
            br.readLine();
            String line;
            int maxCustomerID = 0;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                
                String[] data = line.split(",");
                int orderID = Integer.parseInt(data[0]);
                int customerID = Integer.parseInt(data[1]);
                String customerName = data[2];
                String phone = data[3];
                String plate = data[4];
                String color = data[5];
                int serviceID = Integer.parseInt(data[6]);
                int employeeID = Integer.parseInt(data[7]);
                double orderPrice = Double.parseDouble(data[8]);
                LocalDateTime date = LocalDateTime.parse(data[9]);
                
        Wash_Order.Wash_Status washStatus =Wash_Order.Wash_Status.valueOf(data[10]);
        Wash_Order.Payment_Status paymentStatus =Wash_Order.Payment_Status.valueOf(data[11]);
        
        Customers customer = new Customers(customerName, phone, plate, color, customerID);
                if (customerID > maxCustomerID) {
                    maxCustomerID = customerID;
                }
                Services service = services.Service_Search_Using_ID(serviceID);
                if (service == null) {
                    throw new IllegalStateException("Service Not Found: " + serviceID);
                }
                
                Employees employee = null;
                for (All_Employees e : admin.Get_All_Employees()) 
                {
                    if (e.getEmployee_ID() == employeeID) {
                       if (e.getEmployee_ID() == employeeID) {
                          if (e instanceof Employees) {
                              employee = (Employees) e;
                            }
  
                          break;
}
                        break;
                    }
                }
                
                if (employee == null)
                {
                    throw new IllegalStateException("Employee Not Found: " + employeeID);
                }
                
           Wash_Order order = new Wash_Order(orderID, customer, service, employee,orderPrice, date, washStatus, paymentStatus);
                  orders.Add_Order(order);
            }
            if (maxCustomerID > 0) {
                Customers.Set_Next_Customer_ID(maxCustomerID + 1);
            }
        }
        orders.Set_Next_Order_ID();
    }

    public void Load_All_Data() throws IOException {
        Create_Data_Files();
        Load_Employees("Employees.csv");
        System.out.println("Employees loaded: " + admin.Get_All_Employees().size());
        
        for (All_Employees e : admin.Get_All_Employees())
        {
            System.out.println(e.getEmployee_ID() + " - " + e.getName());
        }
        Load_Services();
        Load_Orders();
        System.out.println("All Data Loaded Successfully.");
    }

    public void Save_Employees() throws IOException {
        
        ArrayList<All_Employees> employeesList =admin.Get_All_Employees();
        try (PrintWriter pw = new PrintWriter(new FileWriter("Employees.csv"))) {
            pw.println("Employee_ID,Name,Phone_No,Role,Username,Password");
            for (All_Employees e : employeesList) 
            { 
                pw.println(e.getEmployee_ID() + ","+ e.getName() + ","+ e.getPhone_No() + ","+ e.getRole() + ","+ e.getUsername() + ","+ e.getPassword());
            }
        }
        System.out.println("Employees Saved Successfully!");
    }

    public void Save_All_Data() throws IOException {
        Save_Employees();
        Save_Services();
        Save_Orders();
        System.out.println("All Data Saved Successfully.");
    }
}