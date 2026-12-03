package com.mycompany.fooddelivery;


import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import javax.swing.*;
import java.sql.*;

public class Settings extends JFrame implements ActionListener {
    private int customerid;
    private JLabel set;
    private JPanel side;
    private JButton home, browse, orders, settings, profile, logout,editProfile,changePassword, manageAddress,notifications,about;
    
    Settings(int customerid){
        setSize(600, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);
        setResizable(false);
        setTitle("Bai N Eat - Settings");
        
        this.customerid = customerid;
        Color red = new Color(35, 35,35);
        Color dirty = new Color (220, 220, 190);
        
        set = new JLabel("Settings");
        set.setBounds(170, 30, 300, 35);
        set.setFont(new Font("Arial", Font.BOLD, 25));
        add(set);
        
        side = new JPanel();
        side.setLayout(null);
        side.setBounds(0, 0, 150, 600);
        side.setBackground(red);
        add(side);
        
        home = new JButton("Home");
        home.setBounds(25, 30, 90, 40);
        home.setBackground(red);
        home.setForeground(dirty);
        side.add(home);
        
        browse = new JButton("Browse");
        browse.setBounds(25, 110, 90, 40);
        browse.setBackground(red);
        browse.setForeground(dirty);
        side.add(browse);
        
        orders = new JButton("Orders");
        orders.setBounds(25, 190, 90, 40);
        orders.setBackground(red);
        orders.setForeground(dirty);
        side.add(orders);
        
        profile = new JButton("Profile");
        profile.setBounds(25, 270, 90, 40);
        profile.setBackground(red);
        profile.setForeground(dirty);
        side.add(profile);
        
        settings = new JButton("Settings");
        settings.setBounds(25, 340, 90, 40);
        settings.setBackground(red);
        settings.setForeground(dirty);
        side.add(settings);
        
        logout = new JButton("Logout");
        logout.setBounds(25, 420, 90, 40);
        logout.setForeground(dirty);
        logout.setBackground(red);
        side.add(logout);
        
        editProfile = new JButton("Edit Profile");
        editProfile.setBounds(200, 100, 250, 40);
        add(editProfile);

        changePassword = new JButton("Change Password");
        changePassword.setBounds(200, 160, 250, 40);
        add(changePassword);

        about = new JButton("About Bai N Eat");
        about.setBounds(200, 200, 250, 40);
        add(about);

        Color peach = new Color(250, 232, 210);
        Color white = Color.WHITE;
        Color dark = new Color(28, 33, 39);
        Color orange = new Color(224, 90, 43);
        Color light = new Color(248, 250, 252);
        Color line = new Color(224, 229, 235);
        
        getContentPane().setBackground(peach);
        
        set.setBounds(180,20,350,35);
        set.setFont(new Font("SansSerif",Font.BOLD, 22));
        set.setForeground(dark);
        
        side.setBackground(white);
        side.setBorder(BorderFactory.createLineBorder(line,1,true));
        
        home.setBounds(20,30,110,40);
        home.setFont(new Font("SansSerif", Font.BOLD,14));
        home.setBackground(light);
        home.setForeground(dark);
        home.setOpaque(true);
        home.setFocusPainted(false);
        home.setBorder(BorderFactory.createLineBorder(line, 1, true));
        
        browse.setBounds(20,110,110,40);
        browse.setFont(new Font("SansSerif", Font.BOLD,14));
        browse.setBackground(light);
        browse.setForeground(dark);
        browse.setOpaque(true);
        browse.setFocusPainted(false);
        browse.setBorder(BorderFactory.createLineBorder(line, 1, true));
        
        orders.setBounds(20,190,110,40);
        orders.setFont(new Font("SansSerif", Font.BOLD,14));
        orders.setBackground(light);
        orders.setForeground(dark);
        orders.setOpaque(true);
        orders.setFocusPainted(false);
        orders.setBorder(BorderFactory.createLineBorder(line, 1, true));
        
        profile.setBounds(20,270,110,40);
        profile.setFont(new Font("SansSerif", Font.BOLD,14));
        profile.setBackground(light);
        profile.setForeground(dark);
        profile.setOpaque(true);
        profile.setFocusPainted(false);
        profile.setBorder(BorderFactory.createLineBorder(line, 1, true));
        
        settings.setBounds(20,340,110,40);
        settings.setFont(new Font("SansSerif", Font.BOLD,14));
        settings.setBackground(orange);
        settings.setForeground(dark);
        settings.setOpaque(true);
        settings.setFocusPainted(false);
        settings.setBorder(BorderFactory.createLineBorder(line, 1, true));
        
        logout.setBounds(20,420,110,40);
        logout.setFont(new Font("SansSerif", Font.BOLD,14));
        logout.setBackground(light);
        logout.setForeground(dark);
        logout.setOpaque(true);
        logout.setFocusPainted(false);
        logout.setBorder(BorderFactory.createLineBorder(line, 1, true));
        
        JPanel box = new JPanel();
        box.setLayout(null);
        box.setBounds(180,60,350,450);
        box.setBackground(white);
        box.setBorder(BorderFactory.createLineBorder(line,1,true));
        add(box);
        
        editProfile.setBounds(50,40,250,45);
        editProfile.setFont(new Font("SansSerif", Font.BOLD,14));
        editProfile.setBackground(light);
        editProfile.setForeground(dark);
        editProfile.setOpaque(true);
        editProfile.setFocusPainted(false);
        editProfile.setBorder(BorderFactory.createLineBorder(line, 1, true));
        box.add(editProfile);
        
        changePassword.setBounds(50,105,250,45);
        changePassword.setFont(new Font("SansSerif", Font.BOLD,14));
        changePassword.setBackground(light);
        changePassword.setForeground(dark);
        changePassword.setOpaque(true);
        changePassword.setFocusPainted(false);
        changePassword.setBorder(BorderFactory.createLineBorder(line, 1, true));
        box.add(changePassword);
        
        about.setBounds(50, 180 ,250 ,45);
        about.setFont(new Font("SansSerif", Font.BOLD,14));
        about.setBackground(light);
        about.setForeground(dark);
        about.setOpaque(true);
        about.setFocusPainted(false);
        about.setBorder(BorderFactory.createLineBorder(line, 1, true));
        box.add(about);
        
        editProfile.addActionListener(this);
        changePassword.addActionListener(this);
        about.addActionListener(this);
        home.addActionListener(this);
        browse.addActionListener(this);
        settings.addActionListener(this);
        orders.addActionListener(this);
        profile.addActionListener(this);
        logout.addActionListener(this);
        
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == home){
            Homepage h = new Homepage(customerid);
            h.setVisible(true);
            this.dispose();
            
        }else if (e.getSource() == browse){
            Browse b = new Browse(customerid);
            b.setVisible(true);
            this.dispose();
            
        }else if(e.getSource() == orders){
            Orderss o = new Orderss(customerid);
            o.setVisible(true);
            this.dispose();
            
        }else if(e.getSource() == settings){
            Settings s = new Settings(customerid);
            s.setVisible(true);
            this.dispose();
            
        }else if(e.getSource() == profile){
            profile p = new profile(customerid);
            p.setVisible(true);
            this.dispose();
            
        }else if(e.getSource() == logout){
            int confirm = JOptionPane.showConfirmDialog(this, "Are you sure to logout?", "Log out", JOptionPane.YES_NO_OPTION);
            if(confirm == JOptionPane.YES_OPTION){
                fooddeliveryGUI g = new fooddeliveryGUI(customerid);
                    g.setVisible(true);
                    this.dispose();
            }
        }else if(e.getSource() == editProfile){
            editProfiles();
        }
        
        else if (e.getSource() == changePassword) {
             changePassword();
            
        } else if (e.getSource() == about) {
            JOptionPane.showMessageDialog(this,"Bai N Eat\nOnline Food Delivery System"+ "\n Beta Version 1.0","About",JOptionPane.INFORMATION_MESSAGE);
        }

    }
    
    
       private void editProfiles() {

    String current;

    try (Connection con = DBConnection.getConnection()) {

        String select = "SELECT username FROM users WHERE id = ?";

        try (PreparedStatement ps = con.prepareStatement(select)) {

            ps.setInt(1, customerid);

            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) {
                    JOptionPane.showMessageDialog(this,
                            "Customer account not found.");
                    return;
                }

                current = rs.getString("username");
            }
        }

        JTextField usernameField = new JTextField(current, 20);

        int option = JOptionPane.showConfirmDialog(
                this,
                new Object[]{"New Username:", usernameField},
                "Edit Profile",
                JOptionPane.OK_CANCEL_OPTION
        );

        if (option != JOptionPane.OK_OPTION) return;

        String newUsername = usernameField.getText().trim();

        if (newUsername.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Username cannot be empty.");
            return;
        }

        if (newUsername.equals(current)) {
            JOptionPane.showMessageDialog(this,
                    "No changes were made.");
            return;
        }

        String update = "UPDATE users SET username = ? WHERE id = ?";

        try (PreparedStatement ps = con.prepareStatement(update)) {

            ps.setString(1, newUsername);
            ps.setInt(2, customerid);

            if (ps.executeUpdate() > 0) {
                JOptionPane.showMessageDialog(this,
                        "Username successfully changed!\n"
                        + "New username: " + newUsername);
            }
        }

    } catch (SQLException ex) {
        if (ex.getErrorCode() == 1062) {
            JOptionPane.showMessageDialog(this,
                    "Username already exists.");
        } else {
            JOptionPane.showMessageDialog(this,
                    "Database Error: " + ex.getMessage());
        }
    }
}
        
       
    private void changePassword() {

    JPasswordField passwordField = new JPasswordField(20);
    JPasswordField confirmField = new JPasswordField(20);

    JPanel panel = new JPanel(new GridLayout(4, 1, 5, 8));

    panel.add(new JLabel("Enter New Password:"));
    panel.add(passwordField);
    panel.add(new JLabel("Confirm New Password:"));
    panel.add(confirmField);

    int option = JOptionPane.showConfirmDialog(
            this,
            panel,
            "Change Password",
            JOptionPane.OK_CANCEL_OPTION
    );

    if (option != JOptionPane.OK_OPTION) return;

    String newPassword = new String(passwordField.getPassword());
    String confirmPassword = new String(confirmField.getPassword());

    if (newPassword.isEmpty() || confirmPassword.isEmpty()) {
        JOptionPane.showMessageDialog(this,
                "Password cannot be empty.");
        return;
    }

    if (!newPassword.equals(confirmPassword)) {
        JOptionPane.showMessageDialog(this,
                "Passwords do not match.");
        return;
    }

    if (newPassword.length() < 8) {
        JOptionPane.showMessageDialog(this,
                "Password must contain at least 8 characters.");
        return;
    }

    String hashedPassword;

    try {
        hashedPassword = encryption.hash(newPassword);
    } catch (Exception ex) {
        JOptionPane.showMessageDialog(this,
                "Hashing Error: " + ex.getMessage());
        return;
    }

    String sql = "UPDATE users SET password = ? WHERE id = ?";

    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setString(1, hashedPassword);
        ps.setInt(2, customerid);

        int result = ps.executeUpdate();

        if (result > 0) {
            JOptionPane.showMessageDialog(this,
                    "Password successfully changed!");
        } else {
            JOptionPane.showMessageDialog(this,
                    "Customer account not found.");
        }

    } catch (SQLException ex) {
        JOptionPane.showMessageDialog(this,
                "Database Error: " + ex.getMessage());
    }
}
}
