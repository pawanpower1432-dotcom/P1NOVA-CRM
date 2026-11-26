package com.p1nova.crm.organization.service.impl;

import com.p1nova.crm.organization.dto.OrganizationRequest;
import com.p1nova.crm.organization.dto.OrganizationResponse;
import com.p1nova.crm.organization.entity.Organization;
import com.p1nova.crm.organization.repository.OrganizationRepository;
import com.p1nova.crm.organization.service.OrganizationService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.p1nova.crm.common.exception.ResourceNotFoundException;
import com.p1nova.crm.common.exception.DuplicateResourceException;

import java.util.UUID;

@Service
@Transactional(readOnly = true)
public class OrganizationServiceImpl implements OrganizationService {

    private final OrganizationRepository organizationRepository;

    public OrganizationServiceImpl(
            OrganizationRepository organizationRepository
    ) {
        this.organizationRepository = organizationRepository;
    }

    @Override
    @Transactional
    public OrganizationResponse createOrganization(
            OrganizationRequest request
    ) {
        String normalizedSlug = request.slug()
                .trim()
                .toLowerCase();

        if (organizationRepository.existsBySlug(normalizedSlug)) {
            throw new DuplicateResourceException(
                    "Organization slug already exists"
            );
        }

        Organization organization = new Organization(
                request.name().trim(),
                normalizedSlug,
                request.email(),
                request.phone()
        );

        Organization savedOrganization =
                organizationRepository.save(organization);

        return mapToResponse(savedOrganization);
    }

    @Override
    public OrganizationResponse getOrganizationById(UUID id) {

        Organization organization = organizationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Organization not found"
                ));

        return mapToResponse(organization);
    }

    @Override
    public OrganizationResponse getOrganizationBySlug(String slug) {

        Organization organization = organizationRepository
                .findBySlug(slug.trim().toLowerCase())
                .orElseThrow(() -> new IllegalArgumentException(
                        "Organization not found"
                ));

        return mapToResponse(organization);
    }

    private OrganizationResponse mapToResponse(
            Organization organization
    ) {
        return new OrganizationResponse(
                organization.getId(),
                organization.getName(),
                organization.getSlug(),
                organization.getEmail(),
                organization.getPhone(),
                organization.getStatus(),
                organization.getCreatedAt(),
                organization.getUpdatedAt()
        );
    }
}