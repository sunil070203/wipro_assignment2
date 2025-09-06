package com.sunil.rewstapi.entity;


	import jakarta.persistence.Column;
	import jakarta.persistence.Entity;
	import jakarta.persistence.GeneratedValue;
	import jakarta.persistence.GenerationType;
	import jakarta.persistence.Id;
	import jakarta.persistence.Table;

	@Entity
	@Table(name="studentapi")
	public class Student {
		
		@Id
		@GeneratedValue(strategy = GenerationType.IDENTITY)
		private int id;
		@Column(name="Student_Name")
		private String name;
		@Column(name="Student_Percentage")
		private float percentage; 
		@Column(name="Student_Branch")
		private String branch;
		
		
		public Student() {
				
		}
		public Student(String name, float percentage, String branch) {
			super();
			this.name = name;
			this.percentage = percentage;
			this.branch = branch;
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
		public float getPercentage() {
			return percentage;
		}
		public void setPercentage(float percentage) {
			this.percentage = percentage;
		}
		public String getBranch() {
			return branch;
		}
		public void setBranch(String branch) {
			this.branch = branch;
		}

		
		@Override
		public String toString() {
			return "Studentcontroller [id=" + id + ", name=" + name + ", percentage=" + percentage + ", branch=" + branch
					+ "]";
		}

}
