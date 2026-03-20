package hu.nyeso.coursemanager.service;

import hu.nyeso.coursemanager.model.Department;
import java.util.List;

public interface DepartmentService {

    Department createDepartment(Department department);
    Department updateDepartment(Long id, Department department);
    void deleteDepartment(Long id);
    Department getDepartmentById(Long id);
    List<Department> getAllDepartments();
    List<Department> getDepartmentsByActive(boolean active);
    List<Department> getDepartmentsByNameContaining(String keyword);
    Department assignTeacherToDepartment(Long departmentId, Long teacherId);
}