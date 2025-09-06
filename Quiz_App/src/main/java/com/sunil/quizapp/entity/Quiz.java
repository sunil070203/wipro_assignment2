package com.sunil.quizapp.entity;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;

@Entity
public class Quiz {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	private String QuizTitle;
	
	@ManyToMany
	private List<Question> question;
    @JoinTable(
            name = "quiz_questions",
            joinColumns = @JoinColumn(name = "quiz_id"),
            inverseJoinColumns = @JoinColumn(name = "question_id"))

	
    public Integer getId() {
        return id;
    }

    public String getTitle() {
        return QuizTitle;
    }

    public void setTitle(String title) {
        this.QuizTitle = title;
    }

    public List<Question> getQuestions() {
        return getQuestions();
    }

    public void setQuestions(List<Question> questions) {
        this.question = questions;
    }




	
	
}
