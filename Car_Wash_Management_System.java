package gui;

import com.mycompany.car_wash_management_system.Admin;
import com.mycompany.car_wash_management_system.All_Employees;
import com.mycompany.car_wash_management_system.Files_Management;
import com.mycompany.car_wash_management_system.Services_Management;
import com.mycompany.car_wash_management_system.Wash_Order_Management;
import gui.modern.AppContext;
import gui.modern.AppFrame;
import gui.modern.Theme;

import javax.swing.*;
import java.awt.*;

/**
 * Login screen. Same name and constructor as before, so the main class does not change:
 * new gui.Car_Wash_Management_System(admin, services, orders, files).setVisible(true)
 */
public class Car_Wash_Management_System extends JFrame {
    private static final long serialVersionUID = 1L;

    static { Theme.install(); }

    private final transient Admin admin;
    private final transient Services_Management services;
    private final transient Wash_Order_Management orders;
    private final transient Files_Management files;

    private final JTextField username = Theme.field(22);
    private final JPasswordField password = Theme.passwordField(22);
    private final JLabel message = new JLabel(" ");

    public Car_Wash_Management_System(Admin admin, Services_Management services,
                                      Wash_Order_Management orders, Files_Management files) {
        super("Car Wash Management System - Login");
        this.admin = admin;
        this.services = services;
        this.orders = orders;
        this.files = files;

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(520, 560);
        setResizable(false);
        setLocationRelativeTo(null);

        JPanel root = new JPanel(new GridBagLayout());
        root.setBackground(Theme.BG);

        JPanel card = new Theme.RoundedPanel(new GridBagLayout(), 18, Theme.SURFACE, Theme.BORDER);
        card.setBorder(BorderFactory.createEmptyBorder(30, 36, 30, 36));
        GridBagConstraints c = new GridBagConstraints();
        c.gridx = 0;
        c.weightx = 1;
        c.fill = GridBagConstraints.HORIZONTAL;
        c.insets = new Insets(4, 0, 4, 0);

        JLabel brand = new JLabel("Car Wash");
        brand.setFont(Theme.font(Font.BOLD, 26f));
        brand.setForeground(Theme.TEXT);
        JLabel sub = new JLabel("Sign in to continue");
        sub.setFont(Theme.font(Font.PLAIN, 13f));
        sub.setForeground(Theme.MUTED);
        c.gridy = 0; card.add(brand, c);
        c.gridy = 1; c.insets = new Insets(0, 0, 22, 0); card.add(sub, c);

        c.insets = new Insets(4, 0, 2, 0);
        c.gridy = 2; card.add(label("Username"), c);
        c.insets = new Insets(0, 0, 10, 0);
        c.gridy = 3; card.add(username, c);
        c.insets = new Insets(4, 0, 2, 0);
        c.gridy = 4; card.add(label("Password"), c);
        c.insets = new Insets(0, 0, 6, 0);
        c.gridy = 5; card.add(password, c);

        message.setFont(Theme.font(Font.PLAIN, 12f));
        message.setForeground(Theme.RED_FG);
        c.insets = new Insets(2, 0, 10, 0);
        c.gridy = 6; card.add(message, c);

        JButton signIn = Theme.button("Sign in", Theme.Kind.PRIMARY);
        signIn.addActionListener(e -> login());
        c.insets = new Insets(0, 0, 0, 0);
        c.gridy = 7; card.add(signIn, c);

        root.add(card);
        setContentPane(root);
        getRootPane().setDefaultButton(signIn);
    }

    private static JLabel label(String text) {
        JLabel l = new JLabel(text);
        l.setFont(Theme.font(Font.PLAIN, 12f));
        l.setForeground(Theme.MUTED);
        return l;
    }

    private All_Employees authenticate(String user, String pass) {
        for (All_Employees e : admin.Get_All_Employees()) {
            if (e.getUsername().equals(user) && e.getPassword().equals(pass)) return e;
        }
        // the built-in system manager created by the main class
        if (admin.getUsername().equals(user) && admin.getPassword().equals(pass)) return admin;
        return null;
    }

    private void login() {
        String user = username.getText().trim();
        String pass = new String(password.getPassword());
        if (user.isEmpty() || pass.isEmpty()) {
            message.setText("Please enter your username and password.");
            return;
        }
        All_Employees found = authenticate(user, pass);
        if (found == null) {
            message.setText("Wrong username or password.");
            password.setText("");
            return;
        }
        try {
            new AppFrame(new AppContext(admin, services, orders, files, found)).setVisible(true);
            dispose();
        } catch (RuntimeException ex) {
            ex.printStackTrace();
            message.setText("Could not open the application: " + ex.getMessage());
        }
    }
}