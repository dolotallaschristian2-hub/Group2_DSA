package com.mycompany.fooddelivery;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;
import java.sql.*;


public class menuAdd extends JFrame implements ActionListener{
    private JLabel title, rest, name,desc, price;
    private JTextField resID, restname, descrp, prices;
    private JButton save, clear, back;
    private int customerid;
    
    menuAdd(int customerid){
        setTitle("Menu Add Item ");
        setSize(600, 600);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);
        setLocationRelativeTo(null);
        
        this.customerid = customerid;
        
        title = new JLabel("Add Menu Item",SwingConstants.CENTER);
        title.setFont(new Font("Arial",Font.BOLD, 14));
        title.setBounds(200, 20, 250, 30);
        add(title);
        
        rest = new JLabel("Food ID: ");
        rest.setBounds(80, 90, 130, 30);
        add(rest);
        
        resID = new JTextField();
        resID.setBounds(180, 90, 250, 30);
        add(resID);
        
        name = new JLabel("Food Name: ");
        name.setBounds(80, 140, 130, 30);
        add(name);
        
        restname = new JTextField();
        restname.setBounds(180, 140, 250, 30);
        add(restname);
        
        desc = new JLabel("Description: ");
        desc.setBounds(80, 190, 130, 30);
        add(desc);
        
        descrp = new JTextField();
        descrp.setBounds(180, 190, 250, 30);
        add(descrp);
        
        price = new JLabel("Price: ");
        price.setBounds(80, 240, 130, 30);
        add(price);
        
        prices = new JTextField();
        prices.setBounds(180, 240, 250, 30);
        add(prices);
        
        save = new JButton("Save");
        save.setBounds(240, 300, 70, 30);
        add(save);
        
        clear = new JButton("Clear");
        clear.setBounds(330, 300, 70, 30);
        add(clear);
        
        back = new JButton("Back");
        back.setBounds(20, 10, 80, 40);
        add(back);
        
        save.addActionListener(this);
        clear.addActionListener(this);
        back.addActionListener(this);
        
        Color peach = new Color(250, 232, 210);
        Color white = Color.WHITE;
        Color dark = new Color(28, 33, 39);
        Color orange = new Color(224, 90, 43);
        Color light = new Color(248, 250, 252);
        Color line = new Color(224, 229, 235);
        
        getContentPane().setBackground(peach);
        
        JPanel box = new JPanel();
        box.setLayout(null);
        box.setBounds(30,50,540,490);
        box.setBackground(white);
        box.setBorder(BorderFactory.createLineBorder(line,1,true));
        add(box);
        
        back.setBounds(20, 20, 75, 30);
        back.setFont(new Font("SansSerif", Font.BOLD, 14));
        back.setBackground(light);
        back.setForeground(dark);
        back.setOpaque(true);
        back.setFocusPainted(false);
        back.setBorder(BorderFactory.createLineBorder(line, 1, true));
        box.add(back);
        
        title.setBounds(0, 60, 500, 35);
        title.setFont(new Font("SansSerif", Font.BOLD, 22));
        title.setForeground(dark);
        box.add(title);
        
        rest.setBounds(40, 125, 130, 32);
        rest.setFont(new Font("SansSerif", Font.BOLD, 14));
        rest.setForeground(dark);
        box.add(rest);
        
        name.setBounds(40, 175, 130, 32);
        name.setFont(new Font("SansSerif", Font.BOLD, 14));
        name.setForeground(dark);
        box.add(name);
        
        desc.setBounds(40, 225, 130, 32);
        desc.setFont(new Font("SansSerif", Font.BOLD, 14));
        desc.setForeground(dark);
        box.add(desc);
        
        price.setBounds(40, 275, 130, 32);
        price.setFont(new Font("SansSerif", Font.BOLD, 14));
        price.setForeground(dark);
        box.add(price);
        
