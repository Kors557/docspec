package com.interview.docspec.repository;

import com.interview.docspec.entity.Document;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface DocumentRepository extends JpaRepository<Document, Long> {

    boolean existsByNumber(String number);

    Optional<Document> findByNumber(String number);
}
