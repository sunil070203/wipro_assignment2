package com.sunil.quizapp.entity;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;



public class QuestionWrapper {
	
	@Id
	@GeneratedValue (strategy = GenerationType.IDENTITY)
	private Long id;
	@Column(name="Question_Title", nullable=false)
	private String QuestionTitle;
	@Column(name="Option_1", nullable=false)
	private String Option1;
	@Column(name="Option_1", nullable=false)
	private String Option2;
	@Column(name="Option_3", nullable=false)
	private String Option3;
	@Column(name="Option_4", nullable=false)
	private String Option4;
	
	
	public QuestionWrapper() {
		
	}
	
	public QuestionWrapper(String questionTitle, String option1, String option2, String option3, String option4) {
		super();
		QuestionTitle = questionTitle;
		Option1 = option1;
		Option2 = option2;
		Option3 = option3;
		Option4 = option4;
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getQuestionTitle() {
		return QuestionTitle;
	}
	public void setQuestionTitle(String questionTitle) {
		QuestionTitle = questionTitle;
	}
	public String getOption1() {
		return Option1;
	}
	public void setOption1(String option1) {
		Option1 = option1;
	}
	public String getOption2() {
		return Option2;
	}
	public void setOption2(String option2) {
		Option2 = option2;
	}
	public String getOption3() {
		return Option3;
	}
	public void setOption3(String option3) {
		Option3 = option3;
	}
	public String getOption4() {
		return Option4;
	}
	public void setOption4(String option4) {
		Option4 = option4;
	}

}
