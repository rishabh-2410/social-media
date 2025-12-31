//package com.niko.api.social.users;
//
//import java.time.LocalDate;
//import java.util.ArrayList;
//import java.util.List;
//import java.util.function.Predicate;
//
//import org.springframework.stereotype.Component;
//
//@Component
//public class UserDAOService {
//	// This will be used to communicate to the DB to perform various operations for a user
//	
//	// 1. List users
//	// 2. Save user
//	// 3. Find a single user
//	
//	// Static Impl (read from an in-memory list, items are hardcoded)
//	// UserDAOService -> Static List
//	
//	private static List<User> users = new ArrayList<User>();
//	
//	private static int usersCount = 0;
//	static {
//		users.add(new User(++usersCount, "Adam", LocalDate.now().minusYears(30)));
//		users.add(new User(++usersCount, "Eve", LocalDate.now().minusYears(28)));
//		users.add(new User(++usersCount, "Jim", LocalDate.now().minusYears(43)));
//		users.add(new User(++usersCount, "Fineas", LocalDate.now().minusYears(37)));
//	}
//	
//	
//	
//	// 1. List users
//	public List<User> findAll(){
//		return users;
//	}
//	
//
//	
//	// 2. Create user
//	public User save(User user) {
//		user.setId(++usersCount);
//		users.add(user);
//		return user;
//		
//	}
//	
//	
//	// 3. Find a single user
//	public User findOne(int id) {
//		Predicate<? super User> predicate = user -> user.getId().equals(id);
//		 return users.stream().filter(predicate).findFirst().orElse(null);
//	}
//	
//	
//	// 4. Delete a specific user by id
//	public void deleteById(int id) {
//		Predicate<? super User> predicate = user -> user.getId().equals(id);
//		 users.removeIf(predicate);
//	}
//	
//	
//	
////	// 3. Find a single user
////		public Optional<User> findOne(int id) {
////			Predicate<? super User> predicate = user -> user.getId().equals(id);
////			 return users.stream().filter(predicate).findFirst();
////		}
//	
//	
//	
//	// Dynamic Impl (read from actual database)
//	// UserDAOService -> JPA & Hibernate -> DB
//	
//	
//}
