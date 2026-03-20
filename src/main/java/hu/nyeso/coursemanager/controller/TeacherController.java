package hu.nyeso.coursemanager.controller;

import hu.nyeso.coursemanager.dto.TeacherDto;
import hu.nyeso.coursemanager.model.Teacher;
import hu.nyeso.coursemanager.service.TeacherService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/teachers")
public class TeacherController {

    private final TeacherService teacherService;

    public TeacherController(TeacherService teacherService) {
        this.teacherService = teacherService;
    }

    @PostMapping
    public TeacherDto createTeacher(@Valid @RequestBody TeacherDto teacherDto) {
        Teacher createdTeacher = teacherService.createTeacher(toModel(teacherDto));
        return toDto(createdTeacher);
    }

    @PutMapping("/{id}")
    public TeacherDto updateTeacher(@PathVariable Long id, @Valid @RequestBody TeacherDto teacherDto) {
        Teacher updatedTeacher = teacherService.updateTeacher(id, toModel(teacherDto));
        return toDto(updatedTeacher);
    }

    @DeleteMapping("/{id}")
    public void deleteTeacher(@PathVariable Long id) {
        teacherService.deleteTeacher(id);
    }

    @GetMapping("/{id}")
    public TeacherDto getTeacherById(@PathVariable Long id) {
        return toDto(teacherService.getTeacherById(id));
    }

    @GetMapping
    public List<TeacherDto> getTeachers(
            @RequestParam(required = false) Boolean active,
            @RequestParam(required = false) String name
    ) {
        List<Teacher> teachers;

        if (active != null) {
            teachers = teacherService.getTeachersByActive(active);
        } else if (name != null && !name.isBlank()) {
            teachers = teacherService.getTeachersByNameContaining(name);
        } else {
            teachers = teacherService.getAllTeachers();
        }

        return toDtoList(teachers);
    }

    private Teacher toModel(TeacherDto teacherDto) {
        return new Teacher(
                teacherDto.getId(),
                teacherDto.getName(),
                teacherDto.getEmail(),
                teacherDto.getTitle(),
                teacherDto.isActive(),
                teacherDto.getAssignedCourseIds()
        );
    }

    private TeacherDto toDto(Teacher teacher) {
        return new TeacherDto(
                teacher.getId(),
                teacher.getName(),
                teacher.getEmail(),
                teacher.getTitle(),
                teacher.isActive(),
                teacher.getAssignedCourseIds()
        );
    }

    private List<TeacherDto> toDtoList(List<Teacher> teachers) {
        List<TeacherDto> result = new ArrayList<>();

        for (Teacher teacher : teachers) {
            result.add(toDto(teacher));
        }

        return result;
    }
}