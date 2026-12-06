package spring.web.example;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/*
 * Replaces web.xml (DispatcherServlet) and front-controller-servlet.xml
 * (component-scan, annotation-driven, default-servlet-handler).
 * Lives in the root package so component scanning covers all sub-packages.
 */
@SpringBootApplication
public class SampleSpringBootThymleafWebApplication {

    public static void main(String[] args) {
        SpringApplication.run(SampleSpringBootThymleafWebApplication.class, args);
    }
}
