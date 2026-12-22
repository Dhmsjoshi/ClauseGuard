package com.clauseguard.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.*;

@Entity
@Table(name = "documents")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DocumentEntity extends BaseAuditableEntity {

    @Column(name = "file_name", nullable = false, length = 255)
    private String fileName;

    @Column(name = "status", nullable = false, length = 30)
    private String status; // e.g. UPLOADED, ANALYZED, FAILED

    @Column(name = "risk_score")
    private Integer riskScore;

    @Column(name = "raw_text", columnDefinition = "LONGTEXT")
    private String rawText;
}
