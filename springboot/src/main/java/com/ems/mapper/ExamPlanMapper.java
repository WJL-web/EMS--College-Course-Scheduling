package com.ems.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ems.entity.ExamPlan;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface ExamPlanMapper extends BaseMapper<ExamPlan> {

    @Select("SELECT ep.*, co.course_name, cl.class_name, t.real_name as invigilator_name " +
            "FROM exam_plan ep " +
            "LEFT JOIN course co ON ep.course_id = co.id " +
            "LEFT JOIN class cl ON ep.class_id = cl.id " +
            "LEFT JOIN sys_user t ON ep.invigilator_id = t.id " +
            "ORDER BY ep.exam_date, ep.start_time")
    List<ExamPlan> selectAllWithDetails();

    @Select("SELECT ep.*, co.course_name, cl.class_name, t.real_name as invigilator_name " +
            "FROM exam_plan ep " +
            "LEFT JOIN course co ON ep.course_id = co.id " +
            "LEFT JOIN class cl ON ep.class_id = cl.id " +
            "LEFT JOIN sys_user t ON ep.invigilator_id = t.id " +
            "WHERE ep.class_id = #{classId} " +
            "ORDER BY ep.exam_date, ep.start_time")
    List<ExamPlan> selectByClassId(Long classId);
}
