package com.example.demo.service;

import com.example.demo.client.ApiClient;
import com.example.demo.dto.CreatePetResponse;
import com.example.demo.dto.Pet;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Log4j2
@Service
public class ApiService{

    @Autowired
    ApiClient apiClient;

    public Object getPet(Integer petId) {
        Pet response = new Pet();
        log.info("Iniciando busqueda");
        Object responseClient = apiClient.getPetById(petId);
        JsonObject json = new JsonObject();

            if (responseClient instanceof String) {
                json = JsonParser.parseString((String) responseClient).getAsJsonObject();
            } else {
                json = new Gson().toJsonTree(responseClient).getAsJsonObject();
            }
        if(responseClient != null && json.has("nombre")){
            response.setId(petId);
            response.setStatus(json.get("status").getAsString());
            response.setName(json.get("name").getAsString());

            log.info("Registro encontrado");
            return response;
        }else{
            log.error("Sin información petId={}", petId);
            log.info("No se encontró información");
            return responseClient;
        }

    }

    public CreatePetResponse createPet(Pet request) {
        CreatePetResponse response = new CreatePetResponse();
        log.info("Creando registro");
        if(apiClient.addPet(request)){
            response.setTransactionId(UUID.randomUUID());
            response.setDateCreated(LocalDateTime.now());
            response.setEstatus(true);
            response.setName(request.getName());
            log.info("Registro creado");
        }else{
            log.error("Error durante el proceso");
            log.info("Error al generar registro");
        }

        return response;
    }
}