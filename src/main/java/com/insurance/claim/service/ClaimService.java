package com.insurance.claim.service;

import com.insurance.claim.dto.*;
import com.insurance.claim.model.Claim;
import com.insurance.claim.repository.ClaimRepository;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class ClaimService {

    private final ClaimRepository claimRepository;

    public ClaimService(ClaimRepository claimRepository) {
        this.claimRepository = claimRepository;
    }

    // USER: Create Claim
    public ClaimResponse createClaim(ClaimRequest request) {

        Claim claim = new Claim();
        claim.setPolicyId(request.getPolicyId());
        claim.setAmount(request.getAmount());
        claim.setStatus(Claim.ClaimStatus.SUBMITTED);

        Claim saved = claimRepository.save(claim);

        return new ClaimResponse(saved.getClaimId(), saved.getStatus().name());
    }

    // USER or ADMIN: View Claim
    public ClaimResponse viewClaim(UUID claimId) {

        Claim claim = claimRepository.findById(claimId)
                .orElseThrow(() -> new RuntimeException("Claim not found"));

        return new ClaimResponse(claim.getClaimId(), claim.getStatus().name());
    }

    // ADMIN: Change Status
    public ClaimResponse changeStatus(ClaimStatusRequest request) {

        Claim claim = claimRepository.findById(request.getClaimId())
                .orElseThrow(() -> new RuntimeException("Claim not found"));

        if (request.getStatus().equalsIgnoreCase("APPROVED")) {
            claim.setStatus(Claim.ClaimStatus.APPROVED);
        } else if (request.getStatus().equalsIgnoreCase("REJECTED")) {
            claim.setStatus(Claim.ClaimStatus.REJECTED);
        } else {
            throw new RuntimeException("Invalid Status");
        }

        claimRepository.save(claim);

        return new ClaimResponse(claim.getClaimId(), claim.getStatus().name());
    }
}
