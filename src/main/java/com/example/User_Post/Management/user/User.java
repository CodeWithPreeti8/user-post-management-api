package com.example.User_Post.Management.user;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "users")
public class User {
	
	@Id
	@GeneratedValue
	private Integer id;
	@Size(min= 2, message ="Must contain atleast 2 character")
	private String name;
	
	@Past(message= "Birth date should be in past")
	private LocalDate birth_date;
	
	@OneToMany(mappedBy= "user")
	private List<Posts> posts= new ArrayList<>();
	public User() {
		
	}
	public User(Integer id, String name, LocalDate birth_date) {
		super();
		this.id = id;
		this.name = name;
		this.birth_date = birth_date;
	}
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public LocalDate getBirth_date() {
		return birth_date;
	}
	public void setBirth_date(LocalDate birth_date) {
		this.birth_date = birth_date;
	}
	@Override
	public String toString() {
		return "User [id=" + id + ", name=" + name + ", birth_date=" + birth_date + "]";
	}
	public List<Posts> getPosts() {
		return posts;
	}
	public void setPosts(List<Posts> posts) {
		this.posts = posts;
	}
	 
	
	

}
