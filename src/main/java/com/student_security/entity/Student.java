package com.student_security.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "STU")
@SequenceGenerator(
    name = "stu_seq",
    sequenceName = "stu_seq",
    allocationSize = 1
)

public class Student {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "stu_seq")
	private Long id;
	
	private String name;
	private String course;
	private double fees;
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
	public String getCourse() {
		return course;
	}
	public void setCourse(String course) {
		this.course = course;
	}
	public double getFees() {
		return fees;
	}
	public void setFees(double fees) {
		this.fees = fees;
	}
	
	// getters and setters
	
}