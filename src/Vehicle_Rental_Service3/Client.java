package Vehicle_Rental_Service3;

import java.util.Objects;

public class Client {
    private String id;
    private String name;
    private String driverLicense;

    public Client(String id, String name, String driverLicense) {
        this.id = id;
        this.name = name;
        this.driverLicense = driverLicense;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getDriverLicense() { return driverLicense; }

    @Override
    public String toString() {
        return "Client{id='" + id + "', name='" + name +
                "', license='" + driverLicense + "'}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Client)) return false;
        Client c = (Client) o;
        return Objects.equals(id, c.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}