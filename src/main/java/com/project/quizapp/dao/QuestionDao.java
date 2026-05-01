package com.project.quizapp.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.project.quizapp.entity.Question;

@Repository
public interface QuestionDao extends JpaRepository<Question, Integer>{

	public List<Question> findByCategory(String category);
	
	@Query(value = "SELECT * FROM question_table WHERE category=:category ORDER BY RANDOM() LIMIT :noOfQue", nativeQuery = true)
	List<Question> findRandomQuestionsByCategory(String category, int noOfQue);

}
