
package gui;

import com.mycompany.car_wash_management_system.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.IOException;

public class Service_Panel extends JPanel {

    private Services_Management services;
    private Files_Management files;
    private JTextField idField;
    private JTextField nameField;
    private JTextField priceField;
    private JTextField durationField;
    private JButton addButton;
    private JTable table;
    private DefaultTableModel model;

    public Service_Panel(Services_Management services,Files_Management files) {

        if (services == null || files == null) {
            throw new IllegalArgumentException("Invalid Services Data");
        }

        this.services = services;
        this.files = files;

        initComponents();
        buildPanel();
        loadServices();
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

    private void buildPanel() {

        setLayout(new BorderLayout(15, 15));
        setBackground(new Color(245, 247, 250));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel title = new JLabel("Services Management");
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));
        add(title, BorderLayout.NORTH);

        model = new DefaultTableModel(new String[]{"Service ID", "Service Name", "Price", "Duration"},0)
        {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(model);
        table.setRowHeight(28);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        JScrollPane tableScroll = new JScrollPane(table);

        JPanel form = new JPanel(new GridLayout(4, 2, 10, 10));
        form.setBackground(Color.WHITE);
        form.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        idField = new JTextField();
        nameField = new JTextField();
        priceField = new JTextField();
        durationField = new JTextField();

        form.add(new JLabel("Service ID:"));
        form.add(idField);
        
        form.add(new JLabel("Service Name:"));
        form.add(nameField);

        form.add(new JLabel("Price:"));
        form.add(priceField);

        form.add(new JLabel("Duration (minutes):"));
        form.add(durationField);

        addButton = new JButton("Add Service");
        JButton editButton = new JButton("Edit Service");
        JButton deleteButton = new JButton("Delete Service");
        JButton clearButton = new JButton("Clear");

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        buttons.setOpaque(false);

        buttons.add(addButton);
        buttons.add(editButton);
        buttons.add(deleteButton);
        buttons.add(clearButton);

        JPanel bottom = new JPanel(new BorderLayout(10, 10));
        bottom.setOpaque(false);

        bottom.add(form, BorderLayout.CENTER);
        bottom.add(buttons, BorderLayout.SOUTH);

        add(tableScroll, BorderLayout.CENTER);
        add(bottom, BorderLayout.SOUTH);

        addButton.addActionListener(e -> addService());
        editButton.addActionListener(e -> editService());
        deleteButton.addActionListener(e -> deleteService());
        clearButton.addActionListener(e -> clearFields());

        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                fillFieldsFromSelectedRow();
            }
        });
    }

    private void loadServices() {

        model.setRowCount(0);

        for (Services service : services.Get_All_Services()) {
            model.addRow(new Object[]{
                service.getService_ID(),
                service.getService_Name(),
                service.getPrice(),
                service.getDuration()
            });
        }
    }

    private void addService() {

        try {
            int id = Integer.parseInt(idField.getText().trim());
            String name = nameField.getText().trim();
            double price = Double.parseDouble(priceField.getText().trim());
            int duration = Integer.parseInt(durationField.getText().trim());
            int oldSize = services.Get_All_Services().size();

            services.Add_Services(name, price, duration, id);

            if (services.Get_All_Services().size() == oldSize) {
                JOptionPane.showMessageDialog(this, "Service ID Already Exists!");
                return;
            }

            saveData();
            loadServices();
            clearFields();

            JOptionPane.showMessageDialog(this, "Service Added Successfully!");

        } 
        catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(this,"Please Enter Valid Numeric Values!","Invalid Data",JOptionPane.ERROR_MESSAGE);

        }
        catch (IllegalArgumentException | IOException ex) {

            JOptionPane.showMessageDialog(this,ex.getMessage(),"Error",JOptionPane.ERROR_MESSAGE);
        }
    }

    private void editService() {

        try {
            int id = Integer.parseInt(idField.getText().trim());
            String name = nameField.getText().trim();
            double price = Double.parseDouble(priceField.getText().trim());
            int duration = Integer.parseInt(durationField.getText().trim());

            Services existing = services.Service_Search_Using_ID(id);

            if (existing == null) {
                JOptionPane.showMessageDialog(this, "Service Not Found!");
                return;
            }

            services.Edit_Services(name, price, duration, id);
            
            saveData();
            loadServices();
            clearFields();

            JOptionPane.showMessageDialog(this, "Service Updated Successfully!");

        } 
        catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(this,"Please Enter Valid Numeric Values!","Invalid Data",JOptionPane.ERROR_MESSAGE);

        }
        catch (IllegalArgumentException | IOException ex) {

            JOptionPane.showMessageDialog(this,ex.getMessage(),"Error",JOptionPane.ERROR_MESSAGE);
        }
    }

    private void deleteService() {

        try {
            int id = Integer.parseInt(idField.getText().trim());
            Services existing = services.Service_Search_Using_ID(id);
            
            if (existing == null) {
                JOptionPane.showMessageDialog(this, "Service Not Found!");
                return;
            }

            int choice = JOptionPane.showConfirmDialog(this,"Are you sure you want to delete this service?","Confirm Delete",JOptionPane.YES_NO_OPTION
            );

            if (choice != JOptionPane.YES_OPTION) {
                return;
            }

            services.Delete_Services(id);

            saveData();
            loadServices();
            clearFields();

            JOptionPane.showMessageDialog(this, "Service Deleted Successfully!");

        } 
        catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(this,"Please Enter A Valid Service ID!","Invalid Data",JOptionPane.ERROR_MESSAGE);

        }
        catch (IllegalArgumentException | IOException ex) {

            JOptionPane.showMessageDialog(this,ex.getMessage(),"Error",JOptionPane.ERROR_MESSAGE);
        }
    }

    private void fillFieldsFromSelectedRow() {

        int row = table.getSelectedRow();
        
        if (row == -1) {
            return;
        }

        idField.setText(model.getValueAt(row, 0).toString());
        nameField.setText(model.getValueAt(row, 1).toString());
        priceField.setText(model.getValueAt(row, 2).toString());
        durationField.setText(model.getValueAt(row, 3).toString());
    }

    private void clearFields() {

        idField.setText("");
        nameField.setText("");
        priceField.setText("");
        durationField.setText("");

        table.clearSelection();
    }

    private void saveData() throws IOException {
        files.Save_Services();
    }
    
@Override
public void addNotify() {
    super.addNotify();

    SwingUtilities.getRootPane(this).setDefaultButton(addButton);
}

    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}
