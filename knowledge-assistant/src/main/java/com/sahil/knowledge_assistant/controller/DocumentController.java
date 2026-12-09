package com.sahil.knowledge_assistant.controller;


import com.sahil.knowledge_assistant.entity.Document;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class DocumentController {


    @GetMapping("/documents")
    public ResponseEntity<List<Document>> findAllDocuments(){

        //TODO:NEED IMPLEMENTATION

        return null;
    }


}
