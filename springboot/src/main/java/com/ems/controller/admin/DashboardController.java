package com.ems.controller.admin;

import com.ems.common.Result;
import com.ems.entity.*;
import com.ems.mapper.*;
import com.ems.security.LoginUser;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/admin/dashboard")
@Tag(name = "管理端-仪表盘")
public class DashboardController {

    @Autowired
    private TeachingPlanMapper planMapper;
    @Autowired
    private TeachingApplicationMapper applicationMapper;
    @Autowired
    private TeachingTaskMapper taskMapper;
    @Autowired
    private TeacherMapper teacherMapper;
    @Autowired
    private CourseMapper courseMapper;

    @GetMapping("/stats")
    @Operation(summary = "获取管理端统计数据")
    public Result<Map<String, Object>> stats() {
        Map<String, Object> data = new HashMap<>();
        data.put("planCount", planMapper.selectCount(null));
        data.put("applicationCount", applicationMapper.selectCount(null));
        data.put("taskCount", taskMapper.selectCount(null));
        data.put("teacherCount", teacherMapper.selectCount(null));
        data.put("courseCount", courseMapper.selectCount(null));
        return Result.success(data);
    }
}
