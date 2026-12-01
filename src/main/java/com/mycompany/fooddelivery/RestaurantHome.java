package com.mycompany.fooddelivery;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

public class RestaurantHome extends JFrame implements ActionListener{
        private JButton mcd, chow, jol, mang, back, logout;
        private JLabel title;
        private int customerid;
        
            RestaurantHome(int customerid){
            setSize(600, 600);
            setLayout(null);
            setLocationRelativeTo(null);
            setDefaultCloseOperation(EXIT_ON_CLOSE);
            setResizable(false);
            
            this.customerid = customerid;
            
            title = new JLabel("Welcome",SwingConstants.CENTER);
            title.setBounds(250, 30, 100, 30);
            title.setFont(new Font("Arial", Font.BOLD, 16));
            add(title);
            
            mcd = new JButton("Mcdonalds");
            mcd.setBounds(120, 230, 170, 40);
            add(mcd);
            
            chow = new JButton("Chowking");
            chow.setBounds(120, 160, 170, 40);
            add(chow);
            
            mang = new JButton("Mang Inasal");
            mang.setBounds(350, 160, 170, 40);
            add(mang);
            
            jol = new JButton("Jollibee");
            jol.setBounds(350, 230, 170, 40);
            add(jol);
            
            logout = new JButton("Log Out");
            logout.setBounds(500, 10, 80, 40);
            add(logout);
            
            mcd.addActionListener(this);
            chow.addActionListener(this);
            mang.addActionListener(this);
            jol.addActionListener(this);
            logout.addActionListener(this);
            
            Color peach = new Color(250, 232, 210);
            Color white = Color.WHITE;
            Color dark = new Color(28, 33, 39);
            Color orange = new Color(224, 90, 43);
            Color light = new Color(248, 250, 252);
            Color line = new Color(224, 229, 235);
            
            getContentPane().setBackground(peach);
            
            JPanel box = new JPanel();
            box.setLayout(null);
            box.setBounds(50,50,500,440);
            box.setBackground(white);
            box.setBorder(BorderFactory.createLineBorder(line,1,true));
            add(box);
            
            title.setBounds(0, 60, 500, 35);
            title.setFont(new Font("SansSerif", Font.BOLD, 22));
            title.setForeground(dark);
            box.add(title);
            
            chow.setBounds(60,150,170,42);  
            chow.setFont(new Font("SansSerif", Font.BOLD, 14));
            chow.setBackground(orange);
            chow.setForeground(white);
            chow.setOpaque(true);
            chow.setFocusPainted(false);
            chow.setBorderPainted(false);
            box.add(chow);
            
            mang.setBounds(270,150,170,42);  
            mang.setFont(new Font("SansSerif", Font.BOLD, 14));
            mang.setBackground(orange);
            mang.setForeground(white);
            mang.setOpaque(true);
            mang.setFocusPainted(false);
            mang.setBorderPainted(false);
            box.add(mang);
            
            mcd.setBounds(60,215,170,42);  
            mcd.setFont(new Font("SansSerif", Font.BOLD, 14));
            mcd.setBackground(orange);
            mcd.setForeground(white);
            mcd.setOpaque(true);
            mcd.setFocusPainted(false);
            mcd.setBorderPainted(false);
            box.add(mcd);
            
            jol.setBounds(270,215,170,42);  
            jol.setFont(new Font("SansSerif", Font.BOLD, 14));
            jol.setBackground(orange);
            jol.setForeground(white);
            jol.setOpaque(true);
            jol.setFocusPainted(false);
            jol.setBorderPainted(false);
            box.add(jol);
            
            logout.setBounds(390,20,90,30);  
            logout.setFont(new Font("SansSerif", Font.BOLD, 14));
            logout.setBackground(orange);
            logout.setForeground(white);
            logout.setOpaque(true);
            logout.setFocusPainted(false);
            logout.setBorder(BorderFactory.createLineBorder(line,1,true));
            box.add(logout);
            
            
        }

    @Override
    public void actionPerformed(ActionEvent e) {
            if(e.getSource() == mcd){
                mcdoRestaurant re = new mcdoRestaurant(customerid);
                re.setVisible(true);
                this.dispose();
                
            }else if(e.getSource() == chow){
                chowRestaurant r = new chowRestaurant(customerid);
                r.setVisible(true);
                this.dispose();
                
            }else if(e.getSource() == mang){
                mangRestaurant m = new mangRestaurant(customerid);
                m.setVisible(true);
                this.dispose();
                
            }else if(e.getSource() == jol){
                jolRestaurant r = new jolRestaurant(customerid);
                r.setVisible(true);
                this.dispose();
                
            }else if(e.getSource() == logout){
                int confirm = JOptionPane.showConfirmDialog(this, "Log out?", "Logout", JOptionPane.YES_NO_OPTION);
                if(confirm == JOptionPane.YES_OPTION){
                    Restaurant r = new Restaurant(customerid);
                    r.setVisible(true);
                    this.dispose();
                }
            } 
       
    }
        
}
