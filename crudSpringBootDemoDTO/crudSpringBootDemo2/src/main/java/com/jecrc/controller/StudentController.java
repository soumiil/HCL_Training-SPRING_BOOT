package com.jecrc.controller;

import com.jecrc.dto.StudentRequestDto;
import com.jecrc.dto.StudentResponseDto;
import com.jecrc.entity.Student;
import com.jecrc.service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

//    @PostMapping("/create") //#1
//    //public ResponseEntity<StudentResponseDto> createStudent(@RequestBody Student student) {
//    //public ResponseEntity<Student> createStudent(
//     //3
//            public ResponseEntity<Student> createStudent(
//                @RequestBody StudentRequestDto studentRequestDto) {
//
//        //2
////        Student createdStudent = studentService.createStudent(StudentRequestDto);
//        StudentResponseDto createdStudent = studentService.createStudent(studentRequestDto);
//
//        return ResponseEntity
//                .status(HttpStatus.CREATED)
//                .body((Student) createdStudent);
//    }

@PostMapping("/create")
public ResponseEntity<StudentResponseDto> createStudent(
        @RequestBody StudentRequestDto studentRequestDto) {

    StudentResponseDto response =
            studentService.createStudent(studentRequestDto);

    return ResponseEntity.status(HttpStatus.CREATED)
            .body(response);
}


    @GetMapping("/get")
    public ResponseEntity<Student> getStudent(@RequestParam Long id) {
            Student studentResp = studentService.getStudent(id);

            if(studentResp == null) {
                return ResponseEntity.notFound().build();
            }
            return ResponseEntity.ok(studentResp);
    }

    @GetMapping("/getAll")
    public ResponseEntity<List<Student>> getAllStudent() {
        List<Student> studentList = studentService.getAllStudent();

        if(studentList.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(studentList);
    }

    @PutMapping("/update")
    public ResponseEntity<Student> updateStudent(@RequestParam Long id,
                                                 @RequestBody Student studentReq) {
        Student studentResp = studentService.updateStudent(id, studentReq);

        if(studentResp == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(studentResp);
    }

    @DeleteMapping("/delete")
    public ResponseEntity<String> deleteStudent(@RequestParam Long id) {
        Boolean isDeleted = studentService.deleteStudent(id);

        if(!isDeleted) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok("Record deleted");
    }

    @PatchMapping("/delete-soft")
    public ResponseEntity<String> deleteStudentSoftly(@RequestParam Long id) {
        Boolean isDeleted = studentService.deleteStudentSoftly(id);

        if(!isDeleted) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok("Record deleted");
    }
}
