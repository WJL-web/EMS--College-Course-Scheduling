package com.ems.dto;

import lombok.Data;

@Data
public class LoginResultDTO {
    private String token;
    private Long userId;
    private String username;
    private String realName;
    private java.util.List<String> roles;
    private Integer roleLevel;
    private Long teacherId;
    private Long collegeId;
    private Long departmentId;
    private Long studentId;
    private Long classId;
}
