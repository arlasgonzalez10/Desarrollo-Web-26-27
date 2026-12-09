package org.cuatrovientos;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@Controller
public class RedirectForward {
    
    //REDIRECT
    @GetMapping("/login") //dos solicitudes
    public String loginString() {
        return "redirect:/home";
    }
    
    @GetMapping("/home")
    public String home() {
        return "home";
    }

    //FORWARD
    @GetMapping("/start") //única solicitud
    public String start() {
        return "forward:/next";
    }

    @GetMapping("/next")
    public String next() {
        return "next";
    }
    
}
