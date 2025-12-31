package Vehicle_Rental_Service3;

import java.util.*;
import java.util.stream.Collectors;

public class RentalService {

    private String companyName;
    private List<Vehicle> vehicles = new ArrayList<>();
    private List<Client> clients = new ArrayList<>();

    public RentalService(String companyName) {
        this.companyName = companyName;
    }

    public void addVehicle(Vehicle v) { vehicles.add(v); }
    public void addClient(Client c) { clients.add(c); }

    public Optional<Vehicle> findVehicleById(String id) {
        return vehicles.stream().filter(v -> v.getId().equals(id)).findFirst();
    }

    public List<Vehicle> getAvailableVehicles() {
        return vehicles.stream().filter(Vehicle::isAvailable).collect(Collectors.toList());
    }

    public List<Vehicle> sortByPrice() {
        return vehicles.stream()
                .sorted(Comparator.comparingDouble(Vehicle::getPricePerDay))
                .collect(Collectors.toList());
    }

    public double calculateRentalCost(Vehicle vehicle, int days) {
        return vehicle.getPricePerDay() * days;
    }

    public boolean rentVehicle(Client client, Vehicle vehicle, int days) {
        if (!vehicle.isAvailable()) {
            System.out.println("Vehicle already rented!");
            return false;
        }

        vehicle.setAvailable(false);
        double cost = calculateRentalCost(vehicle, days);

        System.out.println(client.getName() + " rented " + vehicle);
        System.out.println("Days: " + days);
        System.out.println("Total cost: $" + cost);
        return true;
    }

    public void returnVehicle(Vehicle vehicle) {
        vehicle.setAvailable(true);
        System.out.println(vehicle + " returned");
    }

    @Override
    public String toString() {
        return "RentalService '" + companyName +
                "' (vehicles=" + vehicles.size() +
                ", clients=" + clients.size() + ")";
    }
}