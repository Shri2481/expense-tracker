package com.append.expense_tracker.utils.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.extern.java.Log;

import java.time.LocalDateTime;
import java.util.Set;

@Entity
@Table(name = "lookup_det")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LookupDet {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "lookup_id", nullable = false)
    private Lookup lookup;

    @Column(name = "lookup_code", nullable = true)
    private String lookupCode;

    @Column(name = "lookup_desc")
    private String lookupDesc;

    @Column(name = "created_date")
    private LocalDateTime createdDate;

    @Column(name = "status")
    private String status;

    @Column(name = "lookup_det_desc")
    private String lookupDetDesc;
    
    @Column(name="lookup_det_code")
    private String lookupDetCode;
}

