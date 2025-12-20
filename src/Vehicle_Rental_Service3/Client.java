package Vehicle_Rental_Service3;

public class Client {
    private String name;
    private String driverLicense;

    public Client(String name, String driverLicense) {
        this.name = name;
        this.driverLicense = driverLicense;
    }

    public String getName() {
        return name;
    }

    public String getDriverLicense() {
        return driverLicense;
    }

    @Override
    public String toString() {
        return "Client: " + name + ", License: " + driverLicense;
    }
}
