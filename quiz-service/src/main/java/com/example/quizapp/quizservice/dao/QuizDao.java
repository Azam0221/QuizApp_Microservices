package com.example.quizapp.quizservice.dao;


import com.example.quizapp.quizservice.model.Quiz;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface QuizDao extends JpaRepository<Quiz,Integer> {
}
