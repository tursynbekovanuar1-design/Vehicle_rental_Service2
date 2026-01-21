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

        System.out.println("=== OOP PART ===");

        System.out.println("\nAll vehicles (sorted by price):");
        service.sortByPrice().forEach(System.out::println);

        System.out.println("\nAvailable vehicles:");
        service.getAvailableVehicles().forEach(System.out::println);

        service.rentVehicle(client1, car1, 5);

        System.out.println("\nAvailable after rent:");
        service.getAvailableVehicles().forEach(System.out::println);

        service.returnVehicle(car1);


        System.out.println("\n=== DATABASE PART (PostgreSQL + JDBC) ===");

        try {
            VehicleDAO dao = new VehicleDAO();


            dao.addVehicle(car1);
            dao.addVehicle(car2);
            dao.addVehicle(bike1);

                        System.out.println("\nVehicles from database:");
            dao.getAllVehicles().forEach(System.out::println);

            dao.updateAvailability("C1", false);
            System.out.println("\nAfter updating availability:");
            dao.getAllVehicles().forEach(System.out::println);

            dao.deleteVehicle("B1");
            System.out.println("\nAfter deleting vehicle B1:");
            dao.getAllVehicles().forEach(System.out::println);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}