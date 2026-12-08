package org.cuatrovientos;

import java.net.URI;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

record Greeting(String message, String user) { }

@RestController
@RequestMapping("/api") 
public class GreetingRestController {

    @GetMapping("/greeting")
    public Greeting greeting(@RequestParam(defaultValue = "Clase") String user) {
        return new Greeting("Hola", user);
    }

    @GetMapping("/create")
    public ResponseEntity<Greeting> create(@RequestParam(defaultValue = "clase") String user) {
        Greeting greeting = new Greeting("Hola", user);
        URI location = URI.create("/api/greeting/" + user);

        return ResponseEntity.created(location).body(greeting);
    }
}
