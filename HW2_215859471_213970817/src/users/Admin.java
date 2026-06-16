package users;

public class Admin {

    
    private String name;
    private String adminId;
    private String username;
    private String password;

    
    public Admin(String name, String adminId, String username, String password) {
        this.name = name;
        this.adminId = adminId;
        this.username = username;
        this.password = password;
    }

    
    public String getName()     { return name; }
    public String getAdminId()  { return adminId; }
    public String getUsername() { return username; }
    public String getPassword() { return password; }

    
    @Override
    public String toString() {
        return "Admin [" + adminId + "] " + name + " | Username: " + username;
    }
}