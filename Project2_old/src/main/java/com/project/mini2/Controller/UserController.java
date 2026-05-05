package com.project.mini2.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.project.mini2.Entity.User;
import com.project.mini2.Service.UserService;

@RestController 
@RequestMapping("/users")
public class UserController {

	private final UserService userService;
	
	public UserController (UserService userService) {
		this.userService =userService; 
	}
	

	 @PostMapping
	    public User createUser(@RequestBody User user) {
	        return userService.saveUser(user);
	    }

	

@GetMapping("/all")
    public List<User> getUsers() {
        return userService.getAllUsers();
}



@GetMapping("/{id}")
    public User getUserById(@PathVariable int id) {
        return userService.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("User not found with id " + id)
                );
}

}



