package com.nt.model;

import java.util.List;

public class QuizSubmission {
	private List<Answer> answers;

    public static class Answer {
        private Integer questionId;
        private String selectedOption; 

        public Integer getQuestionId() { return questionId; }
        public void setQuestionId(Integer questionId) { this.questionId = questionId; }

        public String getSelectedOption() { return selectedOption; }
        public void setSelectedOption(String selectedOption) { this.selectedOption = selectedOption; }
    }

    public List<Answer> getAnswers() { return answers; }
    public void setAnswers(List<Answer> answers) { this.answers = answers; }
	 

}
