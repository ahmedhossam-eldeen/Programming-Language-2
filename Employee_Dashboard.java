package gui;

import com.mycompany.car_wash_management_system.*;
import java.awt.*;
import java.util.function.Function;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
public class Employee_Dashboard extends javax.swing.JFrame {

    private All_Employees loggedInEmployee;
    private Services_Management services;

    private Wash_Order_Management orders;
    private Admin adminManager;
    private Files_Management files;

    private JPanel sidebar;
    private JPanel contentPanel;
    private JScrollPane contentScroll;

public Employee_Dashboard(All_Employees employee,Services_Management services,Wash_Order_Management orders,Admin adminManager,Files_Management files) {

    if (employee == null || services == null|| orders == null || adminManager == null|| files == null) {
        throw new IllegalArgumentException("System Components Cannot Be Null");
    }
    this.loggedInEmployee = employee;
    this.services = services;
    this.orders = orders;
    this.adminManager = adminManager;
    this.files = files;

    initComponents();
    buildDashboard();
}

    private void buildDashboard() {
        getContentPane().removeAll();
        setLayout(new BorderLayout());

        sidebar = new JPanel();
        sidebar.setBackground(new Color(0, 0, 51));
        sidebar.setPreferredSize(new Dimension(230, 0));
        sidebar.setLayout(new GridLayout(5, 1, 0, 10));
        sidebar.setBorder(BorderFactory.createEmptyBorder(25, 15, 25, 15));

        JLabel logo = new JLabel("CAR WASH SYSTEM",SwingConstants.CENTER);

        logo.setForeground(Color.WHITE);
        logo.setFont(new Font("Segoe UI", Font.BOLD, 19));
        sidebar.add(logo);
        addMenuButton("New Order", this::showNewOrder);
        addMenuButton("My Orders", this::showMyOrders);
        addMenuButton("My Profile", this::showMyProfile);
        addMenuButton("Logout", this::logout);

 
        contentPanel = new JPanel(new BorderLayout());
        contentPanel.setBackground(new Color(245, 247, 250));
        contentPanel.setBorder(BorderFactory.createEmptyBorder(25, 30, 25, 30));
        contentScroll = new JScrollPane(contentPanel);
        contentScroll.setBorder(null);
        contentScroll.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        contentScroll.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);

        add(sidebar, BorderLayout.WEST);
        add(contentScroll, BorderLayout.CENTER);

        showNewOrder();
        setTitle("Car Wash - Employee Dashboard");
        setSize(1100, 700);
        setLocationRelativeTo(null);
        revalidate();
        repaint();
    }

    private void addMenuButton(String title, Runnable action) {

        JButton button = new JButton(title);
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setForeground(Color.WHITE);
        button.setBackground(new Color(20, 40, 90));
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.addActionListener(e -> action.run());
        sidebar.add(button);
    }

