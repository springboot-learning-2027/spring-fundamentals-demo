package spring.fundamentals.example.vehicles.impl;

import spring.fundamentals.example.vehicles.Vehicle;

public class Bike extends Vehicle {

    public Bike() {
        super("BIKE_#_" + ((VEHICLE_COUNT < 9) ? "0" : "") + (++VEHICLE_COUNT));
    }

}
