package com.freshlink.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "users")
public class User {

	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long userId;

	    @NotBlank(message = "Name is required")
	    private String name;

	    @NotBlank(message = "Email is required")
	    @Email(message = "Enter a valid email")
	    private String email;

	    @NotBlank(message = "Password is required")
	    @Size(min = 8, message = "Password must contain at least 8 characters")
	    private String password;

	    @NotBlank(message = "Phone number is required")
	    private String phone;

	    @Enumerated(EnumType.STRING)
	    private UserRole role;
	   

	    @Enumerated(EnumType.STRING)
	    private UserStatus status;
	    
	    
	    public User() {
	    }
	    
	    public User(Long userId, String name, String email,
	            String password, String phone, UserRole role, UserStatus status) {

	    this.userId = userId;
	    this.name = name;
	    this.email = email;
	    this.password = password;
	    this.phone = phone;
	    this.role = role;
	    this.status = status;
	}
	    
	    
	}
