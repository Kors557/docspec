package com.interview.docspec.service;

import com.interview.docspec.entity.ErrorLog;
import com.interview.docspec.repository.ErrorLogRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ErrorLogService {

    private final ErrorLogRepository errorLogRepository;

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void log(String message) {
        ErrorLog log = ErrorLog.builder()
                .message(message)
                .build();
        errorLogRepository.save(log);
    }

    @Transactional(readOnly = true)
    public List<ErrorLog> getAll() {
        return errorLogRepository.findAll();
    }
}
