package com.timmy.Quiz_app.microservice.SERVICE;


import com.timmy.Quiz_app.microservice.MODEL.Question;
import com.timmy.Quiz_app.microservice.REPOSITORIES.QuestionRepositories;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

import static org.springframework.http.HttpStatus.OK;

@Service
public class QuestionService {


    @Autowired
    QuestionRepositories questionRepositories;





    public List<Question> getAllQuestion() {

        return questionRepositories.findAll();
    }

    public Question createQuiz(Question quiz) {
      questionRepositories.save(quiz);
      return quiz;
    }

    public List<Question> getQuestionByDifficulty(String category) {
        return questionRepositories.findByDifficulty(category);
    }


}
