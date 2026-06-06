package com.ems.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.ems.entity.*;
import com.ems.mapper.TeachingPlanMapper;
import com.ems.mapper.TeachingRuleMapper;
import com.ems.service.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class TeachingPlanServiceImpl implements TeachingPlanService {

    private static final Logger log = LoggerFactory.getLogger(TeachingPlanServiceImpl.class);

    @Autowired
    private TeachingPlanMapper teachingPlanMapper;
    @Autowired
    private TeachingRuleMapper teachingRuleMapper;
    @Autowired
    private CollegeService collegeService;
    @Autowired
    private CourseService courseService;
    @Autowired
    private ClazzService clazzService;

    @Override
    public List<TeachingPlan> list() {
        return teachingPlanMapper.selectAllWithNames();
    }

    @Override
    public List<TeachingPlan> listByCollegeId(Long collegeId) {
        return teachingPlanMapper.selectByCollegeId(collegeId);
    }

    @Override
    public TeachingPlan getById(Long id) {
        return teachingPlanMapper.selectByIdWithNames(id);
    }

    @Override
    public List<TeachingRule> getRules() {
        return teachingRuleMapper.selectList(null);
    }

    @Override
    @Transactional
    public TeachingPlan create(TeachingPlan plan) {
        if (plan.getStatus() == null) plan.setStatus(0);
        teachingPlanMapper.insert(plan);
        log.info("创建教学计划成功: ID={}, 课程ID={}, 班级ID={}", plan.getId(), plan.getCourseId(), plan.getClassId());
        return plan;
    }

    @Override
    @Transactional
    public void publish(Long id) {
        TeachingPlan plan = teachingPlanMapper.selectById(id);
        if (plan == null) throw new IllegalArgumentException("计划不存在");
        plan.setStatus(1);
        teachingPlanMapper.updateById(plan);
        log.info("发布教学计划: ID={}, 状态→待学院配置", id);
    }

    @Override
    @Transactional
    public void batchPublish(List<Long> ids) {
        log.info("批量发布教学计划: 共{}个", ids.size());
        for (Long id : ids) {
            publish(id);
        }
    }

    @Override
    @Transactional
    public void updateStatus(Long id, Integer status) {
        TeachingPlan plan = teachingPlanMapper.selectById(id);
        if (plan == null) throw new IllegalArgumentException("计划不存在");
        plan.setStatus(status);
        teachingPlanMapper.updateById(plan);
    }

    @Override
    public List<College> listColleges() {
        return collegeService.list();
    }

    @Override
    @Transactional
    public void saveRules(List<TeachingRule> rules) {
        teachingRuleMapper.delete(null);
        for (TeachingRule rule : rules) {
            if (rule.getId() == null) {
                teachingRuleMapper.insert(rule);
            } else {
                teachingRuleMapper.updateById(rule);
            }
        }
        log.info("全局规则已更新: {} 条", rules.size());
    }

    @Override
    public List<Course> listCourses(Long collegeId) {
        return courseService.listByCollegeId(collegeId);
    }

    @Override
    public List<Clazz> listClasses(Long collegeId) {
        return clazzService.listByCollegeId(collegeId);
    }

    @Override
    @Transactional
    public void configureRules(Long planId, List<String> ruleTypes, List<String> ruleValues) {
        TeachingPlan plan = teachingPlanMapper.selectById(planId);
        if (plan == null) throw new IllegalArgumentException("计划不存在");
        if (plan.getStatus() != 1) throw new IllegalArgumentException("当前状态不允许配置限制");

        teachingRuleMapper.delete(new LambdaQueryWrapper<TeachingRule>()
                .eq(TeachingRule::getRuleName, "PLAN_" + planId));

        if (ruleTypes != null && ruleValues != null) {
            for (int i = 0; i < ruleTypes.size(); i++) {
                TeachingRule rule = new TeachingRule();
                rule.setRuleName("PLAN_" + planId);
                rule.setRuleType(ruleTypes.get(i));
                rule.setRuleValue(ruleValues.get(i));
                rule.setEnabled(1);
                teachingRuleMapper.insert(rule);
            }
        }

        plan.setStatus(2);
        teachingPlanMapper.updateById(plan);
        log.info("教学规则配置完成: 计划ID={}, 规则数量={}, 状态→待教研室协调", planId,
                ruleTypes != null ? ruleTypes.size() : 0);
    }
}
