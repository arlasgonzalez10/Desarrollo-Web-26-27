package org.cuatrovientos;

import org.springframework.stereotype.Controller; 
import org.springframework.web.bind.annotation.GetMapping; 
import org.springframework.web.bind.annotation.RequestParam; 
import org.springframework.web.bind.annotation.ResponseBody; 

@Controller 
public class GreetingController { 

    @GetMapping("/saludo") 
    @ResponseBody 
    public String greeting(@RequestParam(defaultValue = "clase") String name) { 
        return "Hola " + name + "!"; 
    } 
} 
