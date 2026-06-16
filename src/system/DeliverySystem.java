package system;

import users.*;
import restaurants.*;
import order.*;

public class DeliverySystem {

    
    private Customer[]   customers   = new Customer[100];
    private RestAdmin[]  restAdmins  = new RestAdmin[20];
    private Restaurant[] restaurants = new Restaurant[50]; 
    private Rider[]      riders      = new Rider[50];
    private Order[]      orders      = new Order[200];

    
    private int custCount = 0, restAdminCount = 0, restCount = 0,
                riderCount = 0, orderCount = 0;

    
    
    

    
    public boolean customerExists(String id) {
        for (int i = 0; i < custCount; i++) {
            if (customers[i].getCustomerId().equals(id)) return true;
        }
        return false;
    }

    
    
    

    
    public Restaurant getRestaurant(String id) {
        for (int i = 0; i < restCount; i++) {
            if (restaurants[i].getRestaurantId().equals(id)) return restaurants[i];
        }
        return null;
    }

    
    public Rider getRider(String id) {
        for (int i = 0; i < riderCount; i++) {
            if (riders[i].getId().equals(id)) return riders[i];
        }
        return null;
    }

    
    public Order getOrder(String id) {
        for (int i = 0; i < orderCount; i++) {
            if (orders[i].getOrderId().equals(id)) return orders[i];
        }
        return null;
    }

    
    public RestAdmin getRestAdmin(String id) {
        for (int i = 0; i < restAdminCount; i++) {
            if (restAdmins[i].getAdminId().equals(id)) return restAdmins[i];
        }
        return null;
    }

    
    public Customer getCustomer(String id) {
        for (int i = 0; i < custCount; i++) {
            if (customers[i].getCustomerId().equals(id)) return customers[i];
        }
        return null;
    }

    
    
    

    
    public RestAdmin loginRestAdmin(String user, String pass) {
        for (int i = 0; i < restAdminCount; i++) {
            if (restAdmins[i].getUsername().equals(user) &&
                restAdmins[i].getPassword().equals(pass)) {
                return restAdmins[i];
            }
        }
        return null;
    }

    
    
    

    
    public void addCustomer(Customer c) {
        if (!customerExists(c.getCustomerId()) && custCount < customers.length) {
            customers[custCount++] = c;
        }
    }

    
    public void addRestaurant(Restaurant r) {
        if (getRestaurant(r.getRestaurantId()) == null && restCount < restaurants.length) {
            restaurants[restCount++] = r;
        }
    }

    
    public void addRestAdmin(RestAdmin ra) {
        if (getRestAdmin(ra.getAdminId()) == null && restAdminCount < restAdmins.length) {
            restAdmins[restAdminCount++] = ra;
        }
    }

    
    public void addRider(Rider r) {
        if (getRider(r.getId()) == null && riderCount < riders.length) {
            riders[riderCount++] = r;
        }
    }

    
    public void addOrder(Order o) {
        if (getOrder(o.getOrderId()) == null && orderCount < orders.length) {
            orders[orderCount++] = o;
        }
    }

    
    
    

    
    public void printCustomerOrders(String customerId) {
        boolean found = false;
        for (int i = 0; i < orderCount; i++) {
            if (orders[i].getCustomerId().equals(customerId)) {
                System.out.println(orders[i].toString());
                found = true;
            }
        }
        if (!found) System.out.println("No orders found for this customer.");
    }

    
    public void printRiderOrders(String riderId) {
        boolean found = false;
        for (int i = 0; i < orderCount; i++) {
            if (!orders[i].getRiderId().isEmpty() &&
                orders[i].getRiderId().equals(riderId)) {
                System.out.println(orders[i].toString());
                found = true;
            }
        }
        if (!found) System.out.println("No orders assigned to this rider.");
    }
}