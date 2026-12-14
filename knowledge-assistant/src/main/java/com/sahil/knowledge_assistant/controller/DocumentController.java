package com.sahil.knowledge_assistant.controller;


import com.sahil.knowledge_assistant.dto.DocumentResponse;
import com.sahil.knowledge_assistant.entity.Document;
import com.sahil.knowledge_assistant.service.DocumentService;
import com.sahil.knowledge_assistant.service.FileStorageService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Random;

@RestController
@RequestMapping("/api/v1")
public class DocumentController {

        private final DocumentService documentService;
        private final FileStorageService fileStorageService;

        public DocumentController(DocumentService documentService1, FileStorageService fileStorageService){
            documentService = documentService1;
            this.fileStorageService = fileStorageService;
        }


    @GetMapping("/documents")
    public ResponseEntity<List<Document>> findAllDocuments(){
            return ResponseEntity.ok(documentService.findAll());
    }

    @PostMapping("/documents/upload")
    public ResponseEntity<DocumentResponse> uploadDocument(@RequestParam("document") MultipartFile document){
            try {
                boolean isFileSaved = fileStorageService.savaDocument(document);
                if(isFileSaved){
                    return ResponseEntity.status(HttpStatus.CREATED).body(documentService.uploadDocument(document));
                }
            }catch (Exception e){
                System.out.println("Exception while saving document");
            }
            return null;
    }

}
