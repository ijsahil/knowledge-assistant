package com.sahil.knowledge_assistant;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration;

@SpringBootApplication(exclude = {DataSourceAutoConfiguration.class})
public class KnowledgeAssistantApplication {

	public static void main(String[] args) {
		SpringApplication.run(KnowledgeAssistantApplication.class, args);
	}

}
