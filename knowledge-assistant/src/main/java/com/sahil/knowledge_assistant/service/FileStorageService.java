
package com.sahil.knowledge_assistant.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.*;
import java.util.UUID;

@Service
public class FileStorageService {

    @Value("${app.storage.location:uploads}")
    private String uploadDirectory;

    public String saveDocument(MultipartFile file) {

        if (file == null || file.isEmpty()) {
            throw new IllegalArgumentException("File is empty");
        }

        try {
            Path uploadPath = Paths.get(uploadDirectory)
                    .toAbsolutePath()
                    .normalize();
            /*
            Path uploadPath = Path.get("uploads/")               :: /uploads
            Path absolutePath =  uploadPath.toAbsolutePath()     :: c:/home/usr/../../uploads
            Path normalizePath = absolutePath.normalize()        ::  remove the extra directories in between.
             */


            Files.createDirectories(uploadPath);

            String originalName = file.getOriginalFilename();

            String extension = originalName != null
                    && originalName.toLowerCase().endsWith(".pdf")
                    ? ".pdf" : "";

            String uniqueFileName = UUID.randomUUID() + extension;

            Path targetPath = uploadPath.resolve(uniqueFileName)
                    .normalize();

            if (!targetPath.startsWith(uploadPath)) {
                throw new SecurityException("Invalid file path");
            }

            file.transferTo(targetPath);

            return uniqueFileName;

        } catch (IOException e) {
            throw new RuntimeException("Could not save document", e);
        }
    }

    public void deleteDocument(String fileName) {
        try {
            Path uploadPath = Paths.get(uploadDirectory)
                    .toAbsolutePath()
                    .normalize();

            Path filePath = uploadPath.resolve(fileName).normalize();

            if (filePath.startsWith(uploadPath)) {
                Files.deleteIfExists(filePath);
            }

        } catch (IOException e) {
            throw new RuntimeException("Could not delete stored document", e);
        }
    }

    public Path getFilePath(String fileName){
        Path uploadPath = Paths.get(uploadDirectory)
                .toAbsolutePath()
                .normalize();

        return uploadPath.resolve(fileName).normalize();
    }


}
