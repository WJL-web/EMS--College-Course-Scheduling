package com.ems.controller.student;

import com.ems.common.Result;
import com.ems.entity.ExamPlan;
import com.ems.security.LoginUser;
import com.ems.service.ExamPlanService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController("studentExamPlanController")
@RequestMapping("/api/student/exam-plans")
@Tag(name = "学生端-考试安排")
public class ExamPlanController {

    @Autowired
    private ExamPlanService examPlanService;

    @GetMapping
    @Operation(summary = "获取班级考试安排")
    public Result<List<ExamPlan>> list(@AuthenticationPrincipal LoginUser loginUser) {
        if (loginUser.getClassId() == null) {
            return Result.error("未找到该学生的班级信息");
        }
        return Result.success(examPlanService.listByClassId(loginUser.getClassId()));
    }
}
