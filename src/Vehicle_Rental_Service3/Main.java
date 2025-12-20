package Vehicle_Rental_Service3;

public class Main {
    public static void main(String[] args) {

        Vehicle car1 = new Vehicle("Toyota", "Camry", 50);
        Vehicle car2 = new Vehicle("BMW", "X5", 120);

        Client client1 = new Client("Anuar", "DL123456");

        RentalService service = new RentalService("FastCar Rental");

        System.out.println(car1);
        System.out.println(car2);

        // сравнение объектов
        if (car1.getPricePerDay() < car2.getPricePerDay()) {
            System.out.println("Toyota is cheaper than BMW");
        }

        service.rentVehicle(client1, car1, 5);
    }
}