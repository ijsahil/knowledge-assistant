package com.sahil.knowledge_assistant.service;

import com.sahil.knowledge_assistant.dto.DocumentResponse;
import com.sahil.knowledge_assistant.entity.Document;
import com.sahil.knowledge_assistant.repository.DocumentRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class DocumentServiceImpl implements DocumentService {

    private final DocumentRepository documentRepository;

        public DocumentServiceImpl(DocumentRepository documentRepository1){
            this.documentRepository = documentRepository1;
        }


    @Override
    public List<Document> findAll() {
        return documentRepository.findAll();
    }

    @Override
    public DocumentResponse uploadDocument(MultipartFile document) {
            String docName = document.getOriginalFilename();
            Long docSize = document.getSize();
            LocalDateTime uploaded_at = LocalDateTime.now();
            String status = "UPLOADED";
            Document doc = new Document();
            doc.setFileName(docName);
            doc.setFileSize(docSize);
            doc.setStatus(status);
            doc.setUploadedAt(uploaded_at);
            documentRepository.save(doc);
           if(doc.getId() != null){
               return new DocumentResponse(doc.getId(),docName,docSize,status);
           }
            return new DocumentResponse(doc.getId(),docName,docSize,"NOT UPLOADED");
    }
}
