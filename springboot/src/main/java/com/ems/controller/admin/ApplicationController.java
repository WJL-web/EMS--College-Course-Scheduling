package com.ems.controller.admin;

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
@RequestMapping("/api/admin/applications")
@Tag(name = "管理端-教师申报管理")
public class ApplicationController {

    private static final Logger log = LoggerFactory.getLogger(ApplicationController.class);

    @Autowired
    private TeachingApplicationService applicationService;

    @GetMapping
    @Operation(summary = "获取所有申报")
    public Result<List<TeachingApplication>> list(@AuthenticationPrincipal LoginUser loginUser) {
        if (loginUser.getRoleLevel() <= 1 && loginUser.getCollegeId() != null) {
            return Result.success(applicationService.listByCollegeId(loginUser.getCollegeId()));
        }
        return Result.success(applicationService.list());
    }
}
