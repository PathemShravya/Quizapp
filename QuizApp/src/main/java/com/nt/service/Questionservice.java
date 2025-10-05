package com.nt.service;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nt.model.Question;
import com.nt.repo.QuestionRepo;

import jakarta.transaction.Transactional;

@Service
public class Questionservice {
	@Autowired
	private QuestionRepo repo;
	public void addQuestion(Question que) {
		repo.save(que);
	}
	public Iterable<Question>getAllQuestions(){
		return repo.findAll();
		
	}
	public List<Map<String,Object>> getQuestionsForQuiz(Integer quizId){
	    List<Question> questions = repo.findByQuizId(quizId);
	    List<Map<String,Object>> result = new ArrayList<>();

	    for(Question q : questions) {
	        Map<String,Object> map = new LinkedHashMap<>();
	        map.put("id", q.getId());
	        map.put("questiontext", q.getQuestiontext()); // key must match JSP
	        map.put("optionA", q.getOptionA());
	        map.put("optionB", q.getOptionB());
	        map.put("optionC", q.getOptionC());
	        map.put("optionD", q.getOptionD());
	        map.put("marks", q.getMarks()); // include marks
	        result.add(map);
	    }

	    return result;
	}
	public Question getQuestionById(Integer id) {
	    return repo.findById(id).orElse(null);
	}
	
	
	

}
