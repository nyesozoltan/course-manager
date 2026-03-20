package hu.nyeso.coursemanager.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.util.LinkedHashSet;
import java.util.Set;

public class DepartmentDto {

    private Long id;

    @NotBlank(message = "A tanszék neve nem lehet üres.")
    @Size(min = 2, max = 100, message = "A tanszék neve 2 és 100 karakter közötti lehet.")
    private String name;

    @NotBlank(message = "Az épület neve nem lehet üres.")
    @Size(max = 50, message = "Az épület neve legfeljebb 50 karakter hosszú lehet.")
    private String building;

    @DecimalMin(value = "0.0", inclusive = true, message = "A tanszék költségvetése nem lehet negatív.")
    private double budget;

    private boolean active;
    private Set<Long> teacherIds;

    public DepartmentDto() {
        this.teacherIds = new LinkedHashSet<>();
    }

    public DepartmentDto(Long id, String name, String building, double budget, boolean active, Set<Long> teacherIds) {
        this.id = id;
        this.name = name;
        this.building = building;
        this.budget = budget;
        this.active = active;
        setTeacherIds(teacherIds);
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

    public String getBuilding() {
        return building;
    }

    public void setBuilding(String building) {
        this.building = building;
    }

    public double getBudget() {
        return budget;
    }

    public void setBudget(double budget) {
        this.budget = budget;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public Set<Long> getTeacherIds() {
        return new LinkedHashSet<>(teacherIds);
    }

    public void setTeacherIds(Set<Long> teacherIds) {
        if (teacherIds == null) {
            this.teacherIds = new LinkedHashSet<>();
        } else {
            this.teacherIds = new LinkedHashSet<>(teacherIds);
        }
    }
}