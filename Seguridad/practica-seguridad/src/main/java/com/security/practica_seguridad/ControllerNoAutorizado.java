package com.security.practica_seguridad;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;


@RestController
@RequestMapping("/atorizacion")
public class ControllerNoAutorizado {
    
    @GetMapping("/permitido")
    public String getMethodName() {
        return "Estas permitido";
    }
    

}
