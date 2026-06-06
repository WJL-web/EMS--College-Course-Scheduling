package com.ems.service.impl;

import com.ems.entity.ExamPlan;
import com.ems.mapper.ExamPlanMapper;
import com.ems.service.ExamPlanService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ExamPlanServiceImpl implements ExamPlanService {

    private static final Logger log = LoggerFactory.getLogger(ExamPlanServiceImpl.class);

    @Autowired
    private ExamPlanMapper examPlanMapper;

    @Override
    public List<ExamPlan> list() {
        return examPlanMapper.selectAllWithDetails();
    }

    @Override
    public List<ExamPlan> listByClassId(Long classId) {
        return examPlanMapper.selectByClassId(classId);
    }

    @Override
    public ExamPlan getById(Long id) {
        return examPlanMapper.selectById(id);
    }

    @Override
    @Transactional
    public ExamPlan create(ExamPlan examPlan) {
        if (examPlan.getStatus() == null) examPlan.setStatus(0);
        examPlanMapper.insert(examPlan);
        log.info("创建考试安排: ID={}, 课程ID={}, 班级ID={}", examPlan.getId(), examPlan.getCourseId(), examPlan.getClassId());
        return examPlan;
    }

    @Override
    @Transactional
    public void update(ExamPlan examPlan) {
        examPlanMapper.updateById(examPlan);
        log.info("更新考试安排: ID={}", examPlan.getId());
    }

    @Override
    @Transactional
    public void delete(Long id) {
        examPlanMapper.deleteById(id);
        log.info("删除考试安排: ID={}", id);
    }

    @Override
    @Transactional
    public void publish(Long id) {
        ExamPlan plan = examPlanMapper.selectById(id);
        if (plan == null) throw new IllegalArgumentException("考试安排不存在");
        plan.setStatus(1);
        examPlanMapper.updateById(plan);
        log.info("发布考试安排: ID={}", id);
    }
}
