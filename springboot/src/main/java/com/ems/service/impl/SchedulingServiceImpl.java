package com.ems.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.ems.dto.PublishResultDTO;
import com.ems.dto.SchedulingResultDTO;
import com.ems.entity.*;
import com.ems.mapper.*;
import com.ems.service.SchedulingService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class SchedulingServiceImpl implements SchedulingService {

    private static final Logger log = LoggerFactory.getLogger(SchedulingServiceImpl.class);

    @Autowired
    private TeachingPlanMapper planMapper;
    @Autowired
    private TeachingTaskMapper taskMapper;
    @Autowired
    private TimeSlotMapper timeSlotMapper;
    @Autowired
    private ScheduleMapper scheduleMapper;
    @Autowired
    private TeacherMapper teacherMapper;
    @Autowired
    private TeachingApplicationMapper applicationMapper;

    @Override
    @Transactional
    public SchedulingResultDTO schedule(String inputSemester, String outputSemester) {
        SchedulingResultDTO result = new SchedulingResultDTO();
        List<String> conflicts = new ArrayList<>();
        int successCount = 0;

        List<Schedule> oldSchedules = scheduleMapper.selectBySemester(outputSemester);
        if (!oldSchedules.isEmpty()) {
            log.info("清理学期[{}]旧的排课数据: {}条", outputSemester, oldSchedules.size());
            for (Schedule s : oldSchedules) {
                scheduleMapper.deleteById(s.getId());
            }
        }

        List<TeachingPlan> allPlans = planMapper.selectAllWithNames();
        List<TeachingPlan> plans = allPlans.stream()
                .filter(p -> inputSemester.equals(p.getSemester()) && p.getStatus() != null && p.getStatus() == 4)
                .toList();

        log.info("开始执行排课: 输入学期={}, 输出学期={}, 待排课计划数={}", inputSemester, outputSemester, plans.size());
        if (plans.isEmpty()) {
            log.warn("没有待排课的教学计划");
            result.setSuccessCount(0);
            result.setConflictCount(0);
            result.setConflicts(List.of("没有待排课的教学计划（status=4），请先完成学院审核流程"));
            return result;
        }

        List<TeachingApplication> approvedApps = applicationMapper.selectList(
                new LambdaQueryWrapper<TeachingApplication>()
                        .eq(TeachingApplication::getStatus, 4));
        log.info("已审批通过的申报数: {}", approvedApps.size());

        List<TimeSlot> allTimeSlots = timeSlotMapper.selectList(null);
        log.info("可用时间片数: {}", allTimeSlots.size());

        Map<Long, List<TeachingPlan>> plansByClass = plans.stream()
                .collect(Collectors.groupingBy(TeachingPlan::getClassId));

        List<Schedule> existingSchedules = new ArrayList<>();

        for (Map.Entry<Long, List<TeachingPlan>> entry : plansByClass.entrySet()) {
            Long classId = entry.getKey();
            List<TeachingPlan> classPlans = entry.getValue();

            for (TeachingPlan plan : classPlans) {
                TeachingApplication app = approvedApps.stream()
                        .filter(a -> a.getTeachingPlanId().equals(plan.getId()))
                        .findFirst().orElse(null);

                if (app == null) {
                    log.warn("排课跳过: 课程[{}]尚未有学院审核通过的教师申报", plan.getCourseName());
                    conflicts.add("课程[" + plan.getCourseName() + "]班级[" + plan.getClassName()
                            + "]缺少学院审核通过的教师申报");
                    continue;
                }

                Long teacherId = app.getTeacherId();
                int weeklyHours = plan.getWeeklyHours() != null ? plan.getWeeklyHours() : 2;

                List<Long> assignedSlots = new ArrayList<>();
                boolean scheduled = findSlots(classId, teacherId, weeklyHours, existingSchedules,
                        allTimeSlots, assignedSlots, outputSemester);

                if (scheduled) {
                    log.info("课程[{}]排课成功, 教师ID={}, 分配了{}个时段, 输出学期={}",
                            plan.getCourseName(), teacherId, assignedSlots.size(), outputSemester);
                    for (Long slotId : assignedSlots) {
                        Schedule schedule = new Schedule();
                        schedule.setSemester(outputSemester);
                        schedule.setClassId(classId);
                        schedule.setCourseId(plan.getCourseId());
                        schedule.setTeacherId(teacherId);
                        schedule.setTimeSlotId(slotId);
                        scheduleMapper.insert(schedule);
                        existingSchedules.add(schedule);
                    }
                    successCount++;
                } else {
                    log.warn("排课冲突: 课程[{}]班级[{}]找不到空闲时段",
                            plan.getCourseName(), plan.getClassName());
                    conflicts.add("课程[" + plan.getCourseName() + "]班级[" + plan.getClassName()
                            + "]找不到空闲时段");
                }
            }
        }

        if (!plans.isEmpty()) {
            for (TeachingPlan plan : plans) {
                plan.setStatus(5);
                planMapper.updateById(plan);
            }
        }

        log.info("排课完成: 输入学期={}, 输出学期={}, 成功={}, 冲突={}", inputSemester, outputSemester, successCount, conflicts.size());

        result.setSuccessCount(successCount);
        result.setConflictCount(conflicts.size());
        result.setConflicts(conflicts);

        return result;
    }

    @Override
    @Transactional
    public PublishResultDTO publishTasks(String inputSemester, String outputSemester) {
        log.info("发布教学任务: 输入学期={}, 输出学期={}", inputSemester, outputSemester);

        List<TeachingPlan> plans = planMapper.selectAllWithNames().stream()
                .filter(p -> inputSemester.equals(p.getSemester()) && p.getStatus() != null && p.getStatus() == 5)
                .collect(Collectors.toList());

        List<TeachingApplication> approvedApps = applicationMapper.selectList(
                new LambdaQueryWrapper<TeachingApplication>()
                        .eq(TeachingApplication::getStatus, 4));

        List<String> details = new ArrayList<>();
        int createdCount = 0;

        for (TeachingPlan plan : plans) {
            TeachingApplication app = approvedApps.stream()
                    .filter(a -> a.getTeachingPlanId().equals(plan.getId()))
                    .findFirst().orElse(null);
            if (app == null) continue;

            List<TeachingTask> existing = taskMapper.selectList(
                    new LambdaQueryWrapper<TeachingTask>()
                            .eq(TeachingTask::getTeacherId, app.getTeacherId())
                            .eq(TeachingTask::getCourseId, plan.getCourseId())
                            .eq(TeachingTask::getClassId, plan.getClassId())
                            .eq(TeachingTask::getSemester, outputSemester));

            if (existing.isEmpty()) {
                TeachingTask task = new TeachingTask();
                task.setTeacherId(app.getTeacherId());
                task.setCourseId(plan.getCourseId());
                task.setClassId(plan.getClassId());
                task.setSemester(outputSemester);
                task.setRoleType("主讲");
                task.setTotalHours(plan.getTotalHours());
                task.setWeeklyHours(plan.getWeeklyHours());
                task.setStatus(2);
                taskMapper.insert(task);
                createdCount++;
                details.add("教师ID=" + app.getTeacherId() + " " + plan.getCourseName()
                        + " → " + plan.getClassName() + " [输出学期=" + outputSemester + "]");
            }
        }

        return new PublishResultDTO(createdCount, details);
    }

    private boolean findSlots(Long classId, Long teacherId, int weeklyHours,
                              List<Schedule> existingSchedules, List<TimeSlot> allTimeSlots,
                              List<Long> assignedSlots, String semester) {
        Set<Long> classOccupied = existingSchedules.stream()
                .filter(s -> s.getClassId().equals(classId))
                .map(Schedule::getTimeSlotId)
                .collect(Collectors.toSet());

        Set<Long> teacherOccupied = existingSchedules.stream()
                .filter(s -> s.getTeacherId().equals(teacherId))
                .map(Schedule::getTimeSlotId)
                .collect(Collectors.toSet());

        List<TimeSlot> available = allTimeSlots.stream()
                .filter(ts -> !classOccupied.contains(ts.getId())
                        && !teacherOccupied.contains(ts.getId()))
                .collect(Collectors.toList());

        if (available.isEmpty()) {
            return false;
        }

        Collections.shuffle(available, new Random());

        Map<Integer, List<TimeSlot>> byWeekday = available.stream()
                .collect(Collectors.groupingBy(TimeSlot::getWeekday));

        int needed = Math.min(weeklyHours, 5);

        for (Map.Entry<Integer, List<TimeSlot>> wdEntry : byWeekday.entrySet()) {
            List<TimeSlot> daySlots = wdEntry.getValue();
            daySlots.sort(Comparator.comparingInt(TimeSlot::getSectionNo));

            for (int i = 0; i <= daySlots.size() - Math.min(needed, 2); i++) {
                boolean consecutive = true;
                for (int j = 1; j < Math.min(needed, 2); j++) {
                    if (daySlots.get(i + j).getSectionNo() != daySlots.get(i + j - 1).getSectionNo() + 1) {
                        consecutive = false;
                        break;
                    }
                }
                if (consecutive) {
                    int slotsToTake = Math.min(needed, 2);
                    for (int j = 0; j < slotsToTake; j++) {
                        assignedSlots.add(daySlots.get(i + j).getId());
                    }
                    if (needed > 2) {
                        for (int j = 0; j < daySlots.size(); j++) {
                            if (assignedSlots.size() >= needed) break;
                            Long slotId = daySlots.get(j).getId();
                            if (!assignedSlots.contains(slotId)) {
                                assignedSlots.add(slotId);
                            }
                        }
                    }
                    return !assignedSlots.isEmpty();
                }
            }
        }

        for (Map.Entry<Integer, List<TimeSlot>> wdEntry : byWeekday.entrySet()) {
            if (assignedSlots.size() >= needed) break;
            List<TimeSlot> daySlots = wdEntry.getValue();
            daySlots.sort(Comparator.comparingInt(TimeSlot::getSectionNo));
            for (TimeSlot slot : daySlots) {
                if (assignedSlots.size() >= needed) break;
                if (!assignedSlots.contains(slot.getId())) {
                    assignedSlots.add(slot.getId());
                }
            }
        }

        if (assignedSlots.size() < needed) {
            for (TimeSlot slot : available) {
                if (assignedSlots.size() >= needed) break;
                if (!assignedSlots.contains(slot.getId())) {
                    assignedSlots.add(slot.getId());
                }
            }
        }

        return !assignedSlots.isEmpty();
    }
}
