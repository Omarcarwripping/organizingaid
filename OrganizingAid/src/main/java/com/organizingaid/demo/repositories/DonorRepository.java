package com.organizingaid.demo.repositories;

 
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.organizingaid.demo.entites.Donor;

@Repository
public interface DonorRepository extends JpaRepository<Donor, Long> {
}