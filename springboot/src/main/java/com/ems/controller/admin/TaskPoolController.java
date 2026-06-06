package com.ems.controller.admin;

import com.ems.common.Result;
import com.ems.entity.TaskPool;
import com.ems.service.TaskPoolService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/task-pool")
@Tag(name = "管理端-任务池管理")
public class TaskPoolController {

    @Autowired
    private TaskPoolService taskPoolService;

    @GetMapping
    @Operation(summary = "获取任务池列表")
    public Result<List<TaskPool>> list() {
        return Result.success(taskPoolService.list());
    }

    @PostMapping
    @Operation(summary = "创建任务池条目")
    public Result<TaskPool> create(@RequestBody TaskPool taskPool) {
        return Result.success(taskPoolService.create(taskPool));
    }

    @PutMapping
    @Operation(summary = "更新任务池条目")
    public Result<Void> update(@RequestBody TaskPool taskPool) {
        taskPoolService.update(taskPool);
        return Result.success();
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "删除任务池条目")
    public Result<Void> delete(@PathVariable Long id) {
        taskPoolService.delete(id);
        return Result.success();
    }

    @PutMapping("/{id}/assign")
    @Operation(summary = "分配教师")
    public Result<Void> assignTeacher(@PathVariable Long id, @RequestBody java.util.Map<String, Long> params) {
        taskPoolService.assignTeacher(id, params.get("teacherId"));
        return Result.success();
    }
}
