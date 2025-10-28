package com.organizingaid.demo.entites;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AssociationUser extends BaseEntity {
	
    @Id @GeneratedValue
    private Long id;
    private String username;
    private String passwordHash;
    private String imageUrl;
    
    
    @OneToMany(mappedBy = "createdBy")
    private List<Beneficiary> beneficiaries;
    @OneToMany(mappedBy = "createdBy")
    private List<Donor> donors;
    @OneToMany(mappedBy = "recordedBy")
    private List<Donation> donations;
    @OneToMany(mappedBy = "performedBy")
    private List<Distribution> distributions;
    
    
}

