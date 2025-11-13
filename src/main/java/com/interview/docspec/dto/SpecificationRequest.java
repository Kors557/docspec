package com.interview.docspec.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class SpecificationRequest {
    private String name;
    private BigDecimal amount;
}
