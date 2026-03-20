package hu.nyeso.coursemanager.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.util.LinkedHashSet;
import java.util.Set;

public class StudentDto {

    private Long id;

    @NotBlank(message = "A hallgató neve nem lehet üres.")
    @Size(min = 2, max = 100, message = "A hallgató neve 2 és 100 karakter közötti lehet.")
    private String name;

    @NotBlank(message = "Az e-mail cím nem lehet üres.")
    @Email(message = "Az e-mail cím formátuma nem megfelelő.")
    private String email;

    @Min(value = 16, message = "A hallgató életkora legalább 16 év kell legyen.")
    @Max(value = 100, message = "A hallgató életkora legfeljebb 100 év lehet.")
    private int age;

    private boolean active;

    private Set<Long> enrolledCourseIds;

    public StudentDto() {
        this.enrolledCourseIds = new LinkedHashSet<>();
    }

    public StudentDto(Long id, String name, String email, int age, boolean active, Set<Long> enrolledCourseIds) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.age = age;
        this.active = active;
        setEnrolledCourseIds(enrolledCourseIds);
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public Set<Long> getEnrolledCourseIds() {
        return new LinkedHashSet<>(enrolledCourseIds);
    }

    public void setEnrolledCourseIds(Set<Long> enrolledCourseIds) {
        if (enrolledCourseIds == null) {
            this.enrolledCourseIds = new LinkedHashSet<>();
        } else {
            this.enrolledCourseIds = new LinkedHashSet<>(enrolledCourseIds);
        }
    }
}