package com.ebac.modulo61.Model;

public class ClaseServicioConstructor {
    private Model model;
    public ClaseServicioConstructor(Model model){
        this.model=model;
    }
    public void conexionDB(){
        String respoce=model.conexionDB();
        System.out.println("Por constructor "+respoce);
    }
}
