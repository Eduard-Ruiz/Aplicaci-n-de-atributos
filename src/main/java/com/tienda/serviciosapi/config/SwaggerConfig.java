/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author RuizX
 */
package com.tienda.serviciosapi.config;


import java.lang.ProcessHandle.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI tiendaApiOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("API Tienda Online")
                        .description("Documentación interactiva de la API Tienda")
                        .version("1.0.0"));
    }
}
