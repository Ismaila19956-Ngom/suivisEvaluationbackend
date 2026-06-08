package com.evaluation.suivi.services;

import com.evaluation.suivi.entities.AuditEntity;
import com.evaluation.suivi.mappers.AuditMapper;
import com.evaluation.suivi.models.AuditDTO;
import com.evaluation.suivi.repositories.AuditRepository;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.time.LocalDateTime;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class AuditService {

    private final AuditRepository auditRepository;
    private final AuditMapper auditMapper;

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void logAction(String action, String module, String details) {
        try {
            AuditEntity audit = new AuditEntity();
            audit.setDateAction(LocalDateTime.now());
            audit.setAction(action);
            audit.setModule(module);
            audit.setDetails(details);
            audit.setUsername(getCurrentUsername());
            audit.setIpAddress(getClientIpAddress());
            
            auditRepository.save(audit);
        } catch (Exception e) {
            log.error("Erreur lors de la journalisation de l'audit: {}", e.getMessage());
        }
    }

    @Transactional(readOnly = true)
    public Page<AuditDTO> getRecentLogs(int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("dateAction").descending());
        return auditRepository.findAll(pageable).map(auditMapper::toDto);
    }
    
    @Transactional(readOnly = true)
    public List<AuditDTO> getAllRecentLogs() {
        // Fallback method for simpler frontend integration if needed
        Pageable pageable = PageRequest.of(0, 100, Sort.by("dateAction").descending());
        return auditRepository.findAll(pageable).map(auditMapper::toDto).getContent();
    }

    private String getCurrentUsername() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication != null && authentication.isAuthenticated() && !authentication.getName().equals("anonymousUser")) {
            return authentication.getName();
        }
        return "Système";
    }

    private String getClientIpAddress() {
        ServletRequestAttributes attributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        if (attributes != null) {
            HttpServletRequest request = attributes.getRequest();
            String xfHeader = request.getHeader("X-Forwarded-For");
            if (xfHeader != null && !xfHeader.isEmpty()) {
                return xfHeader.split(",")[0];
            }
            return request.getRemoteAddr();
        }
        return "N/A";
    }
}
