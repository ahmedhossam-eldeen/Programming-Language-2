
package com.mycompany.car_wash_management_system;

import java.util.ArrayList;

public class Wash_Order_Management {

    private ArrayList<Wash_Order> Orders = new ArrayList<>();

    public void Add_Order(Wash_Order order) {

        if (order == null) {
            throw new IllegalArgumentException("Invalid Order.");
        }

        if (Search_Order_By_ID(order.getOrder_ID()) != null) {
            throw new IllegalArgumentException("Order Already Exists.");
        }

        Orders.add(order);

        System.out.println("Order Added Successfully.");
    }

    public Wash_Order Search_Order_By_ID(int Order_ID) {

        if (Order_ID <= 0) {
            throw new IllegalArgumentException("Invalid Order ID..");
        }

        for (int i = 0; i < Orders.size(); i++) {

            if (Orders.get(i).getOrder_ID() == Order_ID) {
                return Orders.get(i);
            }
        }

        return null;
    }

    public void Delete_Order(int Order_ID) {

        Wash_Order order = Search_Order_By_ID(Order_ID);

        if (order == null) {
            System.out.println("Order Not Found.");
            return;
        }

        if (order.getPayment_status() == Wash_Order.Payment_Status.PAID) {
            throw new IllegalStateException(
                    "Cannot Delete A Paid Order."
            );
        }

        Orders.remove(order);

        System.out.println("Order Deleted Successfully.");
    }

    public void Print_All_Orders() {

        if (Orders.isEmpty()) {
            System.out.println("No Orders Found.");
            return;
        }

        for (int i = 0; i < Orders.size(); i++) {
            System.out.println(Orders.get(i));
        }
    }
    
//Important >> You Can Declare A Function With ArrayList Data Type...
    public ArrayList<Wash_Order> Get_All_Orders() {

        return new ArrayList<>(Orders);
    }

    public void Set_Next_Order_ID() {

        int max = 0;

        for (int i = 0; i < Orders.size(); i++) {

            if (Orders.get(i).getOrder_ID() > max) {
                max = Orders.get(i).getOrder_ID();
            }
        }

        Wash_Order.Set_Next_Order_ID(max + 1);
    }
    
}