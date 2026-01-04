package com.practice.Learning.dto.requestDTO;


import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.List;
import java.util.UUID;

@Getter
@Setter
@Builder
public class CourseRequestDto {

    private String courseName;
    private String courseDuration;
    private Double courseFees;
    private List<UUID> courseIds;
}
