package com.code.quoraapp.dtos;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LikeResponseDTO {

    private String id;
    private String targetId;
    private String targetType;
    private boolean isLiked;
    private LocalDateTime createdAt;
}
