package com.bank.account.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import java.time.LocalDateTime;

//Сущность аудита для отслеживания изменений учетных записей
//Фиксирует кто, когда и какие изменения внес
@Entity
@Table(name = "audit", schema = "account")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AuditEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "entity_type", length = 40, nullable = false)
    @NotNull(message = "Entity type cannot be null")
    private String entityType;

    @Column(name = "operation_type", length = 255, nullable = false)
    @NotNull(message = "Operation type cannot be null")
    private String operationType;

    @Column(name = "created_by", length = 255, nullable = false)
    @NotNull(message = "Created by cannot be null")
    private String createdBy;

    @Column(name = "modified_by", length = 255)
    private String modifiedBy;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "modified_at")
    private LocalDateTime modifiedAt;

    @Column(name = "new_entity_json", columnDefinition = "TEXT")
    private String newEntityJson;

    @Column(name = "entity_json", columnDefinition = "TEXT", nullable = false)
    @NotNull(message = "Entity JSON cannot be null")
    private String entityJson;
}
