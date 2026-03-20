package hu.nyeso.coursemanager.service.impl;

import hu.nyeso.coursemanager.model.EntityNotFoundException;
import hu.nyeso.coursemanager.model.Student;
import hu.nyeso.coursemanager.persist.CourseRepository;
import hu.nyeso.coursemanager.persist.StudentRepository;
import hu.nyeso.coursemanager.service.StudentService;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;

    public StudentServiceImpl(StudentRepository studentRepository, CourseRepository courseRepository) {
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
    }

    @Override
    public Student createStudent(Student student) {
        return studentRepository.save(student);
    }

    @Override
    public Student updateStudent(Long id, Student student) {
        ensureStudentExists(id);
        student.setId(id);
        return studentRepository.save(student);
    }

    @Override
    public void deleteStudent(Long id) {
        Student student = getStudentById(id);

        for (Long courseId : student.getEnrolledCourseIds()) {
            courseRepository.findById(courseId).ifPresent(course -> {
                course.removeEnrolledStudentId(id);
                courseRepository.save(course);
            });
        }

        studentRepository.deleteById(id);
    }

    @Override
    public Student getStudentById(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Nem található hallgató ezzel az azonosítóval: " + id
                ));
    }

    @Override
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    @Override
    public List<Student> getStudentsByActive(boolean active) {
        return studentRepository.findByActive(active);
    }

    @Override
    public List<Student> getStudentsByNameContaining(String keyword) {
        return studentRepository.findByNameContaining(keyword);
    }

    private void ensureStudentExists(Long id) {
        if (studentRepository.findById(id).isEmpty()) {
            throw new EntityNotFoundException(
                    "Nem található hallgató ezzel az azonosítóval: " + id
            );
        }
    }
}