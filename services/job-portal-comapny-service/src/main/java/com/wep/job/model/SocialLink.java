package com.wep.job.model;

import com.wep.job.domain.SocialPlateForm;
import jakarta.persistence.Embeddable;
import lombok.*;


@Embeddable
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SocialLink {

    private SocialPlateForm plateForm;
    private String url;

}
