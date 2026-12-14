public class Car {
    private int carId;
    private String brand;
    private String model;
    private int year;
    private double price;
    private String fuelType;
    private int quantity;
    public Car(int carId, String brand, String model,
               int year, double price, String fuelType,
               int quantity) {

        this.carId = carId;
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.price = price;
        this.fuelType = fuelType;
        this.quantity = quantity;
    }
    public int getCarId() {
        return carId;
    }
    public String getBrand() {
        return brand;
    }
    public String getModel() {
        return model;
    }
    public int getYear() {
        return year;
    }
    public double getPrice() {
        return price;
    }
    public String getFuelType() {
        return fuelType;
    }
    public int getQuantity() {
        return quantity;
    }
    public void setBrand(String brand) {
        this.brand = brand;
    }
    public void setModel(String model) {
        this.model = model;
    }
    public void setYear(int year) {
        this.year = year;
    }
    public void setPrice(double price) {
        this.price = price;
    }
    public void setFuelType(String fuelType) {
        this.fuelType = fuelType;
    }
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}
