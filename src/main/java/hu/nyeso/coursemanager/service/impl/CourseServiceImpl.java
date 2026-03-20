package hu.nyeso.coursemanager.service.impl;

import hu.nyeso.coursemanager.model.Course;
import hu.nyeso.coursemanager.model.EntityNotFoundException;
import hu.nyeso.coursemanager.model.Student;
import hu.nyeso.coursemanager.model.Teacher;
import hu.nyeso.coursemanager.persist.CourseRepository;
import hu.nyeso.coursemanager.persist.StudentRepository;
import hu.nyeso.coursemanager.persist.TeacherRepository;
import hu.nyeso.coursemanager.service.CourseService;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CourseServiceImpl implements CourseService {

    private final CourseRepository courseRepository;
    private final TeacherRepository teacherRepository;
    private final StudentRepository studentRepository;

    public CourseServiceImpl(CourseRepository courseRepository,
                             TeacherRepository teacherRepository,
                             StudentRepository studentRepository) {
        this.courseRepository = courseRepository;
        this.teacherRepository = teacherRepository;
        this.studentRepository = studentRepository;
    }

    @Override
    public Course createCourse(Course course) {
        return courseRepository.save(course);
    }

    @Override
    public Course updateCourse(Long id, Course course) {
        ensureCourseExists(id);
        course.setId(id);
        return courseRepository.save(course);
    }

    @Override
    public void deleteCourse(Long id) {
        Course course = getCourseById(id);

        Long teacherId = course.getTeacherId();
        if (teacherId != null) {
            teacherRepository.findById(teacherId).ifPresent(teacher -> {
                teacher.removeAssignedCourseId(id);
                teacherRepository.save(teacher);
            });
        }

        for (Long studentId : course.getEnrolledStudentIds()) {
            studentRepository.findById(studentId).ifPresent(student -> {
                student.removeEnrolledCourseId(id);
                studentRepository.save(student);
            });
        }

        courseRepository.deleteById(id);
    }

    @Override
    public Course getCourseById(Long id) {
        return courseRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Nem található kurzus ezzel az azonosítóval: " + id
                ));
    }

    @Override
    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    @Override
    public List<Course> getCoursesByMandatory(boolean mandatory) {
        return courseRepository.findByMandatory(mandatory);
    }

    @Override
    public List<Course> getCoursesByNameContaining(String keyword) {
        return courseRepository.findByNameContaining(keyword);
    }

    @Override
    public Course assignTeacherToCourse(Long courseId, Long teacherId) {
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Nem található kurzus ezzel az azonosítóval: " + courseId
                ));

        Teacher teacher = teacherRepository.findById(teacherId)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Nem található oktató ezzel az azonosítóval: " + teacherId
                ));

        Long previousTeacherId = course.getTeacherId();

        if (previousTeacherId != null && !previousTeacherId.equals(teacherId)) {
            teacherRepository.findById(previousTeacherId).ifPresent(previousTeacher -> {
                previousTeacher.removeAssignedCourseId(courseId);
                teacherRepository.save(previousTeacher);
            });
        }

        course.setTeacherId(teacherId);
        teacher.addAssignedCourseId(courseId);

        teacherRepository.save(teacher);
        return courseRepository.save(course);
    }

    @Override
    public Course enrollStudentToCourse(Long courseId, Long studentId) {
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Nem található kurzus ezzel az azonosítóval: " + courseId
                ));

        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Nem található hallgató ezzel az azonosítóval: " + studentId
                ));

        course.addEnrolledStudentId(studentId);
        student.addEnrolledCourseId(courseId);

        studentRepository.save(student);
        return courseRepository.save(course);
    }

    private void ensureCourseExists(Long id) {
        if (courseRepository.findById(id).isEmpty()) {
            throw new EntityNotFoundException(
                    "Nem található kurzus ezzel az azonosítóval: " + id
            );
        }
    }
}