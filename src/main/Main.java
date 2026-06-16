package main;

import system.DeliverySystem;
import users.*;
import restaurants.*;
import order.*;
import java.util.Scanner;

public class Main {

    
    static DeliverySystem ds      = new DeliverySystem();
    static Scanner        scanner = new Scanner(System.in);
    static Admin sysAdmin = new Admin("System Admin", "A1", "admin", "12345");

    
    
    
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
                case "0":
                    System.out.println("Goodbye!");
                    System.exit(0);
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }

    
    
    

    
    private static void adminMenu() {
        System.out.print("Username: "); String u = scanner.nextLine().trim();
        System.out.print("Password: "); String p = scanner.nextLine().trim();

        if (!u.equals(sysAdmin.getUsername()) || !p.equals(sysAdmin.getPassword())) {
            System.out.println("Wrong credentials.");
            return;
        }

        System.out.println("Welcome, " + sysAdmin.getName() + "!");

        boolean back = false;
        while (!back) {
            System.out.println("\n--- Admin Menu ---");
            System.out.println("1. Add Customer");
            System.out.println("2. Add Restaurant Admin");
            System.out.println("3. Assign Admin to Restaurant");
            System.out.println("4. Add Restaurant");
            System.out.println("5. Add Rider");
            System.out.println("6. Assign Rider to Order");
            System.out.println("0. Back");
            System.out.print("Choose: ");
            String c = scanner.nextLine().trim();

            switch (c) {
                case "1": addCustomer();               break;
                case "2": addRestAdmin();              break;
                case "3": assignAdminToRestaurant();   break;
                case "4": addRestaurant();             break;
                case "5": addRider();                  break;
                case "6": assignRiderToOrder();        break;
                case "0": back = true;                 break;
                default:  System.out.println("Invalid option.");
            }
        }
    }

    
    
    

    
    private static void restAdminMenu() {
        System.out.print("Username: "); String u = scanner.nextLine().trim();
        System.out.print("Password: "); String p = scanner.nextLine().trim();

        RestAdmin ra = ds.loginRestAdmin(u, p);
        if (ra == null) {
            System.out.println("Wrong credentials.");
            return;
        }

        System.out.println("Welcome, " + ra.getName() + "!");

        boolean back = false;
        while (!back) {
            System.out.println("\n--- Restaurant Admin Menu ---");
            System.out.println("1. Add Customer");
            System.out.println("2. Add Order");
            System.out.println("3. Add Rider");
            System.out.println("4. Assign Rider to Order");
            System.out.println("0. Back");
            System.out.print("Choose: ");
            String c = scanner.nextLine().trim();

            switch (c) {
                case "1": addCustomer();            break;
                case "2": addOrderByRestAdmin(ra);  break;
                case "3": addRider();               break;
                case "4": assignRiderToOrder();     break;
                case "0": back = true;              break;
                default:  System.out.println("Invalid option.");
            }
        }
    }

    
    
    

    
    private static void riderMenu() {
        System.out.print("Enter Rider ID (תז): ");
        String id = scanner.nextLine().trim();

        Rider rider = ds.getRider(id);
        if (rider == null) {
            System.out.println("Rider not found.");
            return;
        }

        System.out.println("Welcome, " + rider.getFirstName() + " " + rider.getLastName() + "!");

        boolean back = false;
        while (!back) {
            System.out.println("\n--- Rider Menu ---");
            System.out.println("1. Update Order Status");
            System.out.println("2. View My Orders");
            System.out.println("0. Back");
            System.out.print("Choose: ");
            String c = scanner.nextLine().trim();

            switch (c) {
                case "1": {
                    System.out.print("Enter Order ID: ");
                    String oId = scanner.nextLine().trim();
                    Order o = rider.getOrderById(oId);
                    if (o == null) {
                        System.out.println("Order not found or not assigned to you.");
                        break;
                    }
                    System.out.println("Current status: " + o.getStatus());
                    System.out.println("Set status to:  1-בדרך   2-נמסר");
                    System.out.print("Choose: ");
                    String stat = scanner.nextLine().trim();
                    if (stat.equals("1")) {
                        o.setStatus("בדרך");
                        System.out.println("Status updated to: בדרך");
                    } else if (stat.equals("2")) {
                        o.setStatus("נמסר");
                        System.out.print("Delivery Day (1-31): ");
                        int day = readInt(1);
                        System.out.print("Delivery Month (1-12): ");
                        int month = readInt(1);
                        System.out.print("Delivery Year: ");
                        int year = readInt(2026);
                        o.setDeliveryDate(day, month, year);
                        rider.setAvailable(true);
                        System.out.println("Status updated to: נמסר | Date: " +
                                           day + "/" + month + "/" + year);
                        System.out.println("Rider is now available for new orders.");
                    } else {
                        System.out.println("Invalid status option.");
                    }
                    break;
                }

                case "2":
                    rider.printDeliveries();
                    break;

                case "0": back = true; break;
                default:  System.out.println("Invalid option.");
            }
        }
    }

    
    
    

    
    private static void customerMenu() {
        System.out.print("Enter Customer ID: ");
        String cId = scanner.nextLine().trim();

        Customer cust = ds.getCustomer(cId);
        if (cust == null) {
            System.out.println("Customer not found. Ask an admin to add you first.");
            return;
        }

        System.out.println("Welcome, " + cust.getFirstName() + " " + cust.getLastName() + "!");

        boolean back = false;
        while (!back) {
            System.out.println("\n--- Customer Menu ---");
            System.out.println("1. New Order");
            System.out.println("2. View My Orders");
            System.out.println("3. Update Personal Details");
            System.out.println("4. View Restaurant Details by ID");
            System.out.println("0. Back");
            System.out.print("Choose: ");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1": {
                    System.out.print("Order ID: ");
                    String oId = scanner.nextLine().trim();
                    if (ds.getOrder(oId) != null) {
                        System.out.println("Order ID already exists. Please use a unique ID.");
                        break;
                    }
                    System.out.print("Restaurant ID: ");
                    String rId = scanner.nextLine().trim();
                    Restaurant r = ds.getRestaurant(rId);
                    if (r == null) {
                        System.out.println("Restaurant not found.");
                        break;
                    }
                    if (!r.isOpen()) {
                        System.out.println("Restaurant is currently closed.");
                        break;
                    }
                    System.out.print("Base Order Amount (₪): ");
                    double amt = readDouble(0);
                    if (amt <= 0) {
                        System.out.println("Amount must be greater than 0.");
                        break;
                    }
                    Order newOrder = new Order(oId, cId, r, 10, 5, 2026, amt);
                    ds.addOrder(newOrder);
                    System.out.println("Order placed successfully!");
                    System.out.println(newOrder.toString());
                    break;
                }

                case "2":
                    
                    ds.printCustomerOrders(cId);
                    break;

                case "3": {
                    System.out.print("New Address (press Enter to skip): ");
                    String addr = scanner.nextLine().trim();
                    if (!addr.isEmpty()) cust.setFullAddress(addr);
                    System.out.print("New Phone (press Enter to skip): ");
                    String phone = scanner.nextLine().trim();
                    if (!phone.isEmpty()) cust.setPhone(phone);
                    System.out.println("Details updated successfully.");
                    break;
                }
                case "4": {
                    System.out.print("Enter Restaurant ID: ");
                    String restId = scanner.nextLine().trim();
                    Restaurant rest = ds.getRestaurant(restId);
                    if (rest != null) {
                        System.out.println(rest.toString());
                    } else {
                        System.out.println("Restaurant not found.");
                    }
                    break;
                }

                case "0": back = true; break;
                default:  System.out.println("Invalid option.");
            }
        }
    }

    
    
    

    
    private static void addCustomer() {
        System.out.print("Customer ID: ");
        String id = scanner.nextLine().trim();
        if (ds.getCustomer(id) != null) {
            System.out.println("Customer with this ID already exists.");
            return;
        }
        System.out.print("First Name: ");   String fn    = scanner.nextLine().trim();
        System.out.print("Last Name: ");    String ln    = scanner.nextLine().trim();
        System.out.print("Address (Street City Zip): "); String addr = scanner.nextLine().trim();
        System.out.print("Phone: ");        String phone = scanner.nextLine().trim();
        System.out.print("Email: ");        String email = scanner.nextLine().trim();
        System.out.print("Credit Balance: ");
        double credit = readDouble(0);

        ds.addCustomer(new Customer(id, fn, ln, addr, phone, email, credit));
        System.out.println("Customer added successfully.");
    }

    
    private static void addRestAdmin() {
        System.out.print("Admin ID: ");
        String id = scanner.nextLine().trim();
        if (ds.getRestAdmin(id) != null) {
            System.out.println("Restaurant Admin with this ID already exists.");
            return;
        }
        System.out.print("Full Name: ");  String name = scanner.nextLine().trim();
        System.out.print("Username: ");   String user = scanner.nextLine().trim();
        System.out.print("Password: ");   String pass = scanner.nextLine().trim();

        ds.addRestAdmin(new RestAdmin(name, id, user, pass, 20));
        System.out.println("Restaurant Admin added successfully.");
    }

    
    private static void assignAdminToRestaurant() {
        System.out.print("Admin ID: ");
        String adminId = scanner.nextLine().trim();
        System.out.print("Restaurant ID: ");
        String restId = scanner.nextLine().trim();

        RestAdmin ra = ds.getRestAdmin(adminId);
        Restaurant rest = ds.getRestaurant(restId);

        if (ra == null)   { System.out.println("Admin not found.");      return; }
        if (rest == null) { System.out.println("Restaurant not found."); return; }

        ra.addRestaurant(rest);
        System.out.println("Admin [" + adminId + "] assigned to restaurant [" + restId + "] successfully.");
    }

    
    private static void addRestaurant() {
        System.out.println("Select Type:  1-Regular   2-Fast Food   3-Premium");
        System.out.print("Type: ");
        String type = scanner.nextLine().trim();

        System.out.print("Restaurant ID: ");
        String id = scanner.nextLine().trim();
        if (ds.getRestaurant(id) != null) {
            System.out.println("Restaurant with this ID already exists.");
            return;
        }

        System.out.print("Name: ");         String name    = scanner.nextLine().trim();
        System.out.print("Cuisine Type: "); String cuisine = scanner.nextLine().trim();
        System.out.print("Rating (0-5): "); double rating  = readDouble(4.0);
        System.out.print("Base Fee (₪): "); double fee     = readDouble(0);

        switch (type) {
            case "1": {
                ds.addRestaurant(new Restaurant(id, name, cuisine, rating, true, fee));
                System.out.println("Regular restaurant added.");
                break;
            }
            case "2": {
                System.out.print("Avg Prep Time (minutes): "); int prep  = readInt(15);
                System.out.print("Fast Delivery Extra (₪): "); double ex = readDouble(0);
                ds.addRestaurant(new FastFoodRestaurant(id, name, cuisine, rating, true, fee, prep, ex));
                System.out.println("Fast food restaurant added.");
                break;
            }
            case "3": {
                System.out.print("Min Order Cost (₪): ");  double min  = readDouble(0);
                System.out.print("Extra Commission (%): "); double comm = readDouble(0);
                ds.addRestaurant(new PremiumRestaurant(id, name, cuisine, rating, true, fee, min, comm));
                System.out.println("Premium restaurant added.");
                break;
            }
            default:
                System.out.println("Invalid type. Restaurant not added.");
        }
    }

    
    private static void addRider() {
        System.out.print("Rider ID (תז): ");
        String id = scanner.nextLine().trim();
        if (ds.getRider(id) != null) {
            System.out.println("Rider with this ID already exists.");
            return;
        }
        System.out.print("First Name: ");  String fn      = scanner.nextLine().trim();
        System.out.print("Last Name: ");   String ln      = scanner.nextLine().trim();
        System.out.print("Phone: ");       String phone   = scanner.nextLine().trim();
        System.out.print("Vehicle (Bicycle/Scooter/Car): "); String veh = scanner.nextLine().trim();

        ds.addRider(new Rider(id, fn, ln, phone, veh));
        System.out.println("Rider added successfully.");
    }

    
    private static void assignRiderToOrder() {
        System.out.print("Rider ID: ");  String rId = scanner.nextLine().trim();
        System.out.print("Order ID: ");  String oId = scanner.nextLine().trim();

        Rider rider = ds.getRider(rId);
        Order order = ds.getOrder(oId);

        if (rider == null) { System.out.println("Rider not found.");   return; }
        if (order == null) { System.out.println("Order not found.");   return; }
        if (!rider.isAvailable()) { System.out.println("Rider is not available."); return; }
        if (!order.getRiderId().isEmpty()) {
            System.out.println("Order already has an assigned rider.");
            return;
        }

        order.setRiderId(rId);
        order.setStatus("בדרך");
        rider.setAvailable(false);
        rider.assignOrder(order);
        System.out.println("Rider [" + rId + "] assigned to Order [" + oId + "] successfully.");
    }

    
    private static void addOrderByRestAdmin(RestAdmin ra) {
        System.out.print("Order ID: ");
        String oId = scanner.nextLine().trim();
        if (ds.getOrder(oId) != null) {
            System.out.println("Order ID already exists.");
            return;
        }
        System.out.print("Restaurant ID: ");
        String rId = scanner.nextLine().trim();
        Restaurant r = ds.getRestaurant(rId);
        if (r == null) {
            System.out.println("Restaurant not found.");
            return;
        }
        
        if (!ra.managesRestaurant(rId)) {
            System.out.println("You do not manage restaurant [" + rId + "]. Order not placed.");
            return;
        }
        if (!r.isOpen()) {
            System.out.println("Restaurant is currently closed.");
            return;
        }
        System.out.print("Customer ID: ");
        String cId = scanner.nextLine().trim();
        if (ds.getCustomer(cId) == null) {
            System.out.println("Customer not found.");
            return;
        }
        System.out.print("Base Amount (₪): ");
        double amt = readDouble(0);
        if (amt <= 0) {
            System.out.println("Amount must be greater than 0.");
            return;
        }

        Order newOrder = new Order(oId, cId, r, 10, 5, 2026, amt);
        ds.addOrder(newOrder);
        System.out.println("Order placed. Final price: ₪" + newOrder.getFinalPrice());
        System.out.println(newOrder.toString());
    }

    
    
    

    
    private static int readInt(int defaultValue) {
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Using default: " + defaultValue);
            return defaultValue;
        }
    }

    
    private static double readDouble(double defaultValue) {
        try {
            return Double.parseDouble(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Using default: " + defaultValue);
            return defaultValue;
        }
    }

    
    
    

    
    private static void initStaticData() {

        
        ds.addCustomer(new Customer("C1",  "Avi",    "Cohen",    "Herzl 1, Haifa, 3100000",      "050-1111111", "avi@mail.com",    0));
        ds.addCustomer(new Customer("C2",  "Sara",   "Levi",     "Allenby 2, Tel Aviv, 6100000", "050-2222222", "sara@mail.com",   50));
        ds.addCustomer(new Customer("C3",  "Yossi",  "Mizrahi",  "Jaffa 3, Jerusalem, 9100000",  "050-3333333", "yossi@mail.com",  0));
        ds.addCustomer(new Customer("C4",  "Dana",   "Peretz",   "Ben Gurion 4, Beersheba, 8400000","050-4444444","dana@mail.com", 100));
        ds.addCustomer(new Customer("C5",  "Eli",    "Shapira",  "Weizmann 5, Netanya, 4200000", "050-5555555", "eli@mail.com",    0));
        ds.addCustomer(new Customer("C6",  "Michal", "Katz",     "HaNassi 6, Rishon, 7500000",   "050-6666666", "michal@mail.com", 0));
        ds.addCustomer(new Customer("C7",  "Roni",   "Biton",    "HaYarkon 7, Hadera, 3800000",  "050-7777777", "roni@mail.com",   0));
        ds.addCustomer(new Customer("C8",  "Noa",    "Friedman", "Dizengoff 8, Tel Aviv, 4900000","050-8888888","noa@mail.com",    30));
        ds.addCustomer(new Customer("C9",  "Omer",   "Azulay",   "Bar Lev 9, Ashdod, 7700000",   "050-9999999", "omer@mail.com",   0));
        ds.addCustomer(new Customer("C10", "Tali",   "Ben-David","HaRakevet 10, Eilat, 8800000", "050-1010101", "tali@mail.com",   0));

        
        ds.addRider(new Rider("R1", "Moshe",  "Golan",    "052-1111111", "Bicycle"));
        ds.addRider(new Rider("R2", "Tal",    "Avraham",  "052-2222222", "Scooter"));
        ds.addRider(new Rider("R3", "Amir",   "Nachum",   "052-3333333", "Car"));
        ds.addRider(new Rider("R4", "Lior",   "Ben-Ami",  "052-4444444", "Scooter"));
        ds.addRider(new Rider("R5", "Shira",  "Haim",     "052-5555555", "Bicycle"));

        
        ds.addRestaurant(new Restaurant("RS1",  "Taste of Home",      "Italian",      4.2, true,  15.0));
        ds.addRestaurant(new Restaurant("RS2",  "Mediterranean Garden","Mediterranean",4.5, true,  12.0));
        ds.addRestaurant(new Restaurant("RS3",  "Sushi World",         "Japanese",     4.3, true,  18.0));
        ds.addRestaurant(new Restaurant("RS4",  "Hummus Corner",       "Israeli",      4.6, true,  10.0));
        ds.addRestaurant(new Restaurant("RS5",  "Pasta Palace",        "Italian",      4.1, true,  14.0));
        ds.addRestaurant(new Restaurant("RS6",  "Grill Master",        "BBQ",          4.4, true,  16.0));
        ds.addRestaurant(new Restaurant("RS7",  "Veggie Delight",      "Vegetarian",   4.2, true,  11.0));
        ds.addRestaurant(new Restaurant("RS8",  "Sea Breeze",          "Seafood",      4.7, true,  20.0));
        ds.addRestaurant(new Restaurant("RS9",  "Indian Spice",        "Indian",       4.3, false, 15.0));
        ds.addRestaurant(new Restaurant("RS10", "Mexican Fiesta",      "Mexican",      4.0, true,  13.0));

        
        ds.addRestaurant(new FastFoodRestaurant("FF1",  "Burger Express",   "Burgers",       3.8, true,  8.0,  10, 5.0));
        ds.addRestaurant(new FastFoodRestaurant("FF2",  "Pizza Rush",       "Pizza",         3.9, true,  9.0,  12, 5.0));
        ds.addRestaurant(new FastFoodRestaurant("FF3",  "Falafel King",     "Israeli",       4.0, true,  7.0,   8, 4.0));
        ds.addRestaurant(new FastFoodRestaurant("FF4",  "Hot Dog Heaven",   "American",      3.7, true,  6.0,   5, 3.0));
        ds.addRestaurant(new FastFoodRestaurant("FF5",  "Wing Zone",        "American",      3.8, true,  8.0,  10, 5.0));
        ds.addRestaurant(new FastFoodRestaurant("FF6",  "Shawarma World",   "Middle Eastern",4.1, true,  7.0,   8, 4.0));
        ds.addRestaurant(new FastFoodRestaurant("FF7",  "Noodle Box",       "Asian",         3.9, true,  8.0,  10, 5.0));
        ds.addRestaurant(new FastFoodRestaurant("FF8",  "Taco Time",        "Mexican",       3.7, true,  7.0,   8, 4.0));
        ds.addRestaurant(new FastFoodRestaurant("FF9",  "Schnitzel Express","Israeli",       4.0, true,  8.0,  10, 5.0));
        ds.addRestaurant(new FastFoodRestaurant("FF10", "Pancake Place",    "Breakfast",     3.8, false, 6.0,   7, 3.0));

        
        ds.addRestaurant(new PremiumRestaurant("PR1",  "Le Gourmet",     "French",        5.0, true,  25.0, 150.0,  8.0));
        ds.addRestaurant(new PremiumRestaurant("PR2",  "Sky Lounge",     "International", 4.9, true,  30.0, 200.0, 10.0));
        ds.addRestaurant(new PremiumRestaurant("PR3",  "Saffron Garden", "Persian",       4.8, true,  28.0, 180.0,  9.0));
        ds.addRestaurant(new PremiumRestaurant("PR4",  "The Steakhouse", "American",      4.9, true,  35.0, 250.0, 12.0));
        ds.addRestaurant(new PremiumRestaurant("PR5",  "Oceano",         "Seafood",       4.7, true,  30.0, 200.0, 10.0));
        ds.addRestaurant(new PremiumRestaurant("PR6",  "Bella Italia",   "Italian",       4.8, true,  25.0, 160.0,  8.0));
        ds.addRestaurant(new PremiumRestaurant("PR7",  "Mikado",         "Japanese",      5.0, true,  35.0, 250.0, 12.0));
        ds.addRestaurant(new PremiumRestaurant("PR8",  "La Maison",      "French",        4.9, true,  30.0, 200.0, 10.0));
        ds.addRestaurant(new PremiumRestaurant("PR9",  "Spice Route",    "Indian",        4.7, false, 25.0, 150.0,  8.0));
        ds.addRestaurant(new PremiumRestaurant("PR10", "The Garden",     "Mediterranean", 4.8, true,  28.0, 180.0,  9.0));

        
        RestAdmin ra1 = new RestAdmin("Benny Miller", "RA1", "benny", "pass1", 20);
        RestAdmin ra2 = new RestAdmin("Hila Sharon",  "RA2", "hila",  "pass2", 20);
        RestAdmin ra3 = new RestAdmin("David Ofer",   "RA3", "david", "pass3", 20);

        
        ra1.addRestaurant(ds.getRestaurant("RS1"));
        ra1.addRestaurant(ds.getRestaurant("RS2"));
        ra1.addRestaurant(ds.getRestaurant("FF1"));
        ra1.addRestaurant(ds.getRestaurant("PR1"));

        ra2.addRestaurant(ds.getRestaurant("RS3"));
        ra2.addRestaurant(ds.getRestaurant("FF2"));
        ra2.addRestaurant(ds.getRestaurant("FF3"));
        ra2.addRestaurant(ds.getRestaurant("PR2"));

        ra3.addRestaurant(ds.getRestaurant("RS5"));
        ra3.addRestaurant(ds.getRestaurant("RS6"));
        ra3.addRestaurant(ds.getRestaurant("FF5"));
        ra3.addRestaurant(ds.getRestaurant("PR3"));

        ds.addRestAdmin(ra1);
        ds.addRestAdmin(ra2);
        ds.addRestAdmin(ra3);

        System.out.println("System initialized successfully.");
        System.out.println("System Admin login: username=admin, password=12345");
    }
}