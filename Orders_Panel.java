package gui;

import com.mycompany.car_wash_management_system.Wash_Order;
import com.mycompany.car_wash_management_system.Wash_Order_Management;
import com.mycompany.car_wash_management_system.Files_Management;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.io.IOException;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class Orders_Panel extends JPanel {
    
    private Wash_Order_Management orders;
    private Files_Management files;
    private JTable ordersTable;
    private DefaultTableModel tableModel;
    private JTextField searchField;
    private JButton searchButton;
    private JButton showAllButton;
    private JButton deleteButton;
    private JButton clearButton;
    private DateTimeFormatter dateFormatter =DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");


    public Orders_Panel(Wash_Order_Management orders,Files_Management files) {
        if (orders == null || files == null) {
            throw new IllegalArgumentException("Orders and Files are required.");
        }
        
        this.orders = orders;
        this.files = files;

        initComponents();
        buildPanel();
        loadOrders();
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


    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables


    // Build Orders Panel
    private void buildPanel() {

        setLayout(new BorderLayout(10, 10));

        JLabel title = new JLabel("Orders Management");
        title.setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 24));

        JPanel titlePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        titlePanel.add(title);

        add(titlePanel, BorderLayout.NORTH);

        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));

        searchField = new JTextField(15);
        searchButton = new JButton("Search");
        showAllButton = new JButton("Show All");

        searchPanel.add(new JLabel("Order ID:"));
        searchPanel.add(searchField);
        searchPanel.add(searchButton);
        searchPanel.add(showAllButton);

        // Orders Table
        String[] columns = {"Order ID","Customer Name","Phone","Service","Employee","Price","Order Date","Wash Status","Payment Status"};

        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        ordersTable = new JTable(tableModel);
        ordersTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        JScrollPane tableScroll = new JScrollPane(ordersTable);

        JPanel centerPanel = new JPanel(new BorderLayout(5, 5));
        centerPanel.add(searchPanel, BorderLayout.NORTH);
        centerPanel.add(tableScroll, BorderLayout.CENTER);

        add(centerPanel, BorderLayout.CENTER);

        JPanel controlPanel = new JPanel(
            new FlowLayout(FlowLayout.LEFT, 10, 10)
        );

        deleteButton = new JButton("Delete Order");
        clearButton = new JButton("Clear Search");

        controlPanel.add(deleteButton);
        controlPanel.add(clearButton);

        add(controlPanel, BorderLayout.SOUTH);

        searchButton.addActionListener(e -> searchOrder());

        showAllButton.addActionListener(e -> loadOrders());

        deleteButton.addActionListener(e -> deleteOrder());

        clearButton.addActionListener(e -> {searchField.setText("");loadOrders();});
        
        searchField.addActionListener(e -> searchOrder());
    }

    private void loadOrders() {

        tableModel.setRowCount(0);
        ArrayList<Wash_Order> allOrders = orders.Get_All_Orders();

        for (Wash_Order order : allOrders) {
            addOrderToTable(order);
        }
    }

    private void addOrderToTable(Wash_Order order) {

        tableModel.addRow(new Object[]{order.getOrder_ID(),order.getCustomer().getCustomer_Name(),order.getCustomer().getPhone_No(),order.getService().getService_Name(),order.getEmployee().getName(),order.getOrder_Price(),order.getOrder_Date().format(dateFormatter),order.getWash_status(),order.getPayment_status()});
    }
    
    private void searchOrder() {
        
        try {
            int id = Integer.parseInt(searchField.getText().trim());

            Wash_Order order = orders.Search_Order_By_ID(id);

            tableModel.setRowCount(0);

            if (order == null) {
                JOptionPane.showMessageDialog(this,"Order Not Found.");
                return;
            }

            addOrderToTable(order);

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(this,"Please Enter A Valid Order ID.");

        } catch (IllegalArgumentException e) {

            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    private int getSelectedOrderID() {

        int selectedRow = ordersTable.getSelectedRow();

        if (selectedRow == -1) {
            throw new IllegalStateException("Please Select An Order First.");
        }
        return (int) tableModel.getValueAt(selectedRow, 0);
    }

    private void deleteOrder() {

        try {
            int id = getSelectedOrderID();

            int confirm = JOptionPane.showConfirmDialog(this,"Are You Sure You Want To Delete This Order?","Confirm Delete",JOptionPane.YES_NO_OPTION);

            if (confirm != JOptionPane.YES_OPTION) {
                return;
            }

            orders.Delete_Order(id);
            files.Save_Orders();
            loadOrders();

            JOptionPane.showMessageDialog(this,"Order Deleted Successfully.");

        }
        catch (IllegalStateException | IllegalArgumentException e) {

            JOptionPane.showMessageDialog(this, e.getMessage());

        } 
        catch (IOException e) {

            JOptionPane.showMessageDialog(this,"Error Saving Orders: " + e.getMessage());
        }
    }
}
