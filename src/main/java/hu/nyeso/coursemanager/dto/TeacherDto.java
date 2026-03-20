package hu.nyeso.coursemanager.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.util.LinkedHashSet;
import java.util.Set;

public class TeacherDto {

    private Long id;

    @NotBlank(message = "Az oktató neve nem lehet üres.")
    @Size(min = 2, max = 100, message = "Az oktató neve 2 és 100 karakter közötti lehet.")
    private String name;

    @NotBlank(message = "Az oktató e-mail címe nem lehet üres.")
    @Email(message = "Az oktató e-mail címe nem megfelelő formátumú.")
    private String email;

    @NotBlank(message = "Az oktató beosztása nem lehet üres.")
    @Size(min = 2, max = 50, message = "Az oktató beosztása 2 és 50 karakter közötti lehet.")
    private String title;

    private boolean active;

    private Set<Long> assignedCourseIds;

    public TeacherDto() {
        this.assignedCourseIds = new LinkedHashSet<>();
    }

    public TeacherDto(Long id, String name, String email, String title, boolean active, Set<Long> assignedCourseIds) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.title = title;
        this.active = active;
        setAssignedCourseIds(assignedCourseIds);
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

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public Set<Long> getAssignedCourseIds() {
        return new LinkedHashSet<>(assignedCourseIds);
    }

    public void setAssignedCourseIds(Set<Long> assignedCourseIds) {
        if (assignedCourseIds == null) {
            this.assignedCourseIds = new LinkedHashSet<>();
        } else {
            this.assignedCourseIds = new LinkedHashSet<>(assignedCourseIds);
        }
    }
}