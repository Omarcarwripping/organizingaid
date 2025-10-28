package com.organizingaid.demo.entites;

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
public class Beneficiary extends BaseEntity {
    @Id @GeneratedValue
    private Long id;
    private String firstName;
    private String lastName;
    private String nationalId;
    private String phone;
    
    @ManyToOne
    private AssociationUser createdBy;
}
