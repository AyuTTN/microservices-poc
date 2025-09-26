package com.ayush.quizservice.feign;

import com.ayush.quizservice.model.QuestionWrapper;
import com.ayush.quizservice.model.Response;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@FeignClient("QUESTION-SERVICE")
public interface QuestionService {
    @GetMapping("question/generate")
    ResponseEntity<List<Integer>> generateRandomQuestions(@RequestParam String category, @RequestParam Integer numQ);

    @PostMapping("question/getQuestions")
    ResponseEntity<List<QuestionWrapper>> getQuestionsByIds(@RequestBody List<Integer> questionIds);

    @PostMapping("question/getScore")
    ResponseEntity<Integer> getScoredQuestions(@RequestBody List<Response> responses);

}
