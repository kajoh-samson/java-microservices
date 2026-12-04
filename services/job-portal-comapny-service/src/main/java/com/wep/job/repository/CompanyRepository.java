package com.wep.job.repository;

import com.wep.job.domain.CompanyStatus;
import com.wep.job.domain.CompanyType;
import com.wep.job.domain.IndustryType;
import com.wep.job.model.Company;
import jakarta.validation.constraints.Pattern;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface CompanyRepository extends JpaRepository<Company, Long> {

    Optional<Company> findByOwnerId(Long ownerId);
    boolean existsByOwnerId(Long ownerId);
    boolean existsByName(String name);
    boolean existsBySlug(String slug);
    boolean existsByRegistrationNumber(String registrationNumber);


    @Query("select c from Company c where " +
            "(:companyType Is NULL OR c.companyType = :companyType) AND" +
            "(:industryType Is NULL OR c.industryType = :industryType) AND " +
            "(:status Is NULL OR c.status = :status)"
    )
    List<Company> findByFilters(
            @Param("companyType")CompanyType companyType,
            @Param("industryType")IndustryType industryType,
            @Param("status")CompanyStatus status
            );

}
