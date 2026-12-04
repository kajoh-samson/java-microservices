package com.wep.job.dto.request;

import com.wep.job.domain.CompanySize;

import com.wep.job.domain.CompanyType;
import com.wep.job.domain.IndustryType;
import com.wep.job.dto.response.SocialLinkResponse;
import jakarta.validation.constraints.*;
import lombok.*;

import java.util.List;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CompanyRequest {

    @NotBlank(message = "company Name is Required")
    private String name;

    private String tagline;
    private String description;
    private String logoUrl;
    private String coverImageUrl;

    @Pattern(regexp = "^(https?://).*", message = "website must be a valid url")
    private String website;

    @Email(message = "Company email must be valid")
    private String email;
    private String phone;


    @Min(value = 1000, message = "Founded year seems too old")
    @Max(value = 2100, message = "Founded year is invalid")
    private Integer foundedYear;

    @NotNull(message = "Company size is required")
    private CompanySize companySize;

    @NotNull(message = "Company type is required")
    private CompanyType companyType;

    @NotNull(message = "Industry type is required")
    private IndustryType industryType;

//    @NotNull(message = "Company Status type is required")
//    private CompanyStatus companyStatus;
    private String registrationNumber;

    private List<SocialLinkResponse> socialLinks;

}
