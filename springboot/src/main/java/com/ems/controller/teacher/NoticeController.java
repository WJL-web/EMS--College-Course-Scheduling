package com.ems.controller.teacher;

import com.ems.common.Result;
import com.ems.entity.Notice;
import com.ems.service.NoticeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController("teacherNoticeController")
@RequestMapping("/api/teacher/notices")
@Tag(name = "教师端-公告查询")
public class NoticeController {

    @Autowired
    private NoticeService noticeService;

    @GetMapping
    @Operation(summary = "获取教师公告")
    public Result<List<Notice>> list() {
        return Result.success(noticeService.listByTargetRole("TEACHER"));
    }

    @GetMapping("/{id}")
    @Operation(summary = "获取公告详情")
    public Result<Notice> getById(@PathVariable Long id) {
        return Result.success(noticeService.getById(id));
    }
}
