package com.mycompany.fooddelivery;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

public class Browse extends JFrame implements ActionListener{
    private int customerid;
    private JLabel title, MCDO, JOL, MANG, infomc, infojol, infomang, pricemc, pricejol, pricemang;
    private JButton mcdo, jol, mang, home, browse, orders, profile, settings,logout;
    private JTextField carttext;
    private JPanel panel, pan1, pan2, pan3, pan4;

    private double total = 0;
    
    Browse(int customerid){
        setSize(600, 600);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);
        setTitle("Bai N Eat - Browse");
        
        this.customerid = customerid;
        
        Color red = new Color(35, 35 ,35);
        Color dirty = new Color(220, 220, 190);
        
        title = new JLabel("Browse Food Menu");
        title.setFont(new Font("Arial", Font.BOLD, 25));
        title.setBounds(170, 30, 300, 35);
        add(title);
        
        panel = new JPanel();
        panel.setLayout(null);
        panel.setBounds(0, 0, 150, 600);
        panel.setBackground(red);
        add(panel);
        
        pan1 = new JPanel();
        pan1.setLayout(null);
        pan1.setBounds(170, 70, 400, 120);
        pan1.setBackground(dirty);
        add(pan1);
        
        pan2 = new JPanel();
        pan2.setLayout(null);
        pan2.setBounds(170, 200, 400, 120);
        pan2.setBackground(dirty);
        add(pan2);
        
        pan3 = new JPanel();
        pan3.setLayout(null);
        pan3.setBounds(170, 330, 400, 120);
        pan3.setBackground(dirty);
        add(pan3);
        
        home = new JButton("Home");
        home.setBounds(25, 30, 90, 40);
        home.setBackground(red);
        home.setForeground(dirty);
        panel.add(home);
        
        browse = new JButton("Browse");
        browse.setBounds(25, 110, 90, 40);
        browse.setBackground(red);
        browse.setForeground(dirty);
        panel.add(browse);
        
        orders = new JButton("Orders");
        orders.setBounds(25, 190, 90, 40);
        orders.setBackground(red);
        orders.setForeground(dirty);
        panel.add(orders);
        
        profile = new JButton("Profile");
        profile.setBounds(25, 270, 90, 40);
        profile.setBackground(red);
        profile.setForeground(dirty);
        panel.add(profile);
        
        settings = new JButton("Settings");
        settings.setBounds(25, 340, 90, 40);
        settings.setBackground(red);
        settings.setForeground(dirty);
        panel.add(settings);
        
        logout = new JButton("Logout");
        logout.setBounds(25, 420, 90, 40);
        logout.setForeground(dirty);
        logout.setBackground(red);
        panel.add(logout);
        
        //Mcdo Browse Label and View
        MCDO = new JLabel("McDonald's - Mixed and Match");
        MCDO.setBounds(30, 20, 350, 30);
        MCDO.setFont(new Font("Sans-Serif", Font.PLAIN, 16));
        pan1.add(MCDO);
        
        pricemc = new JLabel("₱99");
        pricemc.setBounds(30, 40, 50, 30);
        pricemc.setFont(new Font("Sans-Serif", Font.PLAIN, 16));
        pan1.add(pricemc);
        
        mcdo = new JButton("Add to cart");
        mcdo.setBounds(260, 20, 130, 30);
        pan1.add(mcdo);
        
        infomc = new JLabel("Click ADD TO CART to add the meal");
        infomc.setBounds(30, 60, 350, 30);
        infomc.setFont(new Font("Sans-Serif", Font.PLAIN, 14));
        pan1.add(infomc);
        
//      Jollibee
        JOL = new JLabel("Jollibee's - Mixed and Match");
        JOL.setBounds(30, 20, 350, 30);
        JOL.setFont(new Font("Sans-Serif", Font.PLAIN, 16));
        pan2.add(JOL);
        
        pricejol = new JLabel("₱99");
        pricejol.setBounds(30, 40, 50, 30);
        pricejol.setFont(new Font("Sans-Serif", Font.PLAIN, 16));
        pan2.add(pricejol);
        
        jol = new JButton("Add to cart");
        jol.setBounds(260, 20, 130, 30);
        pan2.add(jol);
        
        infojol = new JLabel("Click ADD TO CART to add the meal");
        infojol.setBounds(30, 60, 350, 30);
        infojol.setFont(new Font("Sans-Serif", Font.PLAIN, 14));
        pan2.add(infojol);
        
        
 //     Manginasal  
        MANG = new JLabel("Mang inasal's - Pecho Large");
        MANG.setBounds(30, 20, 350, 30);
        MANG.setFont(new Font("Sans-Serif", Font.PLAIN, 16));
        pan3.add(MANG);
        
        pricemang = new JLabel("₱169");
        pricemang.setBounds(30, 40, 50, 30);
        pricemang.setFont(new Font("Sans-Serif", Font.PLAIN, 16));
        pan3.add(pricemang);
        
        mang = new JButton("Add to cart");
        mang.setBounds(260, 20, 130, 30);
        pan3.add(mang);
        
        infomang = new JLabel("Click ADD TO CART to add the meal");
        infomang.setBounds(30, 60, 350, 30);
        infomang.setFont(new Font("Sans-Serif", Font.PLAIN, 14));
        pan3.add(infomang);
        
        mcdo.addActionListener(this);
        jol.addActionListener(this);
        mang.addActionListener(this);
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
        Color muted = new Color(120,126,134);
        
        getContentPane().setBackground(peach);
        
        title.setBounds(170, 20, 400, 35);
        title.setFont(new Font("SansSerif", Font.BOLD, 22));
        title.setForeground(dark);
        
        panel.setBackground(white);
        panel.setBorder(BorderFactory.createLineBorder(line, 1, true));
        
        home.setBounds(20, 30, 110, 40);
        home.setFont(new Font("SansSerif", Font.BOLD, 14));
        home.setBackground(light);
        home.setForeground(dark);
        home.setOpaque(true);
        home.setFocusPainted(false);
        home.setBorder(BorderFactory.createLineBorder(line, 1, true));
        
        browse.setBounds(20, 110, 110, 40);
        browse.setFont(new Font("SansSerif", Font.BOLD, 14));
        browse.setBackground(orange);
        browse.setForeground(white);
        browse.setOpaque(true);
        browse.setFocusPainted(false);
        browse.setBorderPainted(false);
        
        orders.setBounds(20, 190, 110, 40);
        orders.setFont(new Font("SansSerif", Font.BOLD, 14));
        orders.setBackground(light);
        orders.setForeground(dark);
        orders.setOpaque(true);
        orders.setFocusPainted(false);
        orders.setBorder(BorderFactory.createLineBorder(line, 1, true));
        
        profile.setBounds(20, 270, 110, 40);
        profile.setFont(new Font("SansSerif", Font.BOLD, 14));
        profile.setBackground(light);
        profile.setForeground(dark);
        profile.setOpaque(true);
        profile.setFocusPainted(false);
        profile.setBorder(BorderFactory.createLineBorder(line, 1, true));
        
        settings.setBounds(20, 340, 110, 40);
        settings.setFont(new Font("SansSerif", Font.BOLD, 14));
        settings.setBackground(light);
        settings.setForeground(dark);
        settings.setOpaque(true);
        settings.setFocusPainted(false);
        settings.setBorder(BorderFactory.createLineBorder(line, 1, true));
        
        logout.setBounds(20, 420, 110, 40);
        logout.setFont(new Font("SansSerif", Font.BOLD, 14));
        logout.setBackground(light);
        logout.setForeground(dark);
        logout.setOpaque(true);
        logout.setFocusPainted(false);
        logout.setBorder(BorderFactory.createLineBorder(line, 1, true));
        
        pan1.setBackground(white);
        pan1.setBorder(BorderFactory.createLineBorder(line,1,true));
        
        pan2.setBackground(white);
        pan2.setBorder(BorderFactory.createLineBorder(line,1,true));
        
        pan3.setBackground(white);
        pan3.setBorder(BorderFactory.createLineBorder(line,1,true));
        
        MCDO.setBounds(30, 15, 220, 30);
        MCDO.setFont(new Font("SansSerif", Font.BOLD,16));
        MCDO.setForeground(dark);
        
        pricemc.setBounds(30, 45, 80, 25);
        pricemc.setFont(new Font("SansSerif", Font.BOLD,16));
        pricemc.setForeground(orange);
        
        infomc.setBounds(30, 75, 350, 25);
        infomc.setFont(new Font("SansSerif", Font.BOLD,13));
        infomc.setForeground(muted);
        
        mcdo.setBounds(260, 20, 130, 40);
        mcdo.setFont(new Font("SansSerif", Font.BOLD, 14));
        mcdo.setBackground(orange);
        mcdo.setForeground(light);
        mcdo.setOpaque(true);
        mcdo.setFocusPainted(false);
        mcdo.setBorderPainted(false);
        
        JOL.setBounds(30,15,220,30);
        JOL.setFont(new Font("SansSerif", Font.BOLD,16));
        JOL.setForeground(dark);
        
        pricejol.setBounds(30,45,80,25);
        pricejol.setFont(new Font("SansSerif", Font.BOLD,16));
        pricejol.setForeground(orange);
        
        infojol.setBounds(30,75,350,25);
        infojol.setFont(new Font("SansSerif", Font.BOLD,16));
        infojol.setForeground(muted);
        
        jol.setBounds(260, 20, 130, 40);
        jol.setFont(new Font("SansSerif", Font.BOLD, 14));
        jol.setBackground(orange);
        jol.setForeground(light);
        jol.setOpaque(true);
        jol.setFocusPainted(false);
        jol.setBorderPainted(false);
        
        MANG.setBounds(30,15,220,30);
        MANG.setFont(new Font("SansSerif", Font.BOLD,16));
        MANG.setForeground(dark);
        
        pricemang.setBounds(30, 45, 80, 25);
        pricemang.setFont(new Font("SansSerif", Font.BOLD, 16));
        pricemang.setForeground(orange);
        
        infomang.setBounds(30, 75, 350, 25);
        infomang.setFont(new Font("SansSerif", Font.BOLD, 16));
        infomang.setForeground(muted);
        
        mang.setBounds(260, 20, 130, 36);
        mang.setFont(new Font("SansSerif", Font.BOLD, 14));
        mang.setBackground(orange);
        mang.setForeground(white);
        mang.setOpaque(true);
        mang.setFocusPainted(false);
        mang.setBorderPainted(false);
        
        
        
        
        
    }   

    @Override
    public void actionPerformed(ActionEvent e) {
         if(e.getSource() == home){
             Homepage h = new Homepage(customerid);
             h.setVisible(true);
             this.dispose();
         }else if(e.getSource() == browse){
             Browse s = new Browse(customerid);
             s.setVisible(true);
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
             int confirm = JOptionPane.showConfirmDialog(this, "Are you sure to logout?", "Logout", JOptionPane.YES_NO_OPTION);
             if(confirm == JOptionPane.YES_OPTION){
                  fooddeliveryGUI g = new fooddeliveryGUI(customerid);
                    g.setVisible(true);
                    this.dispose();
             }
             
         }else if(e.getSource() == mcdo){
             mcdoCustomer m = new mcdoCustomer(customerid);
             m.setVisible(true);
             this.dispose();
             
         }else if(e.getSource() == jol){
             jolCustomer j = new jolCustomer(customerid);
             j.setVisible(true);
             this.dispose();
             
         }else if(e.getSource() == mang){
             mangCustomer m = new mangCustomer(customerid);
             m.setVisible(true);
             this.dispose();
         }    
    }

}