package com.niko.api.social.hello;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloWorld {
	
	
	@GetMapping(path = "/hello-world")
	public String hello() {
		return "Hello world";
	}

	@GetMapping(path = "/hello/{name}")
	public String helloParam(@PathVariable("name") String name) {
		return String.format("Hello world, %s", name);
	}
	
	
	@GetMapping(path = "/bean")
	public HelloWorldBean helloBean() {
		return new HelloWorldBean("Hello Bean");
	}
}
