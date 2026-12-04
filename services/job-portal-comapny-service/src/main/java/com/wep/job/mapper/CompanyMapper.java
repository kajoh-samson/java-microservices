package com.wep.job.mapper;

import com.wep.job.dto.response.CompanyResponse;
import com.wep.job.dto.response.SocialLinkResponse;
import com.wep.job.model.Company;
import com.wep.job.model.SocialLink;


import java.util.Collections;
import java.util.List;

public class CompanyMapper {


    public static  SocialLinkResponse toSocialLinkResponse(SocialLink socialLinks) {
        return SocialLinkResponse.builder()
                .plateForm(socialLinks.getPlateForm())
                .url(socialLinks.getUrl())
                .build();
    }

    public static CompanyResponse toResponse(Company company) {

        List<SocialLinkResponse> socialLinks =
                company.getSocialLinks() == null ? Collections.emptyList() :
                company.getSocialLinks().stream()
                        .map(CompanyMapper::toSocialLinkResponse)
                        .toList();

        return CompanyResponse.builder()
                .id(company.getId())
                .name(company.getName())
                .slug(company.getSlug())
                .tagline(company.getTagline())
                .description(company.getDescription())
                .logoUrl(company.getLogoUrl())
                .coverImageUrl(company.getCoverImageUrl())
                .website(company.getWebsite())
                .email(company.getEmail())
                .phone(company.getPhone())
                .foundedYear(company.getFoundedYear())
                .companySize(company.getCompanySize())
                .companyType(company.getCompanyType())
                .industryType(company.getIndustryType())
                .companyStatus(company.getStatus())
                .active(company.getActive())
                .ownerId(company.getOwnerId())
                .socialLinkResponses(socialLinks)
                .createdAt(company.getCreatedAt())
                .updatedAt(company.getUpdatedAt())
                .build();
    }
}
