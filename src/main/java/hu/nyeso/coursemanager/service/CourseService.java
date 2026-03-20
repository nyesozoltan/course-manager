package hu.nyeso.coursemanager.service;

import hu.nyeso.coursemanager.model.Course;
import java.util.List;

public interface CourseService {

    Course createCourse(Course course);
    Course updateCourse(Long id, Course course);
    void deleteCourse(Long id);
    Course getCourseById(Long id);
    List<Course> getAllCourses();
    List<Course> getCoursesByMandatory(boolean mandatory);
    List<Course> getCoursesByNameContaining(String keyword);
    Course assignTeacherToCourse(Long courseId, Long teacherId);
    Course enrollStudentToCourse(Long courseId, Long studentId);
}