// Main class to test the Vehicle Management System
public class Main {
    public static void main(String[] args) {
        // 1. Create vehicle objects
        Car car = new Car("Toyota", 2022, 4, "Petrol");
        Motorcycle motorcycle = new Motorcycle("Honda", 2020, false);
        Truck truck = new Truck("Volvo", 2019, 15.5, 4);

        // 2. Create driver objects
        Driver driver1 = new Driver("Arman Nurlanov", "KZ-482910");
        Driver driver2 = new Driver("Dana Serik", "KZ-731542");

        // 3. Assign drivers to vehicles
        // driver1 is associated with both car and truck (aggregation)
        car.setDriver(driver1);
        motorcycle.setDriver(driver2);
        truck.setDriver(driver1);

        // 4. Store all vehicles in a Vehicle array
        Vehicle[] vehicles = { car, motorcycle, truck };

        // 5. Loop through the array and call methods on each vehicle
        for (Vehicle vehicle : vehicles) {
            // Safe check for null reference
            if (vehicle == null) {
                continue;
            }

            vehicle.startEngine();
            vehicle.displayInfo();
            vehicle.stopEngine();

            // 6. Display driver information safely
            vehicle.displayDriverInfo();
            System.out.println();
        }
    }
}
