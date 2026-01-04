package com.practice.Learning.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;

@Entity
@Table(name = "student")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Student {

   @Id
   @GeneratedValue(strategy = GenerationType.UUID)
   private UUID id;
   private String name;
   private LocalDate dob;
   private String adress;
   private String dept;
   private String email;
   private String gender;
   private String phoneNumber;
   private String city;

   @OneToOne( cascade = CascadeType.ALL,orphanRemoval = true)
   @JoinColumn(name = "profile_id")
   private StudentProfile studentProfileEntity;

   @OneToMany(mappedBy = "student", cascade = CascadeType.ALL, fetch = FetchType.EAGER, orphanRemoval = true)
   // @JsonManagedReference
   private Set<Certificate> certificates = new HashSet<>();

   @ManyToMany()
   @JoinTable(
           name = "student_courses",
           joinColumns =  @JoinColumn(name = "student_id"),
           inverseJoinColumns = @JoinColumn(name = "course_id")

   )

   private Set<Course> courses = new HashSet<>();
}
