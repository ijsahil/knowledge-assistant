package com.sahil.knowledge_assistant.dto;

/*

    Expected response:
{
  "id": 6,
  "fileName": "SpringBootGuide.pdf",
  "fileSize": 2048000,
  "status": "UPLOADED"
}

 */




public class DocumentResponse {

        private Long id;
        private String fileName;
        private Long fileSize;
        private String status;

    public DocumentResponse(Long id, String fileName, Long fileSize, String status) {
        this.id = id;
        this.fileName = fileName;
        this.fileSize = fileSize;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public String getFileName() {
        return fileName;
    }

    public Long getFileSize() {
        return fileSize;
    }

    public String getStatus() {
        return status;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public void setFileSize(Long fileSize) {
        this.fileSize = fileSize;
    }

    public void setStatus(String status) {
        this.status = status;
    }

}
