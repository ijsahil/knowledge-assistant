package com.sahil.knowledge_assistant.service;

import com.sahil.knowledge_assistant.entity.Document;
import com.sahil.knowledge_assistant.repository.DocumentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DocumentServiceImpl implements DocumentService {

    private final DocumentRepository documentRepository;

        public DocumentServiceImpl(DocumentRepository documentRepository1){
            this.documentRepository = documentRepository1;
        }


    @Override
    public List<Document> finaAll() {
        return documentRepository.findAll();
    }
}
