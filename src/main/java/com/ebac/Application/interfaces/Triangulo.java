package com.ebac.Application.interfaces;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
@Qualifier("Triangulo")
public class Triangulo implements Figura{
    @Override
    public void nombreFigura() {
        System.out.println("Soy un triangulo Triangulo");
    }
}
