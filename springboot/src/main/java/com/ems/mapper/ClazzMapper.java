package com.ems.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ems.entity.Clazz;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface ClazzMapper extends BaseMapper<Clazz> {

    @Select("SELECT c.*, cl.name as college_name FROM `class` c JOIN college cl ON c.college_id = cl.id WHERE c.college_id = #{collegeId}")
    List<Clazz> selectByCollegeId(Long collegeId);
}
