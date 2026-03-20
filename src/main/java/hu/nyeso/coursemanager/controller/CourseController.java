package hu.nyeso.coursemanager.controller;

import hu.nyeso.coursemanager.dto.CourseDto;
import hu.nyeso.coursemanager.model.Course;
import hu.nyeso.coursemanager.service.CourseService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/courses")
public class CourseController {

    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @PostMapping
    public CourseDto createCourse(@Valid @RequestBody CourseDto courseDto) {
        Course createdCourse = courseService.createCourse(toModel(courseDto));
        return toDto(createdCourse);
    }

    @PutMapping("/{id}")
    public CourseDto updateCourse(@PathVariable Long id, @Valid @RequestBody CourseDto courseDto) {
        Course updatedCourse = courseService.updateCourse(id, toModel(courseDto));
        return toDto(updatedCourse);
    }

    @PutMapping("/{courseId}/teacher/{teacherId}")
    public CourseDto assignTeacherToCourse(@PathVariable Long courseId, @PathVariable Long teacherId) {
        Course updatedCourse = courseService.assignTeacherToCourse(courseId, teacherId);
        return toDto(updatedCourse);
    }

    @PutMapping("/{courseId}/students/{studentId}")
    public CourseDto enrollStudentToCourse(@PathVariable Long courseId, @PathVariable Long studentId) {
        Course updatedCourse = courseService.enrollStudentToCourse(courseId, studentId);
        return toDto(updatedCourse);
    }

    @DeleteMapping("/{id}")
    public void deleteCourse(@PathVariable Long id) {
        courseService.deleteCourse(id);
    }

    @GetMapping("/{id}")
    public CourseDto getCourseById(@PathVariable Long id) {
        return toDto(courseService.getCourseById(id));
    }

    @GetMapping
    public List<CourseDto> getCourses(
            @RequestParam(required = false) Boolean mandatory,
            @RequestParam(required = false) String name
    ) {
        List<Course> courses;

        if (mandatory != null) {
            courses = courseService.getCoursesByMandatory(mandatory);
        } else if (name != null && !name.isBlank()) {
            courses = courseService.getCoursesByNameContaining(name);
        } else {
            courses = courseService.getAllCourses();
        }

        return toDtoList(courses);
    }

    private Course toModel(CourseDto courseDto) {
        return new Course(
                courseDto.getId(),
                courseDto.getName(),
                courseDto.getCode(),
                courseDto.getCredit(),
                courseDto.isMandatory(),
                courseDto.getTeacherId(),
                courseDto.getEnrolledStudentIds()
        );
    }

    private CourseDto toDto(Course course) {
        return new CourseDto(
                course.getId(),
                course.getName(),
                course.getCode(),
                course.getCredit(),
                course.isMandatory(),
                course.getTeacherId(),
                course.getEnrolledStudentIds()
        );
    }

    private List<CourseDto> toDtoList(List<Course> courses) {
        List<CourseDto> result = new ArrayList<>();

        for (Course course : courses) {
            result.add(toDto(course));
        }

        return result;
    }
}