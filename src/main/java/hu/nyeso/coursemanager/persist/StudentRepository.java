package hu.nyeso.coursemanager.persist;

import hu.nyeso.coursemanager.model.Student;
import java.util.List;
import java.util.Optional;

public interface StudentRepository {

    Student save(Student student);
    Optional<Student> findById(Long id);
    List<Student> findAll();
    void deleteById(Long id);
    List<Student> findByActive(boolean active);
    List<Student> findByNameContaining(String keyword);
}