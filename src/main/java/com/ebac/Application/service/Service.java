package com.ebac.Application.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Service {
    @Autowired
    DataBase dataBase;
    public String getById(int id){
        if(id<10){
            return "El id no puede ser menor a 10";
        }
        return dataBase.getById(id);
    }
}
