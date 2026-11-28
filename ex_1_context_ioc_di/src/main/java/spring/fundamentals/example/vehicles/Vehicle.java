package spring.fundamentals.example.vehicles;

public abstract class Vehicle {

    public static int VEHICLE_COUNT;

    private String id;

    public Vehicle() {
    }

    public Vehicle(String id) {
        this();
        this.id = id;
        System.out.println("Vehicle '" + this.id + "' has been built.");
    }

    public String getId() {
        return id;
    }

    @Override
    public String toString() {
        return this.getClass().getSimpleName() +" [id=" + id + "]";
    }

}
