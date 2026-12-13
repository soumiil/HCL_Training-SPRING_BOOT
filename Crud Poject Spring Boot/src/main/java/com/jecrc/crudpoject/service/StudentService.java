package com.jecrc.crudpoject.service;

import com.jecrc.crudpoject.entity.Student;
import com.jecrc.crudpoject.exception.StudentNotFoundException;
import com.jecrc.crudpoject.repository.StudentRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {
    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public Student createStudent(Student student) {
        return studentRepository.save(student);
    }

    public Student getStudent(Long id) {
        return studentRepository
                .findByIdAndDeletedFalse(id)
                .orElseThrow(
                        () -> new StudentNotFoundException("Requested student not found.")
                );
    }

    public List<Student> getAllStudents() {
//        return studentRepository.findAll();
        return studentRepository.findAllByDeletedFalse();
    }

    public Student updateStudent(Long id, Student student) {
        Student studentToUpdate = studentRepository.findByIdAndDeletedFalse(id)
                .orElseThrow(() -> new StudentNotFoundException("Student not found to update."));

        studentToUpdate.setName(student.getName());
        studentToUpdate.setAge(student.getAge());
        studentToUpdate.setEmail(student.getEmail());
        studentToUpdate.setRollNumber(student.getRollNumber());
        studentToUpdate.setSubject(student.getSubject());

        return studentRepository.save(studentToUpdate);
    }

    public void deleteStudent(Long id) {
//        studentRepository.deleteById(id);
        Student studentToDelete = studentRepository.findByIdAndDeletedFalse(id)
                .orElseThrow(() -> new StudentNotFoundException("Student not found to delete"));
        studentRepository.delete(studentToDelete);
    }

    public void softDeleteStudent(Long id) {
        Student student = studentRepository.findByIdAndDeletedFalse(id)
                .orElseThrow(() ->
                        new StudentNotFoundException("Student not found.")
                );
        studentRepository.save(student);
    }
}
