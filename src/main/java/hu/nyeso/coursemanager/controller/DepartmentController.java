package hu.nyeso.coursemanager.controller;

import hu.nyeso.coursemanager.dto.DepartmentDto;
import hu.nyeso.coursemanager.model.Department;
import hu.nyeso.coursemanager.service.DepartmentService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/departments")
public class DepartmentController {

    private final DepartmentService departmentService;

    public DepartmentController(DepartmentService departmentService) {
        this.departmentService = departmentService;
    }

    @PostMapping
    public DepartmentDto createDepartment(@Valid @RequestBody DepartmentDto departmentDto) {
        Department createdDepartment = departmentService.createDepartment(toModel(departmentDto));
        return toDto(createdDepartment);
    }

    @PutMapping("/{id}")
    public DepartmentDto updateDepartment(@PathVariable Long id, @Valid @RequestBody DepartmentDto departmentDto) {
        Department updatedDepartment = departmentService.updateDepartment(id, toModel(departmentDto));
        return toDto(updatedDepartment);
    }

    @PutMapping("/{departmentId}/teachers/{teacherId}")
    public DepartmentDto assignTeacherToDepartment(@PathVariable Long departmentId, @PathVariable Long teacherId) {
        Department updatedDepartment = departmentService.assignTeacherToDepartment(departmentId, teacherId);
        return toDto(updatedDepartment);
    }

    @DeleteMapping("/{id}")
    public void deleteDepartment(@PathVariable Long id) {
        departmentService.deleteDepartment(id);
    }

    @GetMapping("/{id}")
    public DepartmentDto getDepartmentById(@PathVariable Long id) {
        return toDto(departmentService.getDepartmentById(id));
    }

    @GetMapping
    public List<DepartmentDto> getDepartments(
            @RequestParam(required = false) Boolean active,
            @RequestParam(required = false) String name
    ) {
        List<Department> departments;

        if (active != null) {
            departments = departmentService.getDepartmentsByActive(active);
        } else if (name != null && !name.isBlank()) {
            departments = departmentService.getDepartmentsByNameContaining(name);
        } else {
            departments = departmentService.getAllDepartments();
        }

        return toDtoList(departments);
    }

    private Department toModel(DepartmentDto departmentDto) {
        return new Department(
                departmentDto.getId(),
                departmentDto.getName(),
                departmentDto.getBuilding(),
                departmentDto.getBudget(),
                departmentDto.isActive(),
                departmentDto.getTeacherIds()
        );
    }

    private DepartmentDto toDto(Department department) {
        return new DepartmentDto(
                department.getId(),
                department.getName(),
                department.getBuilding(),
                department.getBudget(),
                department.isActive(),
                department.getTeacherIds()
        );
    }

    private List<DepartmentDto> toDtoList(List<Department> departments) {
        List<DepartmentDto> result = new ArrayList<>();

        for (Department department : departments) {
            result.add(toDto(department));
        }

        return result;
    }
}