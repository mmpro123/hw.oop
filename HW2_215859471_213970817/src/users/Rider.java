package users;

import order.Order;
import java.util.ArrayList;

public class Rider {

    private String id;           
    private String firstName;    
    private String lastName;     
    private String phone;
    private String vehicle;      
    private boolean isAvailable;
    private ArrayList<Order> assignedOrders; 

    public Rider(String id, String firstName, String lastName, String phone, String vehicle) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.phone = phone;
        this.vehicle = vehicle;
        this.isAvailable = true;
        this.assignedOrders = new ArrayList<>();
    }

    public void assignOrder(Order order) {
        assignedOrders.add(order);
    }

    public Order getOrderById(String orderId) {
        for (Order o : assignedOrders) {
            if (o.getOrderId().equals(orderId)) {
                return o;
            }
        }
        return null;
    }

    public void printDeliveries() {
        if (assignedOrders.isEmpty()) {
            System.out.println("No orders assigned to this rider.");
            return;
        }

        // Selection Sort to organize the history cleanly by Order ID
        for (int i = 0; i < assignedOrders.size() - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < assignedOrders.size(); j++) {
                if (assignedOrders.get(j).getOrderId().compareTo(assignedOrders.get(minIdx).getOrderId()) < 0) {
                    minIdx = j;
                }
            }
            Order temp = assignedOrders.get(minIdx);
            assignedOrders.set(minIdx, assignedOrders.get(i));
            assignedOrders.set(i, temp);
        }

        System.out.println("--- Orders for Rider " + firstName + " " + lastName + " ---");
        for (Order o : assignedOrders) {
            System.out.println(o.toString());
        }
    }

    public String getId()        { return id; }
    public String getFirstName() { return firstName; }
    public String getLastName()  { return lastName; }
    public String getPhone()     { return phone; }
    public String getVehicle()   { return vehicle; }
    public boolean isAvailable() { return isAvailable; }
    public int getOrderCount()   { return assignedOrders.size(); }
    public ArrayList<Order> getAssignedOrders() { return assignedOrders; }

    public void setAvailable(boolean available) { this.isAvailable = available; }

    @Override
    public String toString() {
        return "Rider [" + id + "] " + firstName + " " + lastName +
               " | Phone: " + phone +
               " | Vehicle: " + vehicle +
               " | Available: " + isAvailable;
    }
}

