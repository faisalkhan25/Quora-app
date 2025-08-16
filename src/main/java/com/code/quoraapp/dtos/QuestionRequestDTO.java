package com.code.quoraapp.dtos;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class QuestionRequestDTO {

    @NotBlank(message = "Title is required")
    private String title;

    @Size(min = 5, max = 1000, message = "Content must be at least 5 characters long")
    private String content;
}
