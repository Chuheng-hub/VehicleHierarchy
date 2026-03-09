public class VehicleHierarchy {

    // Superclass
    static class Vehicle {
        String make;
        String model;
        int year;

        public Vehicle(String make, String model, int year) {
            this.make = make;
            this.model = model;
            this.year = year;
        }

        public void displayInfo() {
            System.out.println("Vehicle Info:");
            System.out.println("Make: " + make);
            System.out.println("Model: " + model);
            System.out.println("Year: " + year);
        }
    }

    // Subclass Car
    static class Car extends Vehicle {
        int numDoors;

        public Car(String make, String model, int year, int numDoors) {
            super(make, model, year);
            this.numDoors = numDoors;
        }

        @Override
        public void displayInfo() {
            System.out.println("Car Info:");
            System.out.println("Make: " + make);
            System.out.println("Model: " + model);
            System.out.println("Year: " + year);
            System.out.println("Number of Doors: " + numDoors);
        }
    }

    // Subclass Motorcycle
    static class Motorcycle extends Vehicle {
        boolean hasSidecar;

        public Motorcycle(String make, String model, int year, boolean hasSidecar) {
            super(make, model, year);
            this.hasSidecar = hasSidecar;
        }

        @Override
        public void displayInfo() {
            System.out.println("Motorcycle Info:");
            System.out.println("Make: " + make);
            System.out.println("Model: " + model);
            System.out.println("Year: " + year);
            System.out.println("Has Sidecar: " + hasSidecar);
        }
    }

    // Main method
    public static void main(String[] args) {

        Vehicle[] vehicles = new Vehicle[4];

        vehicles[0] = new Car("Toyota", "RAV4", 2023, 4);
        vehicles[1] = new Motorcycle("Suzuki", "GSX-8R", 2025, false);
        vehicles[2] = new Car("Honda", "Civic RS", 2023, 2);
        vehicles[3] = new Motorcycle("BMW", "S1000RR", 2023, true);

        for (Vehicle v : vehicles) {
            v.displayInfo();
            System.out.println("----------------------");
        }
    }
}