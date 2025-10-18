package com.ebac.modulo61.Model;

public class ClaseServicioSet {
    private Model model;
    public void conexionDB(){
        String respoce=model.conexionDB();
        System.out.println("Por set "+respoce);
    }
    public void setModel(Model model){
        this.model=model;
    }
}
