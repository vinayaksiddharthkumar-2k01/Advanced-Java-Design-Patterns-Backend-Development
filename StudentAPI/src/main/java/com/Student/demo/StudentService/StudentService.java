package com.Student.demo.StudentService;

import com.Student.demo.Entity.Student;
import com.Student.demo.Exception.StudentNotFoundException;
import com.Student.demo.StudentRepository.StudentRepo;
import com.Student.demo.studentDTO.StudentRequestDTO;
import com.Student.demo.studentDTO.StudentResponseDTO;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class StudentService {

    private final StudentRepo studentRepo;

    public StudentService(StudentRepo studentRepo) {
        this.studentRepo = studentRepo;
    }

    public List<StudentResponseDTO> getAllStudents() {

        List<Student> students = studentRepo.findAll();
        List<StudentResponseDTO> responseDTOList = new ArrayList<>();

        for (Student student : students) {

            StudentResponseDTO responseDTO = new StudentResponseDTO();

            responseDTO.setId(student.getId());
            responseDTO.setName(student.getName());
            responseDTO.setEmail(student.getEmail());
            responseDTO.setAge(student.getAge());

        responseDTOList.add(responseDTO);
        }

        return responseDTOList;
    }

    public StudentResponseDTO getStudentById(Long id) {

        Student student = studentRepo.findById(id).orElseThrow(() -> new StudentNotFoundException("Student not found"));

        StudentResponseDTO responseDTO = new StudentResponseDTO();

        responseDTO.setId(student.getId());
        responseDTO.setName(student.getName());
        responseDTO.setEmail(student.getEmail());
        responseDTO.setAge(student.getAge());

        return responseDTO;
    }

    public StudentResponseDTO createStudent(StudentRequestDTO requestDTO) {

        Student student = new Student();

        student.setName(requestDTO.getName());
        student.setEmail(requestDTO.getEmail());
        student.setAge(requestDTO.getAge());

        Student savedStudent = studentRepo.save(student);

        StudentResponseDTO responseDTO = new StudentResponseDTO();

        responseDTO.setId(savedStudent.getId());
        responseDTO.setName(savedStudent.getName());
        responseDTO.setEmail(savedStudent.getEmail());
        responseDTO.setAge(savedStudent.getAge());

        return responseDTO;
    }

    public StudentResponseDTO updateStudent(Long id, StudentRequestDTO requestDTO) {

        Student student = studentRepo.findById(id).orElseThrow(() -> new StudentNotFoundException("Student not found"));

        student.setName(requestDTO.getName());
        student.setEmail(requestDTO.getEmail());
        student.setAge(requestDTO.getAge());

        Student updatedStudent = studentRepo.save(student);

        StudentResponseDTO responseDTO = new StudentResponseDTO();

        responseDTO.setId(updatedStudent.getId());
        responseDTO.setName(updatedStudent.getName());
        responseDTO.setEmail(updatedStudent.getEmail());
        responseDTO.setAge(updatedStudent.getAge());

        return responseDTO;
    }

    public void deleteStudent(Long id) {

        if (!studentRepo.existsById(id)) {
            throw new StudentNotFoundException("Student not found");
        }

        studentRepo.deleteById(id);
    }
}