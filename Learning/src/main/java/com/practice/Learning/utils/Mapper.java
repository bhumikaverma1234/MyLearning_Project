package com.practice.Learning.utils;

import com.practice.Learning.dto.requestDTO.CertificateRequestDto;
import com.practice.Learning.dto.requestDTO.RequestDTO;
import com.practice.Learning.dto.responseDTO.CertificateResponseDto;
import com.practice.Learning.dto.responseDTO.ResponseDTO;
import com.practice.Learning.entity.Certificate;
import com.practice.Learning.entity.Student;
import com.practice.Learning.entity.StudentProfile;
import org.springframework.stereotype.Component;
import java.util.*;

import java.util.stream.Collectors;


@Component
public class Mapper {

    public ResponseDTO entityToDto(Student studentEntity) {

        String guardianName = null;
        if (studentEntity.getStudentProfileEntity() != null) {
            guardianName = studentEntity.getStudentProfileEntity().getGuardianName();
        }

        // Certificates mapping
        Set<CertificateResponseDto> certificateDTOs = null;
        if (studentEntity.getCertificates() != null && !studentEntity.getCertificates().isEmpty()) {
            certificateDTOs = studentEntity.getCertificates()
                    .stream()
                    .map(cert -> CertificateResponseDto.builder()
                            .id(cert.getId())
                            .certificateName(cert.getCertificateName())
                            .issuedBy(cert.getIssuedBy())
                            .issuedDate(cert.getIssuedDate())
                            .build()
                    )
                    .collect(Collectors.toSet());
        }

        // Courses mapping
        Set<String> courses = null;
        if (studentEntity.getCourses() != null && !studentEntity.getCourses().isEmpty()) {
            courses = studentEntity.getCourses()
                    .stream()
                    .map(course -> course.getCourseName())
                    .collect(Collectors.toSet());
        }

        // Build DTO
        return ResponseDTO.builder()
                .id(studentEntity.getId())
                .name(studentEntity.getName())
                .dob(studentEntity.getDob())
                .adress(studentEntity.getAdress())
                .dept(studentEntity.getDept())
                .email(studentEntity.getEmail())
                .gender(studentEntity.getGender())
                .phoneNumber(studentEntity.getPhoneNumber())
                .city(studentEntity.getCity())
                .guardianName(guardianName)
                .certificates(certificateDTOs)
                .courses(courses)
                .build();
    }

    public Student dtoToEntity(RequestDTO dto) {

        Student student = new Student();
        student.setName(dto.getName());
        student.setDob(dto.getDob());
        student.setAdress(dto.getAdress());
        student.setDept(dto.getDept());
        student.setEmail(dto.getEmail());
        student.setGender(dto.getGender());
        student.setPhoneNumber(dto.getPhoneNumber());
        student.setCity(dto.getCity());

        //Student Profile
        StudentProfile profile = new StudentProfile();
        profile.setGuardianName(dto.getGuardianName());
        profile.setAadhaarNumber(dto.getAddhaarNumber());
        profile.setPermanentAddress(dto.getPermanentAddress());

        student.setStudentProfileEntity(profile);

        // Certificates
        Set<Certificate> certificates = new HashSet<>();

        if(dto.getCertificates()!=null){
            certificates = dto.getCertificates()
                    .stream()
                    .map(certificate -> Certificate.builder()
                            .certificateName(certificate.getCertificateName())
                            .issuedDate(certificate.getIssuedDate())
                            .issuedBy(certificate.getIssuedBy())
                            .student(student)
                            .build())
                    .collect(Collectors.toSet());
        }
        student.setCertificates(certificates);


//        if (dto.getCertificates() != null) {
//            for (CertificateRequestDto certDto : dto.getCertificates()) {
//
//                Certificate cert = new Certificate();
//                cert.setCertificateName(certDto.getCertificateName());
//                cert.setIssuedBy(certDto.getIssuedBy());
//                cert.setIssuedDate(certDto.getIssuedDate());
//                cert.setStudent(student);
//
//                certificates.add(cert);
//            }
//        }

//        student.setCertificates(certificates);

        return student;
    }
}




