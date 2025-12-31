//package com.niko.api.social.users;
//
//
//import java.net.URI;
//import java.util.List;
//
//import org.springframework.http.MediaType;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.DeleteMapping;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.PathVariable;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RestController;
//import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
//
//import jakarta.validation.Valid;
//
//@RestController
//public class UserController {
//	
//	private UserDAOService service;
//	
//	public UserController(UserDAOService service) {
//		this.service = service;
//	}
//	
//	
//	
//	@GetMapping(path = "/users", produces = {
//	        MediaType.APPLICATION_JSON_VALUE,
//	        MediaType.APPLICATION_XML_VALUE
//	    })
//	public List<User> retrievAllUsers() {
//		return service.findAll();
//	}
//	
//	
//	@PostMapping(path = "/users")
//	public ResponseEntity<User> createUser(@Valid @RequestBody User user) {
//		User savedUser = service.save(user);
//		
//		// This will construct a URI location of the newly created user and
//		// this location will be sent as a header in the response.
//		// 
//		// ServletUriComponentsBuilder.fromCurrentRequest() -> Gets the current req path
//		URI location = ServletUriComponentsBuilder.fromCurrentRequest()
//						.path("/{id}") 					   // Append /id to the end of the current req path (Ex; /users/{id})
//						.buildAndExpand(savedUser.getId()) // Replace the /id with the id of the newly saved user
//						.toUri(); 						   // Construct a proper URI 		
//		
//		return ResponseEntity.created(location).build();
//	}
//	
//	
////	@GetMapping(path = "/users/{id}")
////	public User findUserById(@PathVariable("id") int id) {
////		return service.findOne(id);
////	}
//
//	
//	
////	@GetMapping(path = "/users/{id}")
////	public ResponseEntity<?> findUserById(@PathVariable("id") int id) {
////		return service.findOne(id).<ResponseEntity<?>>map(user -> ResponseEntity.ok(user)).orElseGet(() -> { 
////			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not found with id: " + id);
////		});
////	}
////	
//	@GetMapping(path = "/users/{id}")
//	public User findUserById(@PathVariable("id") int id) {
//		User user = service.findOne(id);
//		
//		if (user == null)
//			throw new UserNotFoundException("User not found for id: " + id);
//		
//		return user;
//		
//	}
//	
//	
//	@DeleteMapping(path = "/users/{id}")
//	public void removeUser(@PathVariable("id") int id) {
//		 service.deleteById(id);
//		
//	}
//}
