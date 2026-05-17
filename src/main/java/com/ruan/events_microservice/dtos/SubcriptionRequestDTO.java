package com.ruan.events_microservice.dtos;

public record SubcriptionRequestDTO(
    String participantEmail,
    String userId
) {
}
