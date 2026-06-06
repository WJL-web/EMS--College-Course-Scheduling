package com.ems.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ems.entity.TaskPool;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface TaskPoolMapper extends BaseMapper<TaskPool> {

    @Select("SELECT tp.*, co.course_name, cl.class_name " +
            "FROM task_pool tp " +
            "LEFT JOIN course co ON tp.course_id = co.id " +
            "LEFT JOIN class cl ON tp.class_id = cl.id " +
            "ORDER BY tp.create_time DESC")
    List<TaskPool> selectAllWithDetails();
}
