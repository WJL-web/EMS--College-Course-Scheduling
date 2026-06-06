package com.ems.controller.student;

import com.ems.common.Result;
import com.ems.entity.Course;
import com.ems.service.CourseService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController("studentCourseController")
@RequestMapping("/api/student/courses")
@Tag(name = "学生端-课程查询")
public class CourseController {

    @Autowired
    private CourseService courseService;

    @GetMapping
    @Operation(summary = "获取课程列表")
    public Result<List<Course>> list() {
        return Result.success(courseService.list());
    }

    @GetMapping("/{id}")
    @Operation(summary = "获取课程详情")
    public Result<Course> getById(@PathVariable Long id) {
        return Result.success(courseService.getById(id));
    }
}
