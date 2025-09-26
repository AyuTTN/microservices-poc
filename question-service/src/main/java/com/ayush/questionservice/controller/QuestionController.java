package com.ayush.questionservice.controller;



import com.ayush.questionservice.model.Question;
import com.ayush.questionservice.model.QuestionWrapper;
import com.ayush.questionservice.model.Response;
import com.ayush.questionservice.service.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/question")
public class QuestionController {

    @Autowired
    QuestionService questionService;

    @GetMapping("/allQuestions")
    public ResponseEntity<List<Question>> getAllQuestions(){
        return questionService.getAllQuestions();
    }

    @GetMapping("/category/{category}")
    public ResponseEntity<List<Question>> getQuestionsByCategory(@PathVariable String category){
        return questionService.getQuestionsByCategory(category);
    }

    @PostMapping("/add")
    public ResponseEntity<String> addQuestion(@RequestBody Question question){
        return  questionService.addQuestion(question);
    }

    //generaet random questions

    @GetMapping("/generate")
    public ResponseEntity<List<Integer>> generateRandomQuestions(@RequestParam String category,
                                                                 @RequestParam Integer numQ){
    return questionService.getQuestionsForQuiz(category,numQ);
    }


    //get questions by question id

    @PostMapping("getQuestions")
    public ResponseEntity<List<QuestionWrapper>> getQuestionsByIds(@RequestBody List<Integer> questionIds){
        return questionService.getQuestionsByIds(questionIds);
    }
    // get Scrored questions
    @PostMapping("getScore")
    public ResponseEntity<Integer> getScoredQuestions(@RequestBody List<Response> responses){
        return questionService.getScore(responses);
    }

}
