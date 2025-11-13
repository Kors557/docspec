package com.interview.docspec.repository;

import com.interview.docspec.entity.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public interface SpecificationRepository extends JpaRepository<Specification, Long> {

    List<Specification> findAllByDocument_Id(Long documentId);

    boolean existsByDocument_IdAndName(Long documentId, String name);

    Optional<Specification> findByDocument_IdAndName(Long documentId, String name);

    long deleteByDocument_Id(Long documentId);

    @Query("select coalesce(sum(s.amount), 0) from Specification s where s.document.id = :documentId")
    BigDecimal sumAmountByDocumentId(@Param("documentId") Long documentId);
}
