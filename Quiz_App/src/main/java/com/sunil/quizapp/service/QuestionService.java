package com.sunil.quizapp.service;

import java.util.List;
import java.util.Optional;

import com.sunil.quizapp.entity.Question;

public interface QuestionService {
	
	List<Question> getAllQuestions();
	Optional<Question> getQuestionById(Long id);
	Question saveQuestion(Question question);
	void deleteQuestion(Long id);
	Question updateQuestion(Long id, Question question);
	//---------------------------------------------------------------
	List<Question> saveAllQuestions(List<Question> questions);
}
