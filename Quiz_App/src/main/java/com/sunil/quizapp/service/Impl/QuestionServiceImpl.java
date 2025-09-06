package com.sunil.quizapp.service.Impl;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.sunil.quizapp.entity.Question;
import com.sunil.quizapp.repository.QuestionRepository;
import com.sunil.quizapp.service.QuestionService;

@Service
public class QuestionServiceImpl implements QuestionService{

    private final QuestionRepository questionRepository;

	public QuestionServiceImpl(QuestionRepository questionRepository ) {
		this.questionRepository = questionRepository;
	}
	
	
	@Override
	public List<Question> saveAllQuestions(List<Question> question) {
	    return questionRepository.saveAll(question);
	}
	
	@Override
	public List<Question> getAllQuestions() {
		return questionRepository.findAll();
	}

	@Override
	public Optional<Question> getQuestionById(Long id) {
		return questionRepository.findById(id) ;
	}

	@Override
	public Question saveQuestion(Question question) {
		return questionRepository.save(question);
	}

	@Override
	public void deleteQuestion(Long id) {
		questionRepository.deleteById(id);
		
	}

	@Override
	public Question updateQuestion(Long id, Question question) {
		 return questionRepository.findById(id)
		            .map(existingQuestion -> {
		                existingQuestion.setQuestion(question.getQuestion());
		                existingQuestion.setOption1(question.getOption1());
		                existingQuestion.setOption2(question.getOption2());
		                existingQuestion.setOption3(question.getOption3());
		                existingQuestion.setOption4(question.getOption4());
		                existingQuestion.setCorrectAnswer(question.getCorrectAnswer());
		                existingQuestion.setDifficultyLevel(question.getDifficultyLevel());
		                existingQuestion.setCategory(question.getCategory());
		                return questionRepository.save(existingQuestion);
		            })
		            .orElseThrow(() -> new RuntimeException("Question not found with id " + id));
		    }
}
	
	


