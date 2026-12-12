package com.mycompany.car_wash_management_system;

import java.util.ArrayList;

public class Services_Management  {        
    
// ArrayLists Decleration
      private ArrayList<Services> services = new ArrayList<Services>();
      public ArrayList<Services> Get_All_Services() {
         return new ArrayList<>(services);
      }
      
    public void Add_Services(String Service_Name, double Price ,int Duration, int Service_ID)
    {            
        for(int i=0; i<services.size();i++)
        {
             if(services.get(i).getService_ID()==Service_ID)
                {
                    System.out.println("Invalid Adding Process.. (The Item Already Exists)");
                    return; // "return" ends only the method, but "break" ends the whole loop
                }
        }
        Services service = new Services(Service_Name,Price,Duration,Service_ID);
        services.add(service);
        System.out.println("New Package Added Successfully !");
    }
    
    public void Edit_Services(String Service_Name, double New_Price ,int New_Duration, int Service_ID)
    {
        boolean status = false; 
        if(services.isEmpty())
        {
            System.out.println("No Services Available..");
            return;
        }
        {
            for(int i=0; i<services.size(); i++)
            {
                if(services.get(i).getService_ID()==Service_ID)
                {
                    services.get(i).setService_Name(Service_Name);
                    services.get(i).setPrice(New_Price);
                    services.get(i).setDuration(New_Duration);
                status = true;
                    break;
                }
            }
            
            if(status)
            {
                System.out.println("Package Updated Successfully");
            }
            else
                System.out.println("Package Not Found..");
        } 
    }
    
    public void Delete_Services(int Service_ID)
    {
        boolean status = false;
        if(services.isEmpty()) // if tha ArrayList have an Elements,
        { 
            System.out.println("No Services Available..");
            return;
        }
        
           for(int i=0; i<services.size();i++)
           {
               if(services.get(i).getService_ID()==Service_ID)
               {
                   services.remove(i);
                   status = true;
                   break;
               }
           }
        if(status)
        {
            System.out.println("Service Deleted Successfully");
        }
        
        else 
           System.out.println("Packages Not Found..");
    }
        
    public void Print_All_Services()
    {
        if(services.isEmpty())
        {
            System.out.println("No Service Found..");
            return;
        }
          for(Services service : services)
            {
               System.out.println(service);
            }  
    }
    
    public Services Service_Search_Using_ID(int Service_ID)
    {
        for(int i=0; i< services.size();i++)
        {
          if(services.get(i).getService_ID()==Service_ID)
          {
              return services.get(i);
          }
        }
       return null;   
    }
}