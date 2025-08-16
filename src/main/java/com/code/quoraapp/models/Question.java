package com.code.quoraapp.models;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import java.time.LocalDate;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Document(collection = "questions")
public class Question {

    @Id
    private String id;

    @NotBlank(message = "Title is required")
    @Size(min = 5, max = 100, message = "Title must be at least 5 characters long")
    private String title;

    @NotBlank(message = "Content is required")
    @Size(min = 5, max = 1000, message = "Content must be at least 5 characters long")
    private String content;

    @CreatedDate
    @Field("created_date")
    private LocalDate createdDate;

    @LastModifiedDate
    @Field("updated_date")
    private LocalDate updatedDate;

    private Long views;
}
