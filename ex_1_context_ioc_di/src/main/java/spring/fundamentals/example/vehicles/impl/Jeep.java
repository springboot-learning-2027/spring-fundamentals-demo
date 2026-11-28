package spring.fundamentals.example.vehicles.impl;

import spring.fundamentals.example.vehicles.Vehicle;

public class Jeep extends Vehicle {

    public Jeep() {
        super("JEEP_#_" + ((VEHICLE_COUNT < 9) ? "0" : "") + (++VEHICLE_COUNT));
    }

}
