package com.mycompany.fooddelivery;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;


public class Restaurant extends JFrame implements ActionListener {
    
    private Color bgColor = new Color(250, 232, 210);
    private Color paneColor = Color.WHITE;
    private Color borderColor = new Color(224, 229, 235);
    private Color textColor = new Color(28, 33, 39);
    private Color primaryBtnbg = new Color(224, 90, 43);
    private Color secondaryBtnbg = new Color(248, 250, 252);
                        
    private JLabel label, user, pass;
    private JButton login, create, back;
    private JTextField text;
    private JPasswordField password;
    private JPanel panel;
    private int customerid; 
    
    private void styleButton(JButton btn, boolean primary){
        btn.setFont(new Font("SansSerif", Font.BOLD, 14));
        btn.setFocusPainted(false);
        btn.setOpaque(true);
        
        if(primary){
            btn.setBackground(primaryBtnbg);
            btn.setForeground(Color.WHITE);
            btn.setBorderPainted(false);
        }else{
            btn.setBackground(secondaryBtnbg);
            btn.setForeground(textColor);
            btn.setBorder(BorderFactory.createLineBorder(borderColor,1,true));
        }
    }
    Restaurant(int customerid){
        setSize(600, 600);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);
        setLocationRelativeTo(null);
        getContentPane().setBackground(bgColor);
        
        this.customerid = customerid;
        
        panel = new JPanel();
        panel.setLayout(null);
        panel.setBounds(50, 50, 500, 440);
        panel.setBackground(paneColor);
        panel.setBorder(BorderFactory.createLineBorder(borderColor,1,true));
        add(panel);
        
        label = new JLabel("Restaurant Account",SwingConstants.CENTER);
        label.setBounds(0, 60, 500, 35);
        label.setFont(new Font("SansSerif", Font.BOLD, 22));
        label.setForeground(textColor);
        panel.add(label);
        
        user = new JLabel("Username: ");
        user.setBounds(50, 125, 115, 32);
        user.setFont(new Font("SansSerif", Font.BOLD, 14));
        user.setForeground(textColor);
        panel.add(user);
        
        pass = new JLabel("Password: ");
        pass.setBounds(50, 175, 115, 32);
        pass.setFont(new Font("SansSerif", Font.BOLD, 14));
        pass.setForeground(textColor);
        panel.add(pass);
        
        text = new JTextField();
        text.setBounds(165, 125, 185, 32);
        text.setFont(new Font("SansSerif",Font.BOLD,14));
        text.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(borderColor,1,true),
                BorderFactory.createEmptyBorder(0,8,0,8)));
        panel.add(text);

        password = new JPasswordField();
        password.setBounds(165, 175, 185, 32);
        password.setFont(new Font("SansSerif",Font.BOLD,14));
        password.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(borderColor,1,true),
                BorderFactory.createEmptyBorder(0,8,0,8)));
        panel.add(password);
        
        login = new JButton("Log In");
        login.setBounds(175, 245, 160, 42);
        styleButton(login,true);
        panel.add(login);
        
        create = new JButton("Create Account");
        create.setBounds(175, 300, 160, 42);
        styleButton(create,false);
        panel.add(create);
        
        back = new JButton("<-----");
        back.setBounds(20, 20, 75, 30);
        styleButton(back,false);
        panel.add(back);
        
        login.addActionListener(this);
        back.addActionListener(this);
        create.addActionListener(this);
        
        
        
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == login){
            String user = text.getText().trim();
            String pass = new String (password.getPassword());
                if(user.isEmpty()){
                    JOptionPane.showMessageDialog(this, "Please Enter the Restaurant Account", "Error", JOptionPane.ERROR_MESSAGE);
                }else if(pass.isEmpty()){
                    JOptionPane.showMessageDialog(this, "Please Input the Password", "Error", JOptionPane.ERROR_MESSAGE);
                }else {
                    String sql = "SELECT * FROM restaurant_accounts WHERE BINARY username = ?";
                    try{
                        Connection c = DBConnection.getConnection();
                        PreparedStatement pst = c.prepareStatement(sql);
                        
                        pst.setString(1, user);
                        
                        ResultSet r = pst.executeQuery();
                        
                            if(r.next()){
                                String hash = r.getString("password");
                                
                                if(hash != null && !hash.isEmpty()){
                                        try{
                                            if(encryption.Password(pass, hash)){
                                                JOptionPane.showMessageDialog(this, "Login Sucessfully", "Login", JOptionPane.INFORMATION_MESSAGE);
                                                RestaurantHome h = new RestaurantHome(customerid);
                                                h.setVisible(true);
                                                this.dispose();
                                            }else{
                                                JOptionPane.showMessageDialog(this, "Access Denied", "Error", JOptionPane.ERROR_MESSAGE);
                                            }
                                        }catch(Exception ex){
                                            JOptionPane.showMessageDialog(this, "Password Verification Error" + ex, "Error", JOptionPane.ERROR_MESSAGE);
                                        }
                                }else{
                                    JOptionPane.showMessageDialog(this, "Invalid Username or Password", "Error", JOptionPane.ERROR_MESSAGE);
                                }
                            }else{
                                JOptionPane.showMessageDialog(this, "Invalid User or Password", "Error", JOptionPane.ERROR_MESSAGE);
                            }
                        
                        r.close();
                        pst.close();
                        c.close();
                        
                        
                    }catch(SQLException ex){
                        JOptionPane.showMessageDialog(this, "Database Error" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                    }
                }
            }
        
        else if(e.getSource() == back){
            int confirm = JOptionPane.showConfirmDialog(this, "Back?", "Info", JOptionPane.YES_NO_OPTION);
            if(confirm == JOptionPane.YES_OPTION ){
                Choices g = new Choices(customerid);
                g.setVisible(true);
                this.dispose();
            }
        }else if(e.getSource() == create){
            restaurant_register r = new restaurant_register(customerid);
            r.setVisible(true);
            this.dispose();
        }
    
    }    
}
