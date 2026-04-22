package com.utility.Controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.utility.Services.TableGeneratorService;

@RestController
@RequestMapping("/api/tables")
public class TableController {
	private final TableGeneratorService service;

    public TableController(TableGeneratorService service) {
        this.service = service;
    }

    @PostMapping("/generate")
    public ResponseEntity<String> generateTable(@RequestBody String description) {
        try {
            String result = service.createTableFromPrompt(description);
            return ResponseEntity.ok(result);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Failed: " + e.getMessage());
        }
    }
}
