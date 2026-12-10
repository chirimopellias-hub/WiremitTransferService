package com.chirimo.wiremitbackend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@ConfigurationPropertiesScan
@SpringBootApplication
public class WiremitBackendApplication {

	static void main(String[] args) {
		SpringApplication.run(WiremitBackendApplication.class, args);
	}

}
