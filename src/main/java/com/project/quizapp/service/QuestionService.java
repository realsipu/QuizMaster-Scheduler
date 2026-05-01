package com.project.quizapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.project.quizapp.dao.QuestionDao;
import com.project.quizapp.entity.Question;

@Service
public class QuestionService {
	
	@Autowired
	QuestionDao questiondao;
	
	
	public ResponseEntity<Question> saveque(Question question) {
		return new ResponseEntity<>(questiondao.save(question),HttpStatus.OK);
	}
	
	public ResponseEntity<List<Question>> getAllQuestios() {
		return new ResponseEntity<>(questiondao.findAll(),HttpStatus.OK);
	}

	public ResponseEntity<List<Question>> saveAll(List<Question> li) {
		return new ResponseEntity<>(questiondao.saveAll(li),HttpStatus.ACCEPTED);
	}

	public ResponseEntity<List<Question>> findByCategory(String category) {
		return new ResponseEntity<List<Question>>(questiondao.findByCategory(category),HttpStatus.OK);
	}


	

}
