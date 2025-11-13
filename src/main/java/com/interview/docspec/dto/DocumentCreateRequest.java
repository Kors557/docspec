package com.interview.docspec.dto;

import lombok.Data;
import java.time.LocalDate;

@Data
public class DocumentCreateRequest {
    private String number;
    private LocalDate date;
    private String note;
}
