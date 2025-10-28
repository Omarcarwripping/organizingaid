package com.organizingaid.demo.entites;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class AuditLog extends BaseEntity{
    @Id @GeneratedValue
    private Long id;
    private String entityName;
    private Long entityId;
    private String action;
    private String performedBy;
    private LocalDateTime timestamp = LocalDateTime.now();
    
    
}
