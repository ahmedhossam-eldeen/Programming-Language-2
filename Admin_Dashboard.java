
package gui;

import com.mycompany.car_wash_management_system.*;
import javax.swing.*;
import java.awt.*;
import com.mycompany.car_wash_management_system.Reports;
import com.mycompany.car_wash_management_system.gui.Reports_Panel;
public class Admin_Dashboard extends javax.swing.JFrame {

    private All_Employees loggedInEmployee;
    private Services_Management services;
    private Wash_Order_Management orders;
    private Admin adminManager;
    private Files_Management files;
    private JPanel sidebar;
    private JPanel contentPanel;
    private JScrollPane contentScroll;

public Admin_Dashboard(All_Employees employee,Services_Management services,Wash_Order_Management orders,Admin adminManager,Files_Management files) {

    if (employee == null || services == null|| orders == null || adminManager == null|| files == null) {
        throw new IllegalArgumentException("Invalid Dashboard Data");
    }

    this.loggedInEmployee = employee;
    this.services = services;
    this.orders = orders;
    this.adminManager = adminManager;
    this.files = files;

    initComponents();
    buildDashboard();
    setTitle("Car Wash - Admin Dashboard");
    setSize(1100, 700);
    setLocationRelativeTo(null);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
}

    private void buildDashboard() {

        getContentPane().removeAll();
        setLayout(new BorderLayout());
        sidebar = new JPanel();
        sidebar.setBackground(new Color(0, 0, 51));
        sidebar.setPreferredSize(new Dimension(230, 0));
        sidebar.setLayout(new GridLayout(7, 1, 0, 10));
        sidebar.setBorder(
                BorderFactory.createEmptyBorder(25, 15, 25, 15)
        );

        JLabel logo = new JLabel("CAR WASH SYSTEM",SwingConstants.CENTER);

        logo.setForeground(Color.WHITE);
        logo.setFont(new Font("Segoe UI", Font.BOLD, 19));
        sidebar.add(logo);

        addMenuButton("Dashboard", this::showHome);
        addMenuButton("Services Management", this::showServices);
        addMenuButton("Employees Management", this::showEmployees);
        addMenuButton("Orders Management", this::showOrders);
        addMenuButton("Reports", this::showReports);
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
        showHome();
        setTitle("Car Wash - Admin Dashboard");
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

    private void showHome() {

        contentPanel.removeAll();
        contentPanel.setLayout(new BorderLayout(15, 25));
        JPanel header = new JPanel(new GridLayout(2, 1));
        header.setOpaque(false);
        JLabel title = new JLabel("Admin Dashboard");
        title.setFont(new Font("Segoe UI", Font.BOLD, 30));

        JLabel welcomeLabel = new JLabel("Welcome, " + loggedInEmployee.getName());
        welcomeLabel.setFont(new Font("Segoe UI", Font.PLAIN, 16));

        header.add(title);
        header.add(welcomeLabel);
        JPanel cards = new JPanel(new GridLayout(1, 3, 20, 20));
        cards.setOpaque(false);
        cards.add(createCard("Total Services",String.valueOf(services.Get_All_Services().size()))); 
        
        cards.add(createCard("Total Employees",String.valueOf(adminManager.Get_All_Employees().size())));
        
        cards.add(createCard("Total Orders",String.valueOf(orders.Get_All_Orders().size())));
        

        contentPanel.add(header, BorderLayout.NORTH);
        contentPanel.add(cards, BorderLayout.CENTER);
        refreshContent();
    }

    private JPanel createCard(String title, String value) {

        JPanel card = new JPanel(new GridLayout(2, 1, 5, 5));
        card.setBackground(Color.WHITE);
        card.setBorder(
        BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(new Color(220, 225, 235)),
        BorderFactory.createEmptyBorder(20, 20, 20, 20)));

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        titleLabel.setForeground(new Color(70, 80, 100));

        JLabel valueLabel = new JLabel(value);
        valueLabel.setFont(new Font("Segoe UI", Font.BOLD, 25));
        valueLabel.setForeground(new Color(0, 0, 80));

        card.add(titleLabel);
        card.add(valueLabel);
        return card;
    }

private void showServices() {

    contentPanel.removeAll();
    contentPanel.setLayout(new BorderLayout());
    contentPanel.add(new Service_Panel(services, files),BorderLayout.CENTER);
    refreshContent();
}

private void showEmployees() {

    contentPanel.removeAll();
    contentPanel.setLayout(new BorderLayout());
    contentPanel.add(new Employees_Panel(adminManager, files),BorderLayout.CENTER);
    refreshContent();
}

private void showOrders() {

    contentPanel.removeAll();
    contentPanel.setLayout(new BorderLayout());
    contentPanel.add(new Orders_Panel(orders, files),BorderLayout.CENTER);
    refreshContent();
}



private void showReports() {

    contentPanel.removeAll();
    contentPanel.setLayout(new BorderLayout());
    Reports reports = new Reports(orders, services);
    contentPanel.add(new Reports_Panel(reports),BorderLayout.CENTER);
    refreshContent();
}


    private void showPlaceholder(String pageTitle) {

        contentPanel.removeAll();
        contentPanel.setLayout(new BorderLayout());
        JLabel title = new JLabel(pageTitle);
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        contentPanel.add(title, BorderLayout.NORTH);
        refreshContent();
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

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 371, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 300, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}
