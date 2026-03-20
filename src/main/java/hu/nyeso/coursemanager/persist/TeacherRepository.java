package hu.nyeso.coursemanager.persist;

import hu.nyeso.coursemanager.model.Teacher;
import java.util.List;
import java.util.Optional;

public interface TeacherRepository {

    Teacher save(Teacher teacher);
    Optional<Teacher> findById(Long id);
    List<Teacher> findAll();
    void deleteById(Long id);
    List<Teacher> findByActive(boolean active);
    List<Teacher> findByNameContaining(String keyword);
}