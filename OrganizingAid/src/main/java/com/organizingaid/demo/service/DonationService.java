package com.organizingaid.demo.service;

 
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import com.organizingaid.demo.entites.Donation;
import com.organizingaid.demo.repositories.DonationRepository;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class DonationService {

    private final DonationRepository repo;

    public Donation create(Donation d) { return repo.save(d); }

    public Donation update(Donation d) { return repo.save(d); }

    public void delete(Long id) { repo.deleteById(id); }

    public Donation findById(Long id) { return repo.findById(id).orElseThrow(); }

    public List<Donation> findAll() { return repo.findAll(); }

    public BigDecimal getTotalAmount() {
        return repo.findAll().stream()
                .map(Donation::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}
