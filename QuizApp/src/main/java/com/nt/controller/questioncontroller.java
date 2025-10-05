package com.nt.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.ui.Model;
import com.nt.model.Question;
import com.nt.model.QuizResult;
import com.nt.model.QuizSubmission;
import com.nt.service.Questionservice;
@Controller
@RequestMapping("/questions")
public class questioncontroller {
	@Autowired
	private Questionservice service;
	@GetMapping("/add")
	public String showAddForm(Model model) {
		 model.addAttribute("question",new Question());
		return "questionform";
	}
	@PostMapping("/add")
	public String saveQuestion(@ModelAttribute("question") Question question) {
		service.addQuestion(question);
		return "redirect:/questions/add";
	}
	
    @GetMapping("/{quizId}/que")
	public String getQuestions(@PathVariable Integer quizId,Model model){
    	model.addAttribute("questions",service.getQuestionsForQuiz(quizId));
		return "displayquiz";
		
	}
    @PostMapping("/submitQuiz")
    @ResponseBody
    public QuizResult submitQuiz(@RequestBody QuizSubmission submission) {
        int score = 0;
        int total = submission.getAnswers().size();

        for (QuizSubmission.Answer ans : submission.getAnswers()) {
            Question q = (Question) service.getQuestionsForQuiz(ans.getQuestionId());
            if (q != null && q.getCorrectAnswer().equalsIgnoreCase(ans.getSelectedOption())) {
                score += q.getMarks() != null ? q.getMarks() : 1; // default 1 mark if null
            }
        }

        return new QuizResult(score, total);
    }
    
    
    
    
    
}
