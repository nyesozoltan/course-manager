package hu.nyeso.coursemanager.persist;

import hu.nyeso.coursemanager.model.Department;
import java.util.List;
import java.util.Optional;

public interface DepartmentRepository {

    Department save(Department department);
    Optional<Department> findById(Long id);
    List<Department> findAll();
    void deleteById(Long id);
    List<Department> findByActive(boolean active);
    List<Department> findByNameContaining(String keyword);
}