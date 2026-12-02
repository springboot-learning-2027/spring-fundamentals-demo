package spring.fundamentals.example;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.stereotype.Component;

import spring.fundamentals.example.config.AppCfg;
import spring.fundamentals.example.vehicle.Bike;
import spring.fundamentals.example.vehicle.Car;
import spring.fundamentals.example.vehicle.Truck;
import spring.fundamentals.example.vehicle.Vehicle;

/**
 * Hello world!
 *
 */

@Component
public class App {
    @Autowired
    private Vehicle vehicleA;

    @Autowired
    @Qualifier("motorcycle")
    private Vehicle vehicleB;

    @Autowired
    @Qualifier("truck")
    private Vehicle vehicleC;

    public void printVehicles() {
        System.out.println();
        System.out.println("Vehicle-A -> " + vehicleA);
        System.out.println("Vehicle-B -> " + vehicleB);
        System.out.println("Vehicle-C -> " + vehicleC);
        System.out.println();
    }

    public void callVehicles(ApplicationContext appContext) {
        System.out.println();
        System.out.println("Bike -> " + appContext.getBean(Bike.class));
        System.out.println("Car -> " + appContext.getBean(Car.class));
        System.out.println("Truck -> " + appContext.getBean(Truck.class));
        System.out.println();
    }

    public static void main(String[] args) {
        // System.out.println( "Hello World!" );
        ApplicationContext appContext = new AnnotationConfigApplicationContext(AppCfg.class);

        System.out.println("\n---- Operations after beans have been configured ----\n");

        App appObj = appContext.getBean(App.class);
        appObj.printVehicles();

        for (int count = 1; count <= 5; count++) {
            appObj.callVehicles(appContext);
        }

        ((AnnotationConfigApplicationContext) appContext).close();

    }
}
