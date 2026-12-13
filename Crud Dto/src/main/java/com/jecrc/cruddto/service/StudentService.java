package com.jecrc.cruddto.service;

import com.jecrc.cruddto.dto.*;
import com.jecrc.cruddto.entity.Student;
import com.jecrc.cruddto.mappers.CreateStudentResponseDtoMapper;
import com.jecrc.cruddto.mappers.GetStudentResponseDtoMapper;
import com.jecrc.cruddto.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    private final StudentRepository studentRepository;
    private final GetStudentResponseDtoMapper getStudentResponseDtoMapper;
    private final CreateStudentResponseDtoMapper createStudentResponseDtoMapper;

    public StudentService(StudentRepository studentRepository,
                          GetStudentResponseDtoMapper getStudentResponseDtoMapper,
                          CreateStudentResponseDtoMapper createStudentResponseDtoMapper) {
        this.studentRepository = studentRepository;
        this.getStudentResponseDtoMapper = getStudentResponseDtoMapper;
        this.createStudentResponseDtoMapper = createStudentResponseDtoMapper;
    }

    //#1
    public CreateStudentResponseDto createStudent(CreateStudentRequestDto studentReqDto) {
        Student student = createStudentResponseDtoMapper.toEntity(studentReqDto);

        Student studentResp = studentRepository.save(student);

        return createStudentResponseDtoMapper.toResponse(studentResp);
    }

    public GetStudentResponseDto getStudent(Long id) {
        Student studentResp = studentRepository.findById(id).orElseThrow();

       return getStudentResponseDtoMapper.toResponse(studentResp);
    }

    public List<GetStudentResponseDto> getAllStudent() {
        List<Student> studentList = studentRepository.findByDeletedIsFalse();
        return getStudentResponseDtoMapper.toResponseList(studentList);
    }


    public UpdateStudentResponseDto updateStudent(Long id, UpdateStudentRequestDto studentReq) {
        Optional<Student> existingStudent = studentRepository.findByIdAndDeletedIsFalse(id);

        if(existingStudent.isEmpty()) {
            return null;
        }

        Student studentToSave = existingStudent.get();

        studentToSave.setName(studentReq.getName());
        studentToSave.setRollNo(studentReq.getRollNo());
        studentToSave.setSubject(studentReq.getSubject());
        studentToSave.setAge(studentReq.getAge());
        studentToSave.setUpdatedAt(LocalDateTime.now());

        return mapToUpdateDto(studentRepository.save(studentToSave));
    }

    public Boolean deleteStudent(Long id) {
        Boolean isStudent = studentRepository.existsById(id);

        if(!isStudent) return false;

        studentRepository.deleteById(id);

        return true;
    }

    public Boolean deleteStudentSoftly(Long id) {
        Optional<Student> existingStudent =
                studentRepository.findByIdAndDeletedIsFalse(id);

        if(existingStudent.isEmpty()) {
            return false;
        }

        Student studentToSave = existingStudent.get();
        studentToSave.setDeleted(true);
        studentRepository.save(studentToSave);

        return true;
    }
    //2
//    private Student mapToEntity(CreateStudentRequestDto studentReqDto) {
//        Student student = new Student();
//
//        student.setName(studentReqDto.getName());
//        student.setAge(studentReqDto.getAge());
//        student.setEmail(studentReqDto.getEmail());
//        student.setRollNo(studentReqDto.getRollNo());
//        student.setSubject(studentReqDto.getSubject());
//        student.setCreatedAt(LocalDateTime.now());
//        student.setUpdatedAt(LocalDateTime.now());
//
//        student.setDeleted(false);
//
//        return student;
//
//    }
//    //3
//    private CreateStudentResponseDto mapToDto(Student student) {
//        CreateStudentResponseDto responseDto = new CreateStudentResponseDto();
//
//        responseDto.setId(student.getId());
//        responseDto.setName(student.getName());
//        responseDto.setAge(student.getAge());
//        responseDto.setEmail(student.getEmail());
//        responseDto.setRollNo(student.getRollNo());
//        responseDto.setSubject(student.getSubject());
//        responseDto.setMessage("Student saved successfully");
//        responseDto.setCreatedAt(student.getCreatedAt());
//        responseDto.setUpdatedAt(student.getUpdatedAt());
//
//        return responseDto;
//
//    }
//
//    private UpdateStudentResponseDto mapToUpdateDto(Student student) {
//        UpdateStudentResponseDto responseDto = new UpdateStudentResponseDto();
//
//        responseDto.setId(student.getId());
//        responseDto.setName(student.getName());
//        responseDto.setAge(student.getAge());
//        responseDto.setEmail(student.getEmail());
//        responseDto.setRollNo(student.getRollNo());
//        responseDto.setSubject(student.getSubject());
//        responseDto.setMessage("Student updated successfully");
//        responseDto.setCreatedAt(student.getCreatedAt());
//        responseDto.setUpdatedAt(student.getUpdatedAt());
//
//        return responseDto;
//    }

}
