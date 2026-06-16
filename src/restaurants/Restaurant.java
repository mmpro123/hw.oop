package restaurants;

public class Restaurant {

    
    protected String restaurantId;
    protected String name;
    protected String cuisineType;
    protected double rating;
    protected boolean isOpen;
    protected double baseDeliveryFee;

    
    public Restaurant(String restaurantId, String name, String cuisineType,
                      double rating, boolean isOpen, double baseDeliveryFee) {
        this.restaurantId = restaurantId;
        this.name = name;
        this.cuisineType = cuisineType;
        this.rating = rating;
        this.isOpen = isOpen;
        this.baseDeliveryFee = baseDeliveryFee;
    }

    
    public double calculateFinalPrice(double baseAmount) {
        return baseAmount + this.baseDeliveryFee;
    }

    
    public String getRestaurantId()    { return restaurantId; }
    public String getName()            { return name; }
    public String getCuisineType()     { return cuisineType; }
    public double getRating()          { return rating; }
    public boolean isOpen()            { return isOpen; }
    public double getBaseDeliveryFee() { return baseDeliveryFee; }

    
    public void setOpen(boolean open)  { this.isOpen = open; }

    
    @Override
    public String toString() {
        return "Restaurant [" + restaurantId + "] " + name +
               " | Cuisine: " + cuisineType +
               " | Rating: " + rating +
               " | Open: " + isOpen +
               " | Base Fee: ₪" + baseDeliveryFee;
    }
}