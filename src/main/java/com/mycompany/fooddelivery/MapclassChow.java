package com.mycompany.fooddelivery;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;
import java.util.*;
import java.sql.*;

public class MapclassChow extends JFrame implements ActionListener{
    private final int customerId;
    private final String resName = "Chowking Shell Mamplasan";
    private final String resLoc = "Shell SLEX Mamplasan, Brgy. Mamplasan";
    private JLabel title, name, add, custt;
    private JButton con, route;
    private route deliveryRoute;
    private JComboBox<String> loc;
    private JTextArea text;
    private JScrollPane sc;
    private final int orderId;
    
    MapclassChow(int customerId, int orderId){
        this.customerId = customerId;
        this.orderId = orderId;
        
        setTitle("Bai N Eat - Restaurant Location");
        setSize(600, 650);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);
        setResizable(false);
        
        deliveryRoute = new route();
        
        deliveryRoute.addRoad(resName, "Biñan Plaza" , 2.15);
        deliveryRoute.addRoad("Biñan Plaza", "Biñan City Hall", 4.5);
        deliveryRoute.addRoad(resName, "Biñan City Hall", 1.0);
        deliveryRoute.addRoad("Biñan City Hall", "Customer Location A", 1.5);
        deliveryRoute.addRoad("Biñan Plaza", "Customer Location A", 2.0);
        deliveryRoute.addRoad(resName, "PUP Biñan- CITE", 5);
        deliveryRoute.addRoad("Biñan City Hall", resLoc, 1.25);
        deliveryRoute.addRoad("Santo Tomas", "PUP Biñan - CITE", 4);
        deliveryRoute.addRoad(resLoc, "Biñan Plaza", 2);
        deliveryRoute.addRoad(resLoc, "Santo Tomas", 2.25);
        deliveryRoute.addRoad(resLoc, "San Antonio", 2.15);
        deliveryRoute.addRoad(resLoc, "Pavilion", 1.15);
        deliveryRoute.addRoad(resLoc, "Canlalay", 4);
        deliveryRoute.addRoad("Pavilion", "Biñan Plaza", 3);
        
        loc = new JComboBox<>();
        loadCustomerAdd();
        loc.setBounds(180, 430, 200, 25);
        add(loc);
        
        
        title = new JLabel("Restaurant Location");
        title.setBounds(30, 20, 400, 35);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        add(title);
        
        custt = new JLabel("Customer Location");
        custt.setBounds(30, 430, 150, 25);
        add(custt);
        
        name = new JLabel(resName);
        name.setBounds(30, 65, 500, 30);
        name.setFont(new Font("Arial", Font.PLAIN, 13));
        add(name);
        
        add = new JLabel(resLoc);
        add.setFont(new Font("Arial", Font.PLAIN, 13));
        add.setBounds(30, 100, 530, 25);
        add(add);
        
        MapPanel mapPanel = new MapPanel();
        mapPanel.setBounds(30, 140, 520, 280);
        add(mapPanel);
        
        con = new JButton("Continue to Menu");
        con.setBounds(250, 465, 200, 35);
        add(con);
        
        route = new JButton("Find Shortest Route");
        route.setBounds(30, 465, 200, 35);
        add(route);
        
        text = new JTextArea();
        text.setEditable(false);
        sc = new JScrollPane(text);
        sc.setBounds(30, 510, 520, 50);
        add(sc);

        route.addActionListener(this);
        con.addActionListener(this);
        
        
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == con){
            chowCustomer m = new chowCustomer(customerId);
            m.setVisible(true);
            this.dispose();
            
        }else if(e.getSource() == route){
         String address = (String)loc.getSelectedItem();
            
                if(address == null){
                JOptionPane.showMessageDialog(this, "No Delivery Address Found");
                return;
                }
            
            String destination = "";
            
                if(address.toLowerCase().contains("san antonio")){
                    destination = "San Antonio";
                }
                else if(address.toLowerCase().contains("santo Tomas")|| address.toLowerCase().contains("sto.tomas")){
                    destination = "Santo Tomas";
                }
                else if(address.toLowerCase().contains("pup cite") || address.toLowerCase().contains("canlalay")){
                    destination = "Pup Cite";
                }
                else if(address.toLowerCase().contains("pup") || address.toLowerCase().contains("zapote")){
                    destination = "Pup Main";
                }   
                else if(address.toLowerCase().contains("plaza") || address.toLowerCase().contains("poblacion")){
                    destination = "Biñan Plaza";
                }
                else if(address.toLowerCase().contains("mamplasan")){
                    destination = resLoc;
                }
                else if(address.toLowerCase().contains("pavilion")){
                    destination = "Pavilion Mall";
                }
                else if(address.toLowerCase().contains("canlalay")){
                    destination = "Canlalay";
                }
                if(destination.isEmpty()){
                    text.setText("Location is not Supported Yet");
                    return;
                }
                
                LinkedList<String> shortestPath = deliveryRoute.Shortestroute(resName, destination);
                
                if(shortestPath == null){
                    text.setText("No Available Route");
                }else{
                    double distance = deliveryRoute.getDistance(resName, destination);
                    
                    text.setText("Shortest Route:\n "
                            + String.join("---->", shortestPath)
                            + "\n Total Distance: " + distance + "km");
                }
            
            }
    }
    
    public class MapPanel extends JPanel {

    MapPanel() {
        setBackground(new Color(235, 240, 230));
        setBorder(BorderFactory.createLineBorder(Color.GRAY));
    }

   
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g.create();

        g2.setRenderingHint(
            RenderingHints.KEY_ANTIALIASING,
            RenderingHints.VALUE_ANTIALIAS_ON
        );

        int width = getWidth();
        int height = getHeight();

        // Background
        g2.setColor(new Color(225, 235, 215));
        g2.fillRect(0, 0, width, height);

        // Parks
        g2.setColor(new Color(160, 205, 145));
        g2.fillRoundRect(30, 30, 150, 110, 20, 20);
        g2.fillRoundRect(width - 190, 30, 150, 110, 20, 20);
        g2.fillRoundRect(30, height - 150, 140, 110, 20, 20);

        // Buildings
        g2.setColor(new Color(190, 190, 190));
        g2.fillRect(220, 40, 100, 65);
        g2.fillRect(width - 310, 40, 100, 65);
        g2.fillRect(220, height - 130, 100, 65);
        g2.fillRect(width - 310, height - 130, 100, 65);

        // Roads
        g2.setColor(Color.WHITE);
        g2.setStroke(new BasicStroke(35));

        // Horizontal roads
        g2.drawLine(0, height / 3, width, height / 3);
        g2.drawLine(0, height * 2 / 3, width, height * 2 / 3);

        // Vertical roads
        g2.drawLine(width / 3, 0, width / 3, height);
        g2.drawLine(width * 2 / 3, 0, width * 2 / 3, height);

        // Road borders
        g2.setColor(new Color(170, 170, 170));
        g2.setStroke(new BasicStroke(2));

        g2.drawLine(0, height / 3, width, height / 3);
        g2.drawLine(0, height * 2 / 3, width, height * 2 / 3);
        g2.drawLine(width / 3, 0, width / 3, height);
        g2.drawLine(width * 2 / 3, 0, width * 2 / 3, height);

        // Road names
        g2.setColor(Color.DARK_GRAY);
        g2.setFont(new Font("Arial", Font.BOLD, 12));

        g2.drawString("National Road", 15, height / 3 - 15);
        g2.drawString("SLEX ", 15, height * 2 / 3 - 15);
        g2.drawString("Shell Mamplasan", width / 3 + 15, 20);
        g2.drawString("Olivares South", width * 2 / 3 + 15, 20);

        // Landmarks
        drawMarker(g2, 70, height / 3 - 12,
                   Color.BLUE, "SLEX");

        drawMarker(g2, width / 3 + 20, 60,
                   Color.ORANGE, "Customer");

        // Restaurant
        drawMarker(g2, width * 2 / 3 - 10,
                   height * 2 / 3 - 12,
                   Color.RED, "Shell Mamplasan");

        // Customer
        drawMarker(g2, width - 100, height - 100,
                   new Color(30, 150, 70), "Chowking");

        g2.dispose();
    }

    private void drawMarker(Graphics2D g2, int x, int y,
                            Color color, String label) {

        g2.setColor(color);
        g2.fillOval(x, y, 22, 22);

        g2.setColor(Color.WHITE);
        g2.fillOval(x + 6, y + 6, 10, 10);

        g2.setColor(Color.BLACK);
        g2.setFont(new Font("Arial", Font.BOLD, 12));

        g2.drawString(label, x + 25, y + 15);
    }
}

    
   private void loadCustomerAdd(){
       String sql = "SELECT address FROM orders_chow "
               + "WHERE customerid = ? AND orderid = ?";
       
       try(Connection c = DBConnection.getConnection();
               PreparedStatement pse = c.prepareStatement(sql)){
           
            pse.setInt(1, customerId);
            pse.setInt(2, orderId);

            try(ResultSet rs = pse.executeQuery()){
                if(rs.next()){
                    String cust = rs.getString("address");
                    loc.addItem(cust);
                }else{
                    JOptionPane.showMessageDialog(this, "Delivery Address not Found");
                }
            }
            
       }catch(SQLException ex){
           JOptionPane.showMessageDialog(this, "Unable to load delivery address " + ex.getMessage());
       }
   }
    
}

