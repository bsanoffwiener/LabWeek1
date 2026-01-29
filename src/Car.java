public class Car extends Vehicle {
    private String brand;
    public Car(int numberOfWheels, String color, float engineSize, String fuelType, String brand) {
        super(numberOfWheels, color, engineSize, fuelType);
        this.brand = brand;
    }
    // Brand
    public String getBrand() {
        return brand;
    }
    public void setBrand(String brand) {
        this.brand = brand;
    }
    // Honk
    public void honk() {
        System.out.println("Honk, honk!");
    }
    // Display all info
    public void displayInfo() {
        System.out.println("Brand: " + brand);
        System.out.println("Wheels: " + getNumberOfWheels());
        System.out.println("Color: " + getColor());
        System.out.println("Engine Size: " + getEngineSize());
        System.out.println("Fuel Type: " + getFuelType());
    }
}