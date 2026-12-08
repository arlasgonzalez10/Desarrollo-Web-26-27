package org.cuatrovientos;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class VistaMVCController {
    
    @GetMapping("/welcome") 
    public String welcome(Model model) { 
        model.addAttribute("message", "Bienvenida a Spring MVC"); 
        return "welcome"; 
    } 
}
