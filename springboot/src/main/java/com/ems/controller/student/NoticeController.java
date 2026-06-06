package com.ems.controller.student;

import com.ems.common.Result;
import com.ems.entity.Notice;
import com.ems.service.NoticeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController("studentNoticeController")
@RequestMapping("/api/student/notices")
@Tag(name = "学生端-公告查询")
public class NoticeController {

    @Autowired
    private NoticeService noticeService;

    @GetMapping
    @Operation(summary = "获取学生公告")
    public Result<List<Notice>> list() {
        return Result.success(noticeService.listByTargetRole("STUDENT"));
    }

    @GetMapping("/{id}")
    @Operation(summary = "获取公告详情")
    public Result<Notice> getById(@PathVariable Long id) {
        return Result.success(noticeService.getById(id));
    }
}
