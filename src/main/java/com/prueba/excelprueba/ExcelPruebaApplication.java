package com.prueba.excelprueba;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.http.MediaType;
import org.springframework.http.converter.json.MappingJackson2HttpMessageConverter;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;

@SpringBootApplication
public class ExcelPruebaApplication {

    public static void main(String[] args) {
        SpringApplication.run(ExcelPruebaApplication.class, args);
    }

    @Bean
    public RestTemplate restTemplate() {
        RestTemplate restTemplate = new RestTemplate();

        // 1. Crear un convertidor de mensajes JSON
        MappingJackson2HttpMessageConverter converter = new MappingJackson2HttpMessageConverter();

        // 2. Configurar el convertidor para que acepte 'text/html' y 'text/plain' además de 'application/json'
        List<MediaType> supportedMediaTypes = new ArrayList<>(converter.getSupportedMediaTypes());
        supportedMediaTypes.add(MediaType.TEXT_HTML);
        supportedMediaTypes.add(MediaType.TEXT_PLAIN); // Por si acaso, a veces responden con text/plain
        converter.setSupportedMediaTypes(supportedMediaTypes);

        // 3. Añadir el convertidor configurado a la lista de convertidores del RestTemplate
        restTemplate.getMessageConverters().add(0, converter); // Añadirlo al principio es una buena práctica

        return restTemplate;
    }

}
