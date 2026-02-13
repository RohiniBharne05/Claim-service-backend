package com.insurance.claim.controller;

import com.insurance.claim.dto.*;
import com.insurance.claim.service.ClaimService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/claims")
//@CrossOrigin(origins = "*")
public class ClaimController {

    private final ClaimService claimService;

    public ClaimController(ClaimService claimService) {
        this.claimService = claimService;
    }

    // USER: Create Claim
    @PreAuthorize("hasRole('USER')")
    @PostMapping("/create")
    public ClaimResponse createClaim(@RequestBody ClaimRequest request) {
        return claimService.createClaim(request);
    }

    // USER & ADMIN: View Claim
    @PreAuthorize("hasAnyRole('USER','ADMIN')")
    @PostMapping("/view")
    public ClaimResponse viewClaim(@RequestBody ClaimRequest request) {
        return claimService.viewClaim(request.getClaimId());
    }

    // ADMIN: Change Status
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/change-status")
    public ClaimResponse changeStatus(@RequestBody ClaimStatusRequest request) {
        return claimService.changeStatus(request);
    }
}