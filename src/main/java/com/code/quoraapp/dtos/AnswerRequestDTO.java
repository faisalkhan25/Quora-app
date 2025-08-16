package com.code.quoraapp.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.time.LocalDateTime;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AnswerRequestDTO {
    @NotBlank
    @Size(min = 10, max = 1000)
    private String questionId;
    @NotBlank(message = "cannot be blank")
    private String answer;
    @NotBlank(message = "Provide the creation data of the answer")
    private LocalDateTime createdAt;
}
