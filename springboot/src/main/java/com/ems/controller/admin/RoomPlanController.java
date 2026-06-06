package com.ems.controller.admin;

import com.ems.common.Result;
import com.ems.entity.RoomPlan;
import com.ems.service.RoomPlanService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/room-plans")
@Tag(name = "管理端-教室安排")
public class RoomPlanController {

    @Autowired
    private RoomPlanService roomPlanService;

    @GetMapping
    @Operation(summary = "获取所有教室安排")
    public Result<List<RoomPlan>> list() {
        return Result.success(roomPlanService.list());
    }

    @PostMapping
    @Operation(summary = "创建教室安排")
    public Result<RoomPlan> create(@RequestBody RoomPlan roomPlan) {
        return Result.success(roomPlanService.create(roomPlan));
    }

    @PutMapping
    @Operation(summary = "更新教室安排")
    public Result<Void> update(@RequestBody RoomPlan roomPlan) {
        roomPlanService.update(roomPlan);
        return Result.success();
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "删除教室安排")
    public Result<Void> delete(@PathVariable Long id) {
        roomPlanService.delete(id);
        return Result.success();
    }

    @PutMapping("/{id}/occupy")
    @Operation(summary = "占用教室")
    public Result<Void> occupy(@PathVariable Long id, @RequestBody RoomPlan req) {
        roomPlanService.occupy(id, req.getCourseId(), req.getClassId(), req.getWeekday(), req.getSectionNo());
        return Result.success();
    }

    @PutMapping("/{id}/release")
    @Operation(summary = "释放教室")
    public Result<Void> release(@PathVariable Long id) {
        roomPlanService.release(id);
        return Result.success();
    }
}
