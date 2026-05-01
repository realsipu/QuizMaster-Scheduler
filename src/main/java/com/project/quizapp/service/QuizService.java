package com.project.quizapp.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.project.quizapp.dao.QuestionDao;
import com.project.quizapp.dao.QuizDao;
import com.project.quizapp.entity.Question;
import com.project.quizapp.entity.QuestionWrapper;
import com.project.quizapp.entity.Quiz;
import com.project.quizapp.entity.Response;

@Service
public class QuizService {
	
	@Autowired
	QuizDao quizDao;
	@Autowired
	QuestionDao questionDao;
	
	public ResponseEntity<String> createQuiz(String category, int noOfQue, String title) {

		List<Question> questions=questionDao.findRandomQuestionsByCategory(category,noOfQue);
		
		Quiz q=new Quiz();
		q.setTitle(title);
		q.setQuestion(questions);
		
		quizDao.save(q);
		
		return new ResponseEntity<String>("Successfully Created",HttpStatus.CREATED);
	}

	public ResponseEntity<List<QuestionWrapper>> getQuizQuestion(Integer id) {
		
		Optional<Quiz> quiz=quizDao.findById(id);
		List<Question> questionFromDB=quiz.get().getQuestion();
		List<QuestionWrapper> questionForUser=new ArrayList<>();
		for(Question q : questionFromDB) {
			QuestionWrapper qw=new QuestionWrapper(q.getId(), q.getQuestionTitle(), q.getOption1(), q.getOption2(), q.getOption3(), q.getOption4());
			questionForUser.add(qw);
		}
		
		return new ResponseEntity<List<QuestionWrapper>>(questionForUser,HttpStatus.OK);
	}

	public ResponseEntity<Integer> calculateResult(Integer id, List<Response> responses) {
		Quiz quiz=quizDao.findById(id).get();
		List<Question> questions=quiz.getQuestion();
		int right=0;
		int i=0;
		for(Response response : responses) {
			if(response.getResponse().equals(questions.get(i).getRightAnswer())) {
				right++;
			}
			
			i++;
		}
		return new ResponseEntity<Integer>(right,HttpStatus.OK);
	}

}
