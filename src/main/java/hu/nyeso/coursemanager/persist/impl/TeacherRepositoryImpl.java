package hu.nyeso.coursemanager.persist.impl;

import hu.nyeso.coursemanager.model.Teacher;
import hu.nyeso.coursemanager.persist.TeacherRepository;
import org.springframework.stereotype.Repository;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class TeacherRepositoryImpl implements TeacherRepository {

    private final Map<Long, Teacher> teachers;
    private final AtomicLong idGenerator;

    public TeacherRepositoryImpl() {
        this.teachers = new LinkedHashMap<>();
        this.idGenerator = new AtomicLong(0);
    }

    @Override
    public Teacher save(Teacher teacher) {
        Teacher teacherToStore = copyTeacher(teacher);

        if (teacherToStore.getId() == null) {
            teacherToStore.setId(idGenerator.incrementAndGet());
        }

        teachers.put(teacherToStore.getId(), teacherToStore);

        return copyTeacher(teacherToStore);
    }

    @Override
    public Optional<Teacher> findById(Long id) {
        Teacher teacher = teachers.get(id);

        if (teacher == null) {
            return Optional.empty();
        }

        return Optional.of(copyTeacher(teacher));
    }

    @Override
    public List<Teacher> findAll() {
        List<Teacher> result = new ArrayList<>();

        for (Teacher teacher : teachers.values()) {
            result.add(copyTeacher(teacher));
        }

        return result;
    }

    @Override
    public void deleteById(Long id) {
        teachers.remove(id);
    }

    @Override
    public List<Teacher> findByActive(boolean active) {
        List<Teacher> result = new ArrayList<>();

        for (Teacher teacher : teachers.values()) {
            if (teacher.isActive() == active) {
                result.add(copyTeacher(teacher));
            }
        }

        return result;
    }

    @Override
    public List<Teacher> findByNameContaining(String keyword) {
        List<Teacher> result = new ArrayList<>();

        if (keyword == null || keyword.isBlank()) {
            return result;
        }

        String normalizedKeyword = keyword.toLowerCase();

        for (Teacher teacher : teachers.values()) {
            if (teacher.getName().toLowerCase().contains(normalizedKeyword)) {
                result.add(copyTeacher(teacher));
            }
        }

        return result;
    }

    private Teacher copyTeacher(Teacher teacher) {
        if (teacher == null) {
            return null;
        }

        return new Teacher(
                teacher.getId(),
                teacher.getName(),
                teacher.getEmail(),
                teacher.getTitle(),
                teacher.isActive(),
                teacher.getAssignedCourseIds()
        );
    }
}