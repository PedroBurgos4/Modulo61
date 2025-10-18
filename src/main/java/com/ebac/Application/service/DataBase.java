package com.ebac.Application.service;

import org.springframework.beans.factory.annotation.Value;

public class DataBase {
    @Value("${db.dev.url}")
    String dbURL;
    @Value("root")
    String usuario;
    @Value("${VARIABLE_DE_AMBIENTE}")
    String variableAmbiente;
    public String getById(int id){
        System.out.println("URL de la base de datos: "+dbURL);
        System.out.println("Usuario de la base de datos: "+usuario);
        System.out.println("Variable de ambiente: "+variableAmbiente);
        return "Elemento con id:  " + id+" encontrado";
    }
}
