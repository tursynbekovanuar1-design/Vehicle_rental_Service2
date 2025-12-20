package Vehicle_Rental_Service3;

public class RentalService {
    private String companyName;

    public RentalService(String companyName) {
        this.companyName = companyName;
    }

    public double calculateRentalCost(Vehicle vehicle, int days) {
        return vehicle.getPricePerDay() * days;
    }

    public void rentVehicle(Client client, Vehicle vehicle, int days) {
        double cost = calculateRentalCost(vehicle, days);
        System.out.println(client.getName() + " rented " + vehicle);
        System.out.println("Days: " + days);
        System.out.println("Total cost: $" + cost);
    }
}
