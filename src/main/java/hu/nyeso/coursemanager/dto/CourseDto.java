package hu.nyeso.coursemanager.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.util.LinkedHashSet;
import java.util.Set;

public class CourseDto {

    private Long id;

    @NotBlank(message = "A kurzus neve nem lehet üres.")
    @Size(min = 2, max = 100, message = "A kurzus neve 2 és 100 karakter közötti lehet.")
    private String name;

    @NotBlank(message = "A kurzus kódja nem lehet üres.")
    @Size(min = 3, max = 20, message = "A kurzus kódja 3 és 20 karakter közötti lehet.")
    private String code;

    @Min(value = 1, message = "A kreditérték legalább 1 kell legyen.")
    @Max(value = 30, message = "A kreditérték legfeljebb 30 lehet.")
    private int credit;

    private boolean mandatory;
    private Long teacherId;
    private Set<Long> enrolledStudentIds;

    public CourseDto() {
        this.enrolledStudentIds = new LinkedHashSet<>();
    }

    public CourseDto(Long id, String name, String code, int credit, boolean mandatory, Long teacherId,
                     Set<Long> enrolledStudentIds) {
        this.id = id;
        this.name = name;
        this.code = code;
        this.credit = credit;
        this.mandatory = mandatory;
        this.teacherId = teacherId;
        setEnrolledStudentIds(enrolledStudentIds);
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

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public int getCredit() {
        return credit;
    }

    public void setCredit(int credit) {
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
}