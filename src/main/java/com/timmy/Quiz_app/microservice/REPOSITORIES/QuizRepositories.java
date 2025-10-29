package com.timmy.Quiz_app.microservice.REPOSITORIES;

import com.timmy.Quiz_app.microservice.MODEL.Quiz;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface QuizRepositories extends JpaRepository<Quiz,Integer> {
}
