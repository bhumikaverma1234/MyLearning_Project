package com.practice.Learning.service;

import com.practice.Learning.dto.requestDTO.RequestDTO;
import com.practice.Learning.dto.responseDTO.CertificateResponseDto;
import com.practice.Learning.dto.responseDTO.StudentPageResponse;
import com.practice.Learning.entity.Course;
import com.practice.Learning.repository.CourseRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import com.practice.Learning.dto.responseDTO.ResponseDTO;
import com.practice.Learning.entity.Certificate;
import com.practice.Learning.entity.Student;
import com.practice.Learning.repository.CertificateRepository;
import com.practice.Learning.repository.StudentRepository;
import com.practice.Learning.utils.Mapper;
import com.practice.Learning.validation.StudentNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class StudentService {

    private final StudentRepository studentRepository;
    private final CertificateRepository certificateRepository;
    private final Mapper mapper;
    private  final CourseRepository courseRepository;

    public StudentPageResponse findAll(int page, int size, String sortBy , String direction) {
        Sort sort = direction.equalsIgnoreCase("asc")
                ? Sort.by(sortBy).ascending()
                : Sort.by(sortBy).descending();

        Pageable pageable = PageRequest.of(page, size, sort);
        Page<Student> studentPage = studentRepository.findAll(pageable);

        List<ResponseDTO> students = studentPage.getContent()
                .stream()
                .map(mapper::entityToDto)
                .toList();

        return StudentPageResponse.builder()
                .content(students)
                .currentPage(studentPage.getNumber())
                .totalPages(studentPage.getTotalPages())
                .pageSize(studentPage.getSize())
                .currentPageElements(studentPage.getNumberOfElements())
                .totalElements(studentPage.getTotalElements())
                .build();
    }
    public ResponseDTO getStudentEagerById(UUID id) {
        Student student = studentRepository.findByIdEager(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        return mapper.entityToDto(student);
    }
    public List<ResponseDTO> getAllStudentsEager() {
        return studentRepository.findAllEager()
                .stream()
                .map(mapper::entityToDto)
                .toList();
    }

    public ResponseDTO findById(UUID id) {
        Student studentEntity = studentRepository.findById(id).orElseThrow(() -> new StudentNotFoundException("Student Not Found By : " + id));
       return mapper.entityToDto(studentEntity);
    }
    public ResponseDTO save(RequestDTO requestDTO) {

        // Convert DTO to Entity
        Student student = mapper.dtoToEntity(requestDTO);

        // Handle courses if provided
        if (requestDTO.getCourseIds() != null && !requestDTO.getCourseIds().isEmpty()) {
            List<Course> courseList = courseRepository.findAllById(requestDTO.getCourseIds());
            Set<Course> courses = new HashSet<>(courseList);
            student.setCourses(courses);
        }

        // Save entity
        Student saved = studentRepository.save(student);

        // Build ResponseDTO using builder directly (optional, instead of mapper)
        ResponseDTO responseDTO = ResponseDTO.builder()
                .id(saved.getId())
                .name(saved.getName())
                .dob(saved.getDob())
                .adress(saved.getAdress())
                .dept(saved.getDept())
                .email(saved.getEmail())
                .gender(saved.getGender())
                .phoneNumber(saved.getPhoneNumber())
                .city(saved.getCity())
                .guardianName(saved.getStudentProfileEntity() != null ?
                        saved.getStudentProfileEntity().getGuardianName() : null)
                .certificates(saved.getCertificates() != null ?
                        saved.getCertificates().stream()
                                .map(cert -> CertificateResponseDto.builder()
                                        .id(cert.getId())
                                        .certificateName(cert.getCertificateName())
                                        .issuedBy(cert.getIssuedBy())
                                        .issuedDate(cert.getIssuedDate())
                                        .build())
                                .collect(Collectors.toSet())
                        : null)
                .courses(saved.getCourses() != null ?
                        saved.getCourses().stream()
                                .map(Course::getCourseName)
                                .collect(Collectors.toSet())
                        : null)
                .build();

        return responseDTO;
    }


    public void delete(UUID id) {
        Student studentEntity = studentRepository.findById(id).orElseThrow(() -> new StudentNotFoundException("Student not found by this" + id));
        studentRepository.delete(studentEntity);
    }

    public void update(UUID id, RequestDTO studentEntity) {
        Student existing = studentRepository.findById(id).orElseThrow(() -> new StudentNotFoundException("User Not Found with id : " + id));
        existing.setName(studentEntity.getName());
        existing.setDept(studentEntity.getDept());
        existing.setDob(studentEntity.getDob());
        existing.setAdress(studentEntity.getAdress());
        existing.setGender(studentEntity.getGender());
        existing.setPhoneNumber(studentEntity.getPhoneNumber());
        existing.setCity(studentEntity.getCity());
        studentRepository.save(existing);
    }

    public void updateCertificateById(UUID studentId , UUID certificateId, String certificateName , String issuedBy){

        Student student = studentRepository.findById(studentId).orElseThrow(() -> new StudentNotFoundException("Student not found with id : " + studentId));

        Certificate certificate = certificateRepository.findById(certificateId).orElseThrow(() -> new RuntimeException("Certificate not found with id : " + certificateId));

        if(!certificate.getStudent().getId().equals(student.getId())) {
            throw new RuntimeException("Certificate does not belong to this student");
        }
           certificate.setCertificateName(certificateName);
            certificate.setIssuedBy(issuedBy);

            certificateRepository.save(certificate);

    }


    @Transactional
    public List<CertificateResponseDto> getCertificatesByStudent(UUID studentId) {

        Student student = studentRepository.findById(studentId)
                .orElseThrow(() ->
                        new StudentNotFoundException("Student not found with id: " + studentId));

        return student.getCertificates()
                .stream()
                .map(cert -> {
                    CertificateResponseDto dto = new CertificateResponseDto();
                    dto.setId(cert.getId());
                    dto.setCertificateName(cert.getCertificateName());
                    dto.setIssuedBy(cert.getIssuedBy());
                    dto.setIssuedDate(cert.getIssuedDate());
                    return dto;
                })
                .toList();
    }
    public void updateStudentCourses(UUID studentId, List<UUID> courseIds) {

        Student student = studentRepository.findById(studentId)
                .orElseThrow(() ->
                        new StudentNotFoundException("Student not found with id : " + studentId));

        List<Course> courses = courseRepository.findAllById(courseIds);

        student.setCourses((Set<Course>) courses);

        studentRepository.save(student);
    }



}
