package com.practice.Learning.repository;

import com.practice.Learning.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface StudentRepository extends JpaRepository<Student, UUID> {
    @Query("""
    SELECT DISTINCT s
    FROM Student s
    LEFT JOIN FETCH s.studentProfileEntity
    LEFT JOIN FETCH s.courses
    LEFT JOIN FETCH s.certificates
""")
    List<Student> findAllEager();

    @Query("""
        SELECT DISTINCT s
        FROM Student s
        LEFT JOIN FETCH s.studentProfileEntity
        LEFT JOIN FETCH s.courses
        LEFT JOIN FETCH s.certificates
        WHERE s.id = :id
    """) // n+1 QUERY OPTIMIZATION
    Optional<Student> findByIdEager(@Param("id") UUID id);
}



//    @Query(
//            value = """
//        SELECT
//            s.id AS student_id,
//            s.name AS student_name,
//            s.dob,
//            s.adress,
//            s.dept,
//            s.email,
//            s.gender,
//            s.phone_number,
//            s.city,
//
//            sp.guardian_name,
//            sp.aadhaar_number,
//            sp.permanent_address,
//
//            c.course_name,
//            c.course_duration,
//            c.fees,
//
//            cert.certificate_name,
//            cert.issued_by,
//            cert.issued_date
//        FROM student s
//        LEFT JOIN student_profile sp ON s.profile_id = sp.id
//        LEFT JOIN student_courses sc ON s.id = sc.student_id
//        LEFT JOIN course c ON sc.course_id = c.id
//        LEFT JOIN certificate cert ON s.id = cert.student_id
//        WHERE s.id = :studentId
//      """,
//            nativeQuery = true
//    )
//    List<Object[]> fetchStudentEager(@Param("studentId") UUID studentId);


