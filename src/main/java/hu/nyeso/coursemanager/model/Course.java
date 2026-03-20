package hu.nyeso.coursemanager.model;

import java.util.LinkedHashSet;
import java.util.Set;

public class Course {

    private Long id;
    private String name;
    private String code;
    private int credit;
    private boolean mandatory;
    private Long teacherId;
    private Set<Long> enrolledStudentIds;

    public Course() {
        this.enrolledStudentIds = new LinkedHashSet<>();
    }

    public Course(Long id, String name, String code, int credit, boolean mandatory, Long teacherId, Set<Long> enrolledStudentIds) {
        setId(id);
        setName(name);
        setCode(code);
        setCredit(credit);
        setMandatory(mandatory);
        setTeacherId(teacherId);
        setEnrolledStudentIds(enrolledStudentIds);
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        if (id != null && id <= 0) {
            throw new InvalidModelDataException("A kurzus azonosítója csak pozitív szám lehet.");
        }
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new InvalidModelDataException("A kurzus neve nem lehet üres.");
        }
        if (name.length() < 2 || name.length() > 100) {
            throw new InvalidModelDataException("A kurzus neve 2 és 100 karakter közötti lehet.");
        }
        this.name = name;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        if (code == null || code.isBlank()) {
            throw new InvalidModelDataException("A kurzus kódja nem lehet üres.");
        }
        if (code.length() < 3 || code.length() > 20) {
            throw new InvalidModelDataException("A kurzus kódja 3 és 20 karakter közötti lehet.");
        }
        this.code = code;
    }

    public int getCredit() {
        return credit;
    }

    public void setCredit(int credit) {
        if (credit < 1 || credit > 30) {
            throw new InvalidModelDataException("A kreditérték 1 és 30 közé kell essen.");
        }
        this.credit = credit;
    }

    public boolean isMandatory() {
        return mandatory;
    }

    public void setMandatory(boolean mandatory) {
        this.mandatory = mandatory;
    }

    public Long getTeacherId() {
        return teacherId;
    }

    public void setTeacherId(Long teacherId) {
        if (teacherId != null && teacherId <= 0) {
            throw new InvalidModelDataException("Az oktató azonosítója csak pozitív szám lehet.");
        }
        this.teacherId = teacherId;
    }

    public Set<Long> getEnrolledStudentIds() {
        return new LinkedHashSet<>(enrolledStudentIds);
    }

    public void setEnrolledStudentIds(Set<Long> enrolledStudentIds) {
        if (enrolledStudentIds == null) {
            this.enrolledStudentIds = new LinkedHashSet<>();
        } else {
            this.enrolledStudentIds = new LinkedHashSet<>(enrolledStudentIds);
        }
    }

    public void addEnrolledStudentId(Long studentId) {
        if (studentId == null || studentId <= 0) {
            throw new InvalidModelDataException("A hallgató azonosítója csak pozitív szám lehet.");
        }
        enrolledStudentIds.add(studentId);
    }

    public void removeEnrolledStudentId(Long studentId) {
        if (studentId != null) {
            enrolledStudentIds.remove(studentId);
        }
    }
}