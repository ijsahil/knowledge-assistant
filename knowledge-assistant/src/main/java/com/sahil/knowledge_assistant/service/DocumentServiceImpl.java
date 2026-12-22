package com.sahil.knowledge_assistant.service;

import com.sahil.knowledge_assistant.dto.DocumentResponse;
import com.sahil.knowledge_assistant.entity.Document;
import com.sahil.knowledge_assistant.repository.DocumentRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class DocumentServiceImpl implements DocumentService {

    private final DocumentRepository documentRepository;
    private final FileStorageService fileStorageService;


    public DocumentServiceImpl(DocumentRepository documentRepository1, FileStorageService fileStorageService){
            this.documentRepository = documentRepository1;
            this.fileStorageService = fileStorageService;
        }


    @Override
    public List<Document> findAll() {
        return documentRepository.findAll();
    }

    @Override
    public DocumentResponse uploadDocument(MultipartFile document) {

        //  saving the original file at the disk.
        String fileStorageName = null;
        try {
            fileStorageName = fileStorageService.saveDocument(document);

            String docName = document.getOriginalFilename();
            Long docSize = document.getSize();

            LocalDateTime uploadedAt = LocalDateTime.now();
            String status = "UPLOADED";

            Document doc = new Document();

            doc.setFileName(docName);
            doc.setFileSize(docSize);
            doc.setStatus(status);
            doc.setUploadedAt(uploadedAt);
            doc.setStorageFileName(fileStorageName);
            Document savedDoc = documentRepository.save(doc);

            return new DocumentResponse(
                    savedDoc.getId(),
                    savedDoc.getFileName(),
                    savedDoc.getFileSize(),
                    savedDoc.getStatus()
            );
        } catch (Exception e) {

            try{
                if(fileStorageName != null){
                    fileStorageService.deleteDocument(fileStorageName);
                }
            }catch (Exception cleanUpException){
                e.addSuppressed(cleanUpException);
            }
            throw new RuntimeException(e);
        }
    }

    @Override
    public void downloadDocument(Long id) {
            Document document = DocumentRepository.findById(id);
            String fileName = document.getFileName();
            String storedFileName = document.getStorageFileName();
            

    }
}
