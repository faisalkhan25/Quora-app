package com.code.quoraapp.services;


import com.code.quoraapp.dtos.AnswerRequestDTO;
import com.code.quoraapp.dtos.AnswerResponseDTO;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface IAnswerService {
    Mono<AnswerResponseDTO> createAnswer(AnswerRequestDTO answerRequestDTO);
    Flux<AnswerResponseDTO> getAllAnswers(String questionId);
    Mono<AnswerResponseDTO> getAnswerById(String answerId);
}
