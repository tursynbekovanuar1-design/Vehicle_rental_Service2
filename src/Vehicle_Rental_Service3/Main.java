package Vehicle_Rental_Service3;

public class Main {
    public static void main(String[] args) {

        RentalService service = new RentalService("FastCar Rental");

        Vehicle car1 = new Car("C1", "Toyota", "Camry", 50, 5);
        Vehicle car2 = new Car("C2", "BMW", "X5", 120, 5);
        Vehicle bike1 = new Motorbike("B1", "Yamaha", "R3", 35, 300);


        Client client1 = new Client("CL1", "Anuar", "DL123456");

        service.addVehicle(car1);
        service.addVehicle(car2);
        service.addVehicle(bike1);
        service.addClient(client1);

        System.out.println("\nAll vehicles:");
        service.sortByPrice().forEach(System.out::println);

        System.out.println("\nAvailable:");
        service.getAvailableVehicles().forEach(System.out::println);

        service.rentVehicle(client1, car1, 5);

        System.out.println("\nAfter rent:");
        service.getAvailableVehicles().forEach(System.out::println);

        service.returnVehicle(car1);
    }
}