package com.ems.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.ems.entity.Teacher;
import com.ems.mapper.TeacherMapper;
import com.ems.service.TeacherService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TeacherServiceImpl implements TeacherService {

    private static final Logger log = LoggerFactory.getLogger(TeacherServiceImpl.class);

    @Autowired
    private TeacherMapper teacherMapper;

    @Override
    public List<Teacher> list() {
        List<Teacher> teachers = teacherMapper.selectList(null);
        teachers.forEach(t -> {
            if (t.getTeacherNo() == null) {
                t.setTeacherNo("");
            }
        });
        return teachers;
    }

    @Override
    public List<Teacher> listByCollegeId(Long collegeId) {
        return teacherMapper.selectByCollegeId(collegeId);
    }

    @Override
    public Teacher getById(Long id) {
        return teacherMapper.selectById(id);
    }

    @Override
    public Teacher getByUserId(Long userId) {
        return teacherMapper.selectOne(new LambdaQueryWrapper<Teacher>().eq(Teacher::getUserId, userId));
    }
}
