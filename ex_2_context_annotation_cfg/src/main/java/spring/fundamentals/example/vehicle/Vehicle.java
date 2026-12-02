package spring.fundamentals.example.vehicle;

public abstract class Vehicle {

    private static int VEHICLE_COUNT;

    private final String id;
    private String tag;

    public void setTag(String tag) {
        this.tag = tag;
    }

    public static int getVEHICLE_COUNT() {
        return VEHICLE_COUNT;
    }

    public String getId() {
        return this.id;
    }

    public String getTag() {
        return this.tag;
    }

    public Vehicle() {
        this.id = this.getClass().getSimpleName() + "_#_" + ((VEHICLE_COUNT > 8) ? "" : "0") + ++VEHICLE_COUNT;
        this.tag = "Default Object";
        System.out.println("\""+ this.id + "\" constructed by default constructor.");
    }

    @Override
    public String toString() {
        return this.getClass().getSimpleName() + " [id=\"" + id + "\", tag=\"" + tag + "\"]";
    }

}
