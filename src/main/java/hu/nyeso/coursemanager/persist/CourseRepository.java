package hu.nyeso.coursemanager.persist;

import hu.nyeso.coursemanager.model.Course;
import java.util.List;
import java.util.Optional;

public interface CourseRepository {

    Course save(Course course);
    Optional<Course> findById(Long id);
    List<Course> findAll();
    void deleteById(Long id);
    List<Course> findByMandatory(boolean mandatory);
    List<Course> findByNameContaining(String keyword);
}