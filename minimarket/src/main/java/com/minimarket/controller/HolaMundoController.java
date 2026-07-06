package com.minimarket.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Tag(name = "Publico", description = "Endpoints publicos de prueba")
public class HolaMundoController {

    @GetMapping("/public/hola")
    @Operation(summary = "Saludo publico", description = "Endpoint publico para verificar que la aplicacion responde.")
    public String holaMundo() {
        return "¡Hola Mundo!";
    }
}
