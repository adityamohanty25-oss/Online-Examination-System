package com.example.exam.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class ExamResult {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false) private String username;
    @Column(nullable = false) private int score;
    @Column(nullable = false) private int totalQuestions;
    @Column(nullable = false) private LocalDateTime submittedAt;

    public ExamResult() {}
    public ExamResult(String username, int score, int totalQuestions) {
        this.username=username; this.score=score; this.totalQuestions=totalQuestions;
        this.submittedAt=LocalDateTime.now();
    }
    public Long getId(){return id;}
    public String getUsername(){return username;}
    public int getScore(){return score;}
    public int getTotalQuestions(){return totalQuestions;}
    public LocalDateTime getSubmittedAt(){return submittedAt;}
    public double getPercentage(){return totalQuestions == 0 ? 0 : score * 100.0 / totalQuestions;}
}
