package com.sreenibha.telemedicine.audit;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class AuditService {

    private final AuditLogRepository auditLogRepository;

    public void logAction(
            String action,
            String entityType,
            Long entityId,
            String performedBy) {

        AuditLog log =
                AuditLog.builder()
                        .action(action)
                        .entityType(entityType)
                        .entityId(entityId)
                        .performedBy(performedBy)
                        .timestamp(LocalDateTime.now())
                        .build();

        auditLogRepository.save(log);
    }
}