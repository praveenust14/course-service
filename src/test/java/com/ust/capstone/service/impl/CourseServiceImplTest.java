package com.ust.capstone.service.impl;

import com.ust.capstone.SeedCourses;
import com.ust.capstone.entity.Course;
import com.ust.capstone.exception.CourseNotFoundException;
import com.ust.capstone.repository.CourseRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.never;

@ExtendWith(MockitoExtension.class)
class CourseServiceImplTest {

    @Mock
    private CourseRepository courseRepository;

    @InjectMocks
    private CourseServiceImpl courseService;

    @Test
    void listCoursesReturnsAllTwelveSeedCourses() {
        when(courseRepository.findAll()).thenReturn(SeedCourses.all());

        List<Course> courses = courseService.listCourses();

        assertEquals(12, courses.size());
    }

    @Test
    void getCourseReturnsPastaWorkshopForId10() {
        when(courseRepository.findById(10L)).thenReturn(Optional.of(SeedCourses.byId(10)));

        Course course = courseService.getCourse(10L);

        assertEquals("Pasta Workshop", course.getTitle());
    }

    @Test
    void getCourseThrowsWhenIdDoesNotExist() {
        when(courseRepository.findById(999999L)).thenReturn(Optional.empty());

        assertThrows(CourseNotFoundException.class, () -> courseService.getCourse(999999L));
    }

    @Test
    void createCourseSavesAndReturnsTheCourse() {
        Course newCourse = new Course("TMP-1", "Temporary check course", "Languages", 1000, 5, 0, false);
        Course saved = new Course("TMP-1", "Temporary check course", "Languages", 1000, 5, 0, false);
        saved.setId(13L);
        when(courseRepository.save(any(Course.class))).thenReturn(saved);

        Course result = courseService.createCourse(newCourse);

        assertEquals(13L, result.getId());
        verify(courseRepository).save(newCourse);
    }

    @Test
    void updateCourseChangesFeeTo16600() {
        Course existing = SeedCourses.byId(10);
        Course changes = new Course("CN-110", "Pasta Workshop", "Cooking", 16600, 29, 29, false);
        when(courseRepository.findById(10L)).thenReturn(Optional.of(existing));
        when(courseRepository.save(any(Course.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Course result = courseService.updateCourse(10L, changes);

        assertEquals(16600, result.getFeeCents());
    }

    @Test
    void updateCourseThrowsWhenIdDoesNotExist() {
        when(courseRepository.findById(999999L)).thenReturn(Optional.empty());
        Course changes = new Course("CN-110", "Pasta Workshop", "Cooking", 16600, 29, 29, false);

        assertThrows(CourseNotFoundException.class, () -> courseService.updateCourse(999999L, changes));
        verify(courseRepository, never()).save(any(Course.class));
    }

    @Test
    void deleteCourseRemovesTheCourse() {
        Course existing = SeedCourses.byId(10);
        when(courseRepository.findById(10L)).thenReturn(Optional.of(existing));

        courseService.deleteCourse(10L);

        verify(courseRepository).delete(existing);
    }

    @Test
    void deleteCourseThrowsWhenIdDoesNotExist() {
        when(courseRepository.findById(999999L)).thenReturn(Optional.empty());

        assertThrows(CourseNotFoundException.class, () -> courseService.deleteCourse(999999L));
        verify(courseRepository, never()).delete(any(Course.class));
    }

    @Test
    void revenueForLanguagesIs271600() {
        // Active Languages courses in data.sql: CN-104 (22 x 7800) and CN-112 (4 x 25000).
        // CN-108 is Languages but inactive, so the repository does not return it.
        when(courseRepository.findByCategoryAndActiveTrue("Languages"))
                .thenReturn(List.of(SeedCourses.byId(4), SeedCourses.byId(12)));

        assertEquals(271600, courseService.calcRevenueCents("Languages"));
    }

    @Test
    void revenueIsZeroWhenCategoryHasNoActiveCourses() {
        when(courseRepository.findByCategoryAndActiveTrue("Unknown")).thenReturn(List.of());

        assertEquals(0, courseService.calcRevenueCents("Unknown"));
    }
}
