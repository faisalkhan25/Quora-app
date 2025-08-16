package com.code.quoraapp.controllers;


import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/answer")
public class AnswerController {


    @PostMapping()
    public void createAnswer(@RequestParam() String questionId) {

    }

    @GetMapping
    public void getAllAnswers(@RequestParam() String questionId) {

    }

    @DeleteMapping
    public void deleteQuestion(@RequestParam() String answerId) {

    }
}
