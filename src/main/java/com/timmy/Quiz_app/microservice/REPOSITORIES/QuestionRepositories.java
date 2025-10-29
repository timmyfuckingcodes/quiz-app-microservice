package com.timmy.Quiz_app.microservice.REPOSITORIES;


import com.timmy.Quiz_app.microservice.MODEL.Question;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface QuestionRepositories extends JpaRepository<Question, Integer> {
    List<Question> findByDifficulty(String category);

    @Query(value = "SELECT * FROM question q WHERE q.difficulty =:difficulty ORDER BY RANDOM() LIMIT :numQ",nativeQuery = true)
    List<Question> findRandomQuestionByDifficulty(String difficulty, int numQ);
}
