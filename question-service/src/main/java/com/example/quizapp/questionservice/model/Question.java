package com.example.quizapp.questionservice.model;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
@Data
@Entity
public class Question {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String difficulty_level;
    private String category;
    private String language;
    private String question_title;
    private String option1;
    private String option2;
    private String option3;
    private String option4;
    private String answer;

 }
