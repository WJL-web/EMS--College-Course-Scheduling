package com.ems.controller.student;

import com.ems.common.Result;
import com.ems.dto.LoginDTO;
import com.ems.dto.LoginResultDTO;
import com.ems.service.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController("studentAuthController")
@RequestMapping("/api/student/auth")
@Tag(name = "学生端-认证")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/login")
    @Operation(summary = "学生端登录")
    public Result<LoginResultDTO> login(@RequestBody LoginDTO dto) {
        dto.setPortal("student");
        return Result.success(authService.login(dto));
    }
}
