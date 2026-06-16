package users;

import restaurants.Restaurant;

public class RestAdmin {

    
    private String name;
    private String adminId;
    private String username;
    private String password;
    private Restaurant[] managedRestaurants; 
    private int count;                       

    
    public RestAdmin(String name, String adminId, String username, String password, int maxRestaurants) {
        this.name = name;
        this.adminId = adminId;
        this.username = username;
        this.password = password;
        this.managedRestaurants = new Restaurant[maxRestaurants];
        this.count = 0;
    }

    
    public boolean addRestaurant(Restaurant r) {
        if (count < managedRestaurants.length) {
            managedRestaurants[count++] = r;
            return true;
        }
        System.out.println("Cannot add restaurant: managed list is full.");
        return false;
    }

    
    public boolean managesRestaurant(String restId) {
        for (int i = 0; i < count; i++) {
            if (managedRestaurants[i].getRestaurantId().equals(restId)) {
                return true;
            }
        }
        return false;
    }

    
    public void printManagedRestaurants() {
        if (count == 0) {
            System.out.println("No restaurants assigned.");
            return;
        }
        System.out.println("--- Restaurants managed by " + name + " ---");
        for (int i = 0; i < count; i++) {
            System.out.println(managedRestaurants[i].toString());
        }
    }

    
    public String getAdminId()        { return adminId; }
    public String getName()           { return name; }
    public String getUsername()       { return username; }
    public String getPassword()       { return password; }
    public int getRestaurantCount()   { return count; }

    
    @Override
    public String toString() {
        return "RestAdmin [" + adminId + "] " + name +
               " | Username: " + username +
               " | Manages: " + count + " restaurant(s)";
    }
}