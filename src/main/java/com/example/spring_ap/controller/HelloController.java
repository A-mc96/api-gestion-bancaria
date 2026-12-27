package com.example.spring_ap.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

// Controlador inicial de prueba para verificar que el servidor arranca y responde correctamente por HTTP
@RestController
public class HelloController {
    @GetMapping("/welcome")
    public String welcome() {
        return """
                       <!doctype html>
                       <html lang="en">
                         <head>                               
                           <title>Welcome</title>
                         </head>
                         <body>
                           <h1>Welcome to Spring Boot!</h1>
                           <a class="btn btn-primary" href="https://www.google.com"> Google </a>
                         </body>
                       </html>
                """;
    }
}