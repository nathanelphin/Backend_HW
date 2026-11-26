package edu.kh.istad.b02m2restapi.dto;

import edu.kh.istad.b02m2restapi.model.User;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;



public record UserResponseDTO (



    UUID id,
    String name,
    String username
    )  {}