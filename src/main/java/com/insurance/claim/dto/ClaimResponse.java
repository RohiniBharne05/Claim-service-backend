package com.insurance.claim.dto;

import java.util.UUID;

//Data sent back to client
public class ClaimResponse {

 private UUID claimId;
 private String status;

 public ClaimResponse(UUID claimId, String status) {
     this.claimId = claimId;
     this.status = status;
 }

 public UUID getClaimId() {
     return claimId;
 }

 public String getStatus() {
     return status;
 }
}

