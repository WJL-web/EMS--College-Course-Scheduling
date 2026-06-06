package com.ems.controller.common;

import com.ems.common.Result;
import com.ems.entity.College;
import com.ems.entity.Department;
import com.ems.service.CollegeService;
import com.ems.service.DepartmentService;
import com.ems.service.RecordService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/common/colleges")
@Tag(name = "公共-院系查询")
public class CollegeController {

    @Autowired
    private CollegeService collegeService;
    @Autowired
    private DepartmentService departmentService;
    @Autowired
    private RecordService recordService;

    @GetMapping
    @Operation(summary = "获取所有学院")
    public Result<List<College>> list() {
        return Result.success(collegeService.list());
    }

    @GetMapping("/{collegeId}/departments")
    @Operation(summary = "获取学院下的教研室")
    public Result<List<Department>> listDepartments(@PathVariable Long collegeId) {
        return Result.success(departmentService.listByCollegeId(collegeId));
    }

    @GetMapping("/semesters")
    @Operation(summary = "获取所有学期")
    public Result<List<String>> listSemesters() {
        return Result.success(recordService.getAllSemesters());
    }
}
