package com.sahil.knowledge_assistant.service;

import com.sahil.knowledge_assistant.dto.DocumentResponse;
import com.sahil.knowledge_assistant.entity.Document;
import org.springframework.core.io.Resource;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface DocumentService {
    List<Document> findAll();
    DocumentResponse uploadDocument(MultipartFile document);
    Resource downloadDocument(Long id);
}
