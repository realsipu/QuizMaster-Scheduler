package com.project.quizapp.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.project.quizapp.entity.Question;
import com.project.quizapp.service.QuestionService;

@RestController
@RequestMapping("/question")
public class QuestionController {
	
	@Autowired
	QuestionService questionservice;
	

	@PostMapping("/addQuestion")
	public ResponseEntity<Question> addQuestion(@RequestBody Question question) {
		return questionservice.saveque(question);
	}
	

	@GetMapping("/allQuestions")
	public ResponseEntity<List<Question>> getAllQuestions() {
		
		return questionservice.getAllQuestios();
	}
	

	@PostMapping("/addQuestions")
    public ResponseEntity<List<Question>> addQuestions(@RequestBody List<Question> li) {
        return questionservice.saveAll(li);
    }
	

	@GetMapping("/category/{category}")
	public ResponseEntity<List<Question>> findQuestionByCategory(@PathVariable String category){
		return questionservice.findByCategory(category);
	}
	

}
