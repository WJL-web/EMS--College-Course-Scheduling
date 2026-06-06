package com.ems.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("class")
public class Clazz {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String className;
    private String major;
    private String grade;
    private Integer studentCount;
    private Long collegeId;
    @TableField(exist = false)
    private String collegeName;
}
