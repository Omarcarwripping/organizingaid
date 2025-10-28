package com.organizingaid.demo.entites;
 

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;

@Entity
@Table(name = "distribution_beneficiaries")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DistributionBeneficiary extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "distribution_id")
    @ToString.Exclude
    private Distribution distribution;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "beneficiary_id")
    private Beneficiary beneficiary;

    /**
     * المبلغ المخصص لهذا المستفيد (يحسب عند الإكمال).
     */
    private BigDecimal amountAllocated = BigDecimal.ZERO;

    @Enumerated(EnumType.STRING)
    private State state = State.PENDING; // حالة فردية لكل مستفيد

    public enum State {
        PENDING, DELIVERED, CANCELED
    }
}

