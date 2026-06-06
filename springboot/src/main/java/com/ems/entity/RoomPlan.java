package com.ems.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("room_plan")
public class RoomPlan {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String semester;
    private String roomName;
    private Integer capacity;
    private Integer weekday;
    private Integer sectionNo;
    private Long courseId;
    private Long classId;
    private Integer status;
    private LocalDateTime createTime;
}
