package com.sunil.student.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class College {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	private String collegeName;
	
	private String collegeEmail;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getCollegeName() {
		return collegeName;
	}

	public void setCollegeName(String collegeName) {
		this.collegeName = collegeName;
	}

	public String getCollegeEmail() {
		return collegeEmail;
	}

	public void setCollegeEmail(String collegeEmail) {
		this.collegeEmail = collegeEmail;
	}

	public College( String collegeName, String collegeEmail) {
		super();
		
		this.collegeName = collegeName;
		this.collegeEmail = collegeEmail;
	}

	public College() {
		super();
	}

	@Override
	public String toString() {
		return "College [id=" + id + ", collegeName=" + collegeName + ", collegeEmail=" + collegeEmail + "]";
	}
	
	

}	
