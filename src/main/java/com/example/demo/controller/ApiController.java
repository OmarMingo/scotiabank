package com.example.demo.controller;

import com.example.demo.dto.CreatePetResponse;
import com.example.demo.dto.Pet;
import com.example.demo.service.ApiService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class ApiController{

    @Autowired
    ApiService service;

    @Operation(summary = "Obtener mascorta por id")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Mascota encontrada"),
            @ApiResponse(responseCode = "400", description = "Petición inválida"),
            @ApiResponse(responseCode = "404", description = "Mascota no encontrada")
    })
    @GetMapping(value = "/pet/{petId}")
    public ResponseEntity<Object> getPet(@PathVariable Integer petId) {
        return service.getPet(petId);
    }

    @Operation(summary = "Crear mascota")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Mascota creada"),
            @ApiResponse(responseCode = "400", description = "Petición inválida"),
            @ApiResponse(responseCode = "404", description = "No encontrada")
    })
    @PostMapping(value = "/pet")
    public CreatePetResponse createPet(@RequestBody Pet request){
        return service.createPet(request);
    }
}