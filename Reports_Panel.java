package com.mycompany.car_wash_management_system.gui;

import com.mycompany.car_wash_management_system.Reports;
import com.mycompany.car_wash_management_system.Wash_Order;
import java.awt.*;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;

public class Reports_Panel extends javax.swing.JPanel {

private Reports reports;
private final Color BACKGROUND_COLOR =new Color(244, 246, 250);
private final Color CARD_COLOR =Color.WHITE;
private final Color PRIMARY_COLOR =new Color(57, 117, 198);
private final Color TEXT_COLOR =new Color(37, 51, 74);
private final Color SECONDARY_TEXT =new Color(132, 144, 160);
private final Color BORDER_COLOR =new Color(230, 234, 240);
private final Font TITLE_FONT = new Font("Segoe UI", Font.BOLD, 23);
private final Font SECTION_FONT = new Font("Segoe UI", Font.BOLD, 16);
private final Font NORMAL_FONT = new Font("Segoe UI", Font.PLAIN, 13);
private final Font VALUE_FONT = new Font("Segoe UI", Font.BOLD, 22);

    private JLabel totalOrdersLabel;
    private JLabel totalRevenueLabel;
    private JLabel currentServicesLabel;

    private JSpinner dateSpinner;
    private JLabel dailyOrdersLabel;
    private JLabel dailyRevenueLabel;

    private JComboBox<Wash_Order.Wash_Status> statusComboBox;
    private JLabel statusOrdersLabel;

    private JTextField employeeIDField;
    private JLabel employeeOrdersLabel;

    private JButton refreshButton;

    public Reports_Panel(Reports reports) {

        if (reports == null) {
            throw new IllegalArgumentException("Invalid Reports Object..");
        }

        this.reports = reports;

        initComponents();
        buildPanel();
        loadReports();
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




private void buildPanel() {

    removeAll();
    setLayout(new BorderLayout());
    setBackground(BACKGROUND_COLOR);

    JPanel mainPanel = new JPanel();

    mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));

    mainPanel.setBackground(BACKGROUND_COLOR);

    mainPanel.setBorder(new EmptyBorder(25, 30, 20, 30));


    JLabel titleLabel = new JLabel("Reports & Analytics");

    titleLabel.setFont(TITLE_FONT);
    titleLabel.setForeground(TEXT_COLOR);

    JLabel subtitleLabel = new JLabel("Monitor your car wash business performance");

    subtitleLabel.setFont(NORMAL_FONT);
    subtitleLabel.setForeground(SECONDARY_TEXT);

    JPanel headerPanel = new JPanel();

    headerPanel.setLayout(new BoxLayout(headerPanel, BoxLayout.Y_AXIS));

    headerPanel.setBackground(BACKGROUND_COLOR);

    headerPanel.add(titleLabel);
    headerPanel.add(Box.createVerticalStrut(5));
    headerPanel.add(subtitleLabel);

    headerPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
    
    mainPanel.add(headerPanel);
    mainPanel.add(Box.createVerticalStrut(25));

    JLabel statisticsTitle = createSectionTitle("General Statistics");

    mainPanel.add(statisticsTitle);
    mainPanel.add(Box.createVerticalStrut(12));

    JPanel statisticsPanel = new JPanel(new GridLayout(1, 3, 15, 0));

    statisticsPanel.setBackground(BACKGROUND_COLOR);

    JPanel ordersCard = createStatCard("Total Orders","0",new Color(57, 117, 198));

    totalOrdersLabel = getStatValueLabel(ordersCard);

    JPanel revenueCard = createStatCard("Total Revenue","0.0 EGP",new Color(35, 155, 105));

    totalRevenueLabel = getStatValueLabel(revenueCard);

    JPanel servicesCard = createStatCard("Current Services","0",new Color(137, 91, 199));

    currentServicesLabel = getStatValueLabel(servicesCard);

    statisticsPanel.add(ordersCard);
    statisticsPanel.add(revenueCard);
    statisticsPanel.add(servicesCard);

    statisticsPanel.setAlignmentX(Component.LEFT_ALIGNMENT);

    mainPanel.add(statisticsPanel);
    mainPanel.add(Box.createVerticalStrut(25));

    JPanel dailyCard = createCard();

    dailyCard.setLayout(new BoxLayout(dailyCard, BoxLayout.Y_AXIS));

    dailyCard.add(createSectionTitle("Daily Report"));

    dailyCard.add(Box.createVerticalStrut(8));

    JLabel dailyDescription = new JLabel("Select a date to view its orders and revenue.");

    dailyDescription.setFont(NORMAL_FONT);
    dailyDescription.setForeground(SECONDARY_TEXT);
    dailyCard.add(dailyDescription);
    dailyCard.add(Box.createVerticalStrut(15));

