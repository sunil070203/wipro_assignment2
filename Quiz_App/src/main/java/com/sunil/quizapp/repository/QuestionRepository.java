package com.sunil.quizapp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import com.sunil.quizapp.entity.Question;


@Repository
public interface QuestionRepository extends JpaRepository<Question,Long>{
	@Query(value ="SELECT * FROM question q WHERE q.category = :category AND q.difficulty_level =:difficulty ORDER BY RAND() LIMIT 3",nativeQuery = true)
	List<Question> findRandomQuestionByCategoryAndLevel(String category , String difficulty);

	static List<Question> findRandomQuestionsByCategoryAndLevel(String category, String level) {
		// TODO Auto-generated method stub
		return null;
	}
}