package com.example.quizapp.questionservice.dao;


import com.example.quizapp.questionservice.model.Question;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface QuestionDao extends JpaRepository<Question,Long> {

    List<Question> findQuestionByCategory(String category);

    @Query(value = "SELECT q.id FROM Question q where q.category= :category ORDER BY RAND() LIMIT :numQ",nativeQuery = true)
    List<Integer> findRandomQuestionByCategory(String category, int numQ);

}
