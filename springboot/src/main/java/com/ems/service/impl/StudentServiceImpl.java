package com.ems.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.ems.entity.Student;
import com.ems.mapper.StudentMapper;
import com.ems.service.StudentService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {

    private static final Logger log = LoggerFactory.getLogger(StudentServiceImpl.class);

    @Autowired
    private StudentMapper studentMapper;

    @Override
    public List<Student> list() {
        return studentMapper.selectAllWithDetails();
    }

    @Override
    public Student getById(Long id) {
        return studentMapper.selectById(id);
    }

    @Override
    public Student getByUserId(Long userId) {
        return studentMapper.selectByUserIdWithDetails(userId);
    }

    @Override
    public Student getByStudentNo(String studentNo) {
        return studentMapper.selectOne(new LambdaQueryWrapper<Student>()
                .eq(Student::getStudentNo, studentNo));
    }

    @Override
    @Transactional
    public Student create(Student student) {
        if (student.getStatus() == null) student.setStatus(1);
        studentMapper.insert(student);
        log.info("创建学生: ID={}, 学号={}", student.getId(), student.getStudentNo());
        return student;
    }

    @Override
    @Transactional
    public void update(Student student) {
        studentMapper.updateById(student);
        log.info("更新学生: ID={}", student.getId());
    }

    @Override
    @Transactional
    public void delete(Long id) {
        studentMapper.deleteById(id);
        log.info("删除学生: ID={}", id);
    }
}
