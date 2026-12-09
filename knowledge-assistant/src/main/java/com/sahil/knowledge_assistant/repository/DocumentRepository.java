package com.sahil.knowledge_assistant.repository;

import com.sahil.knowledge_assistant.entity.Document;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DocumentRepository extends JpaRepository<Document, Long> {
          public List<Document> findAll();
}
