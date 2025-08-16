package com.code.quoraapp.controllers;


import com.code.quoraapp.dtos.QuestionRequestDTO;
import com.code.quoraapp.dtos.QuestionResponseDTO;
import com.code.quoraapp.services.QuestionService;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/questions")
public class QuestionController {

    private final QuestionService questionService;
    public QuestionController(final QuestionService questionService) {
        this.questionService = questionService;
    }

    @PostMapping()
    public Mono<QuestionResponseDTO> createQuestion(@RequestBody QuestionRequestDTO question) {
        return questionService.createQuestion(question);
    }

    public Flux<QuestionResponseDTO> getAllQuestions(
            @RequestParam(required = false) String cursor,
            @RequestParam(defaultValue = "10") int size) {

            return questionService.getAllQuestions(cursor, size);
    }
}
