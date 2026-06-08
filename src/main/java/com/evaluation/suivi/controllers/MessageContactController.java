package com.evaluation.suivi.controllers;

import com.evaluation.suivi.entities.MessageContact;
import com.evaluation.suivi.services.MessageContactService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/messages-contact")
@CrossOrigin(origins = "*")
public class MessageContactController {

    private final MessageContactService service;

    public MessageContactController(MessageContactService service) {
        this.service = service;
    }

    @GetMapping
    public List<MessageContact> getAll() {
        return service.getAll();
    }

    @PostMapping
    public MessageContact create(@RequestBody MessageContact message) {
        return service.save(message);
    }

    @PutMapping("/{id}/statut")
    public ResponseEntity<MessageContact> updateStatut(@PathVariable Long id, @RequestParam String statut) {
        return ResponseEntity.ok(service.updateStatut(id, statut));
    }

    @PutMapping("/{id}/read")
    public ResponseEntity<MessageContact> markAsRead(@PathVariable Long id) {
        return ResponseEntity.ok(service.markAsRead(id));
    }
}
