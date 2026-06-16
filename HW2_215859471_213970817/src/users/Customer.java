package users;

public class Customer {

    private String customerId;
    private String firstName;
    private String lastName;
    private String fullAddress;   
    private String phone;
    private String email;
    private double creditBalance; 

    public Customer(String customerId, String firstName, String lastName,
                    String fullAddress, String phone, String email, double creditBalance) {
        this.customerId = customerId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.fullAddress = fullAddress;
        this.phone = phone;
        this.email = email;
        this.creditBalance = creditBalance;
    }

    public String getCustomerId()    { return customerId; }
    public String getFirstName()     { return firstName; }
    public String getLastName()      { return lastName; }
    public String getFullAddress()   { return fullAddress; }
    public String getPhone()         { return phone; }
    public String getEmail()         { return email; }
    public double getCreditBalance() { return creditBalance; }

    public void setFullAddress(String fullAddress) { this.fullAddress = fullAddress; }
    public void setPhone(String phone)             { this.phone = phone; }
    public void setEmail(String email)             { this.email = email; }
    public void setCreditBalance(double balance)   { this.creditBalance = balance; }

    @Override
    public String toString() {
        return "Customer [" + customerId + "] " + firstName + " " + lastName +
               " | Address: " + fullAddress +
               " | Phone: " + phone +
               " | Email: " + email +
               " | Credit: ₪" + creditBalance;
    }
}