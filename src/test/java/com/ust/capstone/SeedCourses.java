package com.ust.capstone;

import com.ust.capstone.entity.Course;

import java.util.List;

/** The twelve courses from data.sql, used as expected values in the unit tests. */
public final class SeedCourses {

    private SeedCourses() {
    }

    public static List<Course> all() {
        return List.of(
                course(1L, "CN-101", "Photo Walks", "Arts", 11000, 20, 19, true),
                course(2L, "CN-102", "Knife Skills", "Cooking", 27900, 14, 13, false),
                course(3L, "CN-103", "Couch to 5K", "Fitness", 19300, 12, 0, true),
                course(4L, "CN-104", "Japanese Kana", "Languages", 7800, 24, 22, true),
                course(5L, "CN-105", "Watercolour Basics", "Arts", 17400, 22, 22, true),
                course(6L, "CN-106", "Bread at Home", "Cooking", 5400, 17, 16, true),
                course(7L, "CN-107", "Dance Cardio", "Fitness", 16500, 23, 18, false),
                course(8L, "CN-108", "Sign Language Intro", "Languages", 20100, 20, 10, false),
                course(9L, "CN-109", "Sketching People", "Arts", 20000, 29, 27, true),
                course(10L, "CN-110", "Pasta Workshop", "Cooking", 19300, 29, 29, false),
                course(11L, "CN-111", "Yoga Flow", "Fitness", 29700, 11, 9, true),
                course(12L, "CN-112", "French Cafe Talk", "Languages", 25000, 11, 4, true));
    }

    public static Course byId(long id) {
        return all().stream()
                .filter(course -> course.getId() == id)
                .findFirst()
                .orElseThrow();
    }

    private static Course course(Long id, String code, String title, String category,
                                 long feeCents, int seats, int enrolled, boolean active) {
        Course course = new Course(code, title, category, feeCents, seats, enrolled, active);
        course.setId(id);
        return course;
    }
}
