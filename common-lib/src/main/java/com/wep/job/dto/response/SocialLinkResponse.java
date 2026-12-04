package com.wep.job.dto.response;

import com.wep.job.domain.SocialPlateForm;
import lombok.*;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SocialLinkResponse {

    private SocialPlateForm plateForm;
    private String url;
}
