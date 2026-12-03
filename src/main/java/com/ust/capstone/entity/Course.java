package com.ust.capstone.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

/**
 * A course in the catalogue. One object is one row of the courses table (see schema.sql).
 *
 * CP1: turn this class into a JPA entity and add the validation rules given in the task.
 * Keep the field names. They are the JSON names used by the API.
 */
@Entity
@Table(name = "courses")
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "code is required")
    private String code;

    @NotBlank(message = "title is required")
    private String title;

    @NotBlank(message = "category is required")
    private String category;

    @PositiveOrZero(message = "feeCents must be 0 or greater")
    private long feeCents;      // course fee in whole cents

    @Positive(message = "seats must be greater than 0")
    private int seats;          // seats available in total

    @PositiveOrZero(message = "enrolled must be 0 or greater")
    private int enrolled;       // seats already taken

    private boolean active;     // false when the course is not offered at present

    public Course() {
    }

    public Course(String code, String title, String category, long feeCents, int seats, int enrolled, boolean active) {
        this.code = code;
        this.title = title;
        this.category = category;
        this.feeCents = feeCents;
        this.seats = seats;
        this.enrolled = enrolled;
        this.active = active;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public long getFeeCents() {
        return feeCents;
    }

    public void setFeeCents(long feeCents) {
        this.feeCents = feeCents;
    }

    public int getSeats() {
        return seats;
    }

    public void setSeats(int seats) {
        this.seats = seats;
    }

    public int getEnrolled() {
        return enrolled;
    }

    public void setEnrolled(int enrolled) {
        this.enrolled = enrolled;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }
}
