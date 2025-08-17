package com.code.quoraapp.repositories;


import com.code.quoraapp.models.Question;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.LocalDate;

@Repository
public interface QuestionRepository extends ReactiveMongoRepository<Question, String> {

    Flux<Question> findAllByIdIsNotNull(Pageable pageable);
    Flux<Question> findAllByIdIsNotNull(LocalDate cursor, Pageable pageable);


}
