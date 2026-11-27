package spring.fundamenals.example;

import spring.fundamenals.example.vehicles.Vehicle;

public class Garage {

    public static int GARAGE_COUNT; // ATTENTION - First farage number will be '0'.

    private String id;
    private Vehicle vehicle;

    public Garage() {
        this.id = "GAR_#_" + ((GARAGE_COUNT < 9) ? "0" : "") + (++GARAGE_COUNT);
        System.out.println("Garage '" + this.id + "' has been constructed.");
    }

    public Garage(Vehicle vehicle) {
        this();
        this.vehicle = vehicle;
        System.out.println("<<" + this.status() + ">>");
    }

    public void setVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
    }

    public String status() {
        return "Garage '" + this.id + "' " + ((vehicle == null) ? "is empty." : "has vehicle '" + this.vehicle.getId() + "'.");
    }

}
