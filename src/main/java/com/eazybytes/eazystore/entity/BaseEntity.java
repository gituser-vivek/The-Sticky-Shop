package com.eazybytes.eazystore.entity;

import jakarta.persistence.Column;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.Instant;

@Getter @Setter
@MappedSuperclass // ye bta ti hai ki baseentity koi entity nahi but its feild should be mapped with tables of any entity it inherits this class
@EntityListeners(AuditingEntityListener.class)// ye sprinboot dat jpa ko btati hai enable kar do auditing functionality for all
public class BaseEntity {

    @Column(name = "created_at", nullable = false, updatable = false)
    @CreatedDate //annotation laga do aur ye current date dalegi
    @CreationTimestamp // ye current time dalegi
    private Instant createdAt;

    @CreatedBy//created by annotation  ye popualate karegi user details but offcourse spring data jpa will not have any clue who is the user trying to create the data
    @Column(name = "created_by", nullable = false, length = 20, updatable = false)
    private String createdBy;

    @LastModifiedDate
    @UpdateTimestamp
    @Column(name = "updated_at", insertable = false)
    private Instant updatedAt;

    @Column(name = "updated_by", length = 20, insertable = false)
    @LastModifiedBy
    private String updatedBy;
}