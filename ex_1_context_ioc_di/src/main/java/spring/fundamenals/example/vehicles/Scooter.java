package spring.fundamenals.example.vehicles;

public class Scooter extends Vehicle {

    public Scooter() {
        super("SCOOTER_#_" + ((VEHICLE_COUNT < 9) ? "0" : "") + (++VEHICLE_COUNT));
    }
}
