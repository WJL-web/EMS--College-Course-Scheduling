package com.ems.service;

import com.ems.entity.TeachingRule;

import java.util.List;

public interface TeachingRuleService {
    List<String> validateAll(Long teacherId, Long courseId, String semester, String roleType, Integer weeklyHours);
    List<String> validateTeacher(Long teacherId, String semester, String roleType);
    List<TeachingRule> getEnabledRules();
    boolean isTeacherBanned(Long teacherId, String semester);
}
