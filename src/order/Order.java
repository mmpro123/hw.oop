package order;

import restaurants.Restaurant;

public class Order {

    
    private String orderId;
    private String customerId;
    private Restaurant restaurant;  
    private String restaurantId;    
    private String riderId;         

    
    private int orderDay;
    private int orderMonth;
    private int orderYear;

    
    private int deliveryDay;
    private int deliveryMonth;
    private int deliveryYear;

    private double baseAmount;   
    private double finalPrice;   
    private String status;       

    
    public Order(String orderId, String customerId, Restaurant restaurant,
                 int orderDay, int orderMonth, int orderYear, double baseAmount) {
        this.orderId = orderId;
        this.customerId = customerId;
        this.restaurant = restaurant;
        this.restaurantId = restaurant.getRestaurantId();
        this.orderDay = orderDay;
        this.orderMonth = orderMonth;
        this.orderYear = orderYear;
        this.baseAmount = baseAmount;
        this.riderId = "";        
        this.deliveryDay = 0;     
        this.deliveryMonth = 0;
        this.deliveryYear = 0;
        this.status = "נשלח";

        
        setFinalPrice(baseAmount);
    }

    
    public void setFinalPrice(double base) {
        this.finalPrice = restaurant.calculateFinalPrice(base);
    }

    
    public void setRiderId(String riderId)  { this.riderId = riderId; }
    public void setStatus(String status)    { this.status = status; }

    
    public void setDeliveryDate(int day, int month, int year) {
        this.deliveryDay = day;
        this.deliveryMonth = month;
        this.deliveryYear = year;
    }

    
    public String getOrderId()      { return orderId; }
    public String getCustomerId()   { return customerId; }
    public String getRestaurantId() { return restaurantId; }
    public Restaurant getRestaurant(){ return restaurant; }
    public String getRiderId()      { return riderId; }
    public double getBaseAmount()   { return baseAmount; }
    public double getFinalPrice()   { return finalPrice; }
    public String getStatus()       { return status; }

    
    @Override
    public String toString() {
        String deliveryStr = (deliveryDay == 0) ? "Not Delivered" :
                             deliveryDay + "/" + deliveryMonth + "/" + deliveryYear;
        String riderStr = (riderId == null || riderId.isEmpty()) ? "Not Assigned" : riderId;

        return "Order [" + orderId + "]" +
               " | Customer: " + customerId +
               " | Restaurant: " + restaurant.getName() +
               " | Base: ₪" + baseAmount +
               " | Total: ₪" + finalPrice +
               " | Order Date: " + orderDay + "/" + orderMonth + "/" + orderYear +
               " | Delivery: " + deliveryStr +
               " | Rider: " + riderStr +
               " | Status: " + status;
    }
}