package users;

import order.Order;

public class Rider {

    
    private String id;           
    private String firstName;    
    private String lastName;     
    private String phone;
    private String vehicle;      
    private boolean isAvailable;
    private Order[] assignedOrders; 
    private int orderCount;

    
    public Rider(String id, String firstName, String lastName, String phone, String vehicle) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.phone = phone;
        this.vehicle = vehicle;
        this.isAvailable = true;
        this.assignedOrders = new Order[100];
        this.orderCount = 0;
    }

    
    public void assignOrder(Order order) {
        if (orderCount < assignedOrders.length) {
            assignedOrders[orderCount++] = order;
        } else {
            System.out.println("Cannot assign order: rider's order list is full.");
        }
    }

    
    public Order getOrderById(String orderId) {
        for (int i = 0; i < orderCount; i++) {
            if (assignedOrders[i].getOrderId().equals(orderId)) {
                return assignedOrders[i];
            }
        }
        return null;
    }

    
    public void printDeliveries() {
        if (orderCount == 0) {
            System.out.println("No orders assigned to this rider.");
            return;
        }
        System.out.println("--- Orders for Rider " + firstName + " " + lastName + " ---");
        for (int i = 0; i < orderCount; i++) {
            System.out.println(assignedOrders[i].toString());
        }
    }

    
    public String getId()        { return id; }
    public String getFirstName() { return firstName; }
    public String getLastName()  { return lastName; }
    public String getPhone()     { return phone; }
    public String getVehicle()   { return vehicle; }
    public boolean isAvailable() { return isAvailable; }
    public int getOrderCount()   { return orderCount; }

    
    public void setAvailable(boolean available) { this.isAvailable = available; }

    
    @Override
    public String toString() {
        return "Rider [" + id + "] " + firstName + " " + lastName +
               " | Phone: " + phone +
               " | Vehicle: " + vehicle +
               " | Available: " + isAvailable;
    }
}