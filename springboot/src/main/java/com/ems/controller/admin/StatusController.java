package com.ems.controller.admin;

import com.ems.common.Result;
import com.ems.entity.TeachingPlan;
import com.ems.mapper.TeachingPlanMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/admin/status")
@Tag(name = "管理端-进度总览")
public class StatusController {

    @Autowired
    private TeachingPlanMapper planMapper;

    @GetMapping
    @Operation(summary = "获取各状态计划数量")
    public Result<Map<String, Object>> getStatusBoard() {
        List<TeachingPlan> plans = planMapper.selectAllWithNames();

        Map<Integer, Long> statusCounts = plans.stream()
                .filter(p -> p.getStatus() != null)
                .collect(Collectors.groupingBy(TeachingPlan::getStatus, Collectors.counting()));

        long total = plans.size();
        long published = statusCounts.getOrDefault(1, 0L);
        long configured = statusCounts.getOrDefault(2, 0L);
        long approved = statusCounts.getOrDefault(4, 0L);
        long scheduled = statusCounts.getOrDefault(5, 0L);

        Map<String, Object> data = new HashMap<>();
        data.put("total", total);
        data.put("draft", statusCounts.getOrDefault(0, 0L));
        data.put("published", published);
        data.put("configured", configured);
        data.put("deptApproved", statusCounts.getOrDefault(3, 0L));
        data.put("collegeApproved", approved);
        data.put("scheduled", scheduled);
        data.put("progressRate", total > 0 ? Math.round((double) scheduled / total * 100) : 0);
        data.put("plans", plans);

        return Result.success(data);
    }
}
