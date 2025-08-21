package com.code.quoraapp.services;

import com.code.quoraapp.dtos.QuestionRequestDTO;
import com.code.quoraapp.dtos.QuestionResponseDTO;
import com.code.quoraapp.exceptions.InvalidIdException;
import com.code.quoraapp.mapper.QuestionMapper;
import com.code.quoraapp.models.Question;
import com.code.quoraapp.repositories.QuestionRepository;
import com.code.quoraapp.utils.CursorUtils;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;


import java.time.LocalDate;

@Service
public class QuestionService implements IQuestionService{

    private final QuestionRepository questionRepository;

    public QuestionService(QuestionRepository questionRepository) {
        this.questionRepository = questionRepository;
    }

    public Mono<QuestionResponseDTO> createQuestion(QuestionRequestDTO questionRequestDTO) {
        Question question = Question.builder()
                .title(questionRequestDTO.getTitle())
                .content(questionRequestDTO.getContent())
                .createdDate(LocalDate.now())
                .updatedDate(LocalDate.now())
                .build();

        Mono<Question> dbQuestion = questionRepository.save(question);

        return dbQuestion.map(QuestionMapper::toQuestionResponseDTO)
                .doOnSuccess(response -> System.out.println("request is done at service layer"))
                .doOnError(error -> System.out.println("error is done at service layer"));


    }

    @Override
    public Flux<QuestionResponseDTO> getAllQuestions(String cursor, int size) {
        PageRequest pageable = PageRequest.of(0,
                                    size,
                                    Sort.by(Sort.Order.asc("created_date")));


        if(!CursorUtils.isValidCursor(cursor)) {
            return questionRepository.findAllByIdIsNotNull(pageable)
                    .map(QuestionMapper::toQuestionResponseDTO)
                    .doOnComplete(() -> System.out.println("returned the records in case of invalid cursor"))
                    .doOnError(error -> System.out.println("error is done at service layer"));
        }
        else {
            return questionRepository.findAllByIdIsNotNull(CursorUtils.parseCursor(cursor), pageable)
                    .map(QuestionMapper::toQuestionResponseDTO)
                    .doOnComplete(() -> System.out.println("returned the records in case of valid cursor"))
                    .doOnError(error -> System.out.println("returned the records"));
        }

    }

    @Override
    public Mono<QuestionResponseDTO> getQuestionById(String id) {
        
        return questionRepository.findById(id)
                .switchIfEmpty(Mono.error(new InvalidIdException("This Id is not Valid or does not exist")))
                .map(QuestionMapper::toQuestionResponseDTO)
                .doOnSuccess(success -> System.out.println("success is done at service layer"))
                .doOnError(InvalidIdException.class, Throwable::printStackTrace);
    }
}
