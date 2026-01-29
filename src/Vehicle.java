public class Vehicle {
    // Instance Variables
    private int numberOfWheels;
    private String color;
    private float engineSize;
    private String fuelType;

    // Constructor
    public Vehicle(int numberOfWheels, String color, float engineSize, String fuelType) {
        this.numberOfWheels = numberOfWheels;
        this.color = color;
        this.engineSize = engineSize;
        this.fuelType = fuelType;
    }

    // Number Of Wheels
    public int getNumberOfWheels() {
        return numberOfWheels;
    }

    public void setNumberOfWheels(int numberOfWheels) {
        this.numberOfWheels = numberOfWheels;
    }

    // Color
    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    // Engine Size
    public float getEngineSize() {
        return engineSize;
    }

    public void setEngineSize(float engineSize) {
        this.engineSize = engineSize;
    }

    // Fuel Type
    public String getFuelType() {
        return fuelType;
    }

    public void setFuelType(String fuelType) {this.fuelType = fuelType; }
}