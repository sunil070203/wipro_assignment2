package com.sunil.quizapp.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sunil.quizapp.entity.Question;
import com.sunil.quizapp.entity.QuestionWrapper;
import com.sunil.quizapp.entity.Quiz;
import com.sunil.quizapp.entity.Response;
import com.sunil.quizapp.repository.QuestionRepository;
import com.sunil.quizapp.repository.QuizRepository;

@Service
public class QuizService {
	
	private final QuizRepository quizRepository;
	private final QuestionRepository questionRepository;

	  @Autowired
	    public QuizService(QuizRepository quizRepository, QuestionRepository questionRepository) {
	        this.quizRepository = quizRepository;
	        this.questionRepository = questionRepository;
	    }
	
	public Quiz createQuiz(String category, String level,  String title) {
		List<Question> questions = QuestionRepository.findRandomQuestionsByCategoryAndLevel(category, level);

		Quiz quiz = new Quiz();
		quiz.setTitle(title);
		quiz.setQuestions(questions);

	    return quizRepository.save(quiz);
	}




	    public List<QuestionWrapper> getQuizQuestions(Integer id) {
	    	
	    	//getting all questions for quiz
	        Optional<Quiz> quiz = quizRepository.findById(id);
	        
	        
	       List<Question> questionsFromDB = quiz.get().getQuestions();
	       
	        List<QuestionWrapper> questionsForUser = new ArrayList<>();
	        for(Question q : questionsFromDB){
	            QuestionWrapper qw = new QuestionWrapper(q.getQuestionTitle(), q.getOption1(), q.getOption2(), q.getOption3(), q.getOption4());
	            questionsForUser.add(qw);
	        }

	        return questionsForUser;

	    }



		
	    public Integer calculateResult(int id, List<Response> responses) {
	        Quiz quiz = quizRepository.findById(id).get();
	        List<Question> questions = quiz.getQuestions();
	        int rightAnswerScore = 0;

	        for (Response response : responses) {
	            for (Question question : questions) {
	                if (question.getQuestionID() == response.getId()) {
	                    if (question.getCorrectAnswer().equalsIgnoreCase(response.getResponse())) {
	                    	rightAnswerScore++;
	                    }
	                    break; 
	                }
	            }
	        }

	        return rightAnswerScore;
	    }
	    
	

}
