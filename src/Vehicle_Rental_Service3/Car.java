package Vehicle_Rental_Service3;

public class Car extends Vehicle {
    private int seats;

    public Car(String id, String brand, String model, double pricePerDay, int seats) {
        super(id, brand, model, pricePerDay);
        this.seats = seats;
    }

    @Override
    public String toString() {
        return super.toString() + ", seats=" + seats;
    }
}