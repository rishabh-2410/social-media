package com.niko.api.social.users;


import java.net.URI;
import java.util.List;
import java.util.Optional;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import jakarta.validation.Valid;

@RestController
public class UserJPAController {
	
//	private UserDAOService service;
	private UserRepository userrepo;
	private PostsRepository postrepo;
	
	public UserJPAController( UserRepository userrepo, PostsRepository postrepo) {
		this.userrepo = userrepo;
		this.postrepo = postrepo;
	}
	
	
	
	@GetMapping(path = "/jpa/users", produces = {
	        MediaType.APPLICATION_JSON_VALUE,
	        MediaType.APPLICATION_XML_VALUE
	    })
	public List<User> retrievAllUsers() {
		return userrepo.findAll();
	}
	
	
	@PostMapping(path = "/jpa/users")
	public ResponseEntity<User> createUser(@Valid @RequestBody User user) {
		User savedUser = userrepo.save(user);
		
		// This will construct a URI location of the newly created user and
		// this location will be sent as a header in the response.
		// 
		// ServletUriComponentsBuilder.fromCurrentRequest() -> Gets the current req path
		URI location = ServletUriComponentsBuilder.fromCurrentRequest()
						.path("/{id}") 					   // Append /id to the end of the current req path (Ex; /users/{id})
						.buildAndExpand(savedUser.getId()) // Replace the /id with the id of the newly saved user
						.toUri(); 						   // Construct a proper URI 		
		
		return ResponseEntity.created(location).build();
	}
	
	@GetMapping(path = "/jpa/users/{id}")
	public User findUserById(@PathVariable("id") int id) {
		Optional<User> user = userrepo.findById(id);
		
		if (user.isEmpty())
			throw new UserNotFoundException("User not found for id: " + id);
		
		return user.get();
		
	}
	
	
	@DeleteMapping(path = "/jpa/users/{id}")
	public void removeUser(@PathVariable("id") int id) {
		 userrepo.deleteById(id);
		
	}
	
	
	
	@GetMapping(path = "/jpa/users/{id}/posts")
	public List<Posts> retrieveAllPosts(@PathVariable("id") int id) {
		
		// 1. Fetch user 
		 Optional<User> user = userrepo.findById(id);
		 
		 if (user.isEmpty()) 
			 throw new UserNotFoundException("User not found for id: " + id);
		 
		 if (user.get().getPosts().isEmpty())
			 throw new RuntimeException();
			
		 return user.get().getPosts();
		
	}
	
	
	@PostMapping(path = "/jpa/users/{id}/posts")
	public ResponseEntity<Object> createPost(@PathVariable("id") int id, @Valid @RequestBody Posts post) {
		Optional<User> user = userrepo.findById(id);
		
		
		 if (user.isEmpty()) 
			 throw new UserNotFoundException("User not found for id: " + id);
		 
		 post.setUser(user.get());	
		 
		 postrepo.save(post);
		 
		 return ResponseEntity.created(null).build();
	}
	
}

//	@GetMapping(path = "/users/{id}")
//	public ResponseEntity<?> findUserById(@PathVariable("id") int id) {
//		return service.findOne(id).<ResponseEntity<?>>map(user -> ResponseEntity.ok(user)).orElseGet(() -> { 
//			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not found with id: " + id);
//		});
//	}