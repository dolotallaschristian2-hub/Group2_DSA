
package com.mycompany.fooddelivery;

import java.awt.*;
import java.util.ArrayList;
import javax.swing.*;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class resSearch extends JFrame implements ActionListener {

    private JTextField searchField;
    private JButton searchButton;
    private JTextArea resultArea;

    // Correct Hash Table class
    private final Hashing hashTable;

    public resSearch() {

        hashTable = new Hashing();

        setTitle("Bai N Eat - Restaurant Search");
        setSize(500, 450);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);
        setResizable(false);

        JLabel title = new JLabel("Restaurant Location Search");
        title.setFont(new Font("Arial", Font.BOLD, 20));
        title.setBounds(75, 25, 350, 30);
        add(title);

        JLabel locationLabel = new JLabel("Enter Graph Location:");
        locationLabel.setFont(new Font("Arial", Font.BOLD, 14));
        locationLabel.setBounds(40, 85, 250, 25);
        add(locationLabel);

        searchField = new JTextField();
        searchField.setBounds(40, 115, 290, 35);
        add(searchField);

        searchButton = new JButton("Search");
        searchButton.setBounds(340, 115, 100, 35);
        add(searchButton);

        resultArea = new JTextArea();
        resultArea.setEditable(false);
        resultArea.setLineWrap(true);
        resultArea.setWrapStyleWord(true);
        resultArea.setFont(new Font("Arial", Font.PLAIN, 15));

        JScrollPane scrollPane = new JScrollPane(resultArea);
        scrollPane.setBounds(40, 175, 400, 200);
        add(scrollPane);

        searchButton.addActionListener(this);
        searchField.addActionListener(this);

        setVisible(true);
    }

    private void searchRestaurant() {

        String location = searchField.getText().trim();

        if (location.isEmpty()) {
            JOptionPane.showMessageDialog(
                this,
                "Please enter a graph location!"
            );
            return;
        }

        ArrayList<String> restaurants =
            hashTable.searchRestaurant(location);

        resultArea.setText("");

        if (restaurants.isEmpty()) {

            resultArea.setText(
                "No restaurants found at:\n" + location
            );

        } else {

            resultArea.append("Customer Location: " + location + "\n\n");
            resultArea.append("Available Restaurants:\n\n");

            for (String restaurant : restaurants) {
                resultArea.append(" - " + restaurant + "\n");
            }
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
      if(e.getSource() == searchButton){
              searchRestaurant();
      }else if(e.getSource() == searchField){
            searchRestaurant();
      }
    }
}
