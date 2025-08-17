package com.code.quoraapp.services;


import com.code.quoraapp.dtos.LikeRequestDTO;
import com.code.quoraapp.dtos.LikeResponseDTO;
import reactor.core.publisher.Mono;

public interface ILikeService {

    Mono<LikeResponseDTO> createLike(LikeRequestDTO likeRequestDTO);

    Mono<LikeResponseDTO> countLikesByTargetIdAndTargetType(String targetId, String targetType);

    Mono<LikeResponseDTO> countDisLikesByTargetIdAndTargetType(String targetId, String targetType);

    Mono<LikeResponseDTO> toggleLike(String targetId, String targetType, boolean isLike);


}
