package spring.fundamentals.example;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * Hello World!
 */
public class App2 {
    public static void main(String[] args) {
        // System.out.println( "Hello World!" );
        System.out.println("\n");

        ApplicationContext appContext = new ClassPathXmlApplicationContext("cfg2.xml");

        System.out.println("\n---- Operations after beans have been configured ----\n");

        for (int count = 1; count <= 5; count++) {
            Garage unknownGarage = appContext.getBean(Garage.class);
            System.out.println(unknownGarage);
        }

        System.out.println("\n");

        for (int count = 1; count <= 5; count++) {
            Garage unknownGarage = appContext.getBean("alwaysNew", Garage.class);
            System.out.println(unknownGarage);
        }

        System.out.println("\n");

        ((ClassPathXmlApplicationContext) appContext).close();

    }
}
