package com.eueliseeu.pcparts.controller;

import com.eueliseeu.pcparts.model.Part;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/api/parts")
public class PartController {

    // Armazenamento em memória. Os dados somem quando a aplicação reinicia.
    private final Map<Long, Part> parts = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    @GetMapping
    public Collection<Part> listParts() {
        return parts.values();
    }

    @PostMapping
    public ResponseEntity<Part> createPart(@RequestBody Part part) {
        if (part.getName() == null || part.getName().isBlank()) {
            return ResponseEntity.badRequest().build();
        }
        Long id = idGenerator.getAndIncrement();
        Part newPart = new Part(id, part.getName(), part.getCategory(), part.getPrice(), false);
        parts.put(id, newPart);
        return ResponseEntity.ok(newPart);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Part> updatePart(@PathVariable Long id, @RequestBody Part updatedPart) {
        Part existing = parts.get(id);
        if (existing == null) {
            return ResponseEntity.notFound().build();
        }
        if (updatedPart.getName() != null && !updatedPart.getName().isBlank()) {
            existing.setName(updatedPart.getName());
        }
        if (updatedPart.getCategory() != null) {
            existing.setCategory(updatedPart.getCategory());
        }
        existing.setPrice(updatedPart.getPrice());
        existing.setPurchased(updatedPart.isPurchased());
        return ResponseEntity.ok(existing);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePart(@PathVariable Long id) {
        Part removed = parts.remove(id);
        if (removed == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }

    // Endpoint de resumo: total geral, total já gasto e total que falta.
    @GetMapping("/summary")
    public Map<String, Double> getSummary() {
        double total = 0;
        double spent = 0;

        for (Part part : parts.values()) {
            total += part.getPrice();
            if (part.isPurchased()) {
                spent += part.getPrice();
            }
        }

        Map<String, Double> summary = new LinkedHashMap<>();
        summary.put("total", total);
        summary.put("spent", spent);
        summary.put("remaining", total - spent);
        return summary;
    }
}
