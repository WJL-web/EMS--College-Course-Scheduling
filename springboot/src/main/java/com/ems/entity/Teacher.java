package com.ems.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("teacher")
public class Teacher {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Long userId;
    private String teacherNo;
    private String titleName;
    private Integer titleLevel;
    private Long collegeId;
    private Integer isMiddleLeader;
    private Integer maxHours;
    private Integer status;
    @TableField(exist = false)
    private String realName;
    @TableField(exist = false)
    private String collegeName;
    @TableField(exist = false)
    private Long departmentId;
}
