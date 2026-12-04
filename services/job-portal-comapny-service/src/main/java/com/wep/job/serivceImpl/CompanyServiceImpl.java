package com.wep.job.serivceImpl;

import com.wep.job.domain.CompanyStatus;
import com.wep.job.domain.CompanyType;
import com.wep.job.domain.IndustryType;
import com.wep.job.dto.request.CompanyRequest;
import com.wep.job.dto.response.CompanyResponse;
import com.wep.job.dto.response.SocialLinkResponse;
import com.wep.job.mapper.CompanyMapper;
import com.wep.job.model.Company;
import com.wep.job.model.SocialLink;
import com.wep.job.repository.CompanyRepository;
import com.wep.job.service.CompanyService;
import jakarta.validation.constraints.NotBlank;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;


@Service
@RequiredArgsConstructor
public class CompanyServiceImpl implements CompanyService {

    private final CompanyRepository companyRepository;


    @Override
    public CompanyResponse createCompany(Long ownerId, CompanyRequest req) throws Exception {

        if (companyRepository.existsById(ownerId)) {
            throw new Exception("You already have a company");
        }
        if (companyRepository.existsByName(req.getName())) {
            throw new Exception("Company already exists");
        }
        if (req.getRegistrationNumber() != null &&
                companyRepository.existsByRegistrationNumber(req.getRegistrationNumber())) {
            throw new Exception("Registration number already exists");
        }

        String slug = generateUniqueSlug(req.getName());

        Company company = Company.builder()
                .name(req.getName())
                .slug(slug)
                .tagline(req.getTagline())
                .description(req.getDescription())
                .logoUrl(req.getLogoUrl())
                .coverImageUrl(req.getCoverImageUrl())
                .website(req.getWebsite())
                .phone(req.getPhone())
                .foundedYear(req.getFoundedYear())
                .companySize(req.getCompanySize())
                .companyType(req.getCompanyType())
                .industryType(req.getIndustryType())
                .registrationNumber(req.getRegistrationNumber())
                .ownerId(ownerId)
                .socialLinks(mapSocialLinks(req.getSocialLinks()))
                .build();

        Company savedCompany = companyRepository.save(company);
        return CompanyMapper.toResponse(savedCompany);
    }

    private List<SocialLink> mapSocialLinks(List<SocialLinkResponse> socialLinks) {

        if (socialLinks == null || socialLinks.isEmpty()) {
            return new ArrayList<SocialLink>();
        }
        return socialLinks.stream()
                .map(e -> SocialLink.builder()
                        .plateForm(e.getPlateForm())
                        .url(e.getUrl())
                        .build())
                .collect(Collectors.toList());
    }

    private String generateUniqueSlug(
            @NotBlank(message = "company Name is Required") String name) {
        String base = name.toLowerCase()
                .replaceAll("[^a-z0-9\\s-]", "")
                .trim().replaceAll("[\\s-]", "-");

        if (!companyRepository.existsBySlug(base)) {
            return base;
        }
        int counter = 1;

        while (companyRepository.existsBySlug(base + "-" + counter)) {
            counter++;
        }
        return base + "-" + counter;
    }

    @Override
    public CompanyResponse getCompanyById(Long id) throws Exception {
        Company company = companyRepository.findById(id).orElseThrow(
                () -> new Exception("Company not found with this Id")
        );
        return CompanyMapper.toResponse(company);

    }

    @Override
    public CompanyResponse getMyCompany(Long ownerId) throws Exception {
        Company company = companyRepository.findById(ownerId).orElseThrow(
                () -> new Exception("Company does not exists with this ownerId")
        );
        return CompanyMapper.toResponse(company);
    }

    @Override
    public List<CompanyResponse> getAllCompanies(CompanyType companyType,
                                                 IndustryType industryType,
                                                 CompanyStatus status) {

        return companyRepository.findByFilters(
                        companyType, industryType, status
                ).stream().map(CompanyMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public CompanyResponse updateCompany(Long companyId,
                                         Long ownerId,
                                         CompanyRequest req) throws Exception {
        Company company = getCompanyEntityById(companyId);
        if (!company.getName().equals(req.getName()) &&
                companyRepository.existsByName(req.getName())) {
            throw new Exception("Company already exists");
        }
        if (req.getRegistrationNumber() != null
                && !req.getRegistrationNumber().equals(company.getRegistrationNumber())
                && !companyRepository.existsByRegistrationNumber(req.getRegistrationNumber())) {
            throw new Exception("Registration number does not exists");
        }

        company.setName(req.getName());
        company.setTagline(req.getTagline());
        company.setDescription(req.getDescription());
        company.setLogoUrl(req.getLogoUrl());
        company.setCoverImageUrl(req.getCoverImageUrl());
        company.setWebsite(req.getWebsite());
        company.setEmail(req.getEmail());
        company.setPhone(req.getPhone());
        company.setFoundedYear(req.getFoundedYear());
        company.setCompanySize(req.getCompanySize());
        company.setCompanyType(req.getCompanyType());
        company.setIndustryType(req.getIndustryType());
        company.setRegistrationNumber(req.getRegistrationNumber());
        company.setSocialLinks(mapSocialLinks(req.getSocialLinks()));

        return CompanyMapper.toResponse(companyRepository.save(company));
    }

    @Override
    public CompanyResponse verifyCompany(Long companyId) throws Exception {
        Company company = getCompanyEntityById(companyId);
        company.setStatus(CompanyStatus.ACTIVE);
        company.setVerified(true);
        return CompanyMapper.toResponse(companyRepository.save(company));
    }

    @Override
    public void deleteCompany(Long companyId, Long ownerId) throws Exception {
        Company company = getCompanyEntityById(companyId);
        assertOwner(company, ownerId);
        companyRepository.delete(company);

    }

    private void assertOwner(Company company, Long ownerId) throws Exception {
        if (!company.getOwnerId().equals(ownerId)) {
            throw new Exception("You are not the owner of this company");
        }
    }

    @Override
    public CompanyResponse deactivateCompany(Long companyId) throws Exception {
        Company company = getCompanyEntityById(companyId);
        company.setStatus(CompanyStatus.SUSPENDED);
        company.setVerified(false);
        return CompanyMapper.toResponse(companyRepository.save(company));
    }

    @Override
    public Company getCompanyEntityById(Long id) throws Exception {
        return companyRepository.findById(id).orElseThrow(
                () -> new Exception("Company not found with this Id")
        );
    }
}
