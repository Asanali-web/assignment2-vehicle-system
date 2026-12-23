// Abstract superclass representing a general vehicle
public abstract class Vehicle {
    // protected fields so subclasses can access them directly
    protected String brand;
    protected int year;

    // default (package-private) access level for driver association
    Driver driver;

    // Constructor initializes brand, year, and sets driver to null
    public Vehicle(String brand, int year) {
        this.brand = brand;
        this.year = year;
        this.driver = null;
    }

    // Assigns a driver to this vehicle
    public void setDriver(Driver driver) {
        this.driver = driver;
    }

    // Returns the assigned driver (may be null)
    public Driver getDriver() {
        return driver;
    }

    // Abstract methods implemented by each subclass
    public abstract void startEngine();

    public abstract void stopEngine();

    // Concrete method to print basic vehicle details
    public void displayInfo() {
        System.out.println("Brand: " + brand + ", Year: " + year);
    }

    // Safely displays driver info without throwing NullPointerException
    public void displayDriverInfo() {
        if (driver != null) {
            driver.displayDriverInfo();
        } else {
            System.out.println("Driver: No driver assigned.");
        }
    }
}
