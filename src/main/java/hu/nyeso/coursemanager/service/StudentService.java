package hu.nyeso.coursemanager.service;

import hu.nyeso.coursemanager.model.Student;
import java.util.List;

public interface StudentService {

    Student createStudent(Student student);
    Student updateStudent(Long id, Student student);
    void deleteStudent(Long id);
    Student getStudentById(Long id);
    List<Student> getAllStudents();
    List<Student> getStudentsByActive(boolean active);
    List<Student> getStudentsByNameContaining(String keyword);
}