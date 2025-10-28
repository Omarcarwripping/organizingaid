package com.organizingaid.demo.repositories;

 
import org.springframework.data.jpa.repository.JpaRepository;

import com.organizingaid.demo.entites.Beneficiary;

public interface BeneficiaryRepository extends JpaRepository<Beneficiary, Long> {
}