package com.example.quizapp.questionservice.service;


import com.example.quizapp.questionservice.dao.QuestionDao;
import com.example.quizapp.questionservice.model.Question;
import com.example.quizapp.questionservice.model.QuestionWrapper;
import com.example.quizapp.questionservice.model.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class QuestionService {

    @Autowired
    QuestionDao questionDao;

    public ResponseEntity<List<Question>> getAllQuestion(){
        try {
            return  new ResponseEntity<>(questionDao.findAll(), HttpStatus.OK);
        }
        catch (Exception e){
            e.printStackTrace();
        } return  new ResponseEntity<>( new ArrayList<Question>(), HttpStatus.BAD_REQUEST);

    }

    public ResponseEntity<List<Question>> getQuestionByCategory(String category){
        try {
            return  new ResponseEntity<>(questionDao.findQuestionByCategory(category),HttpStatus.OK);
        }
        catch (Exception e){
            e.printStackTrace();
        }
        return  new ResponseEntity<>( new ArrayList<Question>(), HttpStatus.BAD_REQUEST);


    }

    public ResponseEntity<String> addQuestion(Question question){
        questionDao.save(question);
        return  new ResponseEntity<>("Success",HttpStatus.CREATED);
    }

    public ResponseEntity<List<Integer>> getQuestionsForQuiz(String category, int numQ) {

        List<Integer> questions = questionDao.findRandomQuestionByCategory(category,numQ);

        return  new ResponseEntity<List<Integer>>(questions,HttpStatus.OK);
    }

    public ResponseEntity<List<QuestionWrapper>> getQuestionsFromId(List<Integer> questionIds) {

        List<QuestionWrapper> wrappers = new ArrayList<>();

        List<Question> questions = new ArrayList<>();

        for(Integer id : questionIds){
            questions.add(questionDao.findById(Long.valueOf(id)).get());
        }

        for(Question question : questions){
            wrappers.add(new QuestionWrapper(
                    question.getId(),
                    question.getQuestion_title(),
                    question.getOption1(),
                    question.getOption2(),
                    question.getOption3(),
                    question.getOption4()
                    ));
        }

        return new ResponseEntity<>(wrappers,HttpStatus.OK);
    }

    public ResponseEntity<Integer> getScore(List<Response> responses) {
        int correct = 0;

        for (Response response : responses) {

            Optional<Question> question = questionDao.findById((long) response.getId());

            if (question.isPresent()) {

                if (question.get().getAnswer().equalsIgnoreCase(response.getResponse())) {
                    correct++;
                }
            }
        }
        System.out.println(correct);
        return new  ResponseEntity<Integer>(correct,HttpStatus.OK);
    }
}
