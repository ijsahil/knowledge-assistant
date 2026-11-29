package com.sahil.knowledge_assistant.controller;


import com.sahil.knowledge_assistant.dto.HealthResponse;
import com.sahil.knowledge_assistant.service.HealthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HealthController {

    private final HealthService healthService;

    public  HealthController(HealthService healthService){
        this.healthService = healthService;
    }

    @GetMapping("/api/v1/health")
    public ResponseEntity<HealthResponse> getHealthResponse(){
        HealthResponse response =  healthService.getHealthResponse();
        return ResponseEntity.ok(response);
    }


}