    JPanel datePanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));

    datePanel.setBackground(CARD_COLOR);

    JLabel dateLabel = new JLabel("Select Date:");

    dateLabel.setFont(NORMAL_FONT);
    dateLabel.setForeground(TEXT_COLOR);

    dateSpinner = new JSpinner(new SpinnerDateModel(new Date(),null,null,java.util.Calendar.DAY_OF_MONTH));
    dateSpinner.setEditor(new JSpinner.DateEditor(dateSpinner, "yyyy-MM-dd"));
    dateSpinner.setFont(NORMAL_FONT);

    JButton dailyButton = createStyledButton("Show Report");
    
    dailyButton.addActionListener(e -> showDailyReport());

    datePanel.add(dateLabel);
    datePanel.add(dateSpinner);
    datePanel.add(dailyButton);
    dailyCard.add(datePanel);
    dailyCard.add(Box.createVerticalStrut(15));

    JPanel dailyResultsPanel = new JPanel(new GridLayout(1, 2, 15, 0));

    dailyResultsPanel.setBackground(CARD_COLOR);
    dailyOrdersLabel = createResultLabel("Orders: 0");
    dailyRevenueLabel = createResultLabel("Revenue: 0.0 EGP");

    dailyResultsPanel.add(dailyOrdersLabel);
    dailyResultsPanel.add(dailyRevenueLabel);

    dailyCard.add(dailyResultsPanel);
    dailyCard.setAlignmentX(Component.LEFT_ALIGNMENT);

    mainPanel.add(dailyCard);
    mainPanel.add(Box.createVerticalStrut(20));

    JPanel otherReportsPanel = new JPanel(new GridLayout(1, 2, 15, 0));

    otherReportsPanel.setBackground(BACKGROUND_COLOR);

    JPanel statusCard = createCard();

    statusCard.setLayout(new BoxLayout(statusCard, BoxLayout.Y_AXIS));

    statusCard.add(createSectionTitle("Orders By Status"));
    statusCard.add(Box.createVerticalStrut(8));

    JLabel statusDescription = new JLabel("View orders based on their status.");

    statusDescription.setFont(NORMAL_FONT);
    statusDescription.setForeground(SECONDARY_TEXT);

    statusCard.add(statusDescription);
    statusCard.add(Box.createVerticalStrut(15));

    statusComboBox = new JComboBox<>(Wash_Order.Wash_Status.values());
    statusComboBox.setFont(NORMAL_FONT);
    statusComboBox.setMaximumSize(new Dimension(Integer.MAX_VALUE, 35));
    statusOrdersLabel = createResultLabel("Orders: 0");

    JButton statusButton = createStyledButton("Show Report");

    statusButton.addActionListener(e -> showOrdersByStatus());

    statusCard.add(statusComboBox);

    statusCard.add(Box.createVerticalStrut(12));

    statusCard.add(statusButton);
    statusCard.add(Box.createVerticalStrut(12));
    statusCard.add(statusOrdersLabel);

    JPanel employeeCard = createCard();

    employeeCard.setLayout(new BoxLayout(employeeCard, BoxLayout.Y_AXIS));

    employeeCard.add(createSectionTitle("Orders Per Employee"));

    employeeCard.add(Box.createVerticalStrut(8));

    JLabel employeeDescription = new JLabel("Search orders using employee ID.");

    employeeDescription.setFont(NORMAL_FONT);
    employeeDescription.setForeground(SECONDARY_TEXT);
    employeeCard.add(employeeDescription);
    employeeCard.add(Box.createVerticalStrut(15));
    
    employeeIDField = new JTextField();
    employeeIDField.setFont(NORMAL_FONT);
    employeeIDField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 35));
    employeeIDField.setBorder(BorderFactory.createCompoundBorder(new LineBorder(BORDER_COLOR, 1, true),new EmptyBorder(5, 10, 5, 10)));
    employeeOrdersLabel = createResultLabel("Orders: 0");

    JButton employeeButton = createStyledButton("Show Report");

    employeeButton.addActionListener(e -> showOrdersPerEmployee());

    employeeCard.add(employeeIDField);
    employeeCard.add(Box.createVerticalStrut(12));
    employeeCard.add(employeeButton);
    employeeCard.add(Box.createVerticalStrut(12));
    employeeCard.add(employeeOrdersLabel);

    otherReportsPanel.add(statusCard);
    otherReportsPanel.add(employeeCard);

    otherReportsPanel.setAlignmentX(Component.LEFT_ALIGNMENT);

    mainPanel.add(otherReportsPanel);
    mainPanel.add(Box.createVerticalStrut(20));

    refreshButton = createStyledButton("Refresh Reports");
    refreshButton.setPreferredSize(new Dimension(150, 38));
    refreshButton.addActionListener(e -> loadReports());

    JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));

    bottomPanel.setBackground(BACKGROUND_COLOR);
    bottomPanel.add(refreshButton);
    bottomPanel.setAlignmentX(Component.LEFT_ALIGNMENT);

    mainPanel.add(bottomPanel);
    
    JScrollPane scrollPane = new JScrollPane(mainPanel);

    scrollPane.setBorder(null);

    scrollPane.setBackground(BACKGROUND_COLOR);
    scrollPane.getViewport().setBackground(BACKGROUND_COLOR);
    scrollPane.getVerticalScrollBar().setUnitIncrement(16);

    add(scrollPane, BorderLayout.CENTER);
    revalidate();
    repaint();
}

    private JLabel createSectionTitle(String text) {

        JLabel label = new JLabel(text);
        
        label.setFont(SECTION_FONT);
        label.setForeground(TEXT_COLOR);
        return label;
    }

    private JPanel createCard() {

        JPanel card = new JPanel();

        card.setBackground(CARD_COLOR);
        card.setBorder(BorderFactory.createCompoundBorder(new LineBorder(BORDER_COLOR, 1, true),new EmptyBorder(18, 18, 18, 18)));

        return card;
    }
    
    private JPanel createStatCard(String title,String value,Color accentColor) {

        JPanel card = createCard();
        
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));

        JLabel titleLabel = new JLabel(title);
        
        titleLabel.setFont(NORMAL_FONT);
        titleLabel.setForeground(SECONDARY_TEXT);

        JLabel valueLabel = new JLabel(value);

        valueLabel.setFont(VALUE_FONT);

        valueLabel.setForeground(accentColor);

        card.add(titleLabel);
        card.add(Box.createVerticalStrut(12));
        card.add(valueLabel);
        return card;
    }

    private JLabel getStatValueLabel(JPanel card) {
        return (JLabel) card.getComponent(2);
    }

    private JButton createStyledButton(String text) {

        JButton button = new JButton(text);

        button.setFont(new Font("Segoe UI", Font.BOLD, 12));

        button.setForeground(Color.WHITE);
        button.setBackground(PRIMARY_COLOR);
        button.setFocusPainted(false);
        button.setBorder(new EmptyBorder(9, 18, 9, 18));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setOpaque(true);
        button.setBorderPainted(false);
        
        return button;
    }

    private JLabel createResultLabel(String text) {

        JLabel label = new JLabel(text);
        
        label.setFont(new Font("Segoe UI", Font.BOLD, 14));
        label.setForeground(TEXT_COLOR);
        label.setOpaque(true);
        label.setBackground(new Color(243, 245, 249));
        label.setBorder(new EmptyBorder(10, 12, 10, 12));
        
        return label;
    }

