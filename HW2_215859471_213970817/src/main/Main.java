package main;

import system.DeliveryDataBase;
import users.*;
import restaurants.*;
import order.*;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    static DeliveryDataBase db = new DeliveryDataBase();
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        initStaticData();

        while (true) {
            System.out.println("\n==============================");
            System.out.println("   Food Delivery System");
            System.out.println("==============================");
            System.out.println("1. System Admin Login");
            System.out.println("2. Restaurant Admin Login");
            System.out.println("3. Rider Login");
            System.out.println("4. Customer Login");
            System.out.println("0. Exit");
            System.out.print("Choose: ");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1": adminMenu();     break;
                case "2": restAdminMenu(); break;
                case "3": riderMenu();     break;
                case "4": customerMenu();  break;
                case "0": System.exit(0);  break;
                default: System.out.println("Invalid option.");
            }
        }
    }

    private static void adminMenu() {
        System.out.print("Username: "); String u = scanner.nextLine().trim();
        System.out.print("Password: "); String p = scanner.nextLine().trim();

        if (!u.equals(db.getSystemAdministrator().getUsername()) || !p.equals(db.getSystemAdministrator().getPassword())) {
            System.out.println("Wrong credentials.");
            return;
        }

        boolean back = false;
        while (!back) {
            System.out.println("\n--- Admin Menu ---");
            System.out.println("1. Add Customer");
            System.out.println("2. Add Restaurant Admin");
            System.out.println("3. Add Restaurant");
            System.out.println("4. Add Rider");
            System.out.println("5. Assign Admin to Restaurant");
            System.out.println("6. Assign Rider to Order");
            System.out.println("7. View all orders");
            System.out.println("8. Show top customer & top rider");
            System.out.println("9. Open/Close Restaurant");
            System.out.println("0. Back");
            System.out.print("Choose: ");
            String c = scanner.nextLine().trim();

            switch (c) {
                case "1": addCustomer(); break;
                case "2": addRestAdmin(); break;
                case "3": addRestaurant(); break;
                case "4": addRider(); break;
                case "5": assignAdminToRestaurant(); break;
                case "6": assignRiderToOrder(); break;
                case "7": 
                    for (Order o : db.getOrders()) { System.out.println(o); }
                    break;
                case "8":
                    Customer tc = db.getTopCustomer();
                    Rider tr = db.getTopRider();
                    System.out.println("Top Customer: " + (tc != null ? tc.getFirstName() : "None"));
                    System.out.println("Top Rider: " + (tr != null ? tr.getFirstName() : "None"));
                    break;
                case "9":
                    System.out.print("Restaurant ID: "); String rId = scanner.nextLine().trim();
                    Restaurant rest = db.getRestaurant(rId);
                    if (rest != null) {
                        rest.setOpen(!rest.isOpen());
                        System.out.println(rest.getName() + " is now " + (rest.isOpen() ? "OPEN" : "CLOSED"));
                    } else System.out.println("Not found.");
                    break;
                case "0": back = true; break;
                default: System.out.println("Invalid.");
            }
        }
    }

    private static void restAdminMenu() {
        System.out.print("Username: "); String u = scanner.nextLine().trim();
        System.out.print("Password: "); String p = scanner.nextLine().trim();

        RestAdmin ra = db.loginRestAdmin(u, p);
        if (ra == null) {
            System.out.println("Wrong credentials.");
            return;
        }

        boolean back = false;
        while (!back) {
            System.out.println("\n--- Restaurant Admin Menu ---");
            System.out.println("1. Add Customer");
            System.out.println("2. Add Order");
            System.out.println("3. Add Rider");
            System.out.println("4. Assign Rider to Order");
            System.out.println("5. Show all orders for a restaurant");
            System.out.println("6. Show open restaurants by cuisine");
            System.out.println("0. Back");
            System.out.print("Choose: ");
            String c = scanner.nextLine().trim();

            switch (c) {
                case "1": addCustomer(); break;
                case "2": createOrder(ra); break;
                case "3": addRider(); break;
                case "4": assignRiderToOrder(); break;
                case "5":
                    System.out.print("Restaurant ID: "); String rId = scanner.nextLine().trim();
                    for (Order o : db.getOrders()) {
                        if (o.getRestaurantId().equals(rId)) System.out.println(o);
                    }
                    break;
                case "6":
                    System.out.print("Cuisine Type: "); String cu = scanner.nextLine().trim();
                    for(Restaurant r : db.getOpenRestaurantsByCuisine(cu)) System.out.println(r);
                    break;
                case "0": back = true; break;
                default: System.out.println("Invalid.");
            }
        }
    }

    private static void riderMenu() {
        System.out.print("Enter Rider ID: ");
        String id = scanner.nextLine().trim();

        Rider rider = db.getRider(id);
        if (rider == null) {
            System.out.println("Rider not found.");
            return;
        }

        boolean back = false;
        while (!back) {
            System.out.println("\n--- Rider Menu ---");
            System.out.println("1. Update Order Status");
            System.out.println("2. View Active Orders");
            System.out.println("3. View Order History");
            System.out.println("0. Back");
            System.out.print("Choose: ");
            String c = scanner.nextLine().trim();

            switch (c) {
                case "1":
                    System.out.print("Enter Order ID: ");
                    String oId = scanner.nextLine().trim();
                    Order o = rider.getOrderById(oId);
                    if (o == null) { System.out.println("Order not assigned to you."); break; }
                    
                    System.out.println("Current status: " + o.getStatus());
                    System.out.println("Set to:  1-On the way   2-Delivered");
                    String stat = scanner.nextLine().trim();
                    
                    if (stat.equals("1")) o.setStatus("On the way");
                    else if (stat.equals("2")) {
                        o.setStatus("Delivered");
                        int d = safeReadInt("Day: ");
                        int m = safeReadInt("Month: ");
                        int y = safeReadInt("Year: ");
                        o.setDeliveryDate(d, m, y);
                        rider.setAvailable(true);
                        System.out.println("Marked as delivered.");
                    }
                    break;
                case "2":
                    ArrayList<Order> active = db.getActiveOrdersForRider(id);
                    for (Order ord : active) System.out.println(ord);
                    break;
                case "3":
                    rider.printDeliveries();
                    break;
                case "0": back = true; break;
            }
        }
    }

    private static void customerMenu() {
        System.out.print("Enter Customer ID (Numeric): ");
        String cId = scanner.nextLine().trim();
        Customer cust = db.getCustomer(cId);
        
        if (cust == null) {
            System.out.println("Customer not found."); return;
        }

        boolean back = false;
        while (!back) {
            System.out.println("\n--- Customer Menu ---");
            System.out.println("1. New Order");
            System.out.println("2. View My Orders");
            System.out.println("3. Update Personal Details");
            System.out.println("4. View Ordered Restaurants");
            System.out.println("5. View Premium Ordered Restaurants");
            System.out.println("6. Show Balance");
            System.out.println("7. Load Money");
            System.out.println("8. Withdraw Money");
            System.out.println("0. Back");
            System.out.print("Choose: ");
            String c = scanner.nextLine().trim();

            switch (c) {
                case "1": createOrder(null); break; 
                case "2":
                    try {
                        ArrayList<Order> myOrders = db.getCustomerOrdersMap().get(Integer.parseInt(cId));
                        if(myOrders != null) { for(Order o: myOrders) System.out.println(o); }
                    } catch (NumberFormatException e) { System.out.println("Invalid ID format."); }
                    break;
                case "3":
                    System.out.print("New Address (Enter to skip): "); String ad = scanner.nextLine().trim();
                    if(!ad.isEmpty()) cust.setFullAddress(ad);
                    System.out.print("New Phone (Enter to skip): "); String ph = scanner.nextLine().trim();
                    if(!ph.isEmpty()) cust.setPhone(ph);
                    System.out.print("New Email (Enter to skip): "); String em = scanner.nextLine().trim();
                    if(!em.isEmpty()) cust.setEmail(em);
                    System.out.println("Details updated.");
                    break;
                case "4":
                    try {
                        ArrayList<Restaurant> rests = db.getCustomerRestaurantsMap().get(Integer.parseInt(cId));
                        if(rests != null) { for(Restaurant r: rests) System.out.println(r.getName()); }
                    } catch (NumberFormatException e) { System.out.println("Invalid ID format."); }
                    break;
                case "5":
                    ArrayList<Restaurant> prems = db.getPremiumRestaurantsForCustomer(cust);
                    for(Restaurant r: prems) System.out.println(r.getName());
                    break;
                case "6":
                    System.out.println("Balance: ₪" + cust.getCreditBalance());
                    break;
                case "7":
                    double loadAmount = safeReadDouble("Amount to load: ₪"); 
                    cust.setCreditBalance(cust.getCreditBalance() + loadAmount);
                    System.out.println("Loaded successfully.");
                    break;
                case "8":
                    double w = safeReadDouble("Amount to withdraw: ₪");
                    if (w <= cust.getCreditBalance()) {
                        cust.setCreditBalance(cust.getCreditBalance() - w);
                        System.out.println("Withdrawn successfully.");
                    } else System.out.println("Insufficient funds.");
                    break;
                case "0": back = true; break;
            }
        }
    }

    private static void createOrder(RestAdmin contextAdmin) {
        System.out.print("Order ID: "); String oId = scanner.nextLine().trim();
        if (db.getOrder(oId) != null) { System.out.println("Order exists."); return; }
        
        System.out.print("Restaurant ID: "); String rId = scanner.nextLine().trim();
        Restaurant rest = db.getRestaurant(rId);
        
        if (rest == null || !rest.isOpen()) { System.out.println("Closed or Not Found"); return; }
        
        if (contextAdmin != null && !contextAdmin.managesRestaurant(rId)) {
            System.out.println("You do not manage this restaurant."); return;
        }

        System.out.print("Customer ID (Numeric): "); String cId = scanner.nextLine().trim();
        Customer cust = db.getCustomer(cId);
        if (cust == null) { System.out.println("Customer not found."); return; }

        double amt = safeReadDouble("Base Amount (₪): ");
        Order temp = new Order(oId, cId, rest, 15, 5, 2026, amt);
        
        if (cust.getCreditBalance() >= temp.getFinalPrice()) {
            cust.setCreditBalance(cust.getCreditBalance() - temp.getFinalPrice());
            db.addOrder(temp);
            System.out.println("Order created. Total: ₪" + temp.getFinalPrice());
        } else {
            System.out.println("Insufficient funds. Need ₪" + temp.getFinalPrice());
        }
    }

    private static void addCustomer() {
        System.out.print("Customer ID (Numeric): "); String id = scanner.nextLine().trim();
        System.out.print("First Name: "); String fn = scanner.nextLine().trim();
        System.out.print("Last Name: "); String ln = scanner.nextLine().trim();
        db.addCustomer(new Customer(id, fn, ln, "Address", "Phone", "Email", 500));
        System.out.println("Customer added.");
    }

    private static void addRestAdmin() {
        System.out.print("Admin ID: "); String id = scanner.nextLine().trim();
        System.out.print("Name: "); String n = scanner.nextLine().trim();
        db.addRestAdmin(new RestAdmin(n, id, "user", "pass"));
        System.out.println("Restaurant Admin added.");
    }

    private static void addRestaurant() {
        System.out.print("ID: "); String id = scanner.nextLine().trim();
        System.out.print("Name: "); String n = scanner.nextLine().trim();
        System.out.println("Type: 1. Regular  2. Fast Food  3. Premium");
        String typeChoice = scanner.nextLine().trim();
        
        double baseFee = safeReadDouble("Base Delivery Fee (₪): ");
        
        if (typeChoice.equals("2")) {
            int prepTime = safeReadInt("Prep Time (min): ");
            double extraCost = safeReadDouble("Fast Delivery Extra Cost (₪): ");
            db.addRestaurant(new FastFoodRestaurant(id, n, "Fast Food", 4.0, true, baseFee, prepTime, extraCost));
            System.out.println("Fast Food Restaurant added.");
        } else if (typeChoice.equals("3")) {
            double minCost = safeReadDouble("Min Order Cost (₪): ");
            double commission = safeReadDouble("Extra Commission (%): ");
            db.addRestaurant(new PremiumRestaurant(id, n, "Premium", 4.0, true, baseFee, minCost, commission));
            System.out.println("Premium Restaurant added.");
        } else {
            db.addRestaurant(new Restaurant(id, n, "Regular", 4.0, true, baseFee));
            System.out.println("Regular Restaurant added.");
        }
    }

    private static void addRider() {
        System.out.print("Rider ID: "); String id = scanner.nextLine().trim();
        System.out.print("Name: "); String n = scanner.nextLine().trim();
        db.addRider(new Rider(id, n, "Last", "Phone", "Bike"));
        System.out.println("Rider added.");
    }

    private static void assignAdminToRestaurant() {
        System.out.print("Admin ID: "); String aId = scanner.nextLine().trim();
        System.out.print("Rest ID: "); String rId = scanner.nextLine().trim();
        RestAdmin ra = db.getRestAdmin(aId);
        Restaurant r = db.getRestaurant(rId);
        if (ra != null && r != null) {
            ra.addRestaurant(r);
            System.out.println("Assigned.");
        } else System.out.println("Not found.");
    }

    private static void assignRiderToOrder() {
        System.out.print("Rider ID: "); String rId = scanner.nextLine().trim();
        System.out.print("Order ID: "); String oId = scanner.nextLine().trim();
        Rider r = db.getRider(rId);
        Order o = db.getOrder(oId);
        
        if (r != null && o != null && r.isAvailable() && o.getRiderId().isEmpty()) {
            o.setRiderId(rId);
            o.setStatus("Sent");
            r.setAvailable(false);
            r.assignOrder(o);
            System.out.println("Assigned successfully.");
        } else {
            System.out.println("Cannot assign. Check availability or inputs.");
        }
    }

    private static void initStaticData() {
        for (int i = 1; i <= 10; i++) {
            db.addCustomer(new Customer(String.valueOf(i), "Customer" + i, "Last", "Street " + i, "05000000" + i, "c" + i + "@mail.com", 1000));
        }

        for (int i = 1; i <= 3; i++) {
            db.addRestAdmin(new RestAdmin("Admin" + i, "A" + i, "admin" + i, "pass"));
        }

        for (int i = 1; i <= 4; i++) {
            db.addRestaurant(new Restaurant("R" + i, "RegRest " + i, "General", 4.0, true, 15.0));
        }
        for (int i = 5; i <= 7; i++) {
            db.addRestaurant(new FastFoodRestaurant("R" + i, "FastFood " + i, "Burger", 4.2, true, 12.0, 15, 5.0));
        }
        for (int i = 8; i <= 10; i++) {
            db.addRestaurant(new PremiumRestaurant("R" + i, "Premium " + i, "Sushi", 4.8, true, 25.0, 150.0, 10.0));
        }

        for (int i = 1; i <= 5; i++) {
            db.addRider(new Rider("D" + i, "Rider" + i, "Cohen", "05200000" + i, "Scooter"));
        }

        for (int i = 1; i <= 10; i++) {
            Order o = new Order("O" + i, "1", db.getRestaurant("R1"), 15, 5, 2026, 50.0 + i);
            db.addOrder(o);
        }
        
        db.getRestAdmin("A1").addRestaurant(db.getRestaurant("R1"));
        db.getRestAdmin("A2").addRestaurant(db.getRestaurant("R5"));
    }

    private static int safeReadInt(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid integer.");
            }
        }
    }

    private static double safeReadDouble(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Double.parseDouble(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid decimal number.");
            }
        }
    }
}