private void showNewOrder() {

    contentPanel.removeAll();
    contentPanel.setLayout(new BorderLayout(15, 15));
    contentPanel.setBackground(new Color(245, 247, 250));

    JPanel headerPanel = new JPanel(new BorderLayout());
    headerPanel.setOpaque(false);

    JLabel title = new JLabel("Create New Order");
    title.setFont(new java.awt.Font("Segoe UI", 1, 24));
    title.setForeground(new Color(25, 42, 86));

    JLabel subtitle = new JLabel("Register customer information and create a new order");
    subtitle.setFont(new java.awt.Font("Segoe UI", 0, 12));
    subtitle.setForeground(new Color(120, 130, 145));

    JPanel titleContainer = new JPanel();
    titleContainer.setLayout(new BoxLayout(titleContainer, BoxLayout.Y_AXIS));
    titleContainer.setOpaque(false);
    titleContainer.add(title);
    titleContainer.add(Box.createVerticalStrut(5));
    titleContainer.add(subtitle);

    headerPanel.add(titleContainer, BorderLayout.WEST);
    headerPanel.setBorder(
            BorderFactory.createEmptyBorder(0, 0, 5, 0)
    );

    JTextField customerNameField = new JTextField();
    JTextField phoneField = new JTextField();
    JTextField plateField = new JTextField();
    JTextField colorField = new JTextField();

    JTextField[] fields = {customerNameField,phoneField,plateField,colorField};

    for (JTextField field : fields) {
        field.setFont(new java.awt.Font("Segoe UI", 0, 13));
        field.setPreferredSize(new Dimension(220, 36));
        field.setBorder(BorderFactory.createCompoundBorder(
              BorderFactory.createLineBorder(new Color(220, 225, 235)),
              BorderFactory.createEmptyBorder(5, 10, 5, 10)));
    }

    java.util.ArrayList<Services> availableServices =services.Get_All_Services();

    JComboBox<String> serviceCombo = new JComboBox<>();

    serviceCombo.setFont(new java.awt.Font("Segoe UI", 0, 13));
    serviceCombo.setPreferredSize(new Dimension(220, 36));

    for (Services service : availableServices) {
        serviceCombo.addItem(service.getService_Name()+ " - "+ service.getPrice()+ " EGP");
    }

    JPanel formPanel = new JPanel(new GridLayout(0, 2, 18, 16));
    formPanel.setBackground(Color.WHITE);
    formPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(230, 233, 240)),
            BorderFactory.createEmptyBorder(25, 25, 25, 25)));

    Function<String, JLabel> createLabel = text -> {
        JLabel label = new JLabel(text);
        label.setFont(new java.awt.Font("Segoe UI", 1, 12));
        label.setForeground(new Color(75, 85, 105));
        return label;
    };

    formPanel.add(createLabel.apply("Customer Name"));
    formPanel.add(createLabel.apply("Phone Number"));
    formPanel.add(customerNameField);
    formPanel.add(phoneField);
    formPanel.add(createLabel.apply("Car Plate Number"));
    formPanel.add(createLabel.apply("Car Color"));
    formPanel.add(plateField);
    formPanel.add(colorField);
    formPanel.add(createLabel.apply("Select Service"));
    formPanel.add(new JLabel(""));
    formPanel.add(serviceCombo);
    formPanel.add(new JLabel(""));

    JButton createButton = new JButton("Create Order");
    getRootPane().setDefaultButton(createButton);

    createButton.setFont(new java.awt.Font("Segoe UI", 1, 13));
    createButton.setForeground(Color.WHITE);
    createButton.setBackground(new Color(37, 99, 235));
    createButton.setFocusPainted(false);
    createButton.setBorderPainted(false);
    createButton.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
    createButton.setPreferredSize(new Dimension(160, 40));

    createButton.addActionListener(e -> {
        try {
            if (!(loggedInEmployee instanceof Employees)) {
                throw new IllegalStateException("Invalid Employee Account");
            }

            int selectedIndex = serviceCombo.getSelectedIndex();
            if (selectedIndex == -1) {
                JOptionPane.showMessageDialog(this,"Please Select A Service!","Missing Service",JOptionPane.WARNING_MESSAGE);
                return;
            }

            Services selectedService =availableServices.get(selectedIndex);
            Employees employee = (Employees) loggedInEmployee;
            Customers customer = employee.Customer_Registration(customerNameField.getText().trim(),phoneField.getText().trim(),plateField.getText().trim(),colorField.getText().trim());
            Wash_Order newOrder = new Wash_Order(customer,selectedService,employee);

            orders.Add_Order(newOrder);
            files.Save_Orders();
            JOptionPane.showMessageDialog(this,"Order Created Successfully!\nOrder ID: "+ newOrder.getOrder_ID(),"Success",JOptionPane.INFORMATION_MESSAGE);

            customerNameField.setText("");
            phoneField.setText("");
            plateField.setText("");
            colorField.setText("");

            if (serviceCombo.getItemCount() > 0) {
                serviceCombo.setSelectedIndex(0);
            }

        } catch (IllegalArgumentException ex) {

            JOptionPane.showMessageDialog(this,ex.getMessage(),"Invalid Data",JOptionPane.WARNING_MESSAGE);

        } catch (java.io.IOException ex) {

            JOptionPane.showMessageDialog(this,"Order was added, but could not be saved!\n"+ ex.getMessage(),"File Error",JOptionPane.ERROR_MESSAGE);

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(this,ex.getMessage(),"Error",JOptionPane.ERROR_MESSAGE);
        }
    }
   );

    JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
    buttonPanel.setOpaque(false);
    buttonPanel.add(createButton);

    JPanel mainPanel = new JPanel(new BorderLayout(15, 20));
    
    mainPanel.setOpaque(false);
    mainPanel.add(headerPanel, BorderLayout.NORTH);
    mainPanel.add(formPanel, BorderLayout.CENTER);
    mainPanel.add(buttonPanel, BorderLayout.SOUTH);
    mainPanel.setBorder(
    BorderFactory.createEmptyBorder(10, 5, 10, 5)
    );

    contentPanel.add(mainPanel, BorderLayout.CENTER);
    refreshContent();
}

private void showMyOrders() {

    contentPanel.removeAll();
    contentPanel.setLayout(new BorderLayout(15, 15));
    getRootPane().setDefaultButton(null);

    JLabel title = new JLabel("My Orders");
    title.setFont(new Font("Segoe UI", 1, 24));
    title.setForeground(new Color(25, 42, 86));

    JLabel subtitle = new JLabel("View and manage your assigned orders");
    subtitle.setFont(new Font("Segoe UI", 0, 12));
    subtitle.setForeground(new Color(120, 130, 145));

    JPanel header = new JPanel();
    header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
    header.setOpaque(false);
    header.add(title);
    header.add(Box.createVerticalStrut(5));
    header.add(subtitle);

    String[] columns = {"Order ID", "Customer Name", "Phone","Service", "Price", "Order Date","Wash Status", "Payment Status"};

    DefaultTableModel model = new DefaultTableModel(columns, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };

    JTable ordersTable = new JTable(model);
    ordersTable.setFont(new Font("Segoe UI", 0, 12));
    ordersTable.setRowHeight(32);
    ordersTable.setSelectionBackground(new Color(219, 234, 254));
    ordersTable.setSelectionForeground(Color.BLACK);
    ordersTable.getTableHeader().setFont(new Font("Segoe UI", 1, 12));
    ordersTable.getTableHeader().setBackground(new Color(230, 237, 248));
    ordersTable.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
    ordersTable.setSelectionMode(
        javax.swing.ListSelectionModel.SINGLE_SELECTION
    );

    Runnable loadOrders = () -> {

        model.setRowCount(0);
        int employeeID = loggedInEmployee.getEmployee_ID();

        for (Wash_Order order : orders.Get_All_Orders()) {

            if (order.getEmployee().getEmployee_ID() == employeeID) {

                model.addRow(new Object[]{order.getOrder_ID(),order.getCustomer().getCustomer_Name(),order.getCustomer().getPhone_No(),order.getService().getService_Name(),order.getOrder_Price() + " EGP",order.getOrder_Date().format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")),order.getWash_status(),order.getPayment_status()});
            }
        }
    };

    JButton updateStatusButton = new JButton("Update Wash Status");
    updateStatusButton.setFont(new Font("Segoe UI", 1, 12));
    updateStatusButton.setForeground(Color.WHITE);
    updateStatusButton.setBackground(new Color(37, 99, 235));
    updateStatusButton.setFocusPainted(false);
    updateStatusButton.setBorderPainted(false);
    updateStatusButton.setCursor(new Cursor(Cursor.HAND_CURSOR));

    updateStatusButton.addActionListener(e -> {

        int selectedRow = ordersTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this,"Please select an order first.");
            return;
        }

        int orderID = (int) model.getValueAt(selectedRow, 0);
        Wash_Order selectedOrder = orders.Search_Order_By_ID(orderID);

        if (selectedOrder == null) {
            JOptionPane.showMessageDialog(this, "Order not found.");
            return;
        }

        Wash_Order.Wash_Status currentStatus =selectedOrder.getWash_status();

        Wash_Order.Wash_Status[] availableStatuses;

        if (currentStatus == Wash_Order.Wash_Status.WAITING) {
            availableStatuses = new Wash_Order.Wash_Status[]{
                Wash_Order.Wash_Status.IN_PROGRESS,
                Wash_Order.Wash_Status.CANCELLED
            };

        } else if (currentStatus == Wash_Order.Wash_Status.IN_PROGRESS) {
            availableStatuses = new Wash_Order.Wash_Status[]{
                Wash_Order.Wash_Status.COMPLETED,
                Wash_Order.Wash_Status.CANCELLED
            };

        } else {

            JOptionPane.showMessageDialog(this,"This order cannot be updated anymore.");
            return;
        }

        Wash_Order.Wash_Status newStatus =
            (Wash_Order.Wash_Status) JOptionPane.showInputDialog(this,"Current Status: " + currentStatus+ "\nChoose the new status:","Update Wash Status",JOptionPane.QUESTION_MESSAGE,null,availableStatuses,availableStatuses[0]);

        if (newStatus == null) {
            return;
        }

        try {
            selectedOrder.Update_Wash_Status(newStatus);
            files.Save_Orders();
            loadOrders.run();
            JOptionPane.showMessageDialog(this,"Wash status updated successfully!");

        } catch (IllegalArgumentException |IllegalStateException ex) {

            JOptionPane.showMessageDialog(this,ex.getMessage(),"Update Error",JOptionPane.ERROR_MESSAGE);

        } catch (java.io.IOException ex) {
            JOptionPane.showMessageDialog(this,"Failed to save order: " + ex.getMessage(),"File Error",JOptionPane.ERROR_MESSAGE);
        }
    });

    JButton paymentButton = new JButton("Confirm Payment");
    paymentButton.setFont(new Font("Segoe UI", 1, 12));
    paymentButton.setForeground(Color.WHITE);
    paymentButton.setBackground(new Color(22, 163, 74));
    paymentButton.setFocusPainted(false);
    paymentButton.setBorderPainted(false);
    paymentButton.setCursor(new Cursor(Cursor.HAND_CURSOR));

    paymentButton.addActionListener(e -> {

        int selectedRow = ordersTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this,"Please select an order first.");
            return;
        }

        int orderID = (int) model.getValueAt(selectedRow, 0);
        Wash_Order selectedOrder = orders.Search_Order_By_ID(orderID);
        if (selectedOrder == null) {
            JOptionPane.showMessageDialog(this, "Order not found.");
            return;
        }

        int confirmation = JOptionPane.showConfirmDialog(this,"Confirm that you received "+ selectedOrder.getOrder_Price() + " EGP?","Confirm Payment",JOptionPane.YES_NO_OPTION);

        if (confirmation != JOptionPane.YES_OPTION) {
            return;
        }

        try {
            selectedOrder.Update_Payment_Status();
            files.Save_Orders();
            loadOrders.run();
            JOptionPane.showMessageDialog(this,"Payment confirmed successfully!");

        } catch (IllegalStateException ex) {

            JOptionPane.showMessageDialog(this,ex.getMessage(),"Payment Error",JOptionPane.ERROR_MESSAGE);

        } catch (java.io.IOException ex) {
            JOptionPane.showMessageDialog(this,"Failed to save payment: " + ex.getMessage(),"File Error",JOptionPane.ERROR_MESSAGE);
        }
    });

    JButton refreshButton = new JButton("Refresh");
    refreshButton.setFont(new Font("Segoe UI", 1, 12));
    refreshButton.setForeground(Color.WHITE);
    refreshButton.setBackground(new Color(100, 116, 139));
    refreshButton.setFocusPainted(false);
    refreshButton.setBorderPainted(false);
    refreshButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
    refreshButton.addActionListener(e -> loadOrders.run());


    JPanel buttonsPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
    buttonsPanel.setOpaque(false);
    buttonsPanel.add(updateStatusButton);
    buttonsPanel.add(paymentButton);
    buttonsPanel.add(refreshButton);

    JPanel topPanel = new JPanel(new BorderLayout());
    topPanel.setOpaque(false);
    topPanel.add(header, BorderLayout.WEST);

    JScrollPane tableScroll = new JScrollPane(ordersTable);
    tableScroll.setBorder(BorderFactory.createLineBorder(new Color(225, 230, 238)));

    JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
    mainPanel.setOpaque(false);
    mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 5, 10, 5));

    mainPanel.add(topPanel, BorderLayout.NORTH);
    mainPanel.add(tableScroll, BorderLayout.CENTER);
    mainPanel.add(buttonsPanel, BorderLayout.SOUTH);

    contentPanel.add(mainPanel, BorderLayout.CENTER);
    loadOrders.run();
    refreshContent();
}

