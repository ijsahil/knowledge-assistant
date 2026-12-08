package com.sahil.knowledge_assistant.repository;

import com.sahil.knowledge_assistant.entity.Document;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DocumentRepository extends JpaRepository<Document, Long> {

}
