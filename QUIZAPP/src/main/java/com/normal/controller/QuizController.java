package com.normal.controller; // Adjust to match your project's controller package

import com.normal.entity.Question;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class QuizController {

    @GetMapping("/questions")
    public List<Question> getQuizQuestions() {
        return Arrays.asList(
            new Question(
                "What is the highest per capita income major city of India",
                Arrays.asList("Mumbai", "Bengaluru", "Chennai", "Hyderabad"),
                1
            ),
            new Question(
                "Which of these is commonly cited among lower per-capita income major urban centres in India?",
                Arrays.asList("Patna", "Delhi", "Pune", "Ahmedabad"),
                0
            ),
            new Question(
                "What is the largest city in India by area?",
                Arrays.asList("Mumbai", "Delhi", "Bangalore", "Visakhapatnam"),
                3
            ),
            new Question(
                "What is the most populous city/urban agglomeration in India?",
                Arrays.asList("Delhi", "Mumbai", "Kolkata", "Bengaluru"),
                0
            ),
            new Question(
                "Which Indian city is famously known as the electronics manufacturing hub / Silicon Valley of India?",
                Arrays.asList("Noida", "Chennai", "Bengaluru", "Hyderabad"),
                2
            )
        );
    }
}
