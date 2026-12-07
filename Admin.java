package com.mycompany.car_wash_management_system;

import java.util.ArrayList;

public class Admin extends All_Employees{  // Means That Admin Inherite From All_Employees
    private Services_Management services;
    /*                                        Main Functions
    public void Add_Employee(String Name,String Phone_No,int Employee_ID,Role role)
    public void Update_Employee(String New_Name,String New_Phone_No,int Employee_ID,Role New_role)
    public void Delete_Employee(int Employee_ID)
    public void Display_All_Employees()
    private void Check_Admin_Permission()
    */

// ArrayList Decleration    
    private static ArrayList <All_Employees> employees = new ArrayList<All_Employees>();

//  Parametarized Constructor        
    public Admin(String Name, String Phone_No, int Employee_ID, Employee_Role role,Services_Management services) {
        super(Name, Phone_No, Employee_ID, role);
    }

    
// Check Admin's Permissions
    private void Check_Admin_Permission() {
        if (getRole() != Employee_Role.ADMIN) {
            throw new SecurityException("Access Denied! Admins Only.");
        }
    }
    
    public void Add_Employee(String Name,String Phone_No,int Employee_ID,Employee_Role role) 
    {
          Check_Admin_Permission();
            for(int i=0; i<employees.size(); i++)
            {
                if(employees.get(i).getEmployee_ID()==Employee_ID)
                {
                    throw new IllegalArgumentException("Employee Already Registered");
                }
            }       
            All_Employees Emp = new All_Employees(Name,Phone_No,Employee_ID,role);
            employees.add(Emp);
            System.out.println("Employee Added Successfully");
    }
    
    public void Update_Employee(String New_Name,String New_Phone_No,int Employee_ID,Employee_Role New_role) 
    {
          Check_Admin_Permission();
       boolean status = false;
       if(employees.isEmpty())
       {
           System.out.println("No Registered Employees"); 
           return;
       }
          for(int i=0; i<employees.size();i++)
            {
               if(employees.get(i).getEmployee_ID()==Employee_ID)
               {
                employees.get(i).setName(New_Name);
                employees.get(i).setPhone_No(New_Phone_No);
                employees.get(i).setRole(New_role);
                status = true;
                break;
               }   
           }  
        if(status)
        {
            System.out.println("Employee Updated Successfully.");
        }
        
        else
               System.out.println("Employee Not Found!!");    
    }
    
    public void Delete_Employee(int Employee_ID) 
    {
          Check_Admin_Permission();
       boolean status = false;   
       if(employees.isEmpty())
       {
           System.out.println("No Registered Employees"); 
           return;
       }
            for(int i=0; i<employees.size();i++)
            {
                if(employees.get(i).getEmployee_ID()==Employee_ID)
                {
                    employees.remove(i);
                    status =true;
                    break;
                }
            }
            
        if(status)
        {
            System.out.println("Employee Deleted Successfully");
        }
        
        else
        {
            System.out.println("No Registered Employees");
        }
    }  
    
    public void Display_All_Employees() 
    {   
        if(employees.isEmpty())
       {
           System.out.println("No Registered Employees"); 
           return;
       }
            for(All_Employees e :  employees) // Faster For Program Execution
            {
                System.out.println(e);
            }
/*            for(int i=0; i<employees.size();i++)
            {
                System.out.println(employees);
            }       
 */
    }
}