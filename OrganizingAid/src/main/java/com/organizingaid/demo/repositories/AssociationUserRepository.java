package com.organizingaid.demo.repositories;

 
import org.springframework.data.jpa.repository.JpaRepository;

import com.organizingaid.demo.entites.AssociationUser;

import java.util.Optional;

public interface AssociationUserRepository extends JpaRepository<AssociationUser, Long> {
    Optional<AssociationUser> findByUsername(String username);
}