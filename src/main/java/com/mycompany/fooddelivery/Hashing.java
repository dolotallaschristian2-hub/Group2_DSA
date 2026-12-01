
package com.mycompany.fooddelivery;

import java.util.*;

public class Hashing {

    private final HashMap<String, ArrayList<String>> restable;

    public Hashing() {

        restable = new HashMap<>();

        // ==============================
        // MCDONALD'S
        // ==============================

        addRestaurant("McDonald's Biñan Bayan",
                "McDonald's");

        addRestaurant("35 A Bonifacio Street, Brgy. Poblacion, Biñan City",
                "McDonald's");

        addRestaurant("Biñan Plaza",
                "McDonald's");

        addRestaurant("Biñan City Hall",
                "McDonald's");


        // ==============================
        // JOLLIBEE
        // ==============================

        addRestaurant("Jollibee Biñan",
                "Jollibee");

        addRestaurant("Jollibee Biñan Bayan",
                "Jollibee");

        addRestaurant("Biñan Plaza",
                "Jollibee");

        addRestaurant("Poblacion, Biñan City",
                "Jollibee");


        // ==============================
        // CHOWKING
        // ==============================

        addRestaurant("Chowking Shell Mamplasan",
                "Chowking");

        addRestaurant("Shell SLEX Mamplasan",
                "Chowking");

        addRestaurant("Shell Mamplasan, Biñan City",
                "Chowking");


        // ==============================
        // MANG INASAL
        // ==============================

        addRestaurant("Mang Inasal Biñan",
                "Mang Inasal");

        addRestaurant("Mang Inasal Biñan Bayan",
                "Mang Inasal");

        addRestaurant("Poblacion, Biñan City",
                "Mang Inasal");

        addRestaurant("Biñan City, Laguna",
                "Mang Inasal");

    }

    // Normalize search input
    private String normalize(String location) {
    return location.toLowerCase()
                   .trim()
                   .replaceAll("[^a-z0-9]", "");
}

    // Insert restaurant and location
    public void addRestaurant(String location, String restaurant) {

        if (location == null || restaurant == null ||
            location.trim().isEmpty() || restaurant.trim().isEmpty()) {
            return;
        }

        String key = normalize(location);

        restable.putIfAbsent(key, new ArrayList<>());

        ArrayList<String> restaurants = restable.get(key);

        if (!restaurants.contains(restaurant)) {
            restaurants.add(restaurant);
        }
    }

    // Search restaurant using partial location or restaurant name
    public ArrayList<String> searchRestaurant(String location) {

    ArrayList<String> results = new ArrayList<>();

    if (location == null || location.trim().isEmpty()) {
        return results;
    }

    String key = normalize(location);

    // McDonald's nickname
    if (key.equals("mcdo") || key.equals("mcd")) {
        key = "mcdonalds";
    }

    for (String storedLocation : restable.keySet()) {

        String normalizedLocation = normalize(storedLocation);

        if (normalizedLocation.contains(key)) {

            for (String restaurant : restable.get(storedLocation)) {

                if (!results.contains(restaurant)) {
                    results.add(restaurant);
                }
            }
        }
    }

    return results;
}

    // Display Hash Table
    public void displayLocations() {

        for (String location : restable.keySet()) {

            System.out.println(
                location + " -> " + restable.get(location)
            );
        }
    }
    
    // Search matching graph locations
    public ArrayList<String> searchLocations(String search) {

        ArrayList<String> results = new ArrayList<>();

        if (search == null || search.trim().isEmpty()) {
            return results;
        }

        String key = normalize(search);

        for (String location : restable.keySet()) {

            if (location.contains(key)) {
                results.add(location);
            }
        }

        return results;
    }

}
