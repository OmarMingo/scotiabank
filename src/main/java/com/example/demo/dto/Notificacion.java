package com.example.demo.dto;

import lombok.Data;

@Data
public class Notificacion {
    private Integer codigoError; //200 - 500
    private String descripcion; // "" - "Error"
    private String tiempo; 

    private Pet pet; //Pet - ""
}
