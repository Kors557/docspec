package com.interview.docspec.service;

import com.interview.docspec.dto.SpecificationRequest;
import com.interview.docspec.dto.SpecificationResponse;
import com.interview.docspec.entity.Document;
import com.interview.docspec.entity.Specification;
import com.interview.docspec.repository.DocumentRepository;
import com.interview.docspec.repository.SpecificationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class SpecificationService {

    private final SpecificationRepository specificationRepository;
    private final DocumentRepository documentRepository;
    private final ErrorLogService errorLogService;

    @Transactional
    public SpecificationResponse add(Long documentId, SpecificationRequest request) {
        Document doc = documentRepository.findById(documentId)
                .orElseThrow(() -> new IllegalArgumentException("Документ не найден: id=" + documentId));
        try {
            Specification spec = Specification.builder()
                    .document(doc)
                    .name(request.getName())
                    .amount(request.getAmount())
                    .build();

            Specification saved = specificationRepository.save(spec);
            recalcDocumentAmount(doc.getId());
            return toResponse(saved);
        } catch (DataIntegrityViolationException ex) {
            String msg = "В документе id=" + documentId + " уже есть спецификация с наименованием '" + request.getName() + "'";
            errorLogService.log(msg);
            throw new IllegalStateException(msg, ex);
        }
    }

    @Transactional
    public SpecificationResponse update(Long specId, SpecificationRequest request) {
        Specification spec = specificationRepository.findById(specId)
                .orElseThrow(() -> new IllegalArgumentException("Спецификация не найдена: id=" + specId));

        spec.setName(request.getName());
        spec.setAmount(request.getAmount());

        try {
            Specification saved = specificationRepository.save(spec);
            recalcDocumentAmount(spec.getDocument().getId());
            return toResponse(saved);
        } catch (DataIntegrityViolationException ex) {
            Long docId = spec.getDocument().getId();
            String msg = "В документе id=" + docId + " уже есть спецификация с наименованием '" + request.getName() + "'";
            errorLogService.log(msg);
            throw new IllegalStateException(msg, ex);
        }
    }

    @Transactional
    public void delete(Long specId) {
        Specification spec = specificationRepository.findById(specId)
                .orElseThrow(() -> new IllegalArgumentException("Спецификация не найдена: id=" + specId));
        Long docId = spec.getDocument().getId();

        specificationRepository.delete(spec);
        recalcDocumentAmount(docId);
    }

    private void recalcDocumentAmount(Long documentId) {
        BigDecimal total = specificationRepository.sumAmountByDocumentId(documentId);
        Document doc = documentRepository.findById(documentId)
                .orElseThrow(() -> new IllegalArgumentException("Документ не найден: id=" + documentId));
        doc.setAmount(total);
        documentRepository.save(doc);
    }

    private SpecificationResponse toResponse(Specification s) {
        return SpecificationResponse.builder()
                .id(s.getId())
                .documentId(s.getDocument().getId())
                .name(s.getName())
                .amount(s.getAmount())
                .build();
    }
}
