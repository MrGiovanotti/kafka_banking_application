package com.mrgiovanotti.repositories;

import com.mrgiovanotti.entities.BankingMovement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BankingMovementRepository extends JpaRepository<BankingMovement, Long> {

}
