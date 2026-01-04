package com.practice.Learning.dto.responseDTO;


import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@Builder
public class CourseResponseDto {

    private UUID id;
    private String courseName;
    private String courseDuration;
    private Double fees;
}
