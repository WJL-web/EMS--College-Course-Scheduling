package com.ems.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("task_pool")
public class TaskPool {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String semester;
    private Long courseId;
    private Long classId;
    private Integer totalHours;
    private Integer weeklyHours;
    private Integer requiredTitleLevel;
    private Integer status;
    private Long assignedTeacherId;
    private LocalDateTime createTime;
}
