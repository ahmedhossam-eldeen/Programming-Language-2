package com.mycompany.car_wash_management_system;

import java.time.LocalDate;
import java.util.ArrayList;

public class Reports {

    private Wash_Order_Management ordersManagement;
    private Services_Management servicesManagement;

    // Parameterized Constructor
    public Reports(Wash_Order_Management ordersManagement,Services_Management servicesManagement) {
        if (ordersManagement == null) {
            throw new IllegalArgumentException("Invalid Orders Management..");
        }

        if (servicesManagement == null) {
            throw new IllegalArgumentException("Invalid Services Management..");
        }
        this.ordersManagement = ordersManagement;
        this.servicesManagement = servicesManagement;
    }

    private ArrayList<Wash_Order> Get_Orders() {
        return ordersManagement.Get_All_Orders();
    }

    public double Calculate_Total_Revenue() {

        ArrayList<Wash_Order> orders = Get_Orders();
        double total_revenue = 0;
        
        for (int i = 0; i < orders.size(); i++) {
            if (orders.get(i).getPayment_status()== Wash_Order.Payment_Status.PAID) {
                total_revenue += orders.get(i).getOrder_Price();
            }
        }
        return total_revenue;
    }

    public int Calculate_Total_Orders() {

        ArrayList<Wash_Order> orders = Get_Orders();
        int total_Orders = 0;
        for (int i = 0; i < orders.size(); i++) {
            total_Orders++;
        }
        return total_Orders;
    }

    public int Calculate_Orders_By_Status(Wash_Order.Wash_Status status) {

        ArrayList<Wash_Order> orders = Get_Orders();
        int total = 0;
        if (status == null) {
            throw new IllegalArgumentException("Invalid Wash Status..");
        }

        for (int i = 0; i < orders.size(); i++) {
            if (status == orders.get(i).getWash_status()) {
                total++;
            }
        }

        return total;
    }

    public int Orders_Per_Employee(int employeeID) {

        ArrayList<Wash_Order> orders = Get_Orders();
        int total = 0;

        if (employeeID <= 0) {
            throw new IllegalArgumentException("Invalid Employee ID..");
        }

        for (int i = 0; i < orders.size(); i++) {
            if (employeeID == orders.get(i).getEmployee().getEmployee_ID()) {
                total++;
            }
        }

        return total;
    }

    public double Calculate_Daily_Revenue(LocalDate date) {

        ArrayList<Wash_Order> orders = Get_Orders();
        
        double total = 0;
        if (date == null) {
            throw new IllegalArgumentException("Invalid Date..");
        }

        for (int i = 0; i < orders.size(); i++) {
            if (orders.get(i).getPayment_status()== Wash_Order.Payment_Status.PAID&& orders.get(i).getOrder_Date().toLocalDate().equals(date)) {

                total += orders.get(i).getOrder_Price();
            }
        }
        return total;
    }

    public ArrayList<Wash_Order> Get_Orders_By_Date(LocalDate date) {

        if (date == null) {
            throw new IllegalArgumentException("Invalid Date..");
        }

        ArrayList<Wash_Order> orders = Get_Orders();
        ArrayList<Wash_Order> dailyOrders = new ArrayList<>();

        for (int i = 0; i < orders.size(); i++) {
            if (orders.get(i).getOrder_Date().toLocalDate().equals(date)) {
                dailyOrders.add(orders.get(i));
            }
        }
        return dailyOrders;
    }

    public ArrayList<Services> Get_Current_Services() {
        return servicesManagement.Get_All_Services();
    }
}