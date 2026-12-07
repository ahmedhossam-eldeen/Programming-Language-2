package com.mycompany.car_wash_management_system;

public class Employees extends All_Employees {
    private Services_Management services;

    public Employees(String Name, String Phone_No, int Employee_ID, Employee_Role role,Services_Management services) {
        super(Name, Phone_No, Employee_ID, role);
            if(services == null) {
                     throw new IllegalArgumentException("Services cannot be Empty");
            }
        this.services=services;
    }
    
    public void Display_All_Available_Services() // To Display All Available Services Towards Employee.
    {
        services.Print_All_Services();
    }  

// Using AI Support
    public Services Find_Service_By_ID(int Service_ID)
    {
      if(Service_ID <=0)
      {
          throw new IllegalArgumentException("Invalid Service ID");
      }
      
      if(services ==null)
      {
          throw new IllegalStateException("Invalid Service.");  // The Status Of Object Is Not Appropirate
      }
            Services Selected_Service  = services.Service_Search_Using_ID(Service_ID);
          
           if(Selected_Service==null)
            {
                  System.out.println("Service Not Found.. Enter Another Service ID");
                  return null;
            }
      
           return Selected_Service;
      }
/*
 **What this Function Made?..
   - it stores Service in variable Called Selected_Service then validate this condition; 
     if service available return service; otherwise return null (NO-VALUE) 
*/
     
    public Customers Customer_Registration(String Customer_Name, String Phone_No ,String Car_Plat_No,String Color)
  {
          Customers customer = new Customers(Customer_Name,Phone_No,Car_Plat_No,Color);
     return customer;
  }
}