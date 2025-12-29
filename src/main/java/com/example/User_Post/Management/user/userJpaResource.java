package com.example.User_Post.Management.user;

import java.net.URI;
import java.util.List;
import java.util.Optional;

import org.springframework.hateoas.EntityModel;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.example.User_Post.Management.exception.postNotFoundException;
import com.example.User_Post.Management.exception.userNotFoundException;
import com.example.User_Post.Management.jpaRepository.postsJpaRepository;
import com.example.User_Post.Management.jpaRepository.userJpaRepository;

import jakarta.validation.Valid;



@RestController
public class userJpaResource {
	
	private userJpaRepository userRepository;
	private postsJpaRepository postsRepository;
	
	public userJpaResource(userJpaRepository userRepository,postsJpaRepository postsRepository ) {
		this.userRepository = userRepository;
		this.postsRepository = postsRepository;
	}
	
	@GetMapping("/users")
	public ResponseEntity<List<User>> retrieveAll() {
		List<User> user = userRepository.findAll();
		return ResponseEntity.ok(user);
	}
	
	@GetMapping(path="/users/{id}")
	public EntityModel<User> retrieveUser(@PathVariable int id) {
		Optional<User> ans = userRepository.findById(id);
		if(ans.isEmpty()) {
			throw new userNotFoundException("User not found with id: " +id);
		}	
		EntityModel<User> entityModel = EntityModel.of(ans.get());
		entityModel.add(linkTo(methodOn(userJpaResource.class).retrieveAll())
		        .withRel("all-user")); 
		return entityModel;
	}
	@PostMapping("/users") 
	public ResponseEntity<User> createUser(@Valid @RequestBody User user) {
		User savedUser = userRepository.save(user);
		URI location = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(savedUser.getId()).toUri();
		return ResponseEntity.created(location).build();
	}
	@PutMapping("/users/{id}")
	public ResponseEntity<User> updateUser(@Valid @PathVariable int id, @RequestBody User user) {
		Optional<User> existingUser = userRepository.findById(id); 
		if(existingUser.isEmpty()) {
			throw new userNotFoundException("user not found with id: " +id);
		}
		user.setId(id);
		User updatedUser = userRepository.save(user);
		return ResponseEntity.ok(updatedUser);
	}
	
	@DeleteMapping("/users/{id}")
	public void deleteUser(@PathVariable int id) {
		Optional<User> ans = userRepository.findById(id);
		if(ans.isEmpty()) {
			throw new userNotFoundException("user not found with id :"+id);
		}
		userRepository.deleteById(id);
	}
	
	//Retrieve post for user
	@GetMapping("/users/{id}/posts")
	public List<Posts> retrievePostForUser(@PathVariable int id) {
		Optional<User> user = userRepository.findById(id);
		if(user.isEmpty()) {
			throw new userNotFoundException("User not found with id : "+id);
		}
		return user.get().getPosts();
	}
	
	//Create post for user
	@PostMapping("/users/{id}/posts")
	public ResponseEntity<Posts> createPostsForUser( @Valid @PathVariable int id ,@RequestBody Posts post) {
		Optional<User> user = userRepository.findById(id);
		if(user.isEmpty()) {
			throw new userNotFoundException("User not found with id : "+id);
		}
		post.setUser(user.get());
		Posts savedPost = postsRepository.save(post);
		URI location = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(savedPost.getId()).toUri();
		return ResponseEntity.created(location).build();
		
	}
	
	@PutMapping("/users/{userId}/posts/{postId}")
	public ResponseEntity<Posts> updatePostForUser(@Valid @PathVariable int userId, @PathVariable int postId ,@RequestBody Posts post) {
		Optional<User> user = userRepository.findById(userId); 
		if(user.isEmpty()) {
			throw new userNotFoundException("user not found with id: " +userId);
		}
		Optional<Posts> existingPost = postsRepository.findById(postId); 
		if(existingPost.isEmpty()) {
			throw new postNotFoundException("user not found with id: " +postId);
		}
		post.setId(postId);
		post.setUser(user.get());
		Posts Updatedpost = postsRepository.save(post);
		return ResponseEntity.ok(Updatedpost);
	}

}
