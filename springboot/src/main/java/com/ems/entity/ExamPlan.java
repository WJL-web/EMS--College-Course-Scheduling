package com.ems.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Data
@TableName("exam_plan")
public class ExamPlan {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String semester;
    private Long courseId;
    private Long classId;
    private LocalDate examDate;
    private LocalTime startTime;
    private LocalTime endTime;
    private String room;
    private Long invigilatorId;
    private Integer status;
    private LocalDateTime createTime;
}
