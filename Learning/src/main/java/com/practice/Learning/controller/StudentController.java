package com.practice.Learning.controller;

import com.practice.Learning.dto.requestDTO.CertificateRequestDto;
import com.practice.Learning.dto.requestDTO.RequestDTO;
import com.practice.Learning.dto.responseDTO.CertificateResponseDto;
import com.practice.Learning.dto.responseDTO.ResponseDTO;
import com.practice.Learning.dto.responseDTO.StudentPageResponse;
import com.practice.Learning.service.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/student/v1")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;

    //1. getAll()
    //2. getById()
    //3. Create
    //4. update()
    //5.Delete()
    //6. Patch
    //7. getByName()
    //8. getByEmail()
    //9. getByEmail&DOB()

//    @GetMapping("/all")
//    public ResponseEntity<List<ResponseDTO>> getAllStudent(){
//       return new ResponseEntity<>(studentService.findAll(), HttpStatus.OK);
//    }
    @GetMapping("/")
     public StudentPageResponse getAllStudents(
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "5") int size,
        @RequestParam(defaultValue = "name") String sortBy,
        @RequestParam(name = "dir" , defaultValue = "asc") String direction
        )
    {
        return studentService.findAll(page, size , sortBy, direction);
     }

//    @GetMapping("/eager/{id}")
//    public ResponseEntity<ResponseDTO> getStudentEager(
//            @PathVariable UUID id) {
//
//        return ResponseEntity.ok(
//                studentService.getStudentEager(id)
//        );
//    }

    @GetMapping("/eagerly")
    public ResponseEntity<List<ResponseDTO>> getAllEager() {
        return ResponseEntity.ok(studentService.getAllStudentsEager());
    }
    @GetMapping("/eager/{id}")
    public ResponseEntity<ResponseDTO> getStudentEager(@PathVariable UUID id) {
        return ResponseEntity.ok(studentService.getStudentEagerById(id));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ResponseDTO> getById(@PathVariable UUID id){
        return new ResponseEntity<>(studentService.findById(id),HttpStatus.FOUND);
    }

    @PostMapping
    public ResponseEntity<String> addStudent(@RequestBody @Valid  RequestDTO requestDTO){
        studentService.save(requestDTO);
        return new ResponseEntity<>("Student added Successfully",HttpStatus.CREATED);

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable UUID id) {
       studentService.delete(id);
        return ResponseEntity.ok("Student deleted successfully");
    }


    @PutMapping("/{id}")
    public ResponseEntity<String> updateStudent(@PathVariable UUID id ,
                                                @RequestBody @Valid RequestDTO requestDTO){
        studentService.update(id,requestDTO);
         return ResponseEntity.ok("Student updated successfully");

    }

    @PutMapping("/{studentId}/certificates/{certificateId}")
    public ResponseEntity<String> updateCertificate(@PathVariable UUID studentId,
                                                    @PathVariable UUID certificateId,
                                                    @RequestBody CertificateRequestDto certificateRequestDto){

        studentService.updateCertificateById(
                studentId,
                certificateId,
                certificateRequestDto.getCertificateName(),
                certificateRequestDto.getIssuedBy()
        );
        return ResponseEntity.ok("Certificate Updated Successfully");
    }
    @GetMapping("/{studentId}/certificates")
    public ResponseEntity<List<CertificateResponseDto>> getCertificatesByStudent(
            @PathVariable UUID studentId) {

        List<CertificateResponseDto> certificates =
                studentService.getCertificatesByStudent(studentId);

        return ResponseEntity.ok(certificates);
    }


}
