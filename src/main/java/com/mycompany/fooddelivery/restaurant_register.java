package com.mycompany.fooddelivery;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;


public class restaurant_register extends JFrame implements ActionListener{
    private JLabel label ,user ,password, again;
    private JButton create, back, agains;
    private JTextArea text;
    private JPasswordField pass, another;
    private int customerid;
    
        restaurant_register(int customerid){
        setSize(600, 600);
        setLocationRelativeTo(null);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);
        
        this.customerid = customerid;
        
        label = new JLabel("Create Account", SwingConstants.CENTER);
        label.setBounds(220, 90, 120, 30);
        add(label);
        
        user = new JLabel("Username: ");
        user.setBounds(170, 140, 80, 30);
        add(user);
        
        password = new JLabel("Password: ");
        password.setBounds(170, 200, 80, 30);
        add(password);
        
        again = new JLabel("Confirm Password: ");
        again.setBounds(170, 260, 120, 30);
        add(again);
        
        text = new JTextArea();
        text.setBounds(240, 140, 150, 30);
        add(text);
        
        pass = new JPasswordField();
        pass.setBounds(240, 200, 150, 30);
        add(pass);
       
        another = new JPasswordField();
        another.setBounds(290, 260, 150, 30);
        add(another);
        
        create = new JButton("Create");
        create.setBounds(220, 310, 90, 30);
        add(create);
        
        back = new JButton("<-----");
        back.setBounds(20, 10, 80, 30);
        add(back);
        
        create.addActionListener(this);
        back.addActionListener(this);
        
        Color peach = new Color(250, 232, 210);
        Color white = Color.WHITE;
        Color text1 = new Color(28, 33, 39);
        Color orange = new Color(224, 90, 43);
        Color light = new Color(248, 250, 252);
        Color line = new Color(224, 229, 235);
        
         getContentPane().setBackground(peach);
         
         JPanel card = new JPanel();
         card.setLayout(null);
         card.setBounds(50, 50, 500, 440);
         card.setBackground(white);
         card.setBorder(BorderFactory.createLineBorder(line, 1, true));
         add(card);
         
         label.setBounds(0,60,500,35);
         label.setFont(new Font("SansSerif",Font.BOLD,22));
         label.setForeground(text1);
         card.add(label);
         
         user.setBounds(40,125,165,32);
         user.setFont(new Font("SansSerif",Font.BOLD,14));
         user.setForeground(text1);
         card.add(user);
         
         password.setBounds(40,175,165,32);
         password.setFont(new Font("SansSerif",Font.BOLD,14));
         password.setForeground(text1);
         card.add(password);
         
         again.setBounds(40,225,165,32);
         again.setFont(new Font("SansSerif",Font.BOLD,14));
         again.setForeground(text1);
         card.add(again);
         
         text.setBounds(215,125,225,32);
         text.setFont(new Font("SansSerif",Font.BOLD,14));
         text.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(line,1,true),BorderFactory.createEmptyBorder(0,8,0,8)));
         card.add(text);
         
         pass.setBounds(215,175,225,32);
         pass.setFont(new Font("SansSerif",Font.BOLD,14));
         pass.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(line,1,true),BorderFactory.createEmptyBorder(0,8,0,8)));
         card.add(pass);
         
         another.setBounds(215,225,225,32);
         another.setFont(new Font("SansSerif",Font.BOLD,14));
         another.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(line,1,true),BorderFactory.createEmptyBorder(0,8,0,8)));
         card.add(another);
         
         create.setBounds(175,295,160,42);
         create.setFont(new Font("SansSerif", Font.BOLD, 14));
         create.setBackground(orange);
         create.setForeground(white);
         create.setOpaque(true);
         create.setFocusPainted(false);
         create.setBorderPainted(false);
         card.add(create);
         
         back.setBounds(20,20,75,30);
         back.setFont(new Font("SansSerif", Font.BOLD, 14));
         back.setBackground(light);
         back.setForeground(white);
         back.setOpaque(true);
         back.setFocusPainted(false);
         back.setBorder(BorderFactory.createLineBorder(line,1,true));
         card.add(back);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == create){
            String user = text.getText().trim();
            String password = new String (pass.getPassword());
            String agains = new String(another.getPassword());
            
            if(user.isEmpty()){
                JOptionPane.showMessageDialog(this, "Please input username", "Info", JOptionPane.INFORMATION_MESSAGE);
            }else if(password.isEmpty()){    
                 JOptionPane.showMessageDialog(this, "Please input password", "Info", JOptionPane.INFORMATION_MESSAGE);
            }else if(!password.equals(agains)){
                 JOptionPane.showMessageDialog(this, "Please input correct password", "Error", JOptionPane.ERROR_MESSAGE);
            }else{
                try{
                    String hash = encryption.hash(password);
                    String sql = "INSERT INTO restaurant_accounts SET username = ?, password = ?";
                    try(Connection c = DBConnection.getConnection()){
                        PreparedStatement p = c.prepareStatement(sql);
                        
                        p.setString(1, user);
                        p.setString(2, hash);
                        
                        int Resultset = p.executeUpdate();
                        JOptionPane.showMessageDialog(this, "Account is Created", "Info", JOptionPane.INFORMATION_MESSAGE);
                        
                        Restaurant r = new Restaurant(customerid);
                        r.setVisible(true);
                        this.dispose();
                        
                    }catch(SQLException ex){
                        JOptionPane.showMessageDialog(this, "Password has an error" + ex, "Error", JOptionPane.ERROR_MESSAGE);
                    }
                }catch(Exception ex){
                    JOptionPane.showMessageDialog(this, "Database Error" + ex ,"Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        
        }else if(e.getSource() == back){
            Restaurant r = new Restaurant(customerid);
            r.setVisible(true);
            this.dispose();
        }
    }
}
