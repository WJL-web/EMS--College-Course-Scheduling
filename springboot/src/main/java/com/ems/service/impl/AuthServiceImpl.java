package com.ems.service.impl;

import com.ems.common.JwtUtil;
import com.ems.common.Result;
import com.ems.dto.LoginDTO;
import com.ems.dto.LoginResultDTO;
import com.ems.entity.SysUser;
import com.ems.mapper.SysUserMapper;
import com.ems.security.LoginUser;
import com.ems.service.AuthService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class AuthServiceImpl implements AuthService {

    private static final Logger log = LoggerFactory.getLogger(AuthServiceImpl.class);

    @Autowired
    private AuthenticationManager authenticationManager;
    @Autowired
    private JwtUtil jwtUtil;
    @Autowired
    private SysUserMapper sysUserMapper;
    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public LoginResultDTO login(LoginDTO dto) {
        Authentication authenticate = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(dto.getUsername(), dto.getPassword()));
        LoginUser loginUser = (LoginUser) authenticate.getPrincipal();

        // Portal role validation
        String portal = dto.getPortal() != null ? dto.getPortal() : "admin";
        List<String> roles = loginUser.getRoles();
        switch (portal) {
            case "admin":
                if (roles.stream().noneMatch(r -> r.startsWith("ADMIN_") || r.equals("DIRECTOR_DEPT"))) {
                    throw new IllegalArgumentException("该用户无管理端访问权限");
                }
                break;
            case "teacher":
                if (!roles.contains("TEACHER") && !roles.contains("DIRECTOR_DEPT")) {
                    throw new IllegalArgumentException("该用户无教师端访问权限");
                }
                break;
            case "student":
                if (!roles.contains("STUDENT")) {
                    throw new IllegalArgumentException("该用户无学生端访问权限");
                }
                break;
            default:
                throw new IllegalArgumentException("无效的登录门户: " + portal);
        }

        Map<String, Object> extraClaims = new HashMap<>();
        if (loginUser.getTeacherId() != null) extraClaims.put("teacherId", loginUser.getTeacherId());
        if (loginUser.getStudentId() != null) extraClaims.put("studentId", loginUser.getStudentId());
        if (loginUser.getClassId() != null) extraClaims.put("classId", loginUser.getClassId());
        if (loginUser.getCollegeId() != null) extraClaims.put("collegeId", loginUser.getCollegeId());
        if (loginUser.getDepartmentId() != null) extraClaims.put("departmentId", loginUser.getDepartmentId());

        String token = jwtUtil.generateToken(
                loginUser.getUserId(),
                loginUser.getUsername(),
                loginUser.getRoles(),
                extraClaims
        );

        LoginResultDTO result = new LoginResultDTO();
        result.setToken(token);
        result.setUserId(loginUser.getUserId());
        result.setUsername(loginUser.getUsername());
        result.setRealName(loginUser.getUsername());
        result.setRoles(loginUser.getRoles());
        result.setRoleLevel(loginUser.getRoleLevel());
        result.setTeacherId(loginUser.getTeacherId());
        result.setStudentId(loginUser.getStudentId());
        result.setClassId(loginUser.getClassId());
        result.setCollegeId(loginUser.getCollegeId());

        // Get real name from DB
        SysUser user = sysUserMapper.selectById(loginUser.getUserId());
        if (user != null) {
            result.setRealName(user.getRealName());
        }

        log.info("用户[{}]通过[{}]门户登录成功, 角色={}", loginUser.getUsername(), portal, loginUser.getRoles());
        return result;
    }

    @Override
    public Result<Void> resetAllPasswords() {
        log.info("管理员重置所有用户密码为默认密码123456");
        String encoded = passwordEncoder.encode("123456");
        sysUserMapper.updatePasswordByUsername("admin", encoded);
        sysUserMapper.updatePasswordByUsername("xy001", encoded);
        sysUserMapper.updatePasswordByUsername("xy002", encoded);
        sysUserMapper.updatePasswordByUsername("js001", encoded);
        sysUserMapper.updatePasswordByUsername("js002", encoded);
        sysUserMapper.updatePasswordByUsername("js003", encoded);
        sysUserMapper.updatePasswordByUsername("js004", encoded);
        sysUserMapper.updatePasswordByUsername("js005", encoded);
        sysUserMapper.updatePasswordByUsername("js006", encoded);
        sysUserMapper.updatePasswordByUsername("js007", encoded);
        sysUserMapper.updatePasswordByUsername("S001", encoded);
        sysUserMapper.updatePasswordByUsername("S002", encoded);
        sysUserMapper.updatePasswordByUsername("S003", encoded);
        sysUserMapper.updatePasswordByUsername("S004", encoded);
        sysUserMapper.updatePasswordByUsername("S005", encoded);
        sysUserMapper.updatePasswordByUsername("S006", encoded);
        return Result.success();
    }
}
