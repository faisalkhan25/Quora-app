package com.code.quoraapp.models;

import lombok.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Document(collection = "Likes")
public class Like {

    @Id
    private String id;

    private TargetType targetType;

    private String targetId;

    private boolean isLiked;

    @CreatedDate
    @Field("created_at")
    private LocalDateTime createdAt;
}
