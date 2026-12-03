package com.ust.capstone.service.impl;

import com.ust.capstone.entity.Course;
import com.ust.capstone.exception.CourseNotFoundException;
import com.ust.capstone.repository.CourseRepository;
import com.ust.capstone.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CourseServiceImpl implements CourseService {


    private final CourseRepository courseRepository;

    public CourseServiceImpl(CourseRepository courseRepository){
        this.courseRepository = courseRepository;
    }

    @Override
    public Course createCourse(Course course) {
        return courseRepository.save(course);
    }

    @Override
    public List<Course> listCourses() {
        return courseRepository.findAll();
    }

    @Override
    public Course getCourse(Long id) {
        Course course = courseRepository.findById(id).orElseThrow(
                () -> new CourseNotFoundException("Course Not Found for id : " + id));
        return course;
    }

    @Override
    public Course updateCourse(Long id, Course updated) {
        Course existingCourse = getCourse(id);
        existingCourse.setCategory(updated.getCategory());
        existingCourse.setCode(updated.getCode());
        existingCourse.setActive(updated.isActive());
        existingCourse.setEnrolled(updated.getEnrolled());
        existingCourse.setSeats(updated.getSeats());
        existingCourse.setFeeCents(updated.getFeeCents());
        existingCourse.setTitle(updated.getTitle());
        return courseRepository.save(existingCourse);
    }

    @Override
    public void deleteCourse(Long id) {
        Course existingCourse = getCourse(id);
        courseRepository.delete(existingCourse);
    }

    @Override
    public long calcRevenueCents(String category) {
        return courseRepository.findByCategoryAndActiveTrue(category).stream()
                .mapToLong(course -> course.getFeeCents() * course.getEnrolled())
                .sum();
    }
}
