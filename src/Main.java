public class Main {
    public static void main(String[] args) {
        Vehicle bike = new Vehicle(2, "Red", 0.6f, "Gas");
        Car corvette = new Car(4, "Blue", 6.2f, "Gasoline", "Chevrolet");
        // Test Vehicle
        System.out.println("Vehicle:");
        System.out.println("Wheels: " + bike.getNumberOfWheels());
        System.out.println("Color: " + bike.getColor());
        System.out.println("Engine Size: " + bike.getEngineSize());
        System.out.println("Fuel Type: " + bike.getFuelType());

        System.out.println();

        // Test Car
        System.out.println("Car:");
        corvette.displayInfo();
        corvette.honk();
    }
}