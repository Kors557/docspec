package com.interview.docspec.controller;

import com.interview.docspec.dto.DocumentCreateRequest;
import com.interview.docspec.dto.DocumentResponse;
import com.interview.docspec.service.DocumentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Документы", description = "CRUD операции с документами")
@RestController
@RequestMapping("/api/documents")
@RequiredArgsConstructor
public class DocumentController {

    private final DocumentService documentService;

    @Operation(summary = "Создать документ")
    @PostMapping
    public ResponseEntity<DocumentResponse> create(@RequestBody DocumentCreateRequest request) {
        return ResponseEntity.ok(documentService.create(request));
    }

    @Operation(summary = "Обновить документ")
    @PutMapping("/{id}")
    public ResponseEntity<DocumentResponse> update(@PathVariable Long id,
                                                   @RequestBody DocumentCreateRequest request) {
        return ResponseEntity.ok(documentService.update(id, request));
    }

    @Operation(summary = "Удалить документ")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        documentService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Получить документ по ID")
    @GetMapping("/{id}")
    public ResponseEntity<DocumentResponse> get(@PathVariable Long id) {
        return ResponseEntity.ok(documentService.get(id));
    }

    @Operation(summary = "Получить список всех документов")
    @GetMapping
    public ResponseEntity<List<DocumentResponse>> getAll() {
        return ResponseEntity.ok(documentService.getAll());
    }
}
