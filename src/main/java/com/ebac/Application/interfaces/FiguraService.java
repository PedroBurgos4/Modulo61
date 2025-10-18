package com.ebac.Application.interfaces;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class FiguraService {
    @Autowired
            @Qualifier("Cuadrado")
    Figura figura1;
    @Autowired
            @Qualifier("Triangulo")
    Figura figura2;

    public void imprimirNombre1(){
        figura1.nombreFigura();
    }
    public void imprimirNombre2(){
        figura2.nombreFigura();
    }

}
