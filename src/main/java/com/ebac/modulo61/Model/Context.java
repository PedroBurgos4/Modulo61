package com.ebac.modulo61.Model;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Context {
    public static void main(String[] args) {
        ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");
        ClaseServicioSet model = (ClaseServicioSet) context.getBean("claseServicioSetBean");
        ClaseServicioConstructor servicioConstructor=(ClaseServicioConstructor) context.getBean("claseServicioConstructorBean");
        ClaseServicioAnotacion servicioAnotacion=(ClaseServicioAnotacion) context.getBean("claseServicioAnotacionBean");
        servicioAnotacion.conexionDB();
        servicioConstructor.conexionDB();
        model.conexionDB();
    }
}
