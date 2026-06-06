package com.ems.controller.teacher;

import com.ems.common.Result;
import com.ems.entity.TeachingApplication;
import com.ems.security.LoginUser;
import com.ems.service.TeachingApplicationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/teacher/applications")
@Tag(name = "教师端-我的申报")
public class ApplyController {

    private static final Logger log = LoggerFactory.getLogger(ApplyController.class);

    @Autowired
    private TeachingApplicationService applicationService;

    @GetMapping
    @Operation(summary = "获取我的申报列表")
    public Result<List<TeachingApplication>> myApplications(@AuthenticationPrincipal LoginUser loginUser) {
        if (loginUser.getTeacherId() == null) return Result.success(List.of());
        return Result.success(applicationService.listByTeacherId(loginUser.getTeacherId()));
    }

    @PostMapping
    @Operation(summary = "提交申报")
    public Result<TeachingApplication> create(@RequestBody TeachingApplication app,
                                              @AuthenticationPrincipal LoginUser loginUser) {
        app.setTeacherId(loginUser.getTeacherId());
        if (app.getTeacherId() == null) throw new IllegalArgumentException("当前用户不是教师");
        log.info("教师[{}]提交申报: 计划ID={}", loginUser.getTeacherId(), app.getTeachingPlanId());
        return Result.success(applicationService.create(app));
    }
}
