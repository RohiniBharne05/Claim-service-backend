package com.insurance.claim.repository;

import com.insurance.claim.model.Claim;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

// Handles database operations
public interface ClaimRepository extends JpaRepository<Claim, UUID> {
	
}
