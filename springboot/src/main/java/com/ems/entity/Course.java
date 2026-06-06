package com.ems.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;

@Data
@TableName("course")
public class Course {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String courseCode;
    private String courseName;
    private Long departmentId;
    private Integer totalHours;
    private Integer weeklyHours;
    private BigDecimal credit;
    private String courseType;
    private Integer isCore;
    private Integer requiredTitleLevel;
    @TableField(exist = false)
    private String departmentName;
}