private void showMyProfile() {

    contentPanel.removeAll();
    contentPanel.setLayout(new BorderLayout(20, 20));
    getRootPane().setDefaultButton(null);

    JLabel title = new JLabel("My Profile");
    title.setFont(new Font("Segoe UI", Font.BOLD, 26));
    title.setForeground(new Color(25, 42, 86));

    JLabel subtitle = new JLabel("View your personal and account information");
    subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 12));
    subtitle.setForeground(new Color(120, 130, 145));

    JPanel header = new JPanel();
    header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
    header.setOpaque(false);
    header.add(title);
    header.add(Box.createVerticalStrut(5));
    header.add(subtitle);

    JPanel profileCard = new JPanel();
    profileCard.setLayout(new BoxLayout(profileCard, BoxLayout.Y_AXIS));
    profileCard.setBackground(Color.WHITE);
    profileCard.setBorder(
        BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(new Color(225, 230, 238)),BorderFactory.createEmptyBorder(25, 30, 25, 30)));

    JLabel profileIcon = new JLabel("EMPLOYEE");
    profileIcon.setFont(new Font("Segoe UI", Font.BOLD, 13));
    profileIcon.setForeground(new Color(37, 99, 235));
    profileIcon.setAlignmentX(Component.LEFT_ALIGNMENT);

    profileCard.add(profileIcon);
    profileCard.add(Box.createVerticalStrut(20));

    addProfileField(profileCard,"Employee Name",loggedInEmployee.getName());
    addProfileField(profileCard,"Employee ID",String.valueOf(loggedInEmployee.getEmployee_ID()));
    addProfileField(profileCard,"Phone Number",loggedInEmployee.getPhone_No());
    addProfileField(profileCard,"Username",loggedInEmployee.getUsername());
    addProfileField(profileCard,"Role",loggedInEmployee.getRole().toString());

    JPanel mainPanel = new JPanel(new BorderLayout(15, 20));
    mainPanel.setOpaque(false);
    mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 5, 10, 5));
    mainPanel.add(header, BorderLayout.NORTH);
    mainPanel.add(profileCard, BorderLayout.CENTER);
    
    contentPanel.add(mainPanel, BorderLayout.CENTER);
    refreshContent();
}


private void addProfileField(JPanel panel,String labelText,String valueText) {

    JLabel label = new JLabel(labelText);
    label.setFont(new Font("Segoe UI", Font.BOLD, 12));
    label.setForeground(new Color(120, 130, 145));
    label.setAlignmentX(Component.LEFT_ALIGNMENT);

    JLabel value = new JLabel(valueText == null ? "Not Available" : valueText);
    value.setFont(new Font("Segoe UI", Font.PLAIN, 15));
    value.setForeground(new Color(30, 41, 59));
    value.setAlignmentX(Component.LEFT_ALIGNMENT);

    panel.add(label);
    panel.add(Box.createVerticalStrut(5));
    panel.add(value);
    panel.add(Box.createVerticalStrut(20));

}

    private void refreshContent() {

        contentPanel.revalidate();
        contentPanel.repaint();
        contentScroll.revalidate();
        contentScroll.repaint();
    }


private void logout() {
    dispose();
    new gui.Car_Wash_Management_System(adminManager,services,orders,files).setVisible(true);
}
    // </editor-fold>
    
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

}
