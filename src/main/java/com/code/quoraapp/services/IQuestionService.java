package com.code.quoraapp.services;

import com.code.quoraapp.dtos.QuestionRequestDTO;
import com.code.quoraapp.dtos.QuestionResponseDTO;
import com.code.quoraapp.models.Question;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface IQuestionService {

    Mono<QuestionResponseDTO> createQuestion(QuestionRequestDTO question);

    Flux<QuestionResponseDTO> getAllQuestions(String cursor, int size);

    Mono<QuestionResponseDTO> getQuestionById(String id);
}