private void loadReports() {

    totalOrdersLabel.setText(String.valueOf(reports.Calculate_Total_Orders()));
    totalRevenueLabel.setText(String.format("%.2f EGP",reports.Calculate_Total_Revenue()));
    currentServicesLabel.setText(String.valueOf(reports.Get_Current_Services().size()));
}

    private void showDailyReport() {

        Date selectedDate = (Date) dateSpinner.getValue();

        LocalDate date = selectedDate.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();

        int numberOfOrders = reports.Get_Orders_By_Date(date).size();
        double dailyRevenue = reports.Calculate_Daily_Revenue(date);

    dailyOrdersLabel.setText("Orders: " + numberOfOrders);
    dailyRevenueLabel.setText(String.format("Revenue: %.2f EGP", dailyRevenue));
    }

    private void showOrdersByStatus() {

        Wash_Order.Wash_Status selectedStatus =(Wash_Order.Wash_Status) statusComboBox.getSelectedItem();

        int numberOfOrders =reports.Calculate_Orders_By_Status(selectedStatus);
        statusOrdersLabel.setText("Orders: " + numberOfOrders);
    }

    private void showOrdersPerEmployee() {

        try {
            String employeeIDText = employeeIDField.getText().trim();
            
            if (employeeIDText.isEmpty()) {
                JOptionPane.showMessageDialog(this,"Please Enter Employee ID.");
                return;
            }

            int employeeID = Integer.parseInt(employeeIDText);
            int numberOfOrders =reports.Orders_Per_Employee(employeeID);

            employeeOrdersLabel.setText("Orders: " + numberOfOrders);

        } 
        catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(this,"Employee ID Must Be A Valid Number.");

        } catch (IllegalArgumentException e) {

            JOptionPane.showMessageDialog(this,e.getMessage());
        }
    }
}