        resID.setBounds(180, 125, 260, 32);
        resID.setFont(new Font("SansSerif",Font.BOLD,14));
        resID.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(line,1,true),
                BorderFactory.createEmptyBorder(0,8,0,8)));
        box.add(resID);
        
        restname.setBounds(180, 175, 260, 32);
        restname.setFont(new Font("SansSerif",Font.BOLD,14));
        restname.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(line,1,true),
                BorderFactory.createEmptyBorder(0,8,0,8)));
        box.add(restname);
        
        descrp.setBounds(180, 225, 260, 32);
        descrp.setFont(new Font("SansSerif",Font.BOLD,14));
        descrp.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(line,1,true),
                BorderFactory.createEmptyBorder(0,8,0,8)));
        box.add(descrp);
        
        prices.setBounds(180, 275, 260, 32);
        prices.setFont(new Font("SansSerif",Font.BOLD,14));
        prices.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(line,1,true),
                BorderFactory.createEmptyBorder(0,8,0,8)));
        box.add(prices);
        
        save.setBounds(130,340,110,42);
        save.setFont(new Font("SansSerif", Font.BOLD, 14));
        save.setBackground(orange);
        save.setForeground(white);
        save.setOpaque(true);
        save.setFocusPainted(false);
        save.setBorderPainted(false);
        box.add(save);
        
        clear.setBounds(260,340,110,42);
        clear.setFont(new Font("SansSerif", Font.BOLD, 14));
        clear.setBackground(orange);
        clear.setForeground(white);
        clear.setOpaque(true);
        clear.setFocusPainted(false);
        clear.setBorderPainted(false);
        box.add(clear);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
            if(e.getSource() == save){
                  String foodID = resID.getText().trim();
                  String foodname = restname.getText().trim();
                  String des = descrp.getText().trim();
                  String pri = prices.getText().trim();
                  
                  if(foodID.isEmpty() || foodname.isEmpty() || pri.isEmpty()){
                      JOptionPane.showMessageDialog(this, "Please Input Food ID, Name and Price", "Info", JOptionPane.INFORMATION_MESSAGE);
                      return;
                  }
                  int foodId;
                  double money;
                  try{
                    foodId = Integer.parseInt(foodID);
                    money = Double.parseDouble(pri);
                    
                    if(foodId <=0 || money <= 0 || !Double.isFinite(money)){
                        JOptionPane.showMessageDialog(this, "Enter a Valid Amount and ID", "Error", JOptionPane.ERROR_MESSAGE);
                        return;
                    } 
                    }catch(NumberFormatException ex){
                    JOptionPane.showMessageDialog(this, "Restaurant ID must be a whole number "+ "and price must be numeric.");
                    return;
                    
                   }
                   String sql = "INSERT INTO menu (food_id , item_name , description , price) VALUES (?, ?, ?, ?)";
                   try{
                      Connection c = DBConnection.getConnection(); 
                      PreparedStatement pst = c.prepareStatement(sql);
                      
                      pst.setInt(1, foodId);
                      pst.setString(2, foodname);
                      pst.setString(3, des);
                      pst.setDouble(4, money);
                      
                      int rows = pst.executeUpdate();
                      
                      if(rows > 0){
                          JOptionPane.showMessageDialog(this, "Menu Item Saved Successfully");
                          
                          resID.setText("");
                          restname.setText("");
                          descrp.setText("");
                          prices.setText("");
                      }
                      
                      
                   }catch(SQLException ex){
                       JOptionPane.showMessageDialog(this, "Error Saving Menu" + ex.getMessage(),"Database Error", JOptionPane.ERROR_MESSAGE );
                   }
            }   else if(e.getSource() == clear){
                resID.setText("");
                restname.setText("");
                descrp.setText("");
                prices.setText("");
                
            } else if(e.getSource() == back){
                mcdoRestaurant r = new mcdoRestaurant(customerid);
                r.setVisible(true);
                this.dispose();
        }
    }   
}
