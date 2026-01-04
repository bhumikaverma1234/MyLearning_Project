package com.practice.Learning.dto.requestDTO;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@Builder
public class CertificateRequestDto {

    private String certificateName;
    private String issuedBy;
    private LocalDate issuedDate;

}
