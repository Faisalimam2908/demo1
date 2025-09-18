package com.example.demo1.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Student {

    @Id
    private Long id;
    private String name;

    public Student() {
    	
    }

    public Student(String name) {
        this.name = name;
    }

    public Long getId() {
    	return id;
    }
    public void setId(Long id) {
    	this.id = id;
    	}

    public String getName() { 
    	return name; 
    	}
    public void setName(String name) { 
    	this.name = name;
    	}

    
}
