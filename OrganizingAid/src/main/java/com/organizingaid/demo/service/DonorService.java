package com.organizingaid.demo.service;
 

 
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import com.organizingaid.demo.entites.Donor;
import com.organizingaid.demo.repositories.DonorRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DonorService {

    private final DonorRepository repo;

    public Donor create(Donor d) { return repo.save(d); }

    public Donor update(Donor d) { return repo.save(d); }

    public void delete(Long id) { repo.deleteById(id); }

    public Donor findById(Long id) { return repo.findById(id).orElseThrow(); }

    public List<Donor> findAll() { return repo.findAll(); }
}
