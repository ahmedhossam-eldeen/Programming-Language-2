package com.mycompany.car_wash_management_system;

public abstract class All_Employees {
    
// Mian Attributes For All Emoployees
    private String Name;
    private String Phone_No;
    private int Employee_ID;
    private Employee_Role role;
    private String username;
    private String password;
    
// Add Enums For The Employee Role
    public enum Employee_Role {
    ADMIN,EMPLOYEE;
    }
    
// Parametarized Constructor
    public All_Employees(String Name, String Phone_No, int Employee_ID,Employee_Role role,String username,String password) {
        setName(Name);
        setPhone_No(Phone_No);
        setEmployee_ID(Employee_ID);
        setRole(role);
        setUsername(username);
        setPassword(password);
    }

// Abstract Method: Each Role (Admin / Employees) Must Describe Its Own Permissions (Polymorphism)
    public abstract String getPermissionsDescription();

    public void setName(String Name) {
        if(Name == null || Name.trim().isEmpty())
        {
           throw new IllegalArgumentException("Invalid Name..");
        }
        
        this.Name = Name;           
        }

    public String getName() {
        return Name;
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

    public void setEmployee_ID(int Employee_ID) {
        if(Employee_ID <=0)
        {
           throw new IllegalArgumentException("Invalid Employee ID..");  
        }
        this.Employee_ID = Employee_ID;
    }

    public int getEmployee_ID() {
        return Employee_ID;
    }

    public void setRole(Employee_Role role) {
        if(role == null)
        {
            throw new IllegalArgumentException("Invalid Role..");  
        }
         this.role = role;
    }
    
    public Employee_Role getRole() {
        return role;
    }

    public void setUsername(String username) {
                
        if(username!=null && !username.trim().isEmpty()) // "\\d{11}"Refered To a Number from 0 to 9 ..and its a number contains 11 digits 
        {
          this.username = username;  
        }
        
        else
        throw new IllegalArgumentException("Invalid username.."); 
    }
    
    public String getUsername() {
        return username;
    }
    
    public void setPassword(String password) {
        if(password!=null && password.length()>=8)
        this.password = password;
        
        else
            throw new IllegalArgumentException("Password Must Be 8 Digits Or More");
    }
    
    public String getPassword() {
        return password;
    }
    
}

