package com.example.onetoone;

import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface StudentRepository extends JpaRepository<Student,UUID> {
    @Query(value = "SELECT * FROM student ORDER BY age", nativeQuery = true)
    List<Student> findAllAndOrderByLastName();

    @Query(value = "SELECT * FROM student WHERE age > 40", nativeQuery = true)
    List<Student> findAllStudentsOlderThan40();

    @Query(value = "SELECT * FROM student WHERE id = :id", nativeQuery = true)
    Optional<Student> findStudentById(@Param("id") Integer id);

    @Query(value = "SELECT * FROM student WHERE age >= :age", nativeQuery = true)
    List<Student> findAllStudentsOlderOrEqualThan(@Param("age") Integer age);

    @Modifying
    @Transactional
    @Query(value = "UPDATE student SET first_name = :newFirstName, last_name = :newLastName WHERE id = :id", nativeQuery = true)
    int updateNameById(@Param("newFirstName") String newFirstName,
                       @Param("newLastName") String newLastName,
                       @Param("id") int id);

    @Modifying
    @Transactional
    @Query(value = "DELETE FROM student WHERE id = :id", nativeQuery = true)
    int deleteStudentById(@Param("id") int id);
}
