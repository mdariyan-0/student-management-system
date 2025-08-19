package com.ariyan.springtestback.service;

import com.ariyan.springtestback.model.*;
import com.ariyan.springtestback.repository.StudentRepo;
import com.ariyan.springtestback.repository.TokenRepo;
import com.ariyan.springtestback.repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class StudentService {
    private final StudentRepo studentRepo;
    private final UserRepo userRepo;
    private final TokenRepo tokenRepo;

    @Autowired
    public StudentService(StudentRepo studentRepo, UserRepo userRepo, TokenRepo tokenRepo) {
        this.studentRepo = studentRepo;
        this.userRepo = userRepo;
        this.tokenRepo = tokenRepo;
    }

    public User getUserByToken(String token){
        if(tokenRepo.findById(token).isEmpty()){
            return null;
        }
        Token pToken = tokenRepo.findById(token).get();
        return userRepo.findById(pToken.getEmail()).get();
    }

    public boolean doesExist(Integer id) {
        return studentRepo.existsById(id);
    }

    public CombinedResponse getEach(Integer id){
        StudentDTO dto = new StudentDTO();
        Student student = null;
        dto.setWorkType("getEach");
        if(id <= 0){
            dto.setDone(false);
            dto.setMessage("Invalid id");
            return new CombinedResponse(student, dto);
        }
        if(!studentRepo.findById(id).isPresent()){
            dto.setDone(false);
            dto.setMessage("Student Not Found");
            return new CombinedResponse(student, dto);
        }
        student = studentRepo.findById(id).get();
        dto.setDone(true);
        dto.setMessage("Student Found");
        return new CombinedResponse(student, dto);
    }

    public StudentDTO removeEach(Integer id){
        StudentDTO dto = new StudentDTO();
        dto.setWorkType("delete");
        if(id <= 0){
            dto.setDone(false);
            dto.setMessage("Invalid Student Id");
            return dto;
        }
        if(!studentRepo.findById(id).isPresent()){
            dto.setDone(false);
            dto.setMessage("Invalid Student Id");
            return dto;
        }
        studentRepo.deleteById(id);
        dto.setDone(true);
        dto.setMessage("Student Removed");
        return dto;

    }

    public List<Student> findAll(String id){

        User pUser = getUserByToken(id);
        if(pUser == null){
            return new ArrayList<>();
        }
        return (List<Student>) pUser.getStudents();
    }

    public CombinedResponse addEach(StudentModel student){
        Student std = new Student();
        StudentDTO dto = new StudentDTO();
        dto.setWorkType("addEach");
        if(student.getName().trim().isEmpty() || student.getRollno() <= 0 || student.getMarks() < 0){
            dto.setDone(false);
            dto.setMessage("Invalid Student Details");
            return new  CombinedResponse(std, dto);
        }
        User primuser = getUserByToken(student.getTokenID());
        if(primuser == null){
            dto.setDone(false);
            dto.setMessage("Invalid User");
            return new  CombinedResponse(null, dto);
        }
        std.setName(student.getName());
        std.setMarks(student.getMarks());
        std.setRollno(student.getRollno());
        std.setUser(primuser);
        dto.setDone(true);
        dto.setMessage("Student Added");
        return new CombinedResponse(studentRepo.save(std), dto);

    }

    public List<Student> addBatch(List<StudentModel> students) {
        if (students.isEmpty()) {
            return null;
        }

        User us =  getUserByToken(students.get(0).getTokenID());
        List<Student> studentList = new ArrayList<>();
        for(StudentModel student : students){
        Student std = new Student();
            std.setName(student.getName());
            std.setMarks(student.getMarks());
            std.setRollno(student.getRollno());
            std.setUser(us);
            studentList.add(std);
        }
        System.out.println(studentList.get(1));
        return (List<Student>) studentRepo.saveAll(studentList);
    }

    public CombinedResponse update(StudentModel student){
        StudentDTO dto = new StudentDTO();
        int s = 0;
        dto.setWorkType("update");
        if(!doesExist(student.getRollno())){
            dto.setDone(false);
            dto.setMessage("Student not Found");
            return new CombinedResponse(null,dto);
        }
        if(student.getName().trim().isEmpty() || student.getName().length() < 3 || student.getMarks() < 0){
            dto.setDone(false);
            dto.setMessage("Invalid Student Details");
            return new CombinedResponse(null,dto);
        }
        s = studentRepo.updateAStudent(student.getName(), student.getMarks(), student.getRollno());
        if(s == 0){
            dto.setDone(false);
            dto.setMessage("Cannot Update Student, Try Again");
            return new CombinedResponse(null,dto);
        }

        User us = getUserByToken(student.getTokenID());
        dto.setDone(true);
        dto.setMessage("Student Updated");
        Student stud = new Student();
        stud.setName(student.getName());
        stud.setMarks(student.getMarks());
        stud.setRollno(student.getRollno());
        stud.setUser(us);
        return new CombinedResponse(stud,dto);
    }
}
