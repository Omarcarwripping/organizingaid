package com.organizingaid.demo.service;

 
 
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import com.organizingaid.demo.entites.DistributionBeneficiary;
import com.organizingaid.demo.repositories.DistributionBeneficiaryRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DistributionBeneficiaryService {

    private final DistributionBeneficiaryRepository repo;

    public DistributionBeneficiary create(DistributionBeneficiary db) { return repo.save(db); }

    public DistributionBeneficiary update(DistributionBeneficiary db) { return repo.save(db); }

    public void delete(Long id) { repo.deleteById(id); }

    public DistributionBeneficiary findById(Long id) { return repo.findById(id).orElseThrow(); }

    public List<DistributionBeneficiary> findAll() { return repo.findAll(); }
}
