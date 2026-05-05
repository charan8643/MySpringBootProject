package com.project.mini2.Entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity

@Getter @Setter
@Table(name = "users")

public class User {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
	private String name;
	
	private Long phone;
	
	public User() {
	}

	
	public User (int id, String name, Long phone) {
		this.id=id;
		this.name=name;
		this.phone=phone;
		
	}


	public int getId() {
		return id;
	}


	public void setId(int id) {
		this.id = id;
	}


	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public Long getPhone() {
		return phone;
	}


	public void setPhone(Long phone) {
		this.phone = phone;
	}
	
	

}
