package com.sahil.knowledge_assistant.controller;


import com.sahil.knowledge_assistant.entity.Document;
import com.sahil.knowledge_assistant.service.DocumentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class DocumentController {

        private final DocumentService documentService;

        public DocumentController(DocumentService documentService1){
            documentService = documentService1;
        }

    @GetMapping("/documents")
    public ResponseEntity<List<Document>> findAllDocuments(){
            return ResponseEntity.ok(documentService.findAll());
    }


}
