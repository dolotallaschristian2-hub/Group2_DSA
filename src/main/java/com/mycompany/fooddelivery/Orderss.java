package com.mycompany.fooddelivery;

import java.awt.Color;
import java.awt.Font;
import static java.awt.SystemColor.text;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;
import static javax.swing.WindowConstants.EXIT_ON_CLOSE;

public class Orderss extends JFrame implements ActionListener{
    private JLabel set;
    private JPanel side, panel;
    private JButton home, browse, orders, settings, profile, logout, mcdo, jol, mang, chow;
    private int customerid;
    Orderss(int customerid){
        setSize(600, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);
        setResizable(false);
        setTitle("Bai N Eat - Settings");
        
        this.customerid = customerid;
        
        // COLOR PALETTE
        Color cream = new Color(248, 241, 231);
        Color red = new Color(201, 54, 54);
        Color lightRed = new Color(170, 43, 43);
        Color peach = new Color(245, 217, 181);
        Color brown = new Color(84, 45, 43);
        Color white = Color.WHITE;

        getContentPane().setBackground(cream);
        
        set = new JLabel("Order");
        set.setBounds(170, 30, 300, 35);
        set.setFont(new Font("Arial", Font.BOLD, 25));
        add(set);
        
        side = new JPanel();
        side.setLayout(null);
        side.setBounds(0, 0, 150, 600);
        side.setBackground(red);
        add(side);
        
        panel = new JPanel();
        panel.setLayout(null);
        panel.setBounds(180, 60, 350, 450);
        panel.setBackground(peach);
        add(panel);
        
        home = new JButton("Home");
        home.setBounds(25, 30, 90, 40);
        home.setBackground(red);
        home.setForeground(cream);
        side.add(home);
        
        browse = new JButton("Browse");
        browse.setBounds(25, 110, 90, 40);
        browse.setBackground(red);
        browse.setForeground(cream);
        side.add(browse);
        
        orders = new JButton("Orders");
        orders.setBounds(25, 190, 90, 40);
        orders.setBackground(red);
        orders.setForeground(cream);
        side.add(orders);
        
        profile = new JButton("Profile");
        profile.setBounds(25, 270, 90, 40);
        profile.setBackground(red);
        profile.setForeground(cream);
        side.add(profile);
        
        settings = new JButton("Settings");
        settings.setBounds(25, 340, 90, 40);
        settings.setBackground(red);
        settings.setForeground(cream);
        side.add(settings);
        
        logout = new JButton("Logout");
        logout.setBounds(25, 420, 90, 40);
        logout.setForeground(cream);
        logout.setBackground(red);
        side.add(logout);
        
        mcdo = new JButton("Mcdonalds");
        mcdo.setBounds(80, 35, 200, 60);
        panel.add(mcdo);
        
        jol = new JButton("Jollibee");
        jol.setBounds(80, 110, 200, 60);
        panel.add(jol);
        
        mang = new JButton("Mang Inasal");
        mang.setBounds(80, 190, 200, 60);
        panel.add(mang);
        
        chow = new JButton("Chowking");
        chow.setBounds(80, 265, 200, 60);
        panel.add(chow);
        
        home.addActionListener(this);
        browse.addActionListener(this);
        settings.addActionListener(this);
        orders.addActionListener(this);
        profile.addActionListener(this);
        logout.addActionListener(this);
        mcdo.addActionListener(this);
        jol.addActionListener(this);
        mang.addActionListener(this);
        chow.addActionListener(this);
        
        Color peach = new Color(250, 232, 210);
        Color white = Color.WHITE;
        Color dark = new Color(28, 33, 39);
        Color orange = new Color(224, 90, 43);
        Color light = new Color(248, 250, 252);
        Color line = new Color(224, 229, 235);
        
        setTitle("Bain N Eat - Orders");
        getContentPane().setBackground(peach);
        
        set.setBounds(180,20,350,35);
        set.setFont(new Font("SansSerif", Font.BOLD,22));
        set.setForeground(dark);
        
        side.setBackground(white);
        side.setBorder(BorderFactory.createLineBorder(line,1,true));
        
        home.setBounds(20,30,110,40);
        home.setFont(new Font("SansSerif", Font.BOLD, 14));
        home.setBackground(white);
        home.setForeground(dark);
        home.setOpaque(true);
        home.setFocusPainted(false);
        home.setBorder(BorderFactory.createLineBorder(line,1,true));
        
        browse.setBounds(20,110,110,40);
        browse.setFont(new Font("SansSerif", Font.BOLD, 14));
        browse.setBackground(white);
        browse.setForeground(dark);
        browse.setOpaque(true);
        browse.setFocusPainted(false);
        browse.setBorder(BorderFactory.createLineBorder(line,1,true));
        
        orders.setBounds(20,190,110,40);
        orders.setFont(new Font("SansSerif", Font.BOLD, 14));
        orders.setBackground(orange);
        orders.setForeground(dark);
        orders.setOpaque(true);
        orders.setFocusPainted(false);
        orders.setBorder(BorderFactory.createLineBorder(line,1,true));
        
        profile.setBounds(20,270,110,40);
        profile.setFont(new Font("SansSerif", Font.BOLD, 14));
        profile.setBackground(white);
        profile.setForeground(dark);
        profile.setOpaque(true);
        profile.setFocusPainted(false);
        profile.setBorder(BorderFactory.createLineBorder(line,1,true));
        
        settings.setBounds(20,340,110,40);
        settings.setFont(new Font("SansSerif", Font.BOLD, 14));
        settings.setBackground(white);
        settings.setForeground(dark);
        settings.setOpaque(true);
        settings.setFocusPainted(false);
        settings.setBorder(BorderFactory.createLineBorder(line,1,true));
                
        logout.setBounds(20,420,110,40);
        logout.setFont(new Font("SansSerif", Font.BOLD, 14));
        logout.setBackground(white);
        logout.setForeground(dark);
        logout.setOpaque(true);
        logout.setFocusPainted(false);
        logout.setBorder(BorderFactory.createLineBorder(line,1,true));
        
        panel.setBackground(orange);
        panel.setBorder(BorderFactory.createLineBorder(line, 1, true));            
        
        mcdo.setFont(new Font("SansSerif", Font.BOLD, 14));
        mcdo.setBackground(white);
        mcdo.setForeground(dark);
        mcdo.setOpaque(true);
        mcdo.setFocusPainted(false);
        mcdo.setBorder(BorderFactory.createLineBorder(line,1,true));
        
        jol.setFont(new Font("SansSerif", Font.BOLD, 14));
        jol.setBackground(white);
        jol.setForeground(dark);
        jol.setOpaque(true);
        jol.setFocusPainted(false);
        jol.setBorder(BorderFactory.createLineBorder(line,1,true));
        
        mang.setFont(new Font("SansSerif", Font.BOLD, 14));
        mang.setBackground(white);
        mang.setForeground(dark);
        mang.setOpaque(true);
        mang.setFocusPainted(false);
        mang.setBorder(BorderFactory.createLineBorder(line,1,true));
        
        chow.setFont(new Font("SansSerif", Font.BOLD, 14));
        chow.setBackground(white);
        chow.setForeground(dark);
        chow.setOpaque(true);
        chow.setFocusPainted(false);
        chow.setBorder(BorderFactory.createLineBorder(line,1,true));
        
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
        }else if(e.getSource() == mcdo){
            mcdoCustomer cs = new mcdoCustomer(customerid);
            cs.setVisible(true);
            this.dispose();
            
        }else if(e.getSource() == jol){
            jolCustomer c = new jolCustomer(customerid);
            c.setVisible(true);
            this.dispose();
            
        }else if(e.getSource() == mang){
            mangCustomer m = new mangCustomer(customerid);
            m.setVisible(true);
            this.dispose();
        
        }else if(e.getSource() == chow){
            chowCustomer c = new chowCustomer(customerid);
            c.setVisible(true);
            this.dispose();
        }   
       
    }    
}
