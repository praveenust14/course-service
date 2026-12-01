package com.ust.capstone.repository;

import com.ust.capstone.entity.Course;
import com.ust.capstone.service.CourseService;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {

}
