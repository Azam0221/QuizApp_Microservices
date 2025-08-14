package com.example.quizapp.quizservice.service;


import com.example.quizapp.quizservice.dao.QuizDao;
import com.example.quizapp.quizservice.feign.QuizInterface;
import com.example.quizapp.quizservice.model.QuestionWrapper;
import com.example.quizapp.quizservice.model.Quiz;
import com.example.quizapp.quizservice.model.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class QuizService {

    @Autowired
    QuizDao quizDao;

    @Autowired
    private QuizInterface quizInterface;

    public ResponseEntity<String> createQuiz(String category, int numQ, String title){

         List<Integer> questions = quizInterface.getQuestionsForQuiz(category,numQ).getBody();// call the generate url - RestTemplate http://localhost:8080/question/generate

        Quiz quiz = new Quiz();
        quiz.setQuestion_title(title);
        quiz.setQuestions(questions);
        quizDao.save(quiz);
        return  new ResponseEntity<String>("Success",HttpStatus.OK);
    }

    public ResponseEntity<List<QuestionWrapper>> getQuizQuestions(int id) {
         Quiz quiz =  quizDao.findById(id).get();
         List<Integer> questionIds = quiz.getQuestions();

        ResponseEntity<List<QuestionWrapper>> questionForUser = quizInterface.getQuestionsFromId(questionIds);

       return  questionForUser;
    }

    public ResponseEntity<Integer> calculateResult( int id, List<Response> responses) {


        ResponseEntity<Integer> correct = quizInterface.getScore(responses);
        System.out.println(correct.getBody());

        return  correct;
    }
}
