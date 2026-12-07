package com.mycompany.car_wash_management_system;

import java.util.ArrayList;

public class Services_Management  {           
    private Services_Management services;
      private ArrayList<Services> Package = new ArrayList<Services>();
      
    public void Add_Services(String Service_Name, double Price ,int Duration, int Service_ID)
    {            
        for(int i=0; i<Package.size();i++)
        {
             if(Package.get(i).getService_ID()==Service_ID)
                {
                    System.out.println("Invalid Adding Process.. (The Item Already Exists)");
                    return; // "return" ends only the method, but "break" ends the whole loop
                }
        }
        Services service = new Services(Service_Name,Price,Duration,Service_ID);
        Package.add(service);
        System.out.println("New Package Added Successfully !");
    }
    
    public void Edit_Services(String Service_Name, double New_Price ,int New_Duration, int Service_ID)
    {
        boolean status = false; 
        if(Package.isEmpty())
        {
            System.out.println("No Services Available..");
            return;
        }
        {
            for(int i=0; i<Package.size(); i++)
            {
                if(Package.get(i).getService_ID()==Service_ID)
                {
                    Package.get(i).setService_Name(Service_Name);
                    Package.get(i).setPrice(New_Price);
                    Package.get(i).setDuration(New_Duration);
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
        if(Package.isEmpty()) // if tha ArrayList have an Elements,
        { 
            System.out.println("No Services Available..");
            return;
        }
        
           for(int i=0; i<Package.size();i++)
           {
               if(Package.get(i).getService_ID()==Service_ID)
               {
                   Package.remove(i);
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
        if(Package.isEmpty())
        {
            System.out.println("No Service Found..");
            return;
        }
          for(Services service : Package)
            {
               System.out.println(service);
            }  
    }
    
    public Services Service_Search_Using_ID(int Service_ID)
    {
        for(int i=0; i< Package.size();i++)
        {
          if(Package.get(i).getService_ID()==Service_ID)
          {
              return Package.get(i);
          }
        }
       return null;   
    }
}