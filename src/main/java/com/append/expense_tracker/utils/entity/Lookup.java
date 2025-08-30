package com.append.expense_tracker.utils.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "lookups")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Lookup {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "lookup_code", nullable = true) // You can rename fields as per your DB columns
    private String lookupCode;

    @Column(name = "lookup_desc")
    private String lookupDesc;

    @Column(name = "created_date")
    private LocalDateTime createdDate;

    @Column(name = "status")
    private String status;

    @OneToMany(mappedBy = "lookup", fetch = FetchType.LAZY)
    private List<LookupDet> lookupDets;

    // getters/setters omitted for brevity
}
