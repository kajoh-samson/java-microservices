package com.wep.job.dto.response;


import com.wep.job.domain.SkillCategory;
import lombok.*;

import java.time.LocalDateTime;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
@Data
public class JobSkillResponse {

    private Long id;
    private String name;
    private String slug;
    private SkillCategory category;
    private Boolean active = true;
    private LocalDateTime createdAt;
}
