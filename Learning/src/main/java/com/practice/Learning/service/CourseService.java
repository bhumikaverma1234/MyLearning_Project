package com.practice.Learning.service;

import com.practice.Learning.entity.Course;
import com.practice.Learning.repository.CourseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CourseService {

        private final CourseRepository courseRepository;

        public Course save(Course course) {
            return courseRepository.save(course);
        }

        public List<Course> findAll() {
            return courseRepository.findAll();
        }

        public Course findById(UUID id) {
            return courseRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Course not found"));
        }

        public void delete(UUID id) {
            courseRepository.deleteById(id);
        }


}
