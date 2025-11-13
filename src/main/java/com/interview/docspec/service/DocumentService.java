package com.interview.docspec.service;

import com.interview.docspec.dto.DocumentCreateRequest;
import com.interview.docspec.dto.DocumentResponse;
import com.interview.docspec.entity.Document;
import com.interview.docspec.repository.DocumentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DocumentService {

    private final DocumentRepository documentRepository;
    private final ErrorLogService errorLogService;

    @Transactional(readOnly = true)
    public List<DocumentResponse> getAll() {
        return documentRepository.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional
    public DocumentResponse create(DocumentCreateRequest request) {
        try {
            Document doc = Document.builder()
                    .number(request.getNumber())
                    .date(request.getDate())
                    .note(request.getNote())
                    .build();

            Document saved = documentRepository.save(doc);
            return toResponse(saved);

        } catch (DataIntegrityViolationException ex) {
            String msg = "Документ с номером '" + request.getNumber() + "' уже существует";
            errorLogService.log(msg);
            throw new IllegalStateException(msg, ex);
        }
    }

    @Transactional
    public DocumentResponse update(Long id, DocumentCreateRequest request) {
        Document doc = documentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Документ не найден: id=" + id));

        doc.setNumber(request.getNumber());
        doc.setDate(request.getDate());
        doc.setNote(request.getNote());

        try {
            Document updated = documentRepository.save(doc);
            return toResponse(updated);
        } catch (DataIntegrityViolationException ex) {
            String msg = "Документ с номером '" + request.getNumber() + "' уже существует";
            errorLogService.log(msg);
            throw new IllegalStateException(msg, ex);
        }
    }

    @Transactional
    public void delete(Long id) {
        if (!documentRepository.existsById(id)) {
            throw new IllegalArgumentException("Документ не найден: id=" + id);
        }
        documentRepository.deleteById(id);
    }

    public DocumentResponse get(Long id) {
        Document doc = documentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Документ не найден: id=" + id));
        return toResponse(doc);
    }

    private DocumentResponse toResponse(Document doc) {
        return DocumentResponse.builder()
                .id(doc.getId())
                .number(doc.getNumber())
                .date(doc.getDate())
                .amount(doc.getAmount())
                .note(doc.getNote())
                .build();
    }
}
