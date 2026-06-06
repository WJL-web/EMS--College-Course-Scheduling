package com.ems.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ems.entity.Student;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface StudentMapper extends BaseMapper<Student> {

    @Select("SELECT s.*, u.real_name, u.username, c.class_name, col.name as college_name " +
            "FROM student s " +
            "LEFT JOIN sys_user u ON s.user_id = u.id " +
            "LEFT JOIN class c ON s.class_id = c.id " +
            "LEFT JOIN college col ON s.college_id = col.id " +
            "ORDER BY s.id")
    List<Student> selectAllWithDetails();

    @Select("SELECT s.*, u.real_name, u.username, c.class_name, col.name as college_name " +
            "FROM student s " +
            "LEFT JOIN sys_user u ON s.user_id = u.id " +
            "LEFT JOIN class c ON s.class_id = c.id " +
            "LEFT JOIN college col ON s.college_id = col.id " +
            "WHERE s.user_id = #{userId}")
    Student selectByUserIdWithDetails(Long userId);
}
