package com.ems.controller.teacher;

import com.ems.common.Result;
import com.ems.entity.TeachingTask;
import com.ems.security.LoginUser;
import com.ems.service.RecordService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/teacher/tasks")
@Tag(name = "教师端-我的任务")
public class TaskController {

    @Autowired
    private RecordService recordService;

    @GetMapping
    @Operation(summary = "获取我的教学任务")
    public Result<List<TeachingTask>> myTasks(@AuthenticationPrincipal LoginUser loginUser,
                                               @RequestParam(defaultValue = "2025-2026-1") String semester) {
        if (loginUser.getTeacherId() == null) {
            return Result.error("当前用户不是教师");
        }
        return Result.success(recordService.getTeacherTasks(loginUser.getTeacherId(), semester));
    }
}
