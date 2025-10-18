package com.ebac.modulo61.Model;

import org.springframework.beans.factory.annotation.Autowired;

public class ClaseServicioAnotacion {
    @Autowired
    Model model;

    public void conexionDB(){
        String respoce=model.conexionDB();
        System.out.println("Por Autowire "+ respoce);
    }
}
