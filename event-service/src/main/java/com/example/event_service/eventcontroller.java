package com.example.event_service;
import org.springframework.web.bind.annotation.GetMapping;

@GetController
public class eventcontroller {
	@GetMapping("/event")
	public String getEvent() {
		return "Python WOrkshop";
	}

}
