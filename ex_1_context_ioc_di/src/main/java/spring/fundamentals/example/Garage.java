package spring.fundamentals.example;

import spring.fundamentals.example.vehicles.Vehicle;

public class Garage {

    public static int GARAGE_COUNT; // ATTENTION - First farage number will be '0'.

    private String id;
    private Vehicle vehicle;

    public Garage() {
        this.id = "GAR_#_" + ((GARAGE_COUNT < 9) ? "0" : "") + (++GARAGE_COUNT);
        System.out.println("Garage '" + this.id + "' has been constructed. | info -> " + this);
    }

    public Garage(Vehicle vehicle) {
        this();
        this.vehicle = vehicle;
        System.out.println(
                "Parking vehicle '" + this.vehicle.getId() + "'  into garage '" + this.id + "'. | info -> " + this);
    }

    public void setVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
    }

    @Override
    public String toString() {
        return "Garage [id=" + id + ", vehicle=" + vehicle + "]";
    }

}
