package com.code.quoraapp.events;

import com.code.quoraapp.models.TargetType;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ViewCountEvent{

    private String targetId;
    private TargetType targetType;
    private LocalDateTime timestamp;
}
