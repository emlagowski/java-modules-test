package io.github.emlagowski.testapp.application;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "io.github.emlagowski.testapp")
class Application {
	public static void main(String[] args) {
		SpringApplication.run(Application.class, args);
	}
}
