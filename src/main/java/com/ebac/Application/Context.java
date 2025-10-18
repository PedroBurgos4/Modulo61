package com.ebac.Application;


import com.ebac.Application.interfaces.FiguraService;
import com.ebac.Application.service.Service;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Context {
    public static void main(String[] args) {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext();
        context.scan("com.ebac.Application");
        context.refresh();
        Service service = context.getBean(Service.class);
        System.out.println("HashCode del elemento service "+service.hashCode());
        System.out.println(service.getById(15));
        System.out.println("----------------------");
        Service service2 = context.getBean(Service.class);
        System.out.println("HashCode del elemento service2 "+service2.hashCode());
        System.out.println(service2.getById(15));
        FiguraService figuraService = context.getBean(FiguraService.class);
        figuraService.imprimirNombre1();
        figuraService.imprimirNombre2();
    }
}
