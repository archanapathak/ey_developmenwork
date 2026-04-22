package com.utility.Services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

@Service
public class TableService {
    @Autowired
    private JdbcTemplate jdbcTemplate;

    public void createTable(String tableName) {
        // Warning: Be careful with SQL injection when using dynamic table names
        String sql = "CREATE TABLE IF NOT EXISTS " + tableName + " (id SERIAL PRIMARY KEY, name VARCHAR(255))";
        jdbcTemplate.execute(sql);
    }
}
