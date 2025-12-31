package Vehicle_Rental_Service3;

public class Motorbike extends Vehicle {
    private int maxSpeed;

    public Motorbike(String id, String brand, String model, double pricePerDay, int maxSpeed) {
        super(id, brand, model, pricePerDay);
        this.maxSpeed = maxSpeed;
    }

    @Override
    public String toString() {
        return super.toString() + ", maxSpeed=" + maxSpeed + " km/h";
    }
}