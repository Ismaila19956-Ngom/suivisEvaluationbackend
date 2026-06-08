package com.evaluation.suivi.controllers;

import com.evaluation.suivi.models.AuditDTO;
import com.evaluation.suivi.services.AuditService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/audit")
@RequiredArgsConstructor
public class AuditController {

    private final AuditService auditService;

    @GetMapping("/page")
    public ResponseEntity<Page<AuditDTO>> getAuditLogs(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "15") int size) {
        return ResponseEntity.ok(auditService.getRecentLogs(page, size));
    }
    
    @GetMapping
    public ResponseEntity<List<AuditDTO>> getAllRecentLogs() {
        return ResponseEntity.ok(auditService.getAllRecentLogs());
    }
}
