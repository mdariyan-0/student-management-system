package com.ariyan.springtestback.repository;

import com.ariyan.springtestback.model.Student;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

public interface StudentRepo extends CrudRepository<Student, Integer> {

    @Modifying
    @Transactional
    @Query(value = "update Students set student_name=:name , student_marks=:marks where roll_no=:rollno", nativeQuery = true)
    public int updateAStudent(@Param("name") String name, @Param("marks") int marks, @Param("rollno") int rollno);
}
