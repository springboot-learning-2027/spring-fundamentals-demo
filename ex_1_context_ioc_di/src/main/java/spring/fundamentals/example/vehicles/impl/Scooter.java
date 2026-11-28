package spring.fundamentals.example.vehicles.impl;

import spring.fundamentals.example.vehicles.Vehicle;

public class Scooter extends Vehicle {

    public Scooter() {
        super("SCOOTER_#_" + ((VEHICLE_COUNT < 9) ? "0" : "") + (++VEHICLE_COUNT));
    }

}
