package com.code.quoraapp.dtos;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class LikeRequestDTO {

    @NotBlank
    private String targetId;
    @NotBlank
    private String TargetType;
    @NotBlank
    private String isLiked;
}
