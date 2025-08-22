package com.example.springboot._02_SpringBoot_Pro.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller {
	@GetMapping("java")
	public String wellComeUser() {
		return "I am a java Developer";
	}
	
}
