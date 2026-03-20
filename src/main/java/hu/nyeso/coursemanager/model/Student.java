package hu.nyeso.coursemanager.model;

import java.util.LinkedHashSet;
import java.util.Set;

public class Student {

    private Long id;
    private String name;
    private String email;
    private int age;
    private boolean active;
    private Set<Long> enrolledCourseIds;

    public Student() {
        this.enrolledCourseIds = new LinkedHashSet<>();
    }

    public Student(Long id, String name, String email, int age, boolean active, Set<Long> enrolledCourseIds) {
        setId(id);
        setName(name);
        setEmail(email);
        setAge(age);
        setActive(active);
        setEnrolledCourseIds(enrolledCourseIds);
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        if (id != null && id <= 0) {
            throw new InvalidModelDataException("A hallgató azonosítója csak pozitív szám lehet.");
        }
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new InvalidModelDataException("A hallgató neve nem lehet üres.");
        }
        if (name.length() < 2 || name.length() > 100) {
            throw new InvalidModelDataException("A hallgató neve 2 és 100 karakter közötti lehet.");
        }
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        if (email == null || email.isBlank()) {
            throw new InvalidModelDataException("Az e-mail cím nem lehet üres.");
        }
        if (!email.contains("@") || !email.contains(".")) {
            throw new InvalidModelDataException("Az e-mail cím formátuma nem megfelelő.");
        }
        this.email = email;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age < 16 || age > 100) {
            throw new InvalidModelDataException("A hallgató életkora 16 és 100 év közé kell essen.");
        }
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

    public void addEnrolledCourseId(Long courseId) {
        if (courseId == null || courseId <= 0) {
            throw new InvalidModelDataException("A kurzus azonosítója csak pozitív szám lehet.");
        }
        enrolledCourseIds.add(courseId);
    }

    public void removeEnrolledCourseId(Long courseId) {
        if (courseId != null) {
            enrolledCourseIds.remove(courseId);
        }
    }
}