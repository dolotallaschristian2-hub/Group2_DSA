package com.mycompany.fooddelivery;


import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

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

    manageAddress = new JButton("Manage Address");
    manageAddress.setBounds(200, 220, 250, 40);
    add(manageAddress);

    notifications = new JButton("Notifications");
    notifications.setBounds(200, 280, 250, 40);
    add(notifications);

    about = new JButton("About Bai N Eat");
    about.setBounds(200, 340, 250, 40);
    add(about);

// Register action listeners
        editProfile.addActionListener(this);
        changePassword.addActionListener(this);
        manageAddress.addActionListener(this);
        notifications.addActionListener(this);
        about.addActionListener(this);
        home.addActionListener(this);
        browse.addActionListener(this);
        settings.addActionListener(this);
        orders.addActionListener(this);
        profile.addActionListener(this);
        logout.addActionListener(this);
        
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
        
        manageAddress.setBounds(50,170,250,45);
        manageAddress.setFont(new Font("SansSerif", Font.BOLD,14));
        manageAddress.setBackground(light);
        manageAddress.setForeground(dark);
        manageAddress.setOpaque(true);
        manageAddress.setFocusPainted(false);
        manageAddress.setBorder(BorderFactory.createLineBorder(line, 1, true));
        box.add(manageAddress);
        
        notifications.setBounds(50,235,250,45);
        notifications.setFont(new Font("SansSerif", Font.BOLD,14));
        notifications.setBackground(light);
        notifications.setForeground(dark);
        notifications.setOpaque(true);
        notifications.setFocusPainted(false);
        notifications.setBorder(BorderFactory.createLineBorder(line, 1, true));
        box.add(notifications);
        
        about.setBounds(50,300,250,45);
        about.setFont(new Font("SansSerif", Font.BOLD,14));
        about.setBackground(light);
        about.setForeground(dark);
        about.setOpaque(true);
        about.setFocusPainted(false);
        about.setBorder(BorderFactory.createLineBorder(line, 1, true));
        box.add(about);
        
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
        }
        else if (e.getSource() == changePassword) {
            JOptionPane.showMessageDialog(this,"Change Password feature","Change Password",JOptionPane.INFORMATION_MESSAGE);
            
        } else if (e.getSource() == manageAddress) {
            JOptionPane.showMessageDialog(this,"Manage your delivery addresses here.","Manage Address",JOptionPane.INFORMATION_MESSAGE);
            
        } else if (e.getSource() == notifications) {
            JOptionPane.showMessageDialog(this,"Order notifications will appear here.","Notifications",JOptionPane.INFORMATION_MESSAGE);
            
        } else if (e.getSource() == about) {
            JOptionPane.showMessageDialog(this,"Bai N Eat\nOnline Food Delivery System"+ "\n Beta Version 1.0","About",JOptionPane.INFORMATION_MESSAGE);
}

    }
}
