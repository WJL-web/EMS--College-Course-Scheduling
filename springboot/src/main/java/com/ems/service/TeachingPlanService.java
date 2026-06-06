package com.ems.service;

import com.ems.entity.*;

import java.util.List;

public interface TeachingPlanService {
    List<TeachingPlan> list();
    List<TeachingPlan> listByCollegeId(Long collegeId);
    TeachingPlan getById(Long id);
    List<TeachingRule> getRules();
    TeachingPlan create(TeachingPlan plan);
    void publish(Long id);
    void batchPublish(List<Long> ids);
    void updateStatus(Long id, Integer status);
    List<College> listColleges();
    List<Course> listCourses(Long collegeId);
    List<Clazz> listClasses(Long collegeId);
    void configureRules(Long planId, List<String> ruleTypes, List<String> ruleValues);
    void saveRules(List<TeachingRule> rules);
}
