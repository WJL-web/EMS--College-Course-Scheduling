package com.ems.service.impl;

import com.ems.entity.*;
import com.ems.mapper.*;
import com.ems.service.TeachingRuleService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class TeachingRuleServiceImpl implements TeachingRuleService {

    private static final Logger log = LoggerFactory.getLogger(TeachingRuleServiceImpl.class);

    @Autowired
    private TeachingTaskMapper taskMapper;
    @Autowired
    private TeacherMapper teacherMapper;
    @Autowired
    private CourseMapper courseMapper;
    @Autowired
    private TeachingAccidentMapper accidentMapper;
    @Autowired
    private TeachingRuleMapper ruleMapper;

    @Override
    public List<String> validateAll(Long teacherId, Long courseId, String semester,
                                     String roleType, Integer weeklyHours) {
        List<String> errors = new ArrayList<>();

        Teacher teacher = teacherMapper.selectById(teacherId);
        if (teacher == null) {
            errors.add("教师不存在 (ID=" + teacherId + ")");
            return errors;
        }

        Course course = null;
        if (courseId != null) {
            course = courseMapper.selectById(courseId);
        }

        if ("主讲".equals(roleType)) {
            int mainCount = taskMapper.countMainByTeacherAndSemester(teacherId, semester);
            if (mainCount >= 2) {
                errors.add("规则①失败：该教师本学期已有 " + mainCount + " 门主讲课程，每学期最多主讲 2 门");
            }
        }

        if ("主讲".equals(roleType) && course != null
                && course.getIsCore() != null && course.getIsCore() == 1) {
            if (teacher.getTitleLevel() != null && teacher.getTitleLevel() <= 2) {
                errors.add("规则②失败：讲师及以下职称不得承担主干课程主讲 (当前职称等级="
                        + teacher.getTitleLevel() + ", 课程=" + course.getCourseName() + ")");
            }
        }

        if (teacher.getIsMiddleLeader() != null && teacher.getIsMiddleLeader() == 1
                && weeklyHours != null && weeklyHours > 0) {
            int existingHours = taskMapper.sumHoursByTeacherAndSemester(teacherId, semester);
            List<TeachingTask> tasks = taskMapper.selectByTeacherAndSemester(teacherId, semester);
            int currentWeeklyHours = 0;
            for (TeachingTask t : tasks) {
                if (t.getWeeklyHours() != null) currentWeeklyHours += t.getWeeklyHours();
            }
            if (currentWeeklyHours + weeklyHours > 4) {
                errors.add("规则③失败：中层干部每周主讲学时不能超过 4 学时，当前已排 " + currentWeeklyHours + " 学时");
            }
        }

        if ("主讲".equals(roleType)) {
            int seriousCount = accidentMapper.countSeriousByTeacherAndSemester(teacherId, semester);
            if (seriousCount > 0) {
                errors.add("规则④失败：该教师本学期有 " + seriousCount + " 条严重教学事故记录，禁止主讲");
            }
        }

        if (errors.isEmpty()) {
            log.info("教学规则全部通过: teacherId={}, courseId={}, semester={}", teacherId, courseId, semester);
        } else {
            log.warn("教学规则校验失败: teacherId={}, errors={}", teacherId, errors);
        }
        return errors;
    }

    @Override
    public List<String> validateTeacher(Long teacherId, String semester, String roleType) {
        return validateAll(teacherId, null, semester, roleType, null);
    }

    @Override
    public List<TeachingRule> getEnabledRules() {
        return ruleMapper.selectList(
                new com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper<TeachingRule>()
                        .eq(TeachingRule::getEnabled, 1));
    }

    @Override
    public boolean isTeacherBanned(Long teacherId, String semester) {
        return accidentMapper.countSeriousByTeacherAndSemester(teacherId, semester) > 0;
    }
}
