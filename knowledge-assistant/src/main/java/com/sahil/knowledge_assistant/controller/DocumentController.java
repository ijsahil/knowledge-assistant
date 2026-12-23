package com.sahil.knowledge_assistant.controller;


import com.sahil.knowledge_assistant.dto.DocumentResponse;
import com.sahil.knowledge_assistant.entity.Document;
import com.sahil.knowledge_assistant.service.DocumentService;
import com.sahil.knowledge_assistant.service.FileStorageService;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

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

    @PostMapping("/documents/upload")
    public ResponseEntity<DocumentResponse> uploadDocument(@RequestParam("document") MultipartFile document){
            try {
                com.sahil.knowledge_assistant.dto.DocumentResponse response = documentService.uploadDocument(document);
                    return ResponseEntity.status(HttpStatus.CREATED).body(response);
            }catch (Exception e){
                System.out.println("Exception while saving document");
            }
            return null;
    }

    // url ->  /api/v1/documents/{id}/download

    @GetMapping("/documents/{id}/download")
    public ResponseEntity<Resource> downloadPdfDocument(@PathVariable Long id){

            Resource  resource = documentService.downloadDocument(id);
            return ResponseEntity.ok(resource);

    }




}
