package com.nt.model;

public class QuizResult {
	private int score;
    private int total;

    public QuizResult(int score, int total) {
        this.score = score;
        this.total = total;
    }

    public int getScore() { return score; }
    public void setScore(int score) { this.score = score; }

    public int getTotal() { return total; }
    public void setTotal(int total) { this.total = total; }

}
