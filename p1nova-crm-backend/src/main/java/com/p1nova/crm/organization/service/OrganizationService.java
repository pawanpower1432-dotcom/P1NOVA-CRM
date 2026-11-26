package com.p1nova.crm.organization.service;

import com.p1nova.crm.organization.dto.OrganizationRequest;
import com.p1nova.crm.organization.dto.OrganizationResponse;

import java.util.UUID;

public interface OrganizationService {

    OrganizationResponse createOrganization(
            OrganizationRequest request
    );

    OrganizationResponse getOrganizationById(UUID id);

    OrganizationResponse getOrganizationBySlug(String slug);
}