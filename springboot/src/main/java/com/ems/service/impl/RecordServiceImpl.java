package com.ems.service.impl;

import com.ems.entity.ApprovalRecord;
import com.ems.entity.Schedule;
import com.ems.entity.TeachingTask;
import com.ems.mapper.ApprovalRecordMapper;
import com.ems.mapper.ScheduleMapper;
import com.ems.mapper.TeachingPlanMapper;
import com.ems.mapper.TeachingTaskMapper;
import com.ems.service.RecordService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RecordServiceImpl implements RecordService {

    private static final Logger log = LoggerFactory.getLogger(RecordServiceImpl.class);

    @Autowired
    private TeachingTaskMapper taskMapper;
    @Autowired
    private ScheduleMapper scheduleMapper;
    @Autowired
    private ApprovalRecordMapper approvalRecordMapper;
    @Autowired
    private TeachingPlanMapper planMapper;

    @Override
    public List<TeachingTask> getTeacherTasks(Long teacherId, String semester) {
        return taskMapper.selectByTeacherAndSemester(teacherId, semester);
    }

    @Override
    public List<Schedule> getClassSchedules(Long classId, String semester) {
        return scheduleMapper.selectByClassAndSemester(classId, semester);
    }

    @Override
    public List<Schedule> getTeacherSchedules(Long teacherId, String semester) {
        return scheduleMapper.selectByTeacherAndSemester(teacherId, semester);
    }

    @Override
    public List<TeachingTask> getAllTasks() {
        return taskMapper.selectAllWithNames();
    }

    @Override
    public List<Schedule> getAllSchedules(String semester) {
        return scheduleMapper.selectBySemester(semester);
    }

    @Override
    public List<String> getAllSemesters() {
        return planMapper.selectAllWithNames().stream()
                .map(com.ems.entity.TeachingPlan::getSemester)
                .distinct()
                .sorted()
                .toList();
    }
}
