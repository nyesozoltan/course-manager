package hu.nyeso.coursemanager.service.impl;

import hu.nyeso.coursemanager.model.EntityNotFoundException;
import hu.nyeso.coursemanager.model.Teacher;
import hu.nyeso.coursemanager.persist.CourseRepository;
import hu.nyeso.coursemanager.persist.DepartmentRepository;
import hu.nyeso.coursemanager.persist.TeacherRepository;
import hu.nyeso.coursemanager.service.TeacherService;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class TeacherServiceImpl implements TeacherService {

    private final TeacherRepository teacherRepository;
    private final CourseRepository courseRepository;
    private final DepartmentRepository departmentRepository;

    public TeacherServiceImpl(TeacherRepository teacherRepository,
                              CourseRepository courseRepository,
                              DepartmentRepository departmentRepository) {
        this.teacherRepository = teacherRepository;
        this.courseRepository = courseRepository;
        this.departmentRepository = departmentRepository;
    }

    @Override
    public Teacher createTeacher(Teacher teacher) {
        return teacherRepository.save(teacher);
    }

    @Override
    public Teacher updateTeacher(Long id, Teacher teacher) {
        ensureTeacherExists(id);
        teacher.setId(id);
        return teacherRepository.save(teacher);
    }

    @Override
    public void deleteTeacher(Long id) {
        Teacher teacher = getTeacherById(id);

        for (Long courseId : teacher.getAssignedCourseIds()) {
            courseRepository.findById(courseId).ifPresent(course -> {
                course.setTeacherId(null);
                courseRepository.save(course);
            });
        }

        for (var department : departmentRepository.findAll()) {
            if (department.getTeacherIds().contains(id)) {
                department.removeTeacherId(id);
                departmentRepository.save(department);
            }
        }

        teacherRepository.deleteById(id);
    }

    @Override
    public Teacher getTeacherById(Long id) {
        return teacherRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Nem található oktató ezzel az azonosítóval: " + id
                ));
    }

    @Override
    public List<Teacher> getAllTeachers() {
        return teacherRepository.findAll();
    }

    @Override
    public List<Teacher> getTeachersByActive(boolean active) {
        return teacherRepository.findByActive(active);
    }

    @Override
    public List<Teacher> getTeachersByNameContaining(String keyword) {
        return teacherRepository.findByNameContaining(keyword);
    }

    private void ensureTeacherExists(Long id) {
        if (teacherRepository.findById(id).isEmpty()) {
            throw new EntityNotFoundException(
                    "Nem található oktató ezzel az azonosítóval: " + id
            );
        }
    }
}