
package com.mycompany.fooddelivery;

import java.util.*;

public class Hashing {

    private final HashMap<String, RestaurantInfo> restable;
    
    public static class RestaurantInfo{
        private final String name;
        private final String location;
        private final double kilometers;
        
            public RestaurantInfo(String name, String location, double kilometers){
            this.name = name;
            this.location = location;
            this.kilometers = kilometers;             
            }
            
            public String getName(){
                return name;
            }
            public String getLocation(){
                return location;
            }
            public double getKilometers(){
                return kilometers;
            }
            
             @Override
            public String toString() {
                return name + "\n"
                    + location + "\n"
                    + kilometers + " km";
            }
    }

            Hashing(){
            restable = new HashMap<>();
        
            addRestaurant("Mcdonalds" , "Mcdonalds Binan Bayan", "35 A Bonifacio Street, Brgy. Poblacion, Binan City", 1.7);
            addRestaurant("Jollibee" , "Jollibee Pavilion", "Pavilion Mall, Biñan City",2.5);
            addRestaurant("Chowking", "Chowking Shell Mamplasan", "Shell SLEX Mamplasan, Biñan City" , 5.0);
            addRestaurant("Mang Inasal", "Mang Inasal Biñan Bayan", "Poblacion, Biñan City", 1.8);
            
            }
            
            private String normal(String input){
                   return input.toLowerCase().trim().replaceAll("[^a-z0-9]", "");
            }
            
            private void addRestaurant(String key, String name, String location, double kilometers){
               if(key == null || name == null || location == null || key.trim().isEmpty()|| name.trim().isEmpty() || location.trim().isEmpty() || kilometers < 0)
               {
                 return;  
               }
                restable.put(normal(key),new RestaurantInfo(name, location, kilometers));
                
            }
            public ArrayList<RestaurantInfo> searchRestaurant(String search) {

            ArrayList<RestaurantInfo> results = new ArrayList<>();

                if (search == null || search.trim().isEmpty()) {
                return results;
            }

            String key = normal(search);

        // Nicknames
                if (key.equals("mcdo") || key.equals("mcd")) {
                key = "mcdonalds";
                }

                if (key.equals("manginasal")) {
                key = "manginasal";
                }

            for (String storedKey : restable.keySet()) {

                if (storedKey.contains(key) || key.contains(storedKey)) {
                results.add(restable.get(storedKey));
                }
             }

        return results;
        }
            public void displayLocations() {

        for (RestaurantInfo info : restable.values()) {

            System.out.println(info);
            System.out.println("----------------------");
        }
        
            }
        public ArrayList<String> searchLocations(String search) {

        ArrayList<String> results = new ArrayList<>();

        if (search == null || search.trim().isEmpty()) {
            return results;
        }

        String key = normal(search);

        for (RestaurantInfo info : restable.values()) {

            if (normal(info.getLocation()).contains(key)
                    || normal(info.getName()).contains(key)) {

                results.add(info.getLocation());
            }
        }

        return results;
    }
}
