
package com.mycompany.fooddelivery;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class jolCustomer extends JFrame implements ActionListener {

    private final int customerid;

    private JLabel title, queueLabel, addressLabel;
    private JLabel phoneLabel, nameLabel, totalLabel;

    private JTable menuTable;
    private DefaultTableModel menuModel;

    private JTextArea cartArea, queueArea, address;

    private JComboBox<String> sizes;
    private JSpinner qty;

    private JTextField customerName, phone;

    private JButton addBtn, normalBtn, priorityBtn;
    private JButton trackbtn, back;

    private JScrollPane cartScroll, menuScroll;
    private JScrollPane addressScroll, queueScroll;

    private final List<String> cartItems = new ArrayList<>();

    private double cartTotal = 0;

    // Order model used for displaying database queue records.
    static class Order {

        int orderNo;
        int customerId;
        String items;
        String address;
        String type;
        String status;
        double total;
        int estmin;
        String urgent;
        int priolevel;

        Order(int orderNo, int customerId, String items,
              String address, String type, String status,
              double total, int estmin, String urgent) {

            this.orderNo = orderNo;
            this.customerId = customerId;
            this.items = items;
            this.address = address;
            this.type = type;
            this.status = status;
            this.total = total;
            this.estmin = estmin;
            this.urgent = urgent;
        }

        @Override
        public String toString() {
            return "Order #" + orderNo
                    + " [" + type + "]"
                    + "\nCustomer ID: " + customerId
                    + "\nStatus: " + status
                    + "\nAddress: " + address
                    + "\nItems: " + items
                    + "\nEstimated Minutes: " + estmin + " minutes"
                    + "\nUrgency: " + urgent
                    + "\nTotal: P" + String.format("%.2f", total)
                    + "\n-----------------------------";
        }
    }

    public jolCustomer(int customerid) {

        this.customerid = customerid;

        setTitle("Online Food Delivery System - Jollibee");
        setSize(700, 800);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setResizable(false);

        // Title
        title = new JLabel("Jollibee - FOOD DELIVERY",
                SwingConstants.CENTER);
        title.setBounds(180, 10, 350, 25);
        title.setFont(new Font("Arial", Font.BOLD, 17));
        add(title);

        // Menu table
        menuModel = new DefaultTableModel(
                new String[]{"Food ID", "Food Name", "Price"}, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        menuTable = new JTable(menuModel);
        menuTable.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION);

        menuScroll = new JScrollPane(menuTable);
        menuScroll.setBounds(20, 45, 645, 150);
        add(menuScroll);

        // Food size
        sizes = new JComboBox<>(
                new String[]{"Small", "Medium", "Large", "None"});
        sizes.setBounds(20, 205, 100, 30);
        add(sizes);

        // Quantity
        qty = new JSpinner(
                new SpinnerNumberModel(1, 1, 99, 1));
        qty.setBounds(135, 205, 60, 30);
        add(qty);

        // Add to cart
        addBtn = new JButton("Add to Cart");
        addBtn.setBounds(210, 205, 130, 30);
        add(addBtn);

        // Back button
        back = new JButton("<-----");
        back.setBounds(20, 5, 90, 25);
        add(back);

        // Cart
        cartArea = new JTextArea();
        cartArea.setEditable(false);

        cartScroll = new JScrollPane(cartArea);
        cartScroll.setBounds(20, 245, 645, 90);
        add(cartScroll);

        // Total
        totalLabel = new JLabel("Total: P0.00");
        totalLabel.setBounds(20, 340, 200, 25);
        add(totalLabel);

        // Customer information
        nameLabel = new JLabel("Customer Name:");
        nameLabel.setBounds(20, 375, 120, 25);
        add(nameLabel);

        customerName = new JTextField();
        customerName.setBounds(145, 375, 220, 25);
        add(customerName);

        phoneLabel = new JLabel("Phone Number:");
        phoneLabel.setBounds(380, 375, 110, 25);
        add(phoneLabel);

        phone = new JTextField();
        phone.setBounds(485, 375, 180, 25);
        add(phone);

        addressLabel = new JLabel("Delivery Address:");
        addressLabel.setBounds(20, 410, 120, 25);
        add(addressLabel);

        address = new JTextArea();
        address.setLineWrap(true);
        address.setWrapStyleWord(true);

        addressScroll = new JScrollPane(address);
        addressScroll.setBounds(145, 410, 520, 55);
        add(addressScroll);

        // Delivery buttons
        normalBtn = new JButton("Normal Delivery");
        normalBtn.setBounds(20, 475, 180, 30);
        add(normalBtn);

        priorityBtn = new JButton("Priority Delivery");
        priorityBtn.setBounds(215, 475, 180, 30);
        add(priorityBtn);

        trackbtn = new JButton("Track My Order");
        trackbtn.setBounds(410, 475, 150, 30);
        add(trackbtn);

        // Queue
        queueLabel = new JLabel("Delivery Order Queue");
        queueLabel.setBounds(20, 515, 250, 25);
        add(queueLabel);

        queueArea = new JTextArea();
        queueArea.setEditable(false);
        queueArea.setFont(new Font("Monospaced", Font.PLAIN, 12));

        queueScroll = new JScrollPane(queueArea);
        queueScroll.setBounds(20, 545, 645, 240);
        add(queueScroll);

        // Register listeners before showing the window.
        addBtn.addActionListener(this);
        trackbtn.addActionListener(this);
        back.addActionListener(this);

        normalBtn.addActionListener(e -> placeOrder(false));
        priorityBtn.addActionListener(e -> placeOrder(true));

        // Load database information.
        loadMenu();
        refreshQueues();
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == addBtn) {

            addToCart();

        } else if (e.getSource() == trackbtn) {

            trackMyOrder();

        } else if (e.getSource() == back) {

            Orderss previous = new Orderss(customerid);
            previous.setVisible(true);
            dispose();
        }
    }

    // =========================
    // ADD FOOD TO CART
    // =========================

    private void addToCart() {

        int selectedRow = menuTable.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(
                    this, "Please select a food item.");
            return;
        }

        // Account for JTable sorting.
        int row = menuTable.convertRowIndexToModel(selectedRow);

        Object nameValue = menuModel.getValueAt(row, 1);
        Object priceValue = menuModel.getValueAt(row, 2);

        if (nameValue == null || priceValue == null) {
            JOptionPane.showMessageDialog(
                    this, "Invalid menu item.");
            return;
        }

        String foodName = nameValue.toString();

        double price;

        try {
            price = Double.parseDouble(priceValue.toString());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(
                    this, "Invalid food price.");
            return;
        }

        if (price < 0) {
            JOptionPane.showMessageDialog(
                    this, "Food price cannot be negative.");
            return;
        }

        int quantity = (Integer) qty.getValue();

        String size = (String) sizes.getSelectedItem();

        if (size == null) {
            JOptionPane.showMessageDialog(
                    this, "Please select a food size.");
            return;
        }

        double multiplier;

        switch (size) {
            case "Small":
                multiplier = 1.0;
                break;

            case "Medium":
                multiplier = 1.2;
                break;

            case "Large":
                multiplier = 1.5;
                break;

            case "None":
                multiplier = 1.0;
                break;

            default:
                JOptionPane.showMessageDialog(
                        this, "Invalid food size.");
                return;
        }

        double subtotal = price * multiplier * quantity;

        String item = quantity + "x " + size + " " + foodName;

        cartItems.add(item);
        cartTotal += subtotal;

        cartArea.append(
                item + " = P"
                + String.format("%.2f", subtotal)
                + "\n"
        );

        totalLabel.setText(
                "Total: P" + String.format("%.2f", cartTotal));
    }

    // =========================
    // LOAD MENU
    // =========================

    private void loadMenu() {

        menuModel.setRowCount(0);

        String sql =
                "SELECT foodID, foodName, prices FROM menu_jollibee";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                menuModel.addRow(new Object[]{
                    rs.getInt("foodID"),
                    rs.getString("foodName"),
                    rs.getDouble("prices")
                });
            }

        } catch (SQLException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Unable to load menu: " + ex.getMessage(),
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // =========================
    // PLACE ORDER
    // =========================

    private void placeOrder(boolean isPriority) {

        if (cartItems.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this, "Your shopping cart is empty.");
            return;
        }

        String name = customerName.getText().trim();
        String customerPhone = phone.getText().trim();
        String deliveryAddress = address.getText().trim();

        if (name.isEmpty()
                || customerPhone.isEmpty()
                || deliveryAddress.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter your name, phone number "
                    + "and delivery address.");
            return;
        }

        if (!customerPhone.matches("[0-9+\\- ]{11,20}")) {
            JOptionPane.showMessageDialog(
                    this, "Please enter a valid phone number.");
            return;
        }

        if (cartTotal <= 0) {
            JOptionPane.showMessageDialog(
                    this, "Invalid order total.");
            return;
        }

        String items = String.join(", ", cartItems);

        String type = isPriority ? "PRIORITY" : "NORMAL";
        int estmin = isPriority ? 25 : 50;
        String urgent = isPriority ? "HIGH" : "LOW";

        Order order = new Order(0, customerid, items, deliveryAddress, type, "Pending", cartTotal, estmin, urgent);
          

        int savedOrderId = saveOrderDB(order);

        if (savedOrderId == -1) {
            return;
        }

        JOptionPane.showMessageDialog(
                this,
                "Order placed successfully!\n"
                + "Order Number: #" + savedOrderId
                + "\nDelivery Type: " + type
                + "\nEstimated Delivery: " + estmin + " minutes"
                + "\nUrgency: " + urgent
                + "\nTotal: P" + String.format("%.2f", cartTotal),
                "Order Successful",
                JOptionPane.INFORMATION_MESSAGE
        );

        // Clear cart only after successful database insertion.
        cartItems.clear();
        cartTotal = 0;

        cartArea.setText("");
        totalLabel.setText("Total: P0.00");

        qty.setValue(1);
        sizes.setSelectedIndex(0);

        refreshQueues();
    }

    // =========================
    // SAVE ORDER TO DATABASE
    // =========================

   private int saveOrderDB(Order order) {

        String sql =
                "INSERT INTO orders_jol "
                + "(customerid, items, address, total, status, type, estimated_minutes, urgency) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(
                     sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setInt(1, customerid);
            ps.setString(2, order.items);
            ps.setString(3, order.address);
            ps.setDouble(4, order.total);
            ps.setString(5, order.status);
            ps.setString(6, order.type);
            ps.setInt(7, order.estmin);
            ps.setString(8, order.urgent);

            int affectedRows = ps.executeUpdate();

            if (affectedRows == 0) {
                JOptionPane.showMessageDialog(
                        this, "Order was not saved.");
                return -1;
            }

            try (ResultSet rs = ps.getGeneratedKeys()) {

                if (rs.next()) {
                    return rs.getInt(1);
                }
            }

            JOptionPane.showMessageDialog(
                    this,
                    "Order saved, but the generated order ID "
                    + "could not be retrieved."
            );

        } catch (SQLException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Unable to save order: " + ex.getMessage(),
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }

        return -1;
    }

    // =========================
    // REFRESH DATABASE QUEUES
    // =========================

    private void refreshQueues() {

        String sql =
                "SELECT orderid, customerid, items, address, "
                + "total, status, type, estimated_minutes, urgency "
                + "FROM orders_jol "
                + "ORDER BY orderid ASC";

        List<Order> priorityOrders = new ArrayList<>();
        List<Order> normalOrders = new ArrayList<>();

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                String type = rs.getString("type");

                Order order = new Order(
                        rs.getInt("orderid"),
                        rs.getInt("customerid"),
                        rs.getString("items"),
                        rs.getString("address"),
                        type,
                        rs.getString("status"),
                        rs.getDouble("total"),
                        rs.getInt("estimated_minutes"),
                        rs.getString("urgency")
                );

                if ("PRIORITY".equalsIgnoreCase(type)) {
                    priorityOrders.add(order);

                } else if ("NORMAL".equalsIgnoreCase(type)) {
                    normalOrders.add(order);
                }
            }

            // Priority orders first, then normal orders.
            priorityOrders.sort(
                    Comparator.comparingInt(o -> o.orderNo));

            normalOrders.sort(
                    Comparator.comparingInt(o -> o.orderNo));

            StringBuilder sb = new StringBuilder();

            sb.append("========== PRIORITY DELIVERY QUEUE ==========\n\n");

            if (priorityOrders.isEmpty()) {
                sb.append("No priority orders.\n");
            } else {
                for (Order order : priorityOrders) {
                    sb.append(order).append("\n");
                }
            }

            sb.append("\n========== NORMAL DELIVERY QUEUE ==========\n\n");

            if (normalOrders.isEmpty()) {
                sb.append("No normal orders.\n");
            } else {
                for (Order order : normalOrders) {
                    sb.append(order).append("\n");
                }
            }

            queueArea.setText(sb.toString());
            queueArea.setCaretPosition(0);

        } catch (SQLException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Unable to refresh delivery queue: "
                    + ex.getMessage(),
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // =========================
    // TRACK MY ORDER
    // =========================

    private void trackMyOrder() {

        String sql =
                "SELECT orderid, items, total, status, type "
                + "FROM orders_jol "
                + "WHERE customerid = ? "
                + "ORDER BY orderid DESC";

        List<Integer> orderIds = new ArrayList<>();
        List<String> orderOptions = new ArrayList<>();

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, customerid);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    int id = rs.getInt("orderid");

                    String items = rs.getString("items");
                    double total = rs.getDouble("total");
                    String status = rs.getString("status");
                    String type = rs.getString("type");

                    orderIds.add(id);

                    String details =
                            "Order #" + id
                            + " | " + type
                            + " | " + status
                            + " | " + items
                            + " | P" + String.format("%.2f", total);

                    orderOptions.add(details);
                }
            }

            if (orderIds.isEmpty()) {

                JOptionPane.showMessageDialog(
                        this,
                        "You don't have any orders to track.",
                        "Order Tracking",
                        JOptionPane.INFORMATION_MESSAGE
                );

                return;
            }

            int selectedIndex = JOptionPane.showOptionDialog(
                    this,
                    "Select the order you want to track:",
                    "Track My Order",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    orderOptions.toArray(),
                    orderOptions.get(0)
            );

            if (selectedIndex < 0
                    || selectedIndex >= orderIds.size()) {
                return;
            }

            int selectedOrderId = orderIds.get(selectedIndex);

            String trackSQL =
                    "SELECT status FROM orders_jol "
                    + "WHERE orderid = ? AND customerid = ?";

            try (PreparedStatement trackPS =
                    con.prepareStatement(trackSQL)) {

                trackPS.setInt(1, selectedOrderId);
                trackPS.setInt(2, customerid);

                try (ResultSet trackRS = trackPS.executeQuery()) {

                    if (trackRS.next()) {

                        String status = trackRS.getString("status");

                        JOptionPane.showMessageDialog(
                                this,
                                "Order Number: #" + selectedOrderId
                                + "\nYour Order Status: " + status,
                                "Order Tracking",
                                JOptionPane.INFORMATION_MESSAGE
                        );

                        MapClassJol map = new MapClassJol(customerid, selectedOrderId);
                        map.setVisible(true);
                        dispose();

                    } else {

                        JOptionPane.showMessageDialog(
                                this,
                                "Order not found. Please try again.",
                                "Tracking Error",
                                JOptionPane.WARNING_MESSAGE
                        );
                    }
                }
            }

        } catch (SQLException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Unable to track order: " + ex.getMessage(),
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}
