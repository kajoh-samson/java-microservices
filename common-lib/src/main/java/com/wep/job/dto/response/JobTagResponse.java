package com.wep.job.dto.response;


import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
public class JobTagResponse {

    private Long id;
    private String name;
    private String slug;
}
