package fr.cci.tpjava.back;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class MainApp {

	/**
	 * Starts the Spring Boot backend for the coffee orders.
	 */
	public static void main(String[] args) {
		SpringApplication.run(MainApp.class, args);
	}
}
