package com.ems.service.impl;

import com.ems.dto.AssignTeacherDTO;
import com.ems.entity.*;
import com.ems.mapper.*;
import com.ems.service.AssignmentService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class AssignmentServiceImpl implements AssignmentService {

    private static final Logger log = LoggerFactory.getLogger(AssignmentServiceImpl.class);

    @Autowired
    private TeachingApplicationMapper applicationMapper;
    @Autowired
    private TeachingTaskMapper taskMapper;
    @Autowired
    private TeacherMapper teacherMapper;
    @Autowired
    private TeachingAccidentMapper accidentMapper;
    @Autowired
    private TeachingRuleMapper ruleMapper;
    @Autowired
    private TeachingPlanMapper planMapper;
    @Autowired
    private CourseMapper courseMapper;

    @Override
    public List<String> validateRules(AssignTeacherDTO dto) {
        log.debug("开始校验教师分配规则: 申请ID={}, 教师ID={}", dto.getApplicationId(), dto.getTeacherId());
        List<String> errors = new ArrayList<>();

        TeachingApplication app = applicationMapper.selectById(dto.getApplicationId());
        if (app == null) throw new IllegalArgumentException("申请不存在");

        TeachingPlan plan = planMapper.selectById(app.getTeachingPlanId());
        if (plan == null) throw new IllegalArgumentException("教学计划不存在");

        Teacher teacher = teacherMapper.selectById(dto.getTeacherId());
        if (teacher == null) throw new IllegalArgumentException("教师不存在");

        String semester = plan.getSemester();

        int mainCourseCount = taskMapper.countMainByTeacherAndSemester(dto.getTeacherId(), semester);
        if (mainCourseCount >= 2) {
            errors.add("规则1失败：该教师本学期已有" + mainCourseCount + "门主讲课程，每学期最多主讲2门");
        }

        // 规则②: 讲师及以下(title_level <= 2)不得承担主干课程(is_core=1)主讲
        if ("主讲".equals(dto.getRoleType()) && plan.getCourseId() != null) {
            Course course = courseMapper.selectById(plan.getCourseId());
            if (course != null && course.getIsCore() != null && course.getIsCore() == 1
                    && teacher.getTitleLevel() != null && teacher.getTitleLevel() <= 2) {
                errors.add("规则②失败：讲师及以下职称不得承担主干课程主讲 (当前职称等级="
                        + teacher.getTitleLevel() + ", 课程=" + course.getCourseName() + ")");
            }
        }

        // 规则③: 中层干部每周主讲学时不超过4
        if (teacher.getIsMiddleLeader() != null && teacher.getIsMiddleLeader() == 1
                && plan.getWeeklyHours() != null && plan.getWeeklyHours() > 0) {
            List<TeachingTask> existingTasks = taskMapper.selectByTeacherAndSemester(dto.getTeacherId(), semester);
            int currentWeeklyHours = 0;
            for (TeachingTask t : existingTasks) {
                if (t.getWeeklyHours() != null) currentWeeklyHours += t.getWeeklyHours();
            }
            if (currentWeeklyHours + plan.getWeeklyHours() > 4) {
                errors.add("规则③失败：中层干部每周主讲学时不能超过4学时，当前已排" + currentWeeklyHours + "学时");
            }
        }

        int seriousAccidents = accidentMapper.countSeriousByTeacherAndSemester(dto.getTeacherId(), semester);
        if (seriousAccidents > 0) {
            errors.add("规则3失败：该教师本学期有严重教学事故，禁止分配教学任务");
        }

        if (errors.isEmpty()) {
            log.info("教师分配规则校验通过: 申请ID={}, 教师ID={}", dto.getApplicationId(), dto.getTeacherId());
        } else {
            log.warn("教师分配规则校验失败: 申请ID={}, 教师ID={}, 错误数={}",
                    dto.getApplicationId(), dto.getTeacherId(), errors.size());
        }
        return errors;
    }

    @Override
    @Transactional
    public TeachingTask assign(AssignTeacherDTO dto) {
        List<String> errors = validateRules(dto);
        if (!errors.isEmpty()) {
            throw new IllegalArgumentException("分配校验失败: " + String.join("; ", errors));
        }

        TeachingApplication app = applicationMapper.selectById(dto.getApplicationId());
        TeachingPlan plan = planMapper.selectById(app.getTeachingPlanId());

        TeachingTask task = new TeachingTask();
        task.setTeacherId(dto.getTeacherId());
        task.setCourseId(plan.getCourseId());
        task.setClassId(plan.getClassId());
        task.setSemester(plan.getSemester());
        task.setRoleType(dto.getRoleType() != null ? dto.getRoleType() : "主讲");
        task.setTotalHours(plan.getTotalHours());
        task.setWeeklyHours(plan.getWeeklyHours());
        task.setStatus(1);
        taskMapper.insert(task);

        app.setStatus(2);
        applicationMapper.updateById(app);

        log.info("教师分配成功: 任务ID={}, 教师ID={}, 课程ID={}, 班级ID={}",
                task.getId(), task.getTeacherId(), task.getCourseId(), task.getClassId());
        return task;
    }
}
