package com.mycompany.car_wash_management_system;

import java.util.ArrayList;

public class Customers_Management {

    private ArrayList<Customers> customers = new ArrayList<>();
    
// Hard Function>> You Must Start After The Largest Customer_ID so; you Must Store Customers In A ArrayList and Loop On It.. 
    public void Set_Next_Customer_ID()
    {
        int max=0;  // ICPC Gdn Yaane...
        for(int i=0; i<customers.size();i++)
        {
            if(customers.get(i).getCustomer_ID()>max)
            {
                max=customers.get(i).getCustomer_ID();
            }
        }
        Customers.Set_Next_Customer_ID(max + 1);
    }
    
    public void Add_Customer(Customers customer) {

        if (customer == null) {
            throw new IllegalArgumentException("Invalid Customer.");
        }

        if (Check_Duplicate_Phone(customer.getPhone_No())) {
            throw new IllegalArgumentException("Phone Number Already Exists.");
        }

        customers.add(customer);

        System.out.println("Customer Added Successfully.");
    }

    public boolean Check_Duplicate_Phone(String Phone_No) {

        for (int i = 0; i < customers.size(); i++) {

            if (customers.get(i).getPhone_No().equals(Phone_No)) {
                return true;
            }
        }

        return false;
    }

    public Customers Search_Customer_By_ID(int Customer_ID) {

        if (Customer_ID <= 0) {
            throw new IllegalArgumentException("Invalid Customer ID.");
        }

        for (int i = 0; i < customers.size(); i++) {

            if (customers.get(i).getCustomer_ID() == Customer_ID) {
                return customers.get(i);
            }
        }

        return null;
    }

    public Customers Search_Customer_By_Phone(String Phone_No) {

        if (Phone_No == null || !Phone_No.matches("\\d{11}")) {
            throw new IllegalArgumentException("Invalid Phone Number.");
        }

        for (int i = 0; i < customers.size(); i++) {

            if (customers.get(i).getPhone_No().equals(Phone_No)) {
                return customers.get(i);
            }
        }

        return null;
    }

    public void Delete_Customer(int Customer_ID) {

        Customers customer = Search_Customer_By_ID(Customer_ID);

        if (customer == null) {
            System.out.println("Customer Not Found.");
            return;
        }

        customers.remove(customer);

        System.out.println("Customer Deleted Successfully.");
    }

    public void Edit_Customer(int Customer_ID,String Customer_Name,String Phone_No,String Car_Plat_No,String Color)
    {

        Customers customer = Search_Customer_By_ID(Customer_ID);

        if (customer == null) {
            System.out.println("Customer Not Found.");
            return;
        }

        Customers existingPhone = Search_Customer_By_Phone(Phone_No);

        if (existingPhone != null &&
            existingPhone.getCustomer_ID() != Customer_ID) {

            throw new IllegalArgumentException("Phone Number Already Exists.");
        }
        customer.setCustomer_Name(Customer_Name);
        customer.setPhone_No(Phone_No);
        customer.setCar_Plat_No(Car_Plat_No);
        customer.setColor(Color);

        System.out.println("Customer Updated Successfully.");
    }

    public void Print_All_Customers() {

        if (customers.isEmpty()) {
            System.out.println("No Customers Found.");
            return;
        }

        for (int i = 0; i < customers.size(); i++) {
            
            System.out.println("Customer ID: " +
                    customers.get(i).getCustomer_ID());

            System.out.println("Customer Name: " +
                    customers.get(i).getCustomer_Name());

            System.out.println("Phone Number: " +
                    customers.get(i).getPhone_No());

            System.out.println("Car Plate Number: " +
                    customers.get(i).getCar_Plat_No());

            System.out.println("Car Color: " +
                    customers.get(i).getColor());
        }
    }

    public ArrayList<Customers> Get_All_Customers() {
        return new ArrayList<>(customers);
    }
}