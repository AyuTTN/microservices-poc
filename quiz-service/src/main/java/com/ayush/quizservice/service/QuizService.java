package com.ayush.quizservice.service;

import com.ayush.quizservice.dao.QuizDao;
import com.ayush.quizservice.feign.QuestionService;
import com.ayush.quizservice.model.QuestionWrapper;
import com.ayush.quizservice.model.Quiz;
import com.ayush.quizservice.model.Response;
import org.aspectj.weaver.patterns.TypePatternQuestions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class QuizService {

    @Autowired
     QuizDao quizDao;

    @Autowired
     QuestionService questionService;


    public ResponseEntity<String> createQuiz(String category, int numQ, String title) {

        List<Integer> questions = questionService.generateRandomQuestions(category, numQ).getBody();

        Quiz quiz = new Quiz();
        quiz.setTitle(title);
        quiz.setQuestionIds(questions);
        quizDao.save(quiz);

        return new ResponseEntity<>("Success", HttpStatus.CREATED);

    }

    public ResponseEntity<List<QuestionWrapper>> getQuizQuestions(Integer id) {
        Quiz quiz = quizDao.findById(id).get();
        List<Integer> questionsFromDB = quiz.getQuestionIds();
        return questionService.getQuestionsByIds(questionsFromDB);

    }

    public ResponseEntity<Integer> calculateResult( List<Response> responses) {
        return questionService.getScoredQuestions(responses);
    }
}
