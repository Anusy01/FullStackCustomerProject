package com.custm.customer;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "CUSTOMER")
public class Customer {
	 @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    private String name;
	    private Long phone;
	    private String email;

	    public Customer() { }

	    public Customer(Long id, String name, Long phone, String email) {
	        this.id = id;
	        this.name = name;
	        this.phone = phone;
	        this.email = email;
	    }

	    // getters & setters
	    public Long getId() { return id; }
	    public void setId(Long id) { this.id = id; }

	    public String getName() { return name; }
	    public void setName(String name) { this.name = name; }

	    public Long getPhone() { return phone; }
	    public void setPhone(Long phone) { this.phone = phone; }

	    public String getEmail() { return email; }
	    public void setEmail(String email) { this.email = email; }
}
