package com.code.quoraapp.mapper;

import com.code.quoraapp.dtos.QuestionResponseDTO;
import com.code.quoraapp.models.Question;

public class QuestionMapper {

    public static QuestionResponseDTO toQuestionResponseDTO(Question question) {
        return QuestionResponseDTO.builder()
                .id(question.getId())
                .title(question.getTitle())
                .description(question.getContent())
                .views(question.getViews())
                .build();
    }
}
