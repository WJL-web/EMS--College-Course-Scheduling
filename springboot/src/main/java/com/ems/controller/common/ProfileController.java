package com.ems.controller.common;

import com.ems.common.Result;
import com.ems.entity.SysUser;
import com.ems.mapper.SysUserMapper;
import com.ems.security.LoginUser;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/common/profile")
@Tag(name = "公共-用户信息")
public class ProfileController {

    @Autowired
    private SysUserMapper sysUserMapper;
    @Autowired
    private PasswordEncoder passwordEncoder;

    @GetMapping
    @Operation(summary = "获取当前用户信息")
    public Result<SysUser> getProfile(@AuthenticationPrincipal LoginUser loginUser) {
        SysUser user = sysUserMapper.selectById(loginUser.getUserId());
        if (user != null) user.setPassword(null);
        return Result.success(user);
    }

    @PutMapping("/password")
    @Operation(summary = "修改密码")
    public Result<Void> changePassword(@AuthenticationPrincipal LoginUser loginUser,
                                        @RequestBody Map<String, String> params) {
        String oldPwd = params.get("oldPassword");
        String newPwd = params.get("newPassword");
        SysUser user = sysUserMapper.selectById(loginUser.getUserId());
        if (user == null) return Result.error("用户不存在");
        if (!passwordEncoder.matches(oldPwd, user.getPassword())) {
            return Result.error("原密码错误");
        }
        user.setPassword(passwordEncoder.encode(newPwd));
        sysUserMapper.updateById(user);
        return Result.success();
    }
}
