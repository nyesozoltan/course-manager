package hu.nyeso.coursemanager.model;

import java.util.LinkedHashSet;
import java.util.Set;

public class Teacher {

    private Long id;
    private String name;
    private String email;
    private String title;
    private boolean active;
    private Set<Long> assignedCourseIds;

    public Teacher() {
        this.assignedCourseIds = new LinkedHashSet<>();
    }

    public Teacher(Long id, String name, String email, String title, boolean active, Set<Long> assignedCourseIds) {
        setId(id);
        setName(name);
        setEmail(email);
        setTitle(title);
        setActive(active);
        setAssignedCourseIds(assignedCourseIds);
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        if (id != null && id <= 0) {
            throw new InvalidModelDataException("Az oktató azonosítója csak pozitív szám lehet.");
        }
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new InvalidModelDataException("Az oktató neve nem lehet üres.");
        }
        if (name.length() < 2 || name.length() > 100) {
            throw new InvalidModelDataException("Az oktató neve 2 és 100 karakter közötti lehet.");
        }
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        if (email == null || email.isBlank()) {
            throw new InvalidModelDataException("Az oktató e-mail címe nem lehet üres.");
        }
        if (!email.contains("@") || !email.contains(".")) {
            throw new InvalidModelDataException("Az oktató e-mail címe nem megfelelő formátumú.");
        }
        this.email = email;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        if (title == null || title.isBlank()) {
            throw new InvalidModelDataException("Az oktató beosztása nem lehet üres.");
        }
        if (title.length() < 2 || title.length() > 50) {
            throw new InvalidModelDataException("Az oktató beosztása 2 és 50 karakter közötti lehet.");
        }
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

    public void addAssignedCourseId(Long courseId) {
        if (courseId == null || courseId <= 0) {
            throw new InvalidModelDataException("A kurzus azonosítója csak pozitív szám lehet.");
        }
        assignedCourseIds.add(courseId);
    }

    public void removeAssignedCourseId(Long courseId) {
        if (courseId != null) {
            assignedCourseIds.remove(courseId);
        }
    }
}