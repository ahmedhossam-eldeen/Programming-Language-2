package com.mycompany.car_wash_management_system;

import java.time.LocalDate;
import java.util.ArrayList;

public class Reports {
    
        private Wash_Order_Management ordersManagement;

// Parameterized Constructor
    public Reports(Wash_Order_Management ordersManagement) {

        if (ordersManagement == null) 
        {
            throw new IllegalArgumentException("Invalid Orders Management..");
        }
        this.ordersManagement = ordersManagement;
    }
    
    private ArrayList<Wash_Order> Get_Orders() {
       return ordersManagement.Get_All_Orders();
     }
    
    public double Calculate_Total_Revenue() {
        ArrayList<Wash_Order> orders = Get_Orders();
        double total_revenue=0.0;
        for(int i=0;i<orders.size();i++)
        {
            if(orders.get(i).getPayment_status() == Wash_Order.Payment_Status.PAID)
            {
                total_revenue+=orders.get(i).getOrder_Price(); 
            }
        }
         return total_revenue;
    }
    
    public int Calculate_Total_Orders() {
        ArrayList<Wash_Order> orders = Get_Orders();
        int total_Orders=0;
        for(int i=0;i<orders.size();i++)
        {
                total_Orders++; 
        }
         return total_Orders;
    }
    
    public int Calculate_Orders_By_Status(Wash_Order.Wash_Status status) { 
        ArrayList<Wash_Order> orders = Get_Orders();
        int total=0;
        if (status == null)
          {
              throw new IllegalArgumentException("Invalid Wash Status..");
          }
        for(int i=0; i<orders.size();i++)
        {
            if(status ==orders.get(i).getWash_status())
             {
               total++;
             }
        }
        return total;
    }
    
    public int Orders_Per_Employee(int employeeID) {
        ArrayList<Wash_Order> orders = Get_Orders();
        int total=0;       
        if (employeeID <= 0) 
        {
             throw new IllegalArgumentException("Invalid Employee ID..");
        }
        for(int i=0; i<orders.size();i++)
               {
                   if(employeeID==orders.get(i).getEmployee().getEmployee_ID()) // Chain Method..
                       total++;
               }
               return total;
    }
    
// Hard Function
     public double Calculate_Daily_Revenue(LocalDate date) {
         ArrayList<Wash_Order> orders = Get_Orders();
         if (date == null)
           {
               throw new IllegalArgumentException("Invalid Date..");
           }
         double total=0;
         for(int i=0; i<orders.size();i++)
         {
             if(orders.get(i).getPayment_status()==Wash_Order.Payment_Status.PAID
                &&orders.get(i).getOrder_Date().toLocalDate().equals(date))
             {
                 total+=orders.get(i).getOrder_Price();
             }
         }
             return total;
     }
  
}