package com.ems.service.impl;

import com.ems.entity.TaskPool;
import com.ems.mapper.TaskPoolMapper;
import com.ems.service.TaskPoolService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class TaskPoolServiceImpl implements TaskPoolService {

    private static final Logger log = LoggerFactory.getLogger(TaskPoolServiceImpl.class);

    @Autowired
    private TaskPoolMapper taskPoolMapper;

    @Override
    public List<TaskPool> list() {
        return taskPoolMapper.selectAllWithDetails();
    }

    @Override
    public List<TaskPool> listPending() {
        return taskPoolMapper.selectList(
                new com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper<TaskPool>()
                        .eq(TaskPool::getStatus, 0));
    }

    @Override
    public TaskPool getById(Long id) {
        return taskPoolMapper.selectById(id);
    }

    @Override
    @Transactional
    public TaskPool create(TaskPool taskPool) {
        if (taskPool.getStatus() == null) taskPool.setStatus(0);
        taskPoolMapper.insert(taskPool);
        log.info("创建任务池条目: ID={}, 课程ID={}, 班级ID={}", taskPool.getId(), taskPool.getCourseId(), taskPool.getClassId());
        return taskPool;
    }

    @Override
    @Transactional
    public void update(TaskPool taskPool) {
        taskPoolMapper.updateById(taskPool);
        log.info("更新任务池: ID={}", taskPool.getId());
    }

    @Override
    @Transactional
    public void delete(Long id) {
        taskPoolMapper.deleteById(id);
        log.info("删除任务池条目: ID={}", id);
    }

    @Override
    @Transactional
    public void assignTeacher(Long id, Long teacherId) {
        TaskPool task = taskPoolMapper.selectById(id);
        if (task == null) throw new IllegalArgumentException("任务不存在");
        task.setAssignedTeacherId(teacherId);
        task.setStatus(1);
        taskPoolMapper.updateById(task);
        log.info("任务池分配教师: 任务ID={}, 教师ID={}", id, teacherId);
    }
}
