package com.ust.capstone.controller;

import com.ust.capstone.SeedCourses;
import com.ust.capstone.entity.Course;
import com.ust.capstone.exception.CourseNotFoundException;
import com.ust.capstone.service.CourseService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(CourseController.class)
class CourseControllerTest {

    private static final String VALID_COURSE = """
            {"code":"TMP-1","title":"Temporary check course","category":"Languages",
             "feeCents":1000,"seats":5,"enrolled":0,"active":false}
            """;

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private CourseService courseService;

    @Test
    void postValidCourseReturns201WithId() throws Exception {
        when(courseService.createCourse(any(Course.class))).thenAnswer(invocation -> {
            Course course = invocation.getArgument(0);
            course.setId(13L);
            return course;
        });

        mockMvc.perform(post("/api/courses").contentType(MediaType.APPLICATION_JSON).content(VALID_COURSE))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(13));
    }

    @Test
    void postBlankTitleReturns400AndDoesNotSave() throws Exception {
        String blankTitle = VALID_COURSE.replace("Temporary check course", "   ");

        mockMvc.perform(post("/api/courses").contentType(MediaType.APPLICATION_JSON).content(blankTitle))
                .andExpect(status().isBadRequest());

        verify(courseService, never()).createCourse(any(Course.class));
    }

    @Test
    void postZeroSeatsReturns400() throws Exception {
        String zeroSeats = VALID_COURSE.replace("\"seats\":5", "\"seats\":0");

        mockMvc.perform(post("/api/courses").contentType(MediaType.APPLICATION_JSON).content(zeroSeats))
                .andExpect(status().isBadRequest());

        verify(courseService, never()).createCourse(any(Course.class));
    }

    @Test
    void postMissingCodeReturns400() throws Exception {
        String noCode = VALID_COURSE.replace("\"code\":\"TMP-1\",", "");

        mockMvc.perform(post("/api/courses").contentType(MediaType.APPLICATION_JSON).content(noCode))
                .andExpect(status().isBadRequest());
    }

    @Test
    void postNegativeFeeReturns400() throws Exception {
        String negativeFee = VALID_COURSE.replace("\"feeCents\":1000", "\"feeCents\":-1");

        mockMvc.perform(post("/api/courses").contentType(MediaType.APPLICATION_JSON).content(negativeFee))
                .andExpect(status().isBadRequest());
    }

    @Test
    void getAllCoursesReturnsTwelve() throws Exception {
        when(courseService.listCourses()).thenReturn(SeedCourses.all());

        mockMvc.perform(get("/api/courses"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(12));
    }

    @Test
    void getCourseTenReturnsPastaWorkshop() throws Exception {
        when(courseService.getCourse(10L)).thenReturn(SeedCourses.byId(10));

        mockMvc.perform(get("/api/courses/10"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("Pasta Workshop"));
    }

    @Test
    void getMissingCourseReturns404() throws Exception {
        when(courseService.getCourse(anyLong())).thenThrow(new CourseNotFoundException("Course Not Found for id : 999999"));

        mockMvc.perform(get("/api/courses/999999"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.error").value("Not Found"));
    }

    @Test
    void putFeeChangeReturns200WithFee16600() throws Exception {
        Course updated = SeedCourses.byId(10);
        updated.setFeeCents(16600);
        when(courseService.updateCourse(anyLong(), any(Course.class))).thenReturn(updated);

        String body = """
                {"code":"CN-110","title":"Pasta Workshop","category":"Cooking",
                 "feeCents":16600,"seats":29,"enrolled":29,"active":false}
                """;

        mockMvc.perform(put("/api/courses/10").contentType(MediaType.APPLICATION_JSON).content(body))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.feeCents").value(16600));
    }

    @Test
    void putZeroSeatsReturns400() throws Exception {
        String body = """
                {"code":"CN-110","title":"Pasta Workshop","category":"Cooking",
                 "feeCents":16600,"seats":0,"enrolled":0,"active":false}
                """;

        mockMvc.perform(put("/api/courses/10").contentType(MediaType.APPLICATION_JSON).content(body))
                .andExpect(status().isBadRequest());

        verify(courseService, never()).updateCourse(anyLong(), any(Course.class));
    }

    @Test
    void deleteCourseReturns204() throws Exception {
        mockMvc.perform(delete("/api/courses/13"))
                .andExpect(status().isNoContent());
    }

    @Test
    void deleteMissingCourseReturns404() throws Exception {
        org.mockito.Mockito.doThrow(new CourseNotFoundException("Course Not Found for id : 999999"))
                .when(courseService).deleteCourse(anyLong());

        mockMvc.perform(delete("/api/courses/999999"))
                .andExpect(status().isNotFound());
    }

    @Test
    void revenueForLanguagesReturns271600() throws Exception {
        when(courseService.calcRevenueCents("Languages")).thenReturn(271600L);

        mockMvc.perform(get("/api/courses/revenue/Languages"))
                .andExpect(status().isOk())
                .andExpect(content().string("271600"));
    }
}
