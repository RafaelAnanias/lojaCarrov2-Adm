package br.org.edu.ifrn.lojacarroadmapi.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("/adm")
@CrossOrigin(origins = "*")
public class AdmController {

    @GetMapping("/logs/{cargoUsuario}")
    public ResponseEntity<?> buscarLogsSeguros(@PathVariable String cargoUsuario) {


        if (!"ADMIN".equalsIgnoreCase(cargoUsuario)) {
            return ResponseEntity.status(403).body("Acesso Negado: Apenas ADM pode ver logs.");
        }


        RestTemplate restTemplate = new RestTemplate();
        String urlLogs = "http://localhost:8080/log/consulta";

        try {
            Object logs = restTemplate.getForObject(urlLogs, Object.class);
            return ResponseEntity.ok(logs);
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Erro ao buscar logs da API de Carros: " + e.getMessage());
        }
    }
}