package com.ust.capstone.controller;

import com.ust.capstone.entity.Course;
import com.ust.capstone.service.CourseService;
import com.ust.capstone.service.impl.CourseServiceImpl;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/courses")
public class CourseController {
    private final CourseService courseService;

    public CourseController(CourseService courseService){
        this.courseService = courseService;
    }

    @PostMapping
    public ResponseEntity<Course> saveCourse(@Valid @RequestBody Course course){
        Course created = courseService.createCourse(course);
        return new ResponseEntity<>(created, HttpStatus.CREATED) ;
    }

    @GetMapping
    public ResponseEntity<List<Course>> listCourses(){
        return ResponseEntity.ok(courseService.listCourses());
    }


    @GetMapping("/{id}")
    public ResponseEntity<Course> getCourse(@PathVariable Long id){
        return ResponseEntity.ok(courseService.getCourse(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Course> updateCourse(@PathVariable Long id, @Valid @RequestBody Course course){
        return ResponseEntity.ok(courseService.updateCourse(id, course));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Course> deleteCourse(@PathVariable Long id){
        courseService.deleteCourse(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/revenue/{category}")
    public ResponseEntity<Long> getCourse(@PathVariable String category){
        return ResponseEntity.ok(courseService.calcRevenueCents(category));
    }

}
