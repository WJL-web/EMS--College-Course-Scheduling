package com.ems.controller.admin;

import com.ems.common.Result;
import com.ems.entity.Course;
import com.ems.service.CourseService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController("adminCourseController")
@RequestMapping("/api/admin/courses")
@Tag(name = "管理端-课程管理")
public class CourseController {

    private static final Logger log = LoggerFactory.getLogger(CourseController.class);

    @Autowired
    private CourseService courseService;

    @GetMapping
    @Operation(summary = "获取所有课程")
    public Result<List<Course>> list() {
        return Result.success(courseService.list());
    }

    @GetMapping("/{id}")
    @Operation(summary = "获取课程详情")
    public Result<Course> getById(@PathVariable Long id) {
        return Result.success(courseService.getById(id));
    }

    @PostMapping
    @Operation(summary = "创建课程")
    public Result<Course> create(@RequestBody Course course) {
        log.info("创建课程: {}", course.getCourseName());
        return Result.success(courseService.create(course));
    }

    @PutMapping
    @Operation(summary = "更新课程")
    public Result<Void> update(@RequestBody Course course) {
        courseService.update(course);
        return Result.success();
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "删除课程")
    public Result<Void> delete(@PathVariable Long id) {
        courseService.delete(id);
        return Result.success();
    }
}
