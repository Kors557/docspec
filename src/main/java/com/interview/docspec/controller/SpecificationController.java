package com.interview.docspec.controller;

import com.interview.docspec.dto.SpecificationRequest;
import com.interview.docspec.dto.SpecificationResponse;
import com.interview.docspec.service.SpecificationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Спецификации", description = "CRUD операции со спецификациями документов")
@RestController
@RequestMapping("/api/specifications")
@RequiredArgsConstructor
public class SpecificationController {

    private final SpecificationService specificationService;

    @Operation(summary = "Добавить спецификацию в документ")
    @PostMapping("/document/{documentId}")
    public ResponseEntity<SpecificationResponse> add(@PathVariable Long documentId,
                                                     @RequestBody SpecificationRequest request) {
        return ResponseEntity.ok(specificationService.add(documentId, request));
    }

    @Operation(summary = "Обновить спецификацию")
    @PutMapping("/{specId}")
    public ResponseEntity<SpecificationResponse> update(@PathVariable Long specId,
                                                        @RequestBody SpecificationRequest request) {
        return ResponseEntity.ok(specificationService.update(specId, request));
    }

    @Operation(summary = "Удалить спецификацию")
    @DeleteMapping("/{specId}")
    public ResponseEntity<Void> delete(@PathVariable Long specId) {
        specificationService.delete(specId);
        return ResponseEntity.noContent().build();
    }
}
