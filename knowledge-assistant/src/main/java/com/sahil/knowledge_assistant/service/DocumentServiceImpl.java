package com.sahil.knowledge_assistant.service;

import com.sahil.knowledge_assistant.dto.DocumentResponse;
import com.sahil.knowledge_assistant.entity.Document;
import com.sahil.knowledge_assistant.repository.DocumentRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.net.MalformedURLException;
import java.nio.file.Path;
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
    public Resource downloadDocument(Long id) {
                // Entity object contains the data stored in the db
               // Safely retrieve or throw a custom exception
             Document doc = documentRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Document not found"));
               // Retrieve the fileName from the db
             String fileName = document.getFileName();
              //  Retrieves the name of the stored file
             String storedFileName = document.getStorageFileName();
                // What operation i can do with the file path?
             Path filePath = fileStorageService.getFilePath(storedFileName);

        try {
            return new UrlResource(filePath.toUri());
        } catch (MalformedURLException e) {
            throw new RuntimeException(e);
        }
    }

}
