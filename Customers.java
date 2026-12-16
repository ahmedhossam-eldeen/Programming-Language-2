package com.mycompany.car_wash_management_system;

import java.util.ArrayList;

public class Customers {
      
// Main Attributes
    private int Customer_ID;
    private static int Next_Customer_ID = 1; 
    private String Customer_Name;
    private String Phone_No;
    private String Car_Plat_No;    
    private String Color;
    
// Parameratized Constructor (If Customer Registerd Already )
    public Customers(String Customer_Name, String Phone_No, String Car_Plat_No, String Color) {
        setCustomer_Name(Customer_Name);
        setPhone_No(Phone_No);
        setCar_Plat_No(Car_Plat_No);
        setColor(Color);
        this.Customer_ID = Generate_Customer_ID();
    }
// Parameratized Constructor (If Customer Did not Registerd Before )
    public Customers(String Customer_Name, String Phone_No,String Car_Plat_No, String Color, int Customer_ID) {
    setCustomer_Name(Customer_Name);
    setPhone_No(Phone_No);
    setCar_Plat_No(Car_Plat_No);
    setColor(Color);

    if (Customer_ID <= 0) {
        throw new IllegalArgumentException("Invalid Customer ID");
    }

    this.Customer_ID = Customer_ID;
   }
    
   public static void Set_Next_Customer_ID(int nextID) {
       if (nextID <= 0) {
            throw new IllegalArgumentException("Invalid Customer ID.");
         }

       if (nextID > Next_Customer_ID) {
           Next_Customer_ID = nextID;
         }
   }
    
   public static int Generate_Customer_ID()
   {
      return Next_Customer_ID++;
   }
    
    public int getCustomer_ID() {
        return Customer_ID;
    }

    
    public void setCustomer_Name(String Customer_Name) {
        if(Customer_Name == null|| Customer_Name.trim().isEmpty())
        {
            throw new IllegalArgumentException("Invalid Customer Name..");
        }
            
        this.Customer_Name = Customer_Name;
    }

    public String getCustomer_Name() {
        return Customer_Name;
    }

    public void setPhone_No(String Phone_No) {
        
        if(Phone_No!=null && Phone_No.matches("\\d{11}")) // "\\d{11}" refered to the number from 0 to 9 ..and its a number contains 11 digits 
        {
          this.Phone_No = Phone_No;  
        }
        else
        throw new IllegalArgumentException("Invalid Phone Number.."); 
    }
    
    public String getPhone_No() {
        return Phone_No;
    }
    
    public void setCar_Plat_No(String Car_Plat_No) {
        if(Car_Plat_No!=null && Car_Plat_No.matches("\\d{3}"))
        {
            this.Car_Plat_No = Car_Plat_No;
        }
        
        else
       throw new IllegalArgumentException("Invalid Car Plat Number, Please Enter Another One");
    }
    
    public String getCar_Plat_No() {
        return Car_Plat_No;
    }

    public void setColor(String Color) {
        if(Color == null || Color.trim().isEmpty())
        {
               throw new IllegalArgumentException("Invalid Car Color, Please Enter Another One");
        }
        else
             this.Color = Color; 
    }
    
    public String getColor() {
        return Color;
    }
}