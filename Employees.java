package com.mycompany.car_wash_management_system;

public class Employees extends All_Employees {

    private Services_Management services;

    public Employees(String Name,String Phone_No,int Employee_ID,Employee_Role role,Services_Management services,String username,String password) {
        super(Name, Phone_No, Employee_ID, role, username, password);
        if (services == null) {
            throw new IllegalArgumentException("Services cannot be Empty");
        }
        this.services = services;
    }

// Overrides The Abstract Method Of All_Employees
    @Override
    public String getPermissionsDescription() {
        return "Employee: Create Orders, Update Wash/Payment Status, Register Customers, View Services";
    }

    public void Display_All_Available_Services() {
        services.Print_All_Services();
    }

    public Services Find_Service_By_ID(int Service_ID) {
        if (Service_ID <= 0) {
            throw new IllegalArgumentException("Invalid Service ID");
        }

        if (services == null) {
            throw new IllegalStateException("Invalid Service.");
        }
        Services Selected_Service = services.Service_Search_Using_ID(Service_ID);

        if (Selected_Service == null) {
            System.out.println("Service Not Found.. Enter Another Service ID");
            return null;
        }
        return Selected_Service;
    }

    public Customers Customer_Registration(String Customer_Name,String Phone_No,String Car_Plat_No,String Color) {
        Customers customer = new Customers(Customer_Name,Phone_No,Car_Plat_No,Color);
        return customer;
    }
    
}