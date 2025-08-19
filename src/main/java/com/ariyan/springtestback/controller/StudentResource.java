package com.ariyan.springtestback.controller;

import com.ariyan.springtestback.model.CombinedResponse;
import com.ariyan.springtestback.model.Student;
import com.ariyan.springtestback.model.StudentDTO;
import com.ariyan.springtestback.model.StudentModel;
import com.ariyan.springtestback.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * Endpoints :

 * 1. 8080/students/getAll/{id} -- Get -- fetches students according to user
 * 2. 8080/students/add -- Post -- adds one student to repository/DB
 * 2. 8080/students/modify/{id} -- Put -- Updates the current value of the student
 * 3. 8080/students/add/batch -- Post -- adds List of students to repository/DB
 * 4. 8080/students/get/{id} -- Get -- fetches one student according to student_id/rollno
 * 5. 8080/students/delete/{id} -- Delete -- deletes one student according to id/rollno
 *
 */

@RestController
@RequestMapping("students")
@CrossOrigin(origins = "http://localhost:5173")
public class StudentResource {

    StudentService studService;

    @Autowired
    public StudentResource(StudentService studService) {
        this.studService = studService;
    }

    @GetMapping("getAll/{id}")
    public ResponseEntity<?> allStudents(@PathVariable String id){
        List<Student> res = studService.findAll(id) ;
        if(res.isEmpty()){
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok().body(res);
    }

    @PostMapping("/add")
    public ResponseEntity<?> addStudent(@RequestBody StudentModel student) {
        CombinedResponse res = studService.addEach(student);
        if(res.getStudent() == null){
            return ResponseEntity.badRequest().body(res.getDto().getMessage());
        }
        return ResponseEntity.ok(res);
    }

    @PostMapping("/add/batch")
    public ResponseEntity<?> addStudents(@RequestBody List<StudentModel> students) {
        List<Student> res = studService.addBatch(students);
        if(res == null){
            return ResponseEntity.badRequest().body("Please Add Student/s");
        }
        return ResponseEntity.ok(res);
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<?> getAStudent(@PathVariable Integer id){
        CombinedResponse student = studService.getEach(id);
        if (student.getStudent() == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Student not found");
        }
        return ResponseEntity.ok(student);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> removeStudent(@PathVariable Integer id) {
        if(!studService.doesExist(id)){
            return ResponseEntity.badRequest().body("Student not found");
        }
        CombinedResponse deletableStudent = studService.getEach(id);
        StudentDTO res = studService.removeEach(id);
        if(!res.isDone()){
            return ResponseEntity.badRequest().body(res.getMessage());
        }
        CombinedResponse response = new CombinedResponse(deletableStudent.getStudent(), res );
        return ResponseEntity.ok(response);
    }

    @PutMapping("/modify")
    public ResponseEntity<?> modifyStudent(@RequestBody StudentModel student) {
        if(!studService.doesExist(student.getRollno())){
            return ResponseEntity.badRequest().body("Student not found");
        }
        CombinedResponse res = studService.update(student);
        if(!res.getDto().isDone()){
            return ResponseEntity.badRequest().body(res.getDto().getMessage());
        }
        StudentDTO dto = new StudentDTO();
        dto.setDone(true);
        dto.setMessage("Student Updated");
        dto.setWorkType("Update A Student");

        return ResponseEntity.ok(new CombinedResponse(res.getStudent(), dto));
    }

}
