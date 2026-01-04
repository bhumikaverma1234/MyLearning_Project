package com.practice.Learning.dto.responseDTO;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.Set;
import java.util.UUID;


@Data
@NoArgsConstructor
@Builder
@AllArgsConstructor
public class ResponseDTO {

    private UUID id;
    private String name;
    private LocalDate dob;
    private String adress;
    private String dept;
    private String email;
    private String gender;
    private String phoneNumber;
    private String city;
    private String guardianName;
    private Set<CertificateResponseDto> certificates;
    private Set<String> courses;



}
