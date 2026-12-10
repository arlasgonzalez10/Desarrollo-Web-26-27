package org.cuatrovientos;

import org.springframework.stereotype.Controller; 
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody; 

@Controller 
@RequestMapping("/ejercicio2") 
public class CalculatorController {

    @GetMapping("/add/{left}/{right}") 
    @ResponseBody 
    public String add(@PathVariable int left, @PathVariable int right) { 
        return "%d + %d = %d".formatted(left, right, left + right); 
    }

    @GetMapping("/sub/{left}/{right}") 
    @ResponseBody 
    public String sub(@PathVariable int left, @PathVariable int right) { 
        return "%d - %d = %d".formatted(left, right, left - right); 
    }

    @GetMapping("/mul/{left}/{right}") 
    @ResponseBody 
    public String mul(@PathVariable int left, @PathVariable int right) { 
        return "%d * %d = %d".formatted(left, right, left * right); 
    }

    @GetMapping("/div/{left}/{right}") 
    @ResponseBody 
    public String div(@PathVariable int left, @PathVariable int right) { 

        // Dar solución (mensaje de error) cuando el divisor es 0
        
        return "%d / %d = %d".formatted(left, right, left / right); 
    }

}
