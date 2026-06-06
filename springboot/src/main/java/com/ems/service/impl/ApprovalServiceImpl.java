package com.ems.service.impl;

import com.ems.dto.ApprovalDTO;
import com.ems.entity.*;
import com.ems.mapper.*;
import com.ems.service.ApprovalService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ApprovalServiceImpl implements ApprovalService {

    private static final Logger log = LoggerFactory.getLogger(ApprovalServiceImpl.class);

    @Autowired
    private TeachingApplicationMapper applicationMapper;
    @Autowired
    private ApprovalRecordMapper approvalRecordMapper;
    @Autowired
    private TeachingPlanMapper planMapper;
    @Autowired
    private TeachingTaskMapper taskMapper;

    @Override
    @Transactional
    public void approve(ApprovalDTO dto, Long approverId, String approverRole) {
        TeachingApplication app = applicationMapper.selectById(dto.getApplicationId());
        if (app == null) throw new IllegalArgumentException("申请不存在");

        if (dto.getApproved()) {
            if ("教研室主任".equals(approverRole)) {
                app.setStatus(2);
                log.info("教研室主任[{}]通过申请[ID={}]", approverId, dto.getApplicationId());
            } else if ("学院管理员".equals(approverRole)) {
                app.setStatus(4);
                log.info("学院管理员[{}]通过申请[ID={}]", approverId, dto.getApplicationId());

                TeachingPlan plan = planMapper.selectById(app.getTeachingPlanId());
                if (plan != null) {
                    List<TeachingTask> existingTasks = taskMapper.selectList(
                            new com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper<TeachingTask>()
                                    .eq(TeachingTask::getTeacherId, app.getTeacherId())
                                    .eq(TeachingTask::getCourseId, plan.getCourseId())
                                    .eq(TeachingTask::getClassId, plan.getClassId())
                                    .eq(TeachingTask::getSemester, plan.getSemester()));
                    if (existingTasks.isEmpty()) {
                        TeachingTask task = new TeachingTask();
                        task.setTeacherId(app.getTeacherId());
                        task.setCourseId(plan.getCourseId());
                        task.setClassId(plan.getClassId());
                        task.setSemester(plan.getSemester());
                        task.setRoleType("主讲");
                        task.setTotalHours(plan.getTotalHours());
                        task.setWeeklyHours(plan.getWeeklyHours());
                        task.setStatus(1);
                        taskMapper.insert(task);
                        log.info("学院审核通过，自动创建教学任务[ID={}]: 教师ID={}, 课程ID={}",
                                task.getId(), app.getTeacherId(), plan.getCourseId());
                    }

                    List<TeachingApplication> apps = applicationMapper.selectList(
                            new com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper<TeachingApplication>()
                                    .eq(TeachingApplication::getTeachingPlanId, plan.getId()));
                    boolean allDone = apps.stream().allMatch(a -> a.getStatus() == 4 || a.getStatus() == 5);
                    boolean anyApproved = apps.stream().anyMatch(a -> a.getStatus() == 4);
                    if (allDone && anyApproved) {
                        plan.setStatus(4);
                        planMapper.updateById(plan);
                        log.info("教学计划[ID={}]全部申报已审核完成，状态更新为待排课", plan.getId());
                    } else {
                        plan.setStatus(3);
                        planMapper.updateById(plan);
                    }
                }
            }
        } else {
            if ("教研室主任".equals(approverRole)) {
                app.setStatus(3);
                log.info("教研室主任[{}]驳回申请[ID={}], 备注={}", approverId, dto.getApplicationId(), dto.getComment());
            } else if ("学院管理员".equals(approverRole)) {
                app.setStatus(5);
                log.info("学院管理员[{}]驳回申请[ID={}], 备注={}", approverId, dto.getApplicationId(), dto.getComment());
            }
        }
        applicationMapper.updateById(app);

        ApprovalRecord record = new ApprovalRecord();
        record.setApplicationId(dto.getApplicationId());
        record.setApproverId(approverId);
        record.setApproverRole(approverRole);
        record.setAction(dto.getApproved() ? "通过" : "驳回");
        record.setComment(dto.getComment());
        record.setCreateTime(LocalDateTime.now());
        approvalRecordMapper.insert(record);
    }

    @Override
    public List<ApprovalRecord> getRecordsByApplicationId(Long applicationId) {
        return approvalRecordMapper.selectByApplicationId(applicationId);
    }
}
