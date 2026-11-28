package spring.fundamentals.example.vehicles.impl;

import spring.fundamentals.example.vehicles.Vehicle;

public class Car extends Vehicle {

    public Car() {
        super("CAR_#_" + ((VEHICLE_COUNT < 9) ? "0" : "") + (++VEHICLE_COUNT));
    }

}
