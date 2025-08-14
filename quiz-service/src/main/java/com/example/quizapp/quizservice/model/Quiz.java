package com.example.quizapp.quizservice.model;


import jakarta.persistence.*;
import lombok.Data;

import java.util.List;


@Entity
@Data
public class Quiz {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  int id;
    private String question_title;

    @ElementCollection
    private List<Integer> questions;
}
