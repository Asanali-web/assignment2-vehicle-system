// Represents a driver who can be assigned to one or more vehicles
public class Driver {
    private String name;
    private String licenseNumber;

    // Constructor initializes driver details
    public Driver(String name, String licenseNumber) {
        this.name = name;
        this.licenseNumber = licenseNumber;
    }

    public String getName() {
        return name;
    }

    public String getLicenseNumber() {
        return licenseNumber;
    }

    // Displays driver name and license number
    public void displayDriverInfo() {
        System.out.println("Driver: " + name + " | License: " + licenseNumber);
    }
}
