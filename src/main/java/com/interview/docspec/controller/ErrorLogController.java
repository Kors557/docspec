package com.interview.docspec.controller;

import com.interview.docspec.entity.ErrorLog;
import com.interview.docspec.service.ErrorLogService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Логи ошибок", description = "Просмотр всех записей из error_log")
@RestController
@RequestMapping("/api/logs")
@RequiredArgsConstructor
public class ErrorLogController {

    private final ErrorLogService errorLogService;

    @Operation(summary = "Получить все логи ошибок")
    @GetMapping
    public ResponseEntity<List<ErrorLog>> getAll() {
        return ResponseEntity.ok(errorLogService.getAll());
    }
}
