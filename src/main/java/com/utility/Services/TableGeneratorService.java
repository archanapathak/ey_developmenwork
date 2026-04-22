package com.utility.Services;

import org.springframework.ai.chat.model.ChatModel;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

@Service
public class TableGeneratorService {

	private  ChatModel chatModel ;
	private  JdbcTemplate jdbcTemplate;
	
	 public TableGeneratorService(ChatModel chatModel, JdbcTemplate jdbcTemplate) {
	        this.chatModel = chatModel;
	        this.jdbcTemplate = jdbcTemplate;
	    }
	 
	 public String createTableFromPrompt(String prompt) {
	        // AI prompt to ensure valid PostgreSQL syntax and security
	        String systemPrompt = "Generate only the raw PostgreSQL CREATE TABLE SQL script based on the following description. " +
	                             "Do not include markdown formatting or explanations. Description: ";
	        
	        String sql = chatModel.call(systemPrompt + prompt);
	        
	        // Execute the generated SQL programmatically
	        jdbcTemplate.execute(sql);
	        return "Table created successfully with SQL: " + sql;
	    }

}
