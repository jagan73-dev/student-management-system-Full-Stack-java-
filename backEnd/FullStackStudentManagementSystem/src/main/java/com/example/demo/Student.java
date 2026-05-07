package com.example.demo;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@jakarta.persistence.Entity
public class Student {
	   @Id
	   @GeneratedValue(strategy = GenerationType.IDENTITY)
	   @Column(name = "Student Id")
       int id;
	   @Column(name = "Student name")
       String name;
	   @Column(name = "Student Gmail")
       String email;
	   @Column(name = " Student's Father's Name")
       String fatherName;
	   @Column(name ="Mobile No")
       long  phone;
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
	   public String getEmail() {
		   return email;
	   }
	   public void setEmail(String email) {
		   this.email = email;
	   }
	   public String getFatherName() {
		   return fatherName;
	   }
	   public void setFatherName(String fatherName) {
		   this.fatherName = fatherName;
	   }
	   public long getPhone() {
		   return phone;
	   }
	   public void setPhone(long phone) {
		   this.phone = phone;
	   }
       
}
