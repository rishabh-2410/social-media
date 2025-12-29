package com.niko.api.social.learning;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;



// BEFORE SPRING BOOT 4

//import com.fasterxml.jackson.databind.ser.FilterProvider;
//import com.fasterxml.jackson.databind.ser.impl.SimpleBeanPropertyFilter;
//import com.fasterxml.jackson.databind.ser.impl.SimpleFilterProvider;


// AFTER SPRING BOOT 4

import tools.jackson.databind.json.JsonMapper;
import tools.jackson.databind.ser.std.SimpleBeanPropertyFilter;
import tools.jackson.databind.ser.std.SimpleFilterProvider;

@RestController
public class VersionController {
	

	
	@GetMapping(path = "/getuser", produces = "application/vnd.company.app-v1+json")
	public String versioningByURI() {
		return "Bob Marley";
	}
	
	
	@GetMapping(path = "/getuser", params = "version=2")
	public String versioningByURIV2() {
		CustomName name = new CustomName("Bob", "Marley");
		
		
		// Use only property names to decide whether to serialize the property in the response JSON
		// or filter the property out
		var filter = SimpleBeanPropertyFilter.filterOutAllExcept("first_name");
		
		
		// Add the above filter to the JSONFilter id provided
		// `SomeFilter` is added as a JSONFilter id on `CustomName` class.
		
		// NOTE: 
		// - A JSONFilter ID can have only single filter. 
		// - Any new filters added will override previous filters.
		var filterMappedToID = new SimpleFilterProvider().addFilter("SomeFilter", filter);
		
		
		// Create a Jackson JsonMapper instance
		// JsonMapper is the core class used for serializing Java objects to JSON
		var jsonMapper = JsonMapper.builder().build();
		
		
		// Serialize the `name` object to JSON using the filter configuration
		// - `writer(filterMappedToID)` applies the filter during serialization
		// - `writeValueAsString(name)` converts the Java object to a JSON string
		//
		// Only properties allowed by the filter ("last_name") will appear in the output JSON
		
		return jsonMapper.writer(filterMappedToID).writeValueAsString(name);
	}


}