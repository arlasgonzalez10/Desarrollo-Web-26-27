package org.cuatrovientos;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@RequestMapping("/ejercicio1")
public class GreetingController {

    @GetMapping("/greeting/{something}")
    @ResponseBody
    public String greetingString(@PathVariable String something) {
        return "<i>" + something + "</i>";
    }
    
    // Cread un método igal a 'greetingString' con nombre 'greeting' que devuelva una vista con el motor de plantillas Thymeleaf
}
