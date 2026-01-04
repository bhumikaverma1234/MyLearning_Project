package com.practice.Learning.controller;

import com.practice.Learning.dto.responseDTO.CourseResponseDto;
import com.practice.Learning.entity.Course;
import com.practice.Learning.service.CourseService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@Controller
@RequiredArgsConstructor
@RequestMapping("/course/v1")
public class CourseController {


        private final CourseService courseService;

        @PostMapping
        public ResponseEntity<CourseResponseDto> addCourse(@RequestBody Course course) {
            Course saved = courseService.save(course);
            return ResponseEntity.ok(
                    CourseResponseDto.builder()
                            .id(saved.getId())
                            .courseName(saved.getCourseName())
                            .courseDuration(saved.getCourseDuration())
                            .fees(saved.getFees())
                            .build()
            );
        }

        @GetMapping
        public ResponseEntity<List<CourseResponseDto>> getAllCourses() {

            List<CourseResponseDto> response = courseService.findAll()
                    .stream()
                    .map(course -> CourseResponseDto.builder()
                            .id(course.getId())
                            .courseName(course.getCourseName())
                            .courseDuration(course.getCourseDuration())
                            .fees(course.getFees())
                            .build())
                    .toList();

            return ResponseEntity.ok(response);
        }



    @GetMapping("/{id}")
        public ResponseEntity<CourseResponseDto> getCourseById(@PathVariable UUID id) {
            Course course = courseService.findById(id);

            CourseResponseDto response = CourseResponseDto.builder()
                    .id(course.getId())
                    .courseName(course.getCourseName())
                    .courseDuration(course.getCourseDuration())
                    .fees(course.getFees())
                    .build();

            return ResponseEntity.ok(response);
        }


        @DeleteMapping("/{id}")
        public ResponseEntity<String> deleteCourse(@PathVariable UUID id) {
            courseService.delete(id);
            return ResponseEntity.ok("Course deleted successfully");
        }


}
