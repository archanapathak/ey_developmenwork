package com.utility.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.utility.Services.TableService;

@RestController
@RequestMapping("/api/tables")
public class TableController2 {
	@Autowired
    private TableService tableService;

    @PostMapping("/{name}")
    public ResponseEntity<String> createTable(@PathVariable String name) {
        tableService.createTable(name);
        return ResponseEntity.ok("Table " + name + " created successfully.");
    }
}