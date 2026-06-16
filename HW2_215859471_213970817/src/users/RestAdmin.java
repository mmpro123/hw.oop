package users;

import restaurants.Restaurant;
import java.util.ArrayList;

public class RestAdmin {

    private String name;
    private String adminId;
    private String username;
    private String password;
    private ArrayList<Restaurant> managedRestaurants; 

    public RestAdmin(String name, String adminId, String username, String password) {
        this.name = name;
        this.adminId = adminId;
        this.username = username;
        this.password = password;
        this.managedRestaurants = new ArrayList<>();
    }

    public void addRestaurant(Restaurant r) {
        if (!managedRestaurants.contains(r)) {
            managedRestaurants.add(r);
        }
    }

    public boolean managesRestaurant(String restId) {
        for (Restaurant r : managedRestaurants) {
            if (r.getRestaurantId().equals(restId)) {
                return true;
            }
        }
        return false;
    }

    public void printManagedRestaurants() {
        if (managedRestaurants.isEmpty()) {
            System.out.println("No restaurants assigned.");
            return;
        }
        System.out.println("--- Restaurants managed by " + name + " ---");
        for (Restaurant r : managedRestaurants) {
            System.out.println(r.toString());
        }
    }
    
    public ArrayList<Restaurant> getManagedRestaurants() { return managedRestaurants; }
    public String getAdminId()        { return adminId; }
    public String getName()           { return name; }
    public String getUsername()       { return username; }
    public String getPassword()       { return password; }
    public int getRestaurantCount()   { return managedRestaurants.size(); }

    @Override
    public String toString() {
        return "RestAdmin [" + adminId + "] " + name +
               " | Username: " + username +
               " | Manages: " + managedRestaurants.size() + " restaurant(s)";
    }
}