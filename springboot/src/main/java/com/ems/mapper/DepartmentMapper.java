package com.ems.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ems.entity.Department;

import java.util.List;

public interface DepartmentMapper extends BaseMapper<Department> {
    List<Department> selectByCollegeId(Long collegeId);
}
