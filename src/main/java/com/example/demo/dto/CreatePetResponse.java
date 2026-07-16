package com.example.demo.dto;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
public class CreatePetResponse {
    private UUID transactionId;
    private LocalDateTime dateCreated;
    private boolean estatus;
    private String name;
}
