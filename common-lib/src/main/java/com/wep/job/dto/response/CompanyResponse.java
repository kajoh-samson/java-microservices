package com.wep.job.dto.response;

import com.wep.job.domain.CompanySize;
import com.wep.job.domain.CompanyStatus;
import com.wep.job.domain.CompanyType;
import com.wep.job.domain.IndustryType;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CompanyResponse {

    private Long id;
    private String name;
    private String slug;
    private String tagline;
    private String description;
    private String logoUrl;
    private String coverImageUrl;
    private String website;
    private String email;
    private String phone;
    private Integer foundedYear;

    private CompanySize  companySize;
    private CompanyType companyType;
    private IndustryType industryType;
    private CompanyStatus companyStatus;
    private Boolean active;

    private Long ownerId;

    private List<SocialLinkResponse> socialLinkResponses;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private LocalDateTime verifiedAt;


}
