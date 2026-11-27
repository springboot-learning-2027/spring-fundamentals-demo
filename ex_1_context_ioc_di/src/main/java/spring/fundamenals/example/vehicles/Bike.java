package spring.fundamenals.example.vehicles;

public class Bike extends Vehicle {

    public Bike() {
        super("BIKE_#_" + ((VEHICLE_COUNT < 9) ? "0" : "") + (++VEHICLE_COUNT));
    }
}
