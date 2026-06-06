package com.ems.controller.admin;

import com.ems.common.Result;
import com.ems.entity.ExamPlan;
import com.ems.service.ExamPlanService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController("adminExamPlanController")
@RequestMapping("/api/admin/exam-plans")
@Tag(name = "管理端-考试安排")
public class ExamPlanController {

    @Autowired
    private ExamPlanService examPlanService;

    @GetMapping
    @Operation(summary = "获取所有考试安排")
    public Result<List<ExamPlan>> list() {
        return Result.success(examPlanService.list());
    }

    @GetMapping("/{id}")
    @Operation(summary = "获取考试安排详情")
    public Result<ExamPlan> getById(@PathVariable Long id) {
        return Result.success(examPlanService.getById(id));
    }

    @PostMapping
    @Operation(summary = "创建考试安排")
    public Result<ExamPlan> create(@RequestBody ExamPlan examPlan) {
        return Result.success(examPlanService.create(examPlan));
    }

    @PutMapping
    @Operation(summary = "更新考试安排")
    public Result<Void> update(@RequestBody ExamPlan examPlan) {
        examPlanService.update(examPlan);
        return Result.success();
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "删除考试安排")
    public Result<Void> delete(@PathVariable Long id) {
        examPlanService.delete(id);
        return Result.success();
    }

    @PutMapping("/{id}/publish")
    @Operation(summary = "发布考试安排")
    public Result<Void> publish(@PathVariable Long id) {
        examPlanService.publish(id);
        return Result.success();
    }
}
