package com.security.practica_seguridad;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;


@RestController
@RequestMapping("/practica")
public class ControllerPractica {

    @GetMapping("/saludo/{nom}")
    public String mandarSaludo (@PathVariable String nom) {
        return "hola "+ nom;
    }
    
    
}
