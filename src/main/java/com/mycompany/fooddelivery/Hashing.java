package com.mycompany.fooddelivery;

import java.util.*;

public class Hashing {
    private HashMap <String, ArrayList <String>> restable;
    
    public Hashing(){
        
        restable = new HashMap<>();

        // McDonald's route graph locations
        addRestaurant("McDonald's Biñan Bayan",
                      "McDonald's");

        addRestaurant("Biñan Plaza",
                      "McDonald's");

        addRestaurant("Biñan City Hall",
                      "McDonald's");

        // Chowking route graph locations
        addRestaurant("Chowking Shell Mamplasan",
                      "Chowking");

        addRestaurant("Shell SLEX Mamplasan",
                      "Chowking");

    }

    // Normalize graph location names
    private String normalize(String location) {
        return location.trim().toLowerCase();
    }

    // Insert restaurant into Hash Table
    public void addRestaurant(String location, String restaurant) {

        String key = normalize(location);

        restable.putIfAbsent(key, new ArrayList<>());

        ArrayList<String> restaurants = restable.get(key);

        if (!restaurants.contains(restaurant)) {
            restaurants.add(restaurant);
        }
    }

    // Search restaurant using graph location
    public ArrayList<String> searchRestaurant(String location) {

        if (location == null || location.trim().isEmpty()) {
            return new ArrayList<>();
        }

        String key = normalize(location);

        return new ArrayList<>(
            restable.getOrDefault(key, new ArrayList<>())
        );
    }

    // Display Hash Table
    public void displayLocations() {

        for (String location : restable.keySet()) {
            System.out.println(
                location + " -> " + restable.get(location)
            );
        }
    }
}
        
    
   
