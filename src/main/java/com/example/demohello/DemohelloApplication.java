package com.example.demohello;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@SpringBootApplication
@RestController
public class DemohelloApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemohelloApplication.class, args);
	}

	@GetMapping("/hi")
	public String sayHi() {
		return "Hello, Sam";
	}
	

}
