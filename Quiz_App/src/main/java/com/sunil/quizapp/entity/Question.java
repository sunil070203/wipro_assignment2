package com.sunil.quizapp.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="QuizQuestions")
public class Question {
	@Id
	@GeneratedValue (strategy = GenerationType.IDENTITY)
	private Long id;
	@Column(name="Questionn", nullable=false)
	private String Questionn;
	@Column(name="Option_1", nullable=false)
	private String Option1;
	@Column(name="Option_2", nullable=false)
	private String Option2;
	@Column(name="Option_3", nullable=false)
	private String Option3;
	@Column(name="Option_4", nullable=false	)
	private String Option4;
	@Column(name="Correct_Answer", nullable=false)
	private String CorrectAnswer;
		
	@Enumerated(EnumType.STRING)
	@Column(name="Difficulty_Level")
	private Difficulty DifficultyLevel;
	
	@Enumerated(EnumType.STRING)
	@Column(name="Category_Type")
	private Category CategoryType;
	
	public Question() {
		
	}
	
	public Question(String option1, String option2, String option3, String option4, String correctAnswer) {
		super();
		Option1 = option1;
		Option2 = option2;
		Option3 = option3;
		Option4 = option4;
		CorrectAnswer = correctAnswer;
	}
	public String getQuestion() {
		return Questionn;
	}
	public void setQuestion(String question) {
		Questionn = question;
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
	public String getCorrectAnswer() {
		return CorrectAnswer;
	}
	public void setCorrectAnswer(String correctAnswer) {
		CorrectAnswer = correctAnswer;
	}
	 public Difficulty getDifficultyLevel() {
	        return DifficultyLevel;
	    }

	    public void setDifficultyLevel(Difficulty difficultyLevel) {
	        this.DifficultyLevel = difficultyLevel;
	    }
	
	   public Category getCategory() {
	        return CategoryType;
	    }

	    public void setCategory(Category category) {
	        this.CategoryType = category;
	    }
	
	//ENUMS
	
	public enum Difficulty{
		EASY,
		MEDIUM,
		HARD
	}
	
	public enum Category{
		JAVA,
		SPRING,
		SQL
	}

	public Object getQuestionID() {
		// TODO Auto-generated method stub
		return null;
	}

	public String getQuestionTitle() {
		// TODO Auto-generated method stub
		return null;
	}

	


	
}
