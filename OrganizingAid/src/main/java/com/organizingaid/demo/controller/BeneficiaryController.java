package com.organizingaid.demo.controller;

 
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.organizingaid.demo.entites.Beneficiary;
import com.organizingaid.demo.repositories.BeneficiaryRepository;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/beneficiaries")
@RequiredArgsConstructor
public class BeneficiaryController {

    private final BeneficiaryRepository repo;

    @GetMapping
    public List<Beneficiary> getAll() {
        return repo.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Beneficiary> getOne(@PathVariable Long id) {
        return repo.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Beneficiary create(@RequestBody Beneficiary b) {
        log.info("Creating beneficiary: {}", b.getFirstName()+" "+b.getLastName());
        return repo.save(b);
    }
    

    @PutMapping("/{id}")
    public ResponseEntity<Beneficiary> update(@PathVariable Long id, @RequestBody Beneficiary updated) {
        return repo.findById(id)
                .map(existing -> {
                    existing.setFirstName(updated.getFirstName());
                    existing.setLastName(updated.getLastName());
                    existing.setNationalId(updated.getNationalId());
                    existing.setPhone(updated.getPhone());
                    repo.save(existing);
                    return ResponseEntity.ok(existing);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        repo.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
