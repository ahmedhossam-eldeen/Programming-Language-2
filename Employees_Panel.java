
package gui;

import com.mycompany.car_wash_management_system.Admin;
import com.mycompany.car_wash_management_system.All_Employees;
import com.mycompany.car_wash_management_system.All_Employees.Employee_Role;
import com.mycompany.car_wash_management_system.Files_Management;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.io.IOException;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class Employees_Panel extends JPanel {

    private Admin adminManager;
    private Files_Management files;
    private JButton addButton;
    private int selectedEmployeeOldID;

    private JTextField idField;
    private JTextField nameField;
    private JTextField phoneField;
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JComboBox<Employee_Role> roleCombo;

    private JTable employeesTable;
    private DefaultTableModel tableModel;

    public Employees_Panel(Admin adminManager, Files_Management files) {

        if (adminManager == null || files == null) {
            throw new IllegalArgumentException("Admin or Files cannot be null");
        }

        this.adminManager = adminManager;
        this.files = files;

        initComponents();
        buildPanel();
        loadEmployees();
    }

    private void buildPanel() {

        setLayout(new BorderLayout(10, 10));

        JLabel title = new JLabel("Employees Management");
        title.setHorizontalAlignment(SwingConstants.CENTER);
        title.setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 22));
        add(title, BorderLayout.NORTH);

        String[] columns = {"Employee ID", "Name", "Phone", "Username", "Role"};

        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        employeesTable = new JTable(tableModel);
        employeesTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        JScrollPane tableScroll = new JScrollPane(employeesTable);
        add(tableScroll, BorderLayout.CENTER);

        JPanel formPanel = new JPanel(new GridLayout(0, 2, 8, 8));

        idField = new JTextField();
        nameField = new JTextField();
        phoneField = new JTextField();
        usernameField = new JTextField();
        passwordField = new JPasswordField();

        roleCombo = new JComboBox<>(Employee_Role.values());

        formPanel.add(new JLabel("Employee ID:"));
        formPanel.add(idField);

        formPanel.add(new JLabel("Name:"));
        formPanel.add(nameField);

        formPanel.add(new JLabel("Phone Number:"));
        formPanel.add(phoneField);

        formPanel.add(new JLabel("Username:"));
        formPanel.add(usernameField);

        formPanel.add(new JLabel("Password:"));
        formPanel.add(passwordField);

        formPanel.add(new JLabel("Role:"));
        formPanel.add(roleCombo);

        addButton = new JButton("Add Employee");
        JButton updateButton = new JButton("Update Employee");
        JButton deleteButton = new JButton("Delete Employee");
        JButton clearButton = new JButton("Clear");

        JPanel buttonsPanel = new JPanel(new GridLayout(1, 4, 8, 8));

        buttonsPanel.add(addButton);
        buttonsPanel.add(updateButton);
        buttonsPanel.add(deleteButton);
        buttonsPanel.add(clearButton);

        JPanel bottomPanel = new JPanel(new BorderLayout(8, 8));
        bottomPanel.add(formPanel, BorderLayout.CENTER);
        bottomPanel.add(buttonsPanel, BorderLayout.SOUTH);

        add(bottomPanel, BorderLayout.SOUTH);

        addButton.addActionListener(e -> addEmployee());
        updateButton.addActionListener(e -> updateEmployee());
        deleteButton.addActionListener(e -> deleteEmployee());
        clearButton.addActionListener(e -> clearFields());

        employeesTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                fillFieldsFromSelectedRow();
            }
        });
    }
    
@Override
public void addNotify() {
    super.addNotify();

    SwingUtilities.getRootPane(this).setDefaultButton(addButton);
}

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 300, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents
@SuppressWarnings("unchecked")
// <editor-fold defaultstate="collapsed" desc="Generated Code">

// </editor-fold>

    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables

    private void loadEmployees() {

        tableModel.setRowCount(0);
        ArrayList<All_Employees> employees =adminManager.Get_All_Employees();

        for (All_Employees employee : employees) {
            Object[] row = {employee.getEmployee_ID(),employee.getName(),employee.getPhone_No(),employee.getUsername(),employee.getRole()};
            tableModel.addRow(row);
        }
    }

    private void addEmployee() {

        try {
            String name = nameField.getText().trim();
            String phone = phoneField.getText().trim();
            String username = usernameField.getText().trim();
            String password = new String(passwordField.getPassword());

            int id = Integer.parseInt(idField.getText().trim());
            if (password.isEmpty()) {
                throw new IllegalArgumentException("Password cannot be empty");
            }

            adminManager.Add_Employee(name,phone,id,Employee_Role.EMPLOYEE,username,password);
            
            files.Save_Employees();
            loadEmployees();
            clearFields();

            JOptionPane.showMessageDialog(this,"Employee Added Successfully");

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(this,"Employee ID must be a valid number");

        } catch (IllegalArgumentException | SecurityException | IOException ex) {

            JOptionPane.showMessageDialog(this,ex.getMessage(),"Error",JOptionPane.ERROR_MESSAGE);
        }
    }


private void updateEmployee() {

    try {
        int newID = Integer.parseInt(idField.getText().trim());

        String name = nameField.getText().trim();
        String phone = phoneField.getText().trim();

        Employee_Role newRole =(Employee_Role) roleCombo.getSelectedItem();

        if (name.isEmpty() || phone.isEmpty()) {
            JOptionPane.showMessageDialog(this,"Please fill all fields.");
            return;
        }

        if (newRole == null) {
            JOptionPane.showMessageDialog(this,"Please select a role.");
            return;
        }

        //UpdateEmployee Calling
   String username = usernameField.getText().trim();
   String password = new String(passwordField.getPassword());
   adminManager.Update_Employee(name,phone,selectedEmployeeOldID,newID,newRole,username,password);

        files.Save_Employees();

        loadEmployees();
        clearFields();

        JOptionPane.showMessageDialog(this,"Employee Updated Successfully!");
    } 
    catch (NumberFormatException e) {

        JOptionPane.showMessageDialog(this,"Employee ID must be a number.");

    } 
    catch (IllegalArgumentException e) {
        JOptionPane.showMessageDialog(this,e.getMessage());
    }
    catch (IOException e) {
        JOptionPane.showMessageDialog(this,"Error saving employee data: " + e.getMessage());
    }
}

    private void deleteEmployee() {

        try {
            int id = Integer.parseInt(idField.getText().trim());

            All_Employees selectedEmployee = null;

            for (All_Employees employee : adminManager.Get_All_Employees()) {

                if (employee.getEmployee_ID() == id) {
                    selectedEmployee = employee;
                    break;
                }
            }

            if (selectedEmployee == null) {
                throw new IllegalArgumentException("Employee Not Found");
            }

            if (selectedEmployee.getRole() == Employee_Role.ADMIN) {
                throw new IllegalArgumentException("Admin accounts cannot be deleted from this panel");
            }

            int choice = JOptionPane.showConfirmDialog(this,"Are you sure you want to delete this employee?","Confirm Delete",JOptionPane.YES_NO_OPTION);

            if (choice != JOptionPane.YES_OPTION) {
                return;
            }

            adminManager.Delete_Employee(id);

            files.Save_Employees();

            loadEmployees();
            clearFields();

            JOptionPane.showMessageDialog(this,"Employee Deleted Successfully");

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(this,"Employee ID must be a valid number");
            
        } catch (IllegalArgumentException | SecurityException | IOException ex) {

            JOptionPane.showMessageDialog(this,ex.getMessage(),"Error",JOptionPane.ERROR_MESSAGE);
        }
    }

    private void fillFieldsFromSelectedRow() {

        int selectedRow = employeesTable.getSelectedRow();
        if (selectedRow == -1) {
            return;
        }
        
           selectedEmployeeOldID = Integer.parseInt(tableModel.getValueAt(selectedRow, 0).toString());

        idField.setText(tableModel.getValueAt(selectedRow, 0).toString());

        nameField.setText(tableModel.getValueAt(selectedRow, 1).toString());

        phoneField.setText(tableModel.getValueAt(selectedRow, 2).toString());

        usernameField.setText(tableModel.getValueAt(selectedRow, 3).toString());

        roleCombo.setSelectedItem(  Employee_Role.valueOf(tableModel.getValueAt(selectedRow, 4).toString()));

        passwordField.setText("");
    }

    private void clearFields() {

        idField.setText("");
        nameField.setText("");
        phoneField.setText("");
        usernameField.setText("");
        passwordField.setText("");

        roleCombo.setSelectedItem(Employee_Role.EMPLOYEE);

        employeesTable.clearSelection();
        selectedEmployeeOldID = 0;
    }
}

