package com.example.exam.model;

import jakarta.persistence.*;

@Entity
public class Question {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, length = 1000)
    private String text;
    @Column(nullable = false) private String optionA;
    @Column(nullable = false) private String optionB;
    @Column(nullable = false) private String optionC;
    @Column(nullable = false) private String optionD;
    @Column(nullable = false, length = 1) private String correctOption;

    public Question() {}
    public Question(String text, String a, String b, String c, String d, String correct) {
        this.text=text; optionA=a; optionB=b; optionC=c; optionD=d; correctOption=correct;
    }
    public Long getId(){return id;}
    public String getText(){return text;}
    public String getOptionA(){return optionA;}
    public String getOptionB(){return optionB;}
    public String getOptionC(){return optionC;}
    public String getOptionD(){return optionD;}
    public String getCorrectOption(){return correctOption;}
}
