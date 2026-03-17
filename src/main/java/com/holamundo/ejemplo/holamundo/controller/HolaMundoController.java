package com.holamundo.ejemplo.holamundo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HolaMundoController {


    @GetMapping("hola")
    public String holamundo(){
        return  "¡BILIBLI VS NOTHINGAN FOREST!";
    }
}
