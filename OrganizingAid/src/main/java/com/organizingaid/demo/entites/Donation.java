package com.organizingaid.demo.entites;


import java.math.BigDecimal;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Donation extends BaseEntity{
	
    @Id @GeneratedValue
    private Long id;
    private BigDecimal amount;
    private BigDecimal remainingAmount;
    @ManyToOne
    private Donor donor;
    @ManyToOne
    private AssociationUser recordedBy;
}
