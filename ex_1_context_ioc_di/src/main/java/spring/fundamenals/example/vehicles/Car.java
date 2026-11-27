package spring.fundamenals.example.vehicles;

public class Car extends Vehicle {

    public Car() {
        super("CAR_#_" + ((VEHICLE_COUNT < 9) ? "0" : "") + (++VEHICLE_COUNT));
    }

}
