package com.sahil.knowledge_assistant.service;

import com.sahil.knowledge_assistant.dto.HealthResponse;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class HealthService {

        public HealthResponse getHealthResponse(){
            return new HealthResponse("up", "knowledge-assistant", LocalDate.now().toString());
        }
}
