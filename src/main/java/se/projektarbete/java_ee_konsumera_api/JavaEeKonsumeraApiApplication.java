package se.projektarbete.java_ee_konsumera_api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication // markerar att detta är huvudklassen för Spring Boot
public class JavaEeKonsumeraApiApplication {

    public static void main(String[] args) {
        // Startar hela Spring Boot-applikationen
        SpringApplication.run(JavaEeKonsumeraApiApplication.class, args);
    }
}
