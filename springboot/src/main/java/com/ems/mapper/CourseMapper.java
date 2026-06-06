package com.ems.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ems.entity.Course;

import java.util.List;

public interface CourseMapper extends BaseMapper<Course> {
    List<Course> selectByDepartmentId(Long departmentId);
}
