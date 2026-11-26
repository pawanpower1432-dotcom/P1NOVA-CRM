package com.p1nova.crm.organization.dto;

import com.p1nova.crm.organization.enums.OrganizationStatus;

import java.time.Instant;
import java.util.UUID;

public record OrganizationResponse(

        UUID id,
        String name,
        String slug,
        String email,
        String phone,
        OrganizationStatus status,
        Instant createdAt,
        Instant updatedAt

) {
}