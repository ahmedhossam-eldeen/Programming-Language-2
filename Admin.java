package com.mycompany.car_wash_management_system;

import java.util.ArrayList;

public class Admin extends All_Employees{ 
    private Services_Management services;
   
    public static ArrayList <All_Employees> employees = new ArrayList<All_Employees>();
   
    public Admin(String Name, String Phone_No, int Employee_ID, Employee_Role role,Services_Management services,String username,String password) {
        super(Name, Phone_No, Employee_ID, role,username,password);
        if (services == null) {
           throw new IllegalArgumentException("Invalid Services Management");
        }
        this.services=services;   
    }
    
    @Override
    public String getPermissionsDescription() {
        return "Admin: Manage Employees, Manage Services, View Reports, Delete Unpaid Orders";
    }

  public boolean Check_Employee_Exsistance(All_Employees all_employees) {
       for(int i=0; i<employees.size();i++)
       {
           if(employees.get(i).getEmployee_ID()== all_employees.getEmployee_ID())
           {
             return true; 
           }
       } 
       employees.add(all_employees);
         return false; 
  }
    
// Check Admin's Permissions
    private void Check_Admin_Permission() {
        if (getRole() != Employee_Role.ADMIN) {
            throw new SecurityException("Access Denied! Admins Only.");
        }
    } 

public void Add_Employee(String Name,String Phone_No,int Employee_ID,Employee_Role role,String username,String password) {

    Check_Admin_Permission();
    if (role != Employee_Role.EMPLOYEE) {
    throw new IllegalArgumentException(
            "Only Employees Can Be Added From This Panel"
    );
}
    
    for (int i = 0; i < employees.size(); i++) {

        if (employees.get(i).getUsername().equals(username)) {
            throw new IllegalArgumentException(
                    "Username Already Exists"
            );
        }
    }

    for (int i = 0; i < employees.size(); i++) {

        if (employees.get(i).getEmployee_ID() == Employee_ID) {
            throw new IllegalArgumentException(
                    "Employee Already Registered"
            );
        }
    }

    All_Employees Emp = new Employees(Name,Phone_No,Employee_ID,Employee_Role.EMPLOYEE,services,username,password);
    employees.add(Emp);
    System.out.println("Employee Added Successfully");
}

public void Update_Employee(String New_Name,String New_Phone_No,int Old_Employee_ID,int New_Employee_ID,Employee_Role New_role,String New_Username,String New_Password) {

    Check_Admin_Permission();
    All_Employees x = null;

    if (employees.isEmpty()) {
        throw new IllegalArgumentException("Employee Not Found..");
    }

    for (All_Employees emp : employees) {
        if (emp.getEmployee_ID() == Old_Employee_ID) {
            x = emp;
            break;
        }
    }

    if (x == null) {
        throw new IllegalArgumentException("Employee Not Found!!");
    }

    for (All_Employees emp : employees) {

        if (emp.getEmployee_ID() == New_Employee_ID && emp != x) {
            throw new IllegalArgumentException("Employee ID Already Exists!");
        }

        if (emp != x &&emp.getUsername().equals(New_Username)) {
            throw new IllegalArgumentException("Username Already Exists!");
        }
    }

    x.setName(New_Name);
    x.setPhone_No(New_Phone_No);
    x.setEmployee_ID(New_Employee_ID);
    x.setRole(New_role);
    x.setUsername(New_Username);
     if (New_Password != null && !New_Password.trim().isEmpty()) {
          x.setPassword(New_Password);
      }
    x.setUsername(New_Username);

     if (New_Password != null && !New_Password.trim().isEmpty()) {
        x.setPassword(New_Password);
    }
    System.out.println("Employee Updated Successfully.");
}

    public void Delete_Employee(int Employee_ID) {
          Check_Admin_Permission();
       boolean status = false;   
       if(employees.isEmpty())
       {
           System.out.println("Employee Not Found"); 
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
    
   public void Change_Employee_Role(int Employee_ID, Employee_Role New_Role) {

    Check_Admin_Permission();
    if (New_Role == null) {
        throw new IllegalArgumentException("Role Cannot Be Empty");
    }

    for (All_Employees employee : employees) {

        if (employee.getEmployee_ID() == Employee_ID) {

            employee.setRole(New_Role);

            return;
        }
    }

    throw new IllegalArgumentException("Employee Not Found");
   }
    
    public void Display_All_Employees() 
    {   
        if(employees.isEmpty())
       {
           System.out.println("Employee Not Found.."); 
           return;
       }
            for(All_Employees e :  employees) // Faster For Program Execution
            {
                System.out.println(e);
            }
    }
    
  public ArrayList <All_Employees> Get_All_Employees() {
       return new ArrayList<>(employees);
  }
  
}