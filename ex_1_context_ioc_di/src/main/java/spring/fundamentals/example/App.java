package spring.fundamentals.example;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * Hello World!
 */
public class App {
    public static void main(String[] args) {
        // System.out.println( "Hello World!" );
        System.out.println("\n");

        ApplicationContext appContext = new ClassPathXmlApplicationContext("cfg.xml");

        System.out.println("\n---- Operations after beans have been configured ----\n");

        Garage bikeGarage = appContext.getBean("g_bike", Garage.class); 
        Garage carGarage = appContext.getBean("g_car", Garage.class); // Lazy init (Only garage bean) ...
        Garage scooterGarage = appContext.getBean("g_scooter", Garage.class);
        Garage truckGarage = appContext.getBean("g_truck", Garage.class); // Lazy init (Both garage and vehicle bean)...
        Garage unknownGarage = appContext.getBean(Garage.class); // Autowiring vehicle object

        System.out.println("\n");

        System.out.println(bikeGarage);
        System.out.println(carGarage);
        System.out.println(scooterGarage);
        System.out.println(truckGarage);
        System.out.println(unknownGarage);

        System.out.println("\n");

        ((ClassPathXmlApplicationContext) appContext).close();

    }
}
