package spring.fundamentals.example.vehicles.impl;

import spring.fundamentals.example.vehicles.Vehicle;

public class Truck extends Vehicle {

  public Truck() {
    super("TRUCK_#_" + ((VEHICLE_COUNT < 9) ? "0" : "") + (++VEHICLE_COUNT));
  }

}
