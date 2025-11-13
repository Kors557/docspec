package com.interview.docspec.dto;

import lombok.Builder;
import lombok.Value;

import java.math.BigDecimal;
import java.time.LocalDate;

@Value
@Builder
public class DocumentResponse {
    Long id;
    String number;
    LocalDate date;
    BigDecimal amount;
    String note;
}
