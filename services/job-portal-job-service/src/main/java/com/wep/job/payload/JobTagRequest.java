package com.wep.job.payload;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
public class JobTagRequest {

    @NotBlank(message = "Tag name is required")
    @Size(max = 100, message = "Name must not exceed 100 characters")
    private String name;
}
