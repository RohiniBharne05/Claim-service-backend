package com.insurance.claim.dto;

import java.util.UUID;

public class ClaimStatusRequest {

    private UUID claimId;
    private String status;

    public UUID getClaimId() {
        return claimId;
    }

    public void setClaimId(UUID claimId) {
        this.claimId = claimId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}