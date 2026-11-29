package com.sahil.knowledge_assistant.dto;

public class HealthResponse {
    private String status;
    private String application;
    private String timeStamp;


    public HealthResponse(String status, String application, String timeStamp) {
        this.status = status;
        this.application = application;
        this.timeStamp = timeStamp;
    }

    public void setApplication(String application) {
        this.application = application;
    }

    public void setStatus(String status) {
        this.status = status;
    }


    public void setTimeStamp(String timeStamp) {
        this.timeStamp = timeStamp;
    }

    public String getApplication() {
        return application;
    }

    public String getStatus() {
        return status;
    }

    public String getTimeStamp() {
        return timeStamp;
    }
}