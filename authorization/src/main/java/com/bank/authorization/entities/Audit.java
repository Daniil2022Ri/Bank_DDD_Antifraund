package com.bank.authorization.entities;

import com.bank.authorization.dtos.user.UserDto;
import com.bank.authorization.utils.UserDtoConverter;
import jakarta.annotation.Nullable;
import jakarta.persistence.Column;
import jakarta.persistence.Convert;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "audit")
@Getter
@Setter
@NoArgsConstructor
public class Audit {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    @Column(name = "entity_type")
    private String entityType;
    @Column(name = "operation_type")
    private String operationType;
    @Column(name = "created_by")
    private String createdBy;
    @Column(name = "modified_by")
    @Nullable
    private String modifiedBy;
    @Column(name = "created_at")
    @CreationTimestamp
    private LocalDateTime createdAt;
    @Column(name = "modified_at")
    @Temporal(TemporalType.TIMESTAMP)
    @Nullable
    private LocalDateTime modifiedAt;
    @Column(name = "new_entity_json", columnDefinition = "TEXT")
    @Convert(converter = UserDtoConverter.class)
    @Nullable
    private UserDto newEntityJson;
    @Column(name = "entity_json", columnDefinition = "TEXT")
    @Convert(converter = UserDtoConverter.class)
    private UserDto entityJson;

    public Audit(String entityType, String operationType, String createdBy, LocalDateTime createdAt, UserDto entityJson) {
        this.entityType = entityType;
        this.operationType = operationType;
        this.createdBy = createdBy;
        this.createdAt = createdAt;
        this.entityJson = entityJson;
    }

    public Audit(String entityType, String operationType, String createdBy, LocalDateTime createdAt, UserDto newEntityJson, UserDto entityJson) {
        this.entityType = entityType;
        this.operationType = operationType;
        this.createdBy = createdBy;
        this.createdAt = createdAt;
        this.newEntityJson = newEntityJson;
        this.entityJson = entityJson;
    }
}
