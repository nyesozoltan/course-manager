package hu.nyeso.coursemanager.service;

import hu.nyeso.coursemanager.model.Teacher;
import java.util.List;

public interface TeacherService {

    Teacher createTeacher(Teacher teacher);
    Teacher updateTeacher(Long id, Teacher teacher);
    void deleteTeacher(Long id);
    Teacher getTeacherById(Long id);
    List<Teacher> getAllTeachers();
    List<Teacher> getTeachersByActive(boolean active);
    List<Teacher> getTeachersByNameContaining(String keyword);
}