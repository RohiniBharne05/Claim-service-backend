package com.insurance.claim.model;

import jakarta.persistence.*;
import java.util.UUID;

@Entity
@Table(name = "claim")
public class Claim {

    @Id
    @GeneratedValue
    @Column(name = "claim_id")
    private UUID claimId;

    @Column(name = "policy_id", nullable = false)
    private UUID policyId;

    @Column(name = "amount", nullable = false)
    private Double amount;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private ClaimStatus status;

    // JPA requires a public or protected no-arg constructor
    public Claim() {}

    // --- Nested enum made PUBLIC so other packages can access it ---
    public enum ClaimStatus {
        SUBMITTED,
        APPROVED,
        REJECTED,
        PAID
    }

    // Getters and Setters
    public UUID getClaimId() {
        return claimId;
    }

    public UUID getPolicyId() {
        return policyId;
    }

    public void setPolicyId(UUID policyId) {
        this.policyId = policyId;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public ClaimStatus getStatus() {
        return status;
    }

    public void setStatus(ClaimStatus status) {
        this.status = status;
    }
}