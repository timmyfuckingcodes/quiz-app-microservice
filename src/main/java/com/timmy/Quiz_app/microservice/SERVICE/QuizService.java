package com.timmy.Quiz_app.microservice.SERVICE;

import com.timmy.Quiz_app.microservice.MODEL.Question;
import com.timmy.Quiz_app.microservice.MODEL.Quiz;
import com.timmy.Quiz_app.microservice.MODEL.QuizWrapper;
import com.timmy.Quiz_app.microservice.MODEL.Response;
import com.timmy.Quiz_app.microservice.REPOSITORIES.QuestionRepositories;
import com.timmy.Quiz_app.microservice.REPOSITORIES.QuizRepositories;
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
    QuizRepositories quizRepositories;


    @Autowired
    QuestionRepositories questionRepositories;


    public void createQuiz(String category,int num,String title){

        List<Question> questions = questionRepositories.findRandomQuestionByDifficulty(category, num);
        Quiz quiz = new Quiz();
        quiz.setTitle(title);
        quiz.setQuestion(questions);
        quizRepositories.save(quiz);
    }

    public ResponseEntity<List<QuizWrapper>> getQuiz(Integer id) {
        Optional<Quiz> quiz = quizRepositories.findById(id);
        List<Question> questionsFromDb = quiz.get().getQuestion();
        List<QuizWrapper> questionForUser = new ArrayList<>();
        for(Question q: questionsFromDb){
            questionForUser.add(
                    new QuizWrapper(q.getId(),q.getQuestionTitle(),q.getOption1(),q.getOption2(),q.getOption3(),q.getOption4())
            );
        }
      return new ResponseEntity<>(questionForUser, HttpStatus.OK);

    }

    public ResponseEntity<Integer> submitQuiz(Integer id, List<Response> response) {
        Quiz quiz = quizRepositories.findById(id).get();
        List<Question> questions = quiz.getQuestion();
        int right = 0;
        int i = 0;
        for (Response r : response){
            if(r.getResponse().equals(questions.get(i).getRightanswer()));
            right ++;

            i++;
        }
            return new ResponseEntity<>(right,HttpStatus.OK);
    }
}

8
