package hu.nyeso.coursemanager.persist.impl;

import hu.nyeso.coursemanager.model.Student;
import hu.nyeso.coursemanager.persist.StudentRepository;
import org.springframework.stereotype.Repository;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class StudentRepositoryImpl implements StudentRepository {

    private final Map<Long, Student> students;
    private final AtomicLong idGenerator;

    public StudentRepositoryImpl() {
        this.students = new LinkedHashMap<>();
        this.idGenerator = new AtomicLong(0);
    }

    @Override
    public Student save(Student student) {
        Student studentToStore = copyStudent(student);

        if (studentToStore.getId() == null) {
            studentToStore.setId(idGenerator.incrementAndGet());
        }

        students.put(studentToStore.getId(), studentToStore);

        return copyStudent(studentToStore);
    }

    @Override
    public Optional<Student> findById(Long id) {
        Student student = students.get(id);

        if (student == null) {
            return Optional.empty();
        }

        return Optional.of(copyStudent(student));
    }

    @Override
    public List<Student> findAll() {
        List<Student> result = new ArrayList<>();

        for (Student student : students.values()) {
            result.add(copyStudent(student));
        }

        return result;
    }

    @Override
    public void deleteById(Long id) {
        students.remove(id);
    }

    @Override
    public List<Student> findByActive(boolean active) {
        List<Student> result = new ArrayList<>();

        for (Student student : students.values()) {
            if (student.isActive() == active) {
                result.add(copyStudent(student));
            }
        }

        return result;
    }

    @Override
    public List<Student> findByNameContaining(String keyword) {
        List<Student> result = new ArrayList<>();

        if (keyword == null || keyword.isBlank()) {
            return result;
        }

        String normalizedKeyword = keyword.toLowerCase();

        for (Student student : students.values()) {
            if (student.getName().toLowerCase().contains(normalizedKeyword)) {
                result.add(copyStudent(student));
            }
        }

        return result;
    }

    private Student copyStudent(Student student) {
        if (student == null) {
            return null;
        }

        return new Student(
                student.getId(),
                student.getName(),
                student.getEmail(),
                student.getAge(),
                student.isActive(),
                student.getEnrolledCourseIds()
        );
    }
}