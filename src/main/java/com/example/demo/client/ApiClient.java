package com.example.demo.client;

import com.example.demo.dto.Notificacion;
import com.example.demo.dto.Pet;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Component
@RequiredArgsConstructor
@Slf4j
public class ApiClient {
    private final RestClient restClient;
    //private final String url = "https://petstore.swagger.i/v2/";

    @Value("${petstore.url}")
    private String url;
    public Object getPetById(Integer petId) {

        log.info("Consultando PetStore. petId={}", petId);
        Object response;
        for (int i = 1; i<= 3; i++){

        try{
                            response = restClient.get()
                    .uri(url + "pet/{id}", petId)
                        //.header(HttpHeaders.CONTENT_TYPE, "application/json")
                        .header(HttpHeaders.ACCEPT, "application/json")
                    .retrieve()
                    .body(Object.class);

            log.info("PetStore respondió correctamente.");
            return response;
        }catch (RestClientException e){
            log.info("PetStore no respondió correctamente.");
            log.warn("Iteracion {} ",i);
            response = null;
            if(i == 3){

                Notificacion notificacion = new Notificacion();
                notificacion.setCodigoError(500);
                notificacion.setDescripcion(e.getMessage());
                notificacion.setTiempo(LocalDateTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss")));
                return notificacion;
            }
        }
        }
        return null;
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
            log.error(String.valueOf(e.getCause()));
            log.error(e.getMessage());
            log.info("Error al crear registro nombre={}", request.getName());
            return false;
        }
    }

}
