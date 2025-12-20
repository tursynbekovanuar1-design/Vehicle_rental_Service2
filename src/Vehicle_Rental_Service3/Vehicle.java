package Vehicle_Rental_Service3;

public class Vehicle {
    private String brand;
    private String model;
    private double pricePerDay;
    public Vehicle(String brand, String model, double pricePerDay) {
        this.brand = brand;
        this.model = model;
        this.pricePerDay = pricePerDay;
    }
    public String getBrand() {
        return brand;
    }
    public void setBrand(String brand) {
        this.brand = brand;
    }
    public String getModel() {
        return model;
    }
    public void setModel(String model) {
        this.model = model;
    }
    public double getPricePerDay() {
        return pricePerDay;
    }
    public void setPricePerDay(double pricePerDay) {
        this.pricePerDay = pricePerDay;
    }
    @Override
    public String toString() {
        return brand + " " + model + " ($" + pricePerDay + " per day)";
    }
}