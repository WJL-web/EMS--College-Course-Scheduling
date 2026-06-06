package com.ems.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.ems.entity.Course;
import com.ems.mapper.CourseMapper;
import com.ems.service.CourseService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseServiceImpl implements CourseService {

    private static final Logger log = LoggerFactory.getLogger(CourseServiceImpl.class);

    @Autowired
    private CourseMapper courseMapper;

    @Override
    public List<Course> list() {
        return courseMapper.selectList(null);
    }

    @Override
    public List<Course> listByDepartmentId(Long departmentId) {
        return courseMapper.selectByDepartmentId(departmentId);
    }

    @Override
    public Course getById(Long id) {
        return courseMapper.selectById(id);
    }

    @Override
    public List<Course> listByCollegeId(Long collegeId) {
        return courseMapper.selectList(new LambdaQueryWrapper<Course>()
                .inSql(Course::getDepartmentId,
                        "SELECT id FROM department WHERE college_id = " + collegeId));
    }

    @Override
    public Course create(Course course) {
        courseMapper.insert(course);
        log.info("创建课程: ID={}, 名称={}", course.getId(), course.getCourseName());
        return course;
    }

    @Override
    public void update(Course course) {
        courseMapper.updateById(course);
        log.info("更新课程: ID={}", course.getId());
    }

    @Override
    public void delete(Long id) {
        courseMapper.deleteById(id);
        log.info("删除课程: ID={}", id);
    }
}
