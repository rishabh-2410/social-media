package com.niko.api.social.learning;

import com.fasterxml.jackson.annotation.JsonFilter;
import com.fasterxml.jackson.annotation.JsonProperty;


@JsonFilter("SomeFilter")
public class CustomName {
	
	
	@JsonProperty("first_name")
	private String firstname;
	
	
	@JsonProperty("last_name")
	private String lastname;
	public CustomName(String firstname, String lastname) {
		super();
		this.firstname = firstname;
		this.lastname = lastname;
	}
	
	public String getFirstname() {
		return firstname;
	}
	
	public String getLastname() {
		return lastname;
	}
	
	@Override
	public String toString() {
		return "CustomName [firstname=" + firstname + ", lastname=" + lastname + "]";
	}
	
}
