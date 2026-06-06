package com.ems.controller.admin;

import com.ems.common.Result;
import com.ems.entity.Notice;
import com.ems.security.LoginUser;
import com.ems.service.NoticeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController("adminNoticeController")
@RequestMapping("/api/admin/notices")
@Tag(name = "管理端-公告管理")
public class NoticeController {

    @Autowired
    private NoticeService noticeService;

    @GetMapping
    @Operation(summary = "获取所有公告")
    public Result<List<Notice>> list() {
        return Result.success(noticeService.list());
    }

    @GetMapping("/{id}")
    @Operation(summary = "获取公告详情")
    public Result<Notice> getById(@PathVariable Long id) {
        return Result.success(noticeService.getById(id));
    }

    @PostMapping
    @Operation(summary = "创建公告")
    public Result<Notice> create(@RequestBody Notice notice, @AuthenticationPrincipal LoginUser loginUser) {
        return Result.success(noticeService.create(notice, loginUser.getUserId()));
    }

    @PutMapping
    @Operation(summary = "更新公告")
    public Result<Void> update(@RequestBody Notice notice) {
        noticeService.update(notice);
        return Result.success();
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "删除公告")
    public Result<Void> delete(@PathVariable Long id) {
        noticeService.delete(id);
        return Result.success();
    }
}
