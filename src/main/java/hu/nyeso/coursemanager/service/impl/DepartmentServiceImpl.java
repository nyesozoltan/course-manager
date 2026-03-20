package hu.nyeso.coursemanager.service.impl;

import hu.nyeso.coursemanager.model.Department;
import hu.nyeso.coursemanager.model.Teacher;
import hu.nyeso.coursemanager.model.EntityNotFoundException;
import hu.nyeso.coursemanager.persist.DepartmentRepository;
import hu.nyeso.coursemanager.persist.TeacherRepository;
import hu.nyeso.coursemanager.service.DepartmentService;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class DepartmentServiceImpl implements DepartmentService {

    private final DepartmentRepository departmentRepository;
    private final TeacherRepository teacherRepository;

    public DepartmentServiceImpl(DepartmentRepository departmentRepository, TeacherRepository teacherRepository) {
        this.departmentRepository = departmentRepository;
        this.teacherRepository = teacherRepository;
    }

    @Override
    public Department assignTeacherToDepartment(Long departmentId, Long teacherId) {
        Department department = departmentRepository.findById(departmentId)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Nem található tanszék ezzel az azonosítóval: " + departmentId
                ));

        Teacher teacher = teacherRepository.findById(teacherId)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Nem található oktató ezzel az azonosítóval: " + teacherId
                ));

        department.addTeacherId(teacher.getId());

        return departmentRepository.save(department);
    }

    @Override
    public Department createDepartment(Department department) {
        return departmentRepository.save(department);
    }

    @Override
    public Department updateDepartment(Long id, Department department) {
        ensureDepartmentExists(id);
        department.setId(id);
        return departmentRepository.save(department);
    }

    @Override
    public void deleteDepartment(Long id) {
        ensureDepartmentExists(id);
        departmentRepository.deleteById(id);
    }

    @Override
    public Department getDepartmentById(Long id) {
        return departmentRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Nem található tanszék ezzel az azonosítóval: " + id
                ));
    }

    @Override
    public List<Department> getAllDepartments() {
        return departmentRepository.findAll();
    }

    @Override
    public List<Department> getDepartmentsByActive(boolean active) {
        return departmentRepository.findByActive(active);
    }

    @Override
    public List<Department> getDepartmentsByNameContaining(String keyword) {
        return departmentRepository.findByNameContaining(keyword);
    }

    private void ensureDepartmentExists(Long id) {
        if (departmentRepository.findById(id).isEmpty()) {
            throw new EntityNotFoundException(
                    "Nem található tanszék ezzel az azonosítóval: " + id
            );
        }
    }
}