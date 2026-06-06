package com.ems.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ems.entity.Teacher;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface TeacherMapper extends BaseMapper<Teacher> {

    @Select("SELECT t.*, u.real_name FROM teacher t JOIN sys_user u ON t.user_id = u.id WHERE t.college_id = #{collegeId}")
    List<Teacher> selectByCollegeId(Long collegeId);
}
