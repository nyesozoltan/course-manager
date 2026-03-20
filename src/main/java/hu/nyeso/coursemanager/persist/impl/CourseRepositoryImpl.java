package hu.nyeso.coursemanager.persist.impl;

import hu.nyeso.coursemanager.model.Course;
import hu.nyeso.coursemanager.persist.CourseRepository;
import org.springframework.stereotype.Repository;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class CourseRepositoryImpl implements CourseRepository {

    private final Map<Long, Course> courses;
    private final AtomicLong idGenerator;

    public CourseRepositoryImpl() {
        this.courses = new LinkedHashMap<>();
        this.idGenerator = new AtomicLong(0);
    }

    @Override
    public Course save(Course course) {
        Course courseToStore = copyCourse(course);

        if (courseToStore.getId() == null) {
            courseToStore.setId(idGenerator.incrementAndGet());
        }

        courses.put(courseToStore.getId(), courseToStore);

        return copyCourse(courseToStore);
    }

    @Override
    public Optional<Course> findById(Long id) {
        Course course = courses.get(id);

        if (course == null) {
            return Optional.empty();
        }

        return Optional.of(copyCourse(course));
    }

    @Override
    public List<Course> findAll() {
        List<Course> result = new ArrayList<>();

        for (Course course : courses.values()) {
            result.add(copyCourse(course));
        }

        return result;
    }

    @Override
    public void deleteById(Long id) {
        courses.remove(id);
    }

    @Override
    public List<Course> findByMandatory(boolean mandatory) {
        List<Course> result = new ArrayList<>();

        for (Course course : courses.values()) {
            if (course.isMandatory() == mandatory) {
                result.add(copyCourse(course));
            }
        }

        return result;
    }

    @Override
    public List<Course> findByNameContaining(String keyword) {
        List<Course> result = new ArrayList<>();

        if (keyword == null || keyword.isBlank()) {
            return result;
        }

        String normalizedKeyword = keyword.toLowerCase();

        for (Course course : courses.values()) {
            if (course.getName().toLowerCase().contains(normalizedKeyword)) {
                result.add(copyCourse(course));
            }
        }

        return result;
    }

    private Course copyCourse(Course course) {
        if (course == null) {
            return null;
        }

        return new Course(
                course.getId(),
                course.getName(),
                course.getCode(),
                course.getCredit(),
                course.isMandatory(),
                course.getTeacherId(),
                course.getEnrolledStudentIds()
        );
    }
}