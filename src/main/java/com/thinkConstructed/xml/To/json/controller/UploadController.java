package com.thinkConstructed.xml.To.json.controller;

import com.thinkConstructed.xml.To.json.model.Person;
import com.thinkConstructed.xml.To.json.service.ExcelService;
import com.thinkConstructed.xml.To.json.service.XmlService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
@Slf4j
public class UploadController {

    @Autowired
    private XmlService xmlService;

    @Autowired
    private ExcelService excelService;

    // ✅ Handles XML upload
    @PostMapping("/upload/xml")
    public ResponseEntity<?> uploadXml(@RequestParam("file") MultipartFile file) {
        try {
            List<Person> persons = xmlService.convertAndSave(file);
            return buildSuccessResponse("XML parsed and saved successfully.", persons);
        } catch (Exception e) {
            return buildErrorResponse("XML upload failed: " + e.getMessage());
        }
    }

    // ✅ Handles Excel upload
    @PostMapping("/upload/excel")
    public ResponseEntity<?> uploadExcel(@RequestParam("file") MultipartFile file) {
        try {
            List<Person> persons = excelService.parseAndSave(file);
            return buildSuccessResponse("Excel parsed and saved successfully.", persons);
        } catch (Exception e) {
            return buildErrorResponse("Excel upload failed: " + e.getMessage());
        }   
    }

    // ✅ Helper to build success response
    private ResponseEntity<?> buildSuccessResponse(String message, List<Person> persons) {
        Map<String, Object> response = new HashMap<>();
        response.put("status", "success");
        response.put("message", message);
        response.put("data", persons);
        return ResponseEntity.ok(response);
    }

    // ✅ Helper to build error response
    private ResponseEntity<?> buildErrorResponse(String message) {
        Map<String, Object> error = new HashMap<>();
        error.put("status", "error");
        error.put("message", message);
        return ResponseEntity.badRequest().body(error);
    }
}
