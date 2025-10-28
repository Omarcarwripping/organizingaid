package com.organizingaid.demo.service;
 
 
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import com.organizingaid.demo.entites.Beneficiary;
import com.organizingaid.demo.repositories.BeneficiaryRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BeneficiaryService {

    private final BeneficiaryRepository repo;

    public Beneficiary create(Beneficiary b) { return repo.save(b); }

    public Beneficiary update(Beneficiary b) { return repo.save(b); }

    public void delete(Long id) { repo.deleteById(id); }

    public Beneficiary findById(Long id) { return repo.findById(id).orElseThrow(); }

    public List<Beneficiary> findAll() { return repo.findAll(); }
}
