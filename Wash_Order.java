package com.mycompany.car_wash_management_system;

import java.time.LocalDateTime;

public class Wash_Order {
    
    private int Order_ID;
    private static int Next_Order_ID= 1; // Initial Number For Order ID's
    private double Order_Price; // To Apply Price Snapshot (New Price Don't Change Previous Price) 
    private Customers customer;
    private Services service;
    private Employees employee;
    private LocalDateTime order_Date;
    private Wash_Status wash_status;
    private Payment_Status payment_Status;

// ENUMS For Wash Status
    public enum Wash_Status {
        CANCELLED, WAITING, IN_PROGRESS, COMPLETED;
    }
    
// ENUMS For Payment Status
    public enum Payment_Status {
        UNPAID, PAID;
    }

// Parameterized Constructor (To Add New Wash Order)
    public Wash_Order(Customers customer, Services service, Employees employee) {
        if (customer == null || service == null || employee == null) {
            throw new IllegalArgumentException("Customer, Service and Employee are required");
        }
        this.customer=customer;
        this.service=service; 
        this.employee=employee;
        this.order_Date=LocalDateTime.now(); 
        this.wash_status=Wash_Status.WAITING; 
        this.payment_Status=Payment_Status.UNPAID;
        this.Order_ID=Generate_Order_ID(); // To Generate Order ID's Automaticlly
        this.Order_Price= service.getPrice(); // To Make Changes For Service Price 
        }
    
// Parameterized Constructor (To Add Wash Order To An Exsists One)
public Wash_Order(int Order_ID,Customers customer,Services service,Employees employee,double Order_Price,LocalDateTime order_Date,Wash_Status wash_status,Payment_Status payment_Status) {
    if (Order_ID <= 0 || customer == null || service == null|| employee == null || Order_Price <= 0|| order_Date == null || wash_status == null|| payment_Status == null) {
        throw new IllegalArgumentException("Invalid Order Data");
    }

    this.Order_ID = Order_ID;
    this.customer = customer;
    this.service = service;
    this.employee = employee;
    this.Order_Price = Order_Price;
    this.order_Date = order_Date;
    this.wash_status = wash_status;
    this.payment_Status = payment_Status;

    Set_Next_Order_ID(Order_ID + 1);
}
    
// To Generate Order ID's Automaticlly
    public static int Generate_Order_ID()
    {
        return Next_Order_ID++;
    }
    
// (AI Generated Function) >> It Used For Continue The Counter After The Last Order_ID, Not From 1.  
    public static void Set_Next_Order_ID(int nextID) {
    if (nextID <= 0) {
        throw new IllegalArgumentException("Invalid Order ID");
    }

    if (nextID > Next_Order_ID) {
        Next_Order_ID = nextID;
    }
}

// (AI Support) IMPORTANT LOGIC TO BE UNDERSTANDED
    public void Update_Wash_Status(Wash_Status new_status)
    {
        if(new_status==null || this.wash_status==new_status)
        {
            throw new IllegalArgumentException("Invalid Status");
        }
            if(this.wash_status ==Wash_Status.WAITING)
            {
                if(new_status!=Wash_Status.IN_PROGRESS &&new_status!=Wash_Status.CANCELLED)
                {
                    throw new IllegalArgumentException("Invalid Operation");
                }   
            } 
            
            else if(this.wash_status ==Wash_Status.IN_PROGRESS)
            {
                if(new_status!=Wash_Status.CANCELLED &&new_status!=Wash_Status.COMPLETED)
                {
                    throw new IllegalArgumentException("Invalid Operation");
                } 
            }    
            else
            {
             throw new IllegalStateException("Cannot Be Updated");
            }
             this.wash_status= new_status; 
    }

    public void Update_Payment_Status()
    {
        if(this.wash_status!=Wash_Status.COMPLETED)
        {
            throw new IllegalStateException("Washing is not completed");
        }
        
         if(this.payment_Status!=Payment_Status.UNPAID)
        {
            throw new IllegalStateException("Wash Already Paid");
        }
         this.payment_Status=Payment_Status.PAID;
    }
    
    public int getOrder_ID() {
        return Order_ID;
    }

    public double getOrder_Price() {
        return Order_Price;
    }

    public Customers getCustomer() {
        return customer;
    }

    public Services getService() {
        return service;
    }

    public Employees getEmployee() {
        return employee;
    }

    public LocalDateTime getOrder_Date() {
        return order_Date;
    }

    public Wash_Status getWash_status() {
        return wash_status;
    }

    public Payment_Status getPayment_status() {
        return payment_Status;
    }

    @Override
    public String toString() {
        return "Wash_Order{" + "Order_ID=" + Order_ID + ", Order_Price=" + Order_Price + ", customer=" + customer + ", service=" + service + ", employee=" + employee + ", order_Date=" + order_Date + ", wash_status=" + wash_status + ", payment_status=" + payment_Status + '}';
    }
}   