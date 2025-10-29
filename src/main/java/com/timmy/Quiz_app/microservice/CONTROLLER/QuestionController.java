package com.timmy.Quiz_app.microservice.CONTROLLER;



import com.timmy.Quiz_app.microservice.MODEL.Question;
import com.timmy.Quiz_app.microservice.REPOSITORIES.QuestionRepositories;
import com.timmy.Quiz_app.microservice.SERVICE.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
//
//@RestController
//public class QuestionController {

//    @Autowired
//    QuestionService questionService;
//
//
//
//    @GetMapping("/question")
//    public List<Question> getQuiz(){
//
//        List<Question> questions = questionService.getAllQuestion();
//        System.out.println(questions);
//        return questions;
//    }

@RestController
@RequestMapping("/questions")
public class QuestionController {
    @Autowired
    private QuestionService questionService;

    @Autowired
    private QuestionRepositories questionRepository;

    @GetMapping
    public List<Question> getAllQuestions() {
        return questionRepository.findAll();
    }


    @PostMapping("/createquestion")
    public Question createQuiz(@RequestBody Question quiz){

        return questionService.createQuiz(quiz);
    }
   @GetMapping("/questions/{category}")
   public List<Question> getQuestionByDiffficulty(@PathVariable String category){
        return questionService.getQuestionByDifficulty(category);
   }
    

}
