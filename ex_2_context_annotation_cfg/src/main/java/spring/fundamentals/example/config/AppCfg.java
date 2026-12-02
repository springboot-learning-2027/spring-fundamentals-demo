package spring.fundamentals.example.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Scope;

import spring.fundamentals.example.vehicle.Bike;
import spring.fundamentals.example.vehicle.Car;
import spring.fundamentals.example.vehicle.Vehicle;

@Configuration
@ComponentScan(value = "spring.fundamentals.example")
public class AppCfg {

    @Bean(name = "motorcycle")
    @Scope("prototype")
    public Vehicle bike() {
        Vehicle bike = new Bike();
        bike.setTag("Prototype Configured Object");
        return bike;
    }

    @Bean
    @Primary 
    public Vehicle car() {
        Vehicle car = new Car();
        car.setTag("Primary Singleton Configured Object");
        return car;
    }

}
