package com.code.quoraapp.services;


import com.code.quoraapp.dtos.LikeRequestDTO;
import com.code.quoraapp.dtos.LikeResponseDTO;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface ILikeService {

    Mono<LikeResponseDTO> createLike(LikeRequestDTO likeRequestDTO);
    Flux<LikeResponseDTO> countLikesByTargetIdAndTargetType(String targetId, String targetType);
    Flux<LikeResponseDTO> countDisLikesByTargetIdAndTargetType(String targetId, String targetType);


}
