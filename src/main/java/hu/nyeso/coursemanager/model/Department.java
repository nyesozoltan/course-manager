package hu.nyeso.coursemanager.model;

import java.util.LinkedHashSet;
import java.util.Set;

public class Department {

    private Long id;
    private String name;
    private String building;
    private double budget;
    private boolean active;
    private Set<Long> teacherIds;

    public Department() {
        this.teacherIds = new LinkedHashSet<>();
    }

    public Department(Long id, String name, String building, double budget, boolean active, Set<Long> teacherIds) {
        setId(id);
        setName(name);
        setBuilding(building);
        setBudget(budget);
        setActive(active);
        setTeacherIds(teacherIds);
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        if (id != null && id <= 0) {
            throw new InvalidModelDataException("A tanszék azonosítója csak pozitív szám lehet.");
        }
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new InvalidModelDataException("A tanszék neve nem lehet üres.");
        }
        if (name.length() < 2 || name.length() > 100) {
            throw new InvalidModelDataException("A tanszék neve 2 és 100 karakter közötti lehet.");
        }
        this.name = name;
    }

    public String getBuilding() {
        return building;
    }

    public void setBuilding(String building) {
        if (building == null || building.isBlank()) {
            throw new InvalidModelDataException("Az épület neve nem lehet üres.");
        }
        if (building.length() > 50) {
            throw new InvalidModelDataException("Az épület neve legfeljebb 50 karakter hosszú lehet.");
        }
        this.building = building;
    }

    public double getBudget() {
        return budget;
    }

    public void setBudget(double budget) {
        if (budget < 0) {
            throw new InvalidModelDataException("A tanszék költségvetése nem lehet negatív.");
        }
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

    public void addTeacherId(Long teacherId) {
        if (teacherId == null || teacherId <= 0) {
            throw new InvalidModelDataException("Az oktató azonosítója csak pozitív szám lehet.");
        }
        teacherIds.add(teacherId);
    }

    public void removeTeacherId(Long teacherId) {
        if (teacherId != null) {
            teacherIds.remove(teacherId);
        }
    }
}