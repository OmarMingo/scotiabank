package com.example.demo.client;

import com.example.demo.dto.Pet;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
@RequiredArgsConstructor
@Slf4j
public class ApiClient {
    private final RestClient restClient;
    private final String url = "https://petstore.swagger.io/#/";

    public Object getPetById(Integer petId) {

        log.info("Consultando PetStore. petId={}", petId);
        Object response;
        try{
                response = restClient.get()
                    .uri(url + "/pet/{id}", petId)
                    .retrieve()
                    .body(Object.class);

            log.info("PetStore respondió correctamente.");
        }catch (Exception e){
            log.info("PetStore no respondió correctamente.");
            response = null;
        }


        return response;
    }

    public Boolean addPet(Pet request) {

        log.info("Creando mascota. nombre={}", request.getName());

        try{
            restClient.post()
                    .uri(url + "/pet")
                    .body(request)
                    .retrieve()
                    .toBodilessEntity();
            log.info("Registro creado nombre={}", request.getName());
            return true;
        }catch (Exception e){
            log.error(e.getCause().toString());
            log.error(e.getMessage());
            log.info("Error al crear registro nombre={}", request.getName());
            return false;
        }
    }

}
