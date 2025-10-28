package com.organizingaid.demo.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.organizingaid.demo.entites.Distribution;

@Repository
public interface DistributionRepository extends JpaRepository<Distribution, Long> {
}