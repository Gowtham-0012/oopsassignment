package oopsassignment;


public class User {
    // Protected attributes: accessible within subclasses and same package
    protected String name;
    protected String email;

    // Constructor to initialize name and email
    public User(String name, String email) {
        this.name = name;
        this.email = email;
    }

    // Getter for name
    public String getName() {
        return name;
    }

    // Setter for name
    public void setName(String name) {
        this.name = name;
    }

    // Getter for email
    public String getEmail() {
        return email;
    }

    // Setter for email
    public void setEmail(String email) {
        this.email = email;
    }

    // Method to display user info
    public void displayInfo() {
        System.out.println("Name: " + name + ", Email: " + email);
    }

    // Main method to test the class
    public static void main(String[] args) {
        // Creating a User object
        User user1 = new User("Gowtham", "gowtham@gmail.com");

        // Displaying initial info
        user1.displayInfo();

        // Updating name and email
        user1.setName("Gowtham V");
        user1.setEmail("gowtham.r@gmail.com");

        // Displaying updated info
        user1.displayInfo();
    }
}    


