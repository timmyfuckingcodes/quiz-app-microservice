package com.timmy.Quiz_app.microservice.CONTROLLER;

import com.timmy.Quiz_app.microservice.MODEL.Question;
import com.timmy.Quiz_app.microservice.MODEL.QuizWrapper;
import com.timmy.Quiz_app.microservice.MODEL.Response;
import com.timmy.Quiz_app.microservice.SERVICE.QuizService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/quiz")
public class QuizController {
    @Autowired
    QuizService quizService;

    @PostMapping("/create")
    public ResponseEntity<String> createQuiz(@RequestParam String difficulty, @RequestParam int number, @RequestParam String title) {
        quizService.createQuiz(difficulty, number, title);
        return new ResponseEntity<>("success", HttpStatus.OK);
    }


    @GetMapping("/get/{id}")
    public ResponseEntity<List<QuizWrapper>> getQuiz(@PathVariable Integer id) {
        return quizService.getQuiz(id);

    }

    @PostMapping("/submit/{id}")
    public ResponseEntity<Integer> submitQuiz(@PathVariable Integer id, @RequestBody List<Response> response){
    return quizService.submitQuiz(id,response);
    }
}
