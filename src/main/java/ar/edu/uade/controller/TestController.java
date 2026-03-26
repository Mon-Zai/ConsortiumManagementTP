package ar.edu.uade.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    @GetMapping("/api/public/test")
    public ResponseEntity<String> testEndpoint() {
        return ResponseEntity.ok("Endpoint accesible sin autenticación");
    }
}