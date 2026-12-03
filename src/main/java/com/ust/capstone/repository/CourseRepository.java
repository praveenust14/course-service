package com.ust.capstone.repository;

import com.ust.capstone.entity.Course;
import com.ust.capstone.service.CourseService;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {

    /** Active courses of the given category*/
    List<Course> findByCategoryAndActiveTrue(String category);
}
