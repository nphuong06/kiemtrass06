package org.example.kiemtrass06.service;

import org.example.kiemtrass06.entity.Student;
import org.example.kiemtrass06.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    public Optional<Student> getStudentById(Long id) {
        return studentRepository.findById(id);
    }

    public Student createStudent(Student student) {
        student.setId(null); // Đảm bảo ID tự tăng từ database
        return studentRepository.save(student);
    }

    public Optional<Student> updateStudent(Long id, Student studentDetails) {
        return studentRepository.findById(id).map(existingStudent -> {
            existingStudent.setFullName(studentDetails.getFullName());
            existingStudent.setEmail(studentDetails.getEmail());
            existingStudent.setGpa(studentDetails.getGpa());
            return studentRepository.save(existingStudent);
        });
    }

    public Optional<Student> patchStudent(Long id, Map<String, Object> updates) {
        return studentRepository.findById(id).map(student -> {
            if (updates.containsKey("fullName")) {
                student.setFullName((String) updates.get("fullName"));
            }
            if (updates.containsKey("email")) {
                student.setEmail((String) updates.get("email"));
            }
            if (updates.containsKey("gpa")) {
                Object gpaValue = updates.get("gpa");
                if (gpaValue instanceof Integer) {
                    student.setGpa(((Integer) gpaValue).doubleValue());
                } else if (gpaValue instanceof Double) {
                    student.setGpa((Double) gpaValue);
                }
            }
            return studentRepository.save(student);
        });
    }

    public boolean deleteStudent(Long id) {
        if (studentRepository.existsById(id)) {
            studentRepository.deleteById(id);
            return true;
        }
        return false;
    }
}