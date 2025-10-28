package com.organizingaid.demo.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.organizingaid.demo.entites.Donation;

@Repository
public interface DonationRepository extends JpaRepository<Donation, Long> {
}