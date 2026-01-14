package com.mahatechmahi.mahatechmahi;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {
	/*
	 * @GetMapping("/") public String home() { return
	 * "<h1>Welcome to MAHA TECH MAHI</h1> <p>My First EdTech Startup is Live!</p>";
	 */

	@GetMapping("/greet")
	public String greetUser(@RequestParam String name) {
		return "Namaskaragalu " + name + "! Welcome to the World of MAHA TECH MAHI JOURNEY !! .";

	}
}
