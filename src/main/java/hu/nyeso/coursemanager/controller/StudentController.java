package hu.nyeso.coursemanager.controller;

import hu.nyeso.coursemanager.dto.StudentDto;
import hu.nyeso.coursemanager.model.Student;
import hu.nyeso.coursemanager.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping
    public StudentDto createStudent(@Valid @RequestBody StudentDto studentDto) {
        Student createdStudent = studentService.createStudent(toModel(studentDto));
        return toDto(createdStudent);
    }

    @PutMapping("/{id}")
    public StudentDto updateStudent(@PathVariable Long id, @Valid @RequestBody StudentDto studentDto) {
        Student updatedStudent = studentService.updateStudent(id, toModel(studentDto));
        return toDto(updatedStudent);
    }

    @DeleteMapping("/{id}")
    public void deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
    }

    @GetMapping("/{id}")
    public StudentDto getStudentById(@PathVariable Long id) {
        return toDto(studentService.getStudentById(id));
    }

    @GetMapping
    public List<StudentDto> getStudents(
            @RequestParam(required = false) Boolean active,
            @RequestParam(required = false) String name
    ) {
        List<Student> students;

        if (active != null) {
            students = studentService.getStudentsByActive(active);
        } else if (name != null && !name.isBlank()) {
            students = studentService.getStudentsByNameContaining(name);
        } else {
            students = studentService.getAllStudents();
        }

        return toDtoList(students);
    }

    private Student toModel(StudentDto studentDto) {
        return new Student(
                studentDto.getId(),
                studentDto.getName(),
                studentDto.getEmail(),
                studentDto.getAge(),
                studentDto.isActive(),
                studentDto.getEnrolledCourseIds()
        );
    }

    private StudentDto toDto(Student student) {
        return new StudentDto(
                student.getId(),
                student.getName(),
                student.getEmail(),
                student.getAge(),
                student.isActive(),
                student.getEnrolledCourseIds()
        );
    }

    private List<StudentDto> toDtoList(List<Student> students) {
        List<StudentDto> result = new ArrayList<>();

        for (Student student : students) {
            result.add(toDto(student));
        }

        return result;
    }
}