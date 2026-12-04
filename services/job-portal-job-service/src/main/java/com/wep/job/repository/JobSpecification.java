package com.wep.job.repository;

import com.wep.job.domain.JobStatus;
import com.wep.job.model.Job;
import com.wep.job.payload.JobSearchRequest;
import jakarta.persistence.criteria.Path;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;


public class JobSpecification {

    private  JobSpecification() {
    }

    public static Specification<Job> build(JobSearchRequest request) {
        return (root, query, cb)->{
            List<Predicate> predicates = new ArrayList<>();

            predicates.add(cb.isTrue(root.get("active")));

            JobStatus status = request.getStatus() != null ? request.getStatus() : JobStatus.OPEN;
            predicates.add(cb.equal(root.get("status"), status));

            if (request.getJobType() != null) {
                predicates.add(cb.equal(root.get("jobType"), request.getJobType()));
            }
            if(request.getWorkMode()!=null) {
                predicates.add(cb.equal(root.get("workMode"), request.getWorkMode()));
            }

            if (request.getExperienceLevel()!=null) {
                predicates.add(cb.equal(root.get("experienceLevel"), request.getExperienceLevel()));
            }

            if (request.getCompanyId()!=null) {
                predicates.add(cb.equal(root.get("companyId"), request.getCompanyId()));
            }

            if (request.getCategoryId()!=null) {
                predicates.add(cb.equal(root.get("category"), request.getCategoryId()));
            }

            if (request.getLocation()!=null && !request.getLocation().isBlank()) {
                String pattern = "%" + request.getLocation().toLowerCase() + "%";
                Path<String> city = root.get("location").get("city");
                Path<String> state = root.get("location").get("state");
                Path<String> country = root.get("location").get("country");
                predicates.add(cb.or(
                        cb.like(cb.lower(city), pattern),
                        cb.like(cb.lower(country), pattern),
                        cb.like(cb.lower(state), pattern)
                ));
            }

            if (request.getMinSalary()!=null) {
                predicates.add(cb.greaterThanOrEqualTo(root.get("salaryRange")
                        .get("maxSalary"), request.getMinSalary()));
            }

            if (request.getMaxSalary()!=null) {
                predicates.add(cb.lessThanOrEqualTo(root.get("salaryRange")
                        .get("minSalary"), request.getMaxSalary()));
            }

            if (request.getMinOpenings() != null){
                predicates.add(cb.greaterThanOrEqualTo(root.get("Openings"),
                        request.getMinOpenings()));
            }

            if (request.getMaxOpenings() != null){
                predicates.add(cb.lessThanOrEqualTo(root.get("Openings"),
                        request.getMaxOpenings()));
            }
            /// to do for filter tags, skills
            return cb.and(predicates.toArray(new Predicate[predicates.size()]));
        };
    }
}
