package com.ust.capstone.service;

import com.ust.capstone.entity.Course;

import java.util.List;

/**
 * Supplied. The business operations of the course catalogue.
 * CP1: write a class that implements this interface. The controller must use it.
 */
public interface CourseService {

    /** Saves a new course and returns it with its generated id. */
    Course createCourse(Course course);

    /** Returns every course. */
    List<Course> listCourses();

    /** Returns the course with this id. Throws CourseNotFoundException when there is none. */
    Course getCourse(Long id);

    /** Replaces the details of the course with this id and returns it. Throws CourseNotFoundException when there is none. */
    Course updateCourse(Long id, Course changes);

    /** Deletes the course with this id. Throws CourseNotFoundException when there is none. */
    void deleteCourse(Long id);

    /** Revenue of a category in whole cents: fee x enrolled, added up over the ACTIVE courses of the category. */
    long calcRevenueCents(String category);
}
