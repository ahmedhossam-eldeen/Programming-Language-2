package com.mycompany.car_wash_management_system;

public class Services {
// Main Attributes
    private String Service_Name;
    private double Price;
    private int Duration;
    private int Service_ID; // to search with ID not Package_Name.

// Parametarized Constructor   
    public Services(String Service_Name,double Price, int Duration ,int Service_ID)
    {
        setService_Name(Service_Name);
        setPrice(Price); // to check the Validation of the Price.    
        setDuration(Duration); // to check the Validation of the Duration.
        setService_ID(Service_ID); // to check the Validation of the Service_ID.
    }            

    public void setService_Name(String Service_Name) {
        if(Service_Name ==null || Service_Name.trim().isEmpty())
        {
            throw new IllegalArgumentException("Invalid Service_Name!, Please Add Another One..");
        }
        this.Service_Name = Service_Name;
    }
    
    public String getService_Name() {
        return Service_Name;
    }

    public void setPrice(double Price) {
        
        if(Price<=0) 
        {
            throw new IllegalArgumentException("Invalid Price!, Please Add Another One..");
        }
            this.Price = Price;
    }

    public double getPrice() {
        return Price;
    }
        
    public void setDuration(int Duration) {
        if(Duration<=0)
        {
             throw new IllegalArgumentException("Invalid Duration!, Please Add Another One..");
        }
             this.Duration = Duration;
    }
    
    public int getDuration() {  
        return Duration;
    }

    public void setService_ID(int Service_ID) {
        if(Service_ID<=0)
        {
            throw new IllegalArgumentException("Invalid Service_ID!, Please Enter Another Service_ID...");
        }
        this.Service_ID = Service_ID;
    }
    
    public int getService_ID() {
        return Service_ID;
    }
    
    @Override
    public String toString() {
        return "Services{" + "Service_Name=" + Service_Name + ", Price=" + Price + ", Duration=" + Duration + ", Service_ID=" + Service_ID + '}';
    }
}