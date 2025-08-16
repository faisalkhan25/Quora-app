package com.code.quoraapp.dtos;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AnswerResponseDTO {
    private String id;
    private String content;
    private String questionId;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
