package hu.nyeso.coursemanager.persist.impl;

import hu.nyeso.coursemanager.model.Department;
import hu.nyeso.coursemanager.persist.DepartmentRepository;
import org.springframework.stereotype.Repository;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class DepartmentRepositoryImpl implements DepartmentRepository {

    private final Map<Long, Department> departments;
    private final AtomicLong idGenerator;

    public DepartmentRepositoryImpl() {
        this.departments = new LinkedHashMap<>();
        this.idGenerator = new AtomicLong(0);
    }

    @Override
    public Department save(Department department) {
        Department departmentToStore = copyDepartment(department);

        if (departmentToStore.getId() == null) {
            departmentToStore.setId(idGenerator.incrementAndGet());
        }

        departments.put(departmentToStore.getId(), departmentToStore);

        return copyDepartment(departmentToStore);
    }

    @Override
    public Optional<Department> findById(Long id) {
        Department department = departments.get(id);

        if (department == null) {
            return Optional.empty();
        }

        return Optional.of(copyDepartment(department));
    }

    @Override
    public List<Department> findAll() {
        List<Department> result = new ArrayList<>();

        for (Department department : departments.values()) {
            result.add(copyDepartment(department));
        }

        return result;
    }

    @Override
    public void deleteById(Long id) {
        departments.remove(id);
    }

    @Override
    public List<Department> findByActive(boolean active) {
        List<Department> result = new ArrayList<>();

        for (Department department : departments.values()) {
            if (department.isActive() == active) {
                result.add(copyDepartment(department));
            }
        }

        return result;
    }

    @Override
    public List<Department> findByNameContaining(String keyword) {
        List<Department> result = new ArrayList<>();

        if (keyword == null || keyword.isBlank()) {
            return result;
        }

        String normalizedKeyword = keyword.toLowerCase();

        for (Department department : departments.values()) {
            if (department.getName().toLowerCase().contains(normalizedKeyword)) {
                result.add(copyDepartment(department));
            }
        }

        return result;
    }

    private Department copyDepartment(Department department) {
        if (department == null) {
            return null;
        }

        return new Department(
                department.getId(),
                department.getName(),
                department.getBuilding(),
                department.getBudget(),
                department.isActive(),
                department.getTeacherIds()
        );
    }
}