package com.vshk.safeconnect.entity;


import java.time.LocalDateTime;

import org.springframework.data.jpa.domain.support.AuditingEntityListener;
import org.springframework.util.AlternativeJdkIdGenerator;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.vshk.safeconnect.domain.RequestContext;
import com.vshk.safeconnect.exception.ApiException;

import jakarta.persistence.Column;
import jakarta.persistence.ConstraintMode; // For Jakarta Persistence 3.0+
import jakarta.persistence.EntityListeners;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MappedSuperclass;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.SequenceGenerator;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@MappedSuperclass
@EntityListeners(AuditingEntityListener.class)
@JsonIgnoreProperties(value = {"createdBy","createdAt"}, allowGetters = true)
public abstract class Auditable {
    @Id
    @SequenceGenerator(name = "primary_key_seq",sequenceName = "primary_key_seq",allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "primary_key_seq")
    @Column(name = "id",updatable = false)
    private Long id;
    private String referenceId;  
    @NotNull
    private Long createdBy;
    @NotNull
    private Long updatedBy;


    @ManyToOne
    @JoinColumn(
        name = "owner_id",
        referencedColumnName = "id",
        foreignKey = @ForeignKey(name = "fk_user_owner", value = ConstraintMode.CONSTRAINT)
    )
    private UserEntity owner;

    @NotNull
    @Column(name = "created_at", nullable = false,updatable = false)
    private LocalDateTime createdAt;
    @Column(name = "updated_at",nullable = false)
    private LocalDateTime updatedAt;

    @PreUpdate
    public void beforeUpdate(){
        var userId = RequestContext.getUserId();
        if (userId == null ){
            throw new ApiException("Cannot persist entity without user ID in RequestContext for this thread");
        }
        setUpdatedBy(userId);
        setUpdatedAt(LocalDateTime.now());
    }

    @PrePersist
    public void beforePersist(){
        var userId = RequestContext.getUserId();
        if (userId == null ){
            throw new ApiException("Cannot persist entity without user ID in RequestContext for this thread");
        }
        setReferenceId(new AlternativeJdkIdGenerator().generateId().toString());
        setCreatedAt(LocalDateTime.now());
        setCreatedBy(userId);
        setUpdatedBy(userId);
        setUpdatedAt(LocalDateTime.now());

    }
}




