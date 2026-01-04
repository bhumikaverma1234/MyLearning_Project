package com.practice.Learning.dto.requestDTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;


import java.time.LocalDate;
import java.util.List;
import java.util.UUID;


@Data
public class RequestDTO {
    @NotBlank(message = "Name Can't be Blank")
    private String name;

    @NotBlank(message = "Password is required")
    @Size(min = 6, message = "Password must be at least 6 characters")
    private String password;
    @NotNull(message = "DOB is required")
    private LocalDate dob;
    @NotBlank(message = "Address cannot be blank")
    private String adress;

    @NotBlank(message = "Department is required")
    private String dept;
    @Email(message = "Invalid email format")
    @NotBlank(message = "Email is required")
    private String email;
    @NotBlank(message = "Gender is required")
    private String gender;
    @NotBlank(message = "Phone Number is required")
    private String phoneNumber;
    @NotBlank(message = "City is required")
    private String city;
    @NotBlank(message = "Course is required")
    private String course;
    @NotBlank(message = "Guardian name is required")
    private String guardianName;

    @NotBlank(message = "Aadhaar number is required")
    private String addhaarNumber;

    @NotBlank(message = "Permanent address is required")
    private String permanentAddress;

    private String issuedBy;

    private LocalDate issuedDate;
    //OneToMany
    private List<CertificateRequestDto> certificates;

    private List<UUID> courseIds;

}
