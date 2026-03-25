package com.bank.crudOperations.Repository;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import com.bank.crudOperations.Entity.entity;

public interface Repository extends JpaRepository<entity, Integer> {
	Optional<entity> findByNameAndPin(String name, String pin);

}