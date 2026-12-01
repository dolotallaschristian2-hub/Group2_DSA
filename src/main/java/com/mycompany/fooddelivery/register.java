package com.mycompany.fooddelivery;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;


public class register extends JFrame implements ActionListener{
    private JLabel username, password, again;
    private JTextField user;
    private JPasswordField pass, confirm;
    private JButton create, back;
    private JPanel panel;
    private int customerid;       
    
    
    public register(int customerid){
        setTitle("Registration");
        setSize(600, 600);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        
        this.customerid = customerid;
        
        panel = new JPanel();
        panel.setBounds(120, 120, 360, 250);
        panel.setLayout(null);
        add(panel);

        //      LABELS
        
        username = new JLabel("Username:");
        username.setBounds(30, 30, 100, 40);
        panel.add(username);
        
        password = new JLabel("Password:");
        password.setBounds(30, 75, 100, 40);
        panel.add(password);
        
        again = new JLabel("Confirm Password:");
        again.setBounds(30, 120, 120, 40);
        panel.add(again);
       
        //      TEXT AND PASSWORD
        
        user = new JTextField();
        user.setBounds(140, 40, 170, 20);
        panel.add(user);
        
        pass = new JPasswordField();
        pass.setBounds(140, 85, 170, 20);
        panel.add(pass);
        
        confirm = new JPasswordField();
        confirm.setBounds(140, 130, 170, 20);
        panel.add(confirm);
        
        //      BUTTONS
        
        create = new JButton("Create Account");
        create.setBounds(100, 170, 160, 45);
        panel.add(create);
        
        back = new JButton("<----");
        back.setBounds(20, 10, 80, 40);
        add(back);
        
        create.addActionListener(this);
        back.addActionListener(this);
        
        Color peach = new Color(250, 232, 210);
        Color white = Color.WHITE;
        Color dark = new Color(28, 33, 39);
        Color orange = new Color(224, 90, 43);
        Color light = new Color(248, 250, 252);
        Color line = new Color(224, 229, 235);
        
        getContentPane().setBackground(peach);
        
        panel.setBounds(50,50,500,440);
        panel.setBackground(white);
        panel.setBorder(BorderFactory.createLineBorder(line,1,true));
        
        JLabel title = new JLabel("Create Account",SwingConstants.CENTER);
        title.setBounds(0, 60, 500, 35);
        title.setFont(new Font("SansSerif", Font.BOLD, 22));
        title.setForeground(dark);
        panel.add(title);
        
        username.setBounds(40,125,165,32);
        username.setFont(new Font("SansSerif",Font.BOLD,14));
        username.setForeground(dark);
        
        password.setBounds(40,175,165,32);
        password.setFont(new Font("SansSerif",Font.BOLD,14));
        password.setForeground(dark);
        
        again.setBounds(40,225,165,32);
        again.setFont(new Font("SansSerif",Font.BOLD,14));
        again.setForeground(dark);
        
        user.setBounds(215,125,225,32);
        user.setFont(new Font("SansSerif",Font.BOLD,14));
        user.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(line,1,true),BorderFactory.createEmptyBorder(0,8,0,8)));
      
        pass.setBounds(215,175,225,32);
        pass.setFont(new Font("SansSerif",Font.BOLD,14));
        pass.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(line,1,true),BorderFactory.createEmptyBorder(0,8,0,8)));
     
        confirm.setBounds(215,225,225,32);
        confirm.setFont(new Font("SansSerif",Font.BOLD,14));
        confirm.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(line,1,true),BorderFactory.createEmptyBorder(0,8,0,8)));
        
        create.setBounds(175,295,160,42);
        create.setFont(new Font("SansSerif", Font.BOLD, 14));
        create.setBackground(orange);
        create.setForeground(white);
        create.setOpaque(true);
        create.setFocusPainted(false);
        create.setBorderPainted(false);
        
        back.setBounds(20,20,75,30);
        back.setFont(new Font("SansSerif", Font.BOLD, 14));
        back.setBackground(light);
        back.setForeground(white);
        back.setOpaque(true);
        back.setFocusPainted(false);
        back.setBorder(BorderFactory.createLineBorder(line,1,true));
         
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == create){
//            Create Account button 
            String username =user.getText().trim();
            String word = new String (pass.getPassword());
            String agains = new String (confirm.getPassword());
            
            if (username.isEmpty()){
//                Error occurs if the user did not enter any username at all
                JOptionPane.showMessageDialog(this, "Please Enter Username", "Error", JOptionPane.ERROR_MESSAGE); 
                return;
            }
            else if(word.isEmpty()){
//                Error occurs if the user did not enter password after they enter the username
                JOptionPane.showMessageDialog(this, "Please enter password", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }else if (!word.equals(agains)){
//                This would occur if they first password did not match the second password
                JOptionPane.showMessageDialog(this, "Please check your password", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }   
            try{
//                Hashing the password they created in database
                String hashp = encryption.hash(word);
                String sql = "INSERT INTO logindb.users SET username = ?, password =  ?";
                try(Connection cn = DBConnection.getConnection()){
                   PreparedStatement st = cn.prepareStatement(sql);
                   
                   st.setString(1, username);
                   st.setString(2, hashp);
                   
                   int result = st.executeUpdate();
                   System.out.println("Rows Inserted " + result);
//                   This would occur if they are successfully give the neccessary requirements 
                   JOptionPane.showMessageDialog(this, "Account is Created", "Account", JOptionPane.INFORMATION_MESSAGE);
                
                fooddeliveryGUI fooddelivery = new fooddeliveryGUI(customerid);
                fooddelivery.setVisible (true);
                this.dispose();
                }
                
                }catch (SQLException ex){
                    JOptionPane.showMessageDialog(this, "Database Error" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
                catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Encryption has an Error" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
        else if(e.getSource() == back){
//            Going back to the login page
            fooddeliveryGUI fd = new fooddeliveryGUI(customerid);
            fd.setVisible(true);
            this.dispose();
        }
        }
    }

