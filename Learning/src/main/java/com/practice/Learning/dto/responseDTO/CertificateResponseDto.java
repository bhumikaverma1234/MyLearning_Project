package com.practice.Learning.dto.responseDTO;

import lombok.*;

import java.time.LocalDate;
import java.util.UUID;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CertificateResponseDto {

    private UUID id;
    private String certificateName;
    private String issuedBy;
    private LocalDate issuedDate;


}
