package com.interview.docspec.dto;

import lombok.Builder;
import lombok.Value;

import java.math.BigDecimal;

@Value
@Builder
public class SpecificationResponse {
    Long id;
    Long documentId;
    String name;
    BigDecimal amount;
}
