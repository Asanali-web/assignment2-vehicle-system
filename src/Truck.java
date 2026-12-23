// Subclass of Vehicle representing a truck
public class Truck extends Vehicle {
    private double capacity;
    private int numAxles;

    // Constructor calls superclass constructor using super
    public Truck(String brand, int year, double capacity, int numAxles) {
        super(brand, year);
        this.capacity = capacity;
        this.numAxles = numAxles;
    }

    @Override
    public void startEngine() {
        System.out.println(brand + " truck engine started.");
    }

    @Override
    public void stopEngine() {
        System.out.println(brand + " truck engine stopped.");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Capacity: " + capacity + " tons, Axles: " + numAxles);
    }
}
