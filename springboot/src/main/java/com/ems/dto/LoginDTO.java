package com.ems.dto;

import lombok.Data;

@Data
public class LoginDTO {
    private String username;
    private String password;
    /** 登录门户: admin / teacher / student */
    private String portal;
}
