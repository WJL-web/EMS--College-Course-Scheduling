package com.ems.controller.admin;

import com.ems.common.Result;
import com.ems.dto.LoginDTO;
import com.ems.dto.LoginResultDTO;
import com.ems.service.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController("adminAuthController")
@RequestMapping("/api/admin/auth")
@Tag(name = "管理端-认证")
public class AuthController {

    private static final Logger log = LoggerFactory.getLogger(AuthController.class);

    @Autowired
    private AuthService authService;

    @PostMapping("/login")
    @Operation(summary = "管理端登录")
    public Result<LoginResultDTO> login(@RequestBody LoginDTO dto) {
        dto.setPortal("admin");
        log.info("管理端登录: username={}", dto.getUsername());
        return Result.success(authService.login(dto));
    }

    @PostMapping("/reset-passwords")
    @Operation(summary = "重置所有用户密码为123456")
    public Result<Void> resetPasswords() {
        log.info("管理员触发了所有用户密码重置操作");
        return authService.resetAllPasswords();
    }
}
