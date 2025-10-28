package com.organizingaid.demo.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.organizingaid.demo.entites.DistributionBeneficiary;

@Repository
public interface DistributionBeneficiaryRepository extends JpaRepository<DistributionBeneficiary, Long> {
	
}
