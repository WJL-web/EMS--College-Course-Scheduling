package com.ems.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.ems.entity.RoomPlan;
import com.ems.mapper.RoomPlanMapper;
import com.ems.service.RoomPlanService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class RoomPlanServiceImpl implements RoomPlanService {

    private static final Logger log = LoggerFactory.getLogger(RoomPlanServiceImpl.class);

    @Autowired
    private RoomPlanMapper roomPlanMapper;

    @Override
    public List<RoomPlan> list() {
        return roomPlanMapper.selectList(null);
    }

    @Override
    public List<RoomPlan> listAvailable() {
        return roomPlanMapper.selectList(new LambdaQueryWrapper<RoomPlan>()
                .eq(RoomPlan::getStatus, 0));
    }

    @Override
    public RoomPlan getById(Long id) {
        return roomPlanMapper.selectById(id);
    }

    @Override
    @Transactional
    public RoomPlan create(RoomPlan roomPlan) {
        if (roomPlan.getStatus() == null) roomPlan.setStatus(0);
        roomPlanMapper.insert(roomPlan);
        log.info("创建教室安排: ID={}, 教室={}", roomPlan.getId(), roomPlan.getRoomName());
        return roomPlan;
    }

    @Override
    @Transactional
    public void update(RoomPlan roomPlan) {
        roomPlanMapper.updateById(roomPlan);
        log.info("更新教室安排: ID={}", roomPlan.getId());
    }

    @Override
    @Transactional
    public void delete(Long id) {
        roomPlanMapper.deleteById(id);
        log.info("删除教室安排: ID={}", id);
    }

    @Override
    @Transactional
    public void occupy(Long id, Long courseId, Long classId, Integer weekday, Integer sectionNo) {
        RoomPlan room = roomPlanMapper.selectById(id);
        if (room == null) throw new IllegalArgumentException("教室不存在");
        room.setStatus(1);
        room.setCourseId(courseId);
        room.setClassId(classId);
        room.setWeekday(weekday);
        room.setSectionNo(sectionNo);
        roomPlanMapper.updateById(room);
        log.info("占用教室: ID={}, 课程ID={}", id, courseId);
    }

    @Override
    @Transactional
    public void release(Long id) {
        RoomPlan room = roomPlanMapper.selectById(id);
        if (room == null) throw new IllegalArgumentException("教室不存在");
        room.setStatus(0);
        room.setCourseId(null);
        room.setClassId(null);
        room.setWeekday(null);
        room.setSectionNo(null);
        roomPlanMapper.updateById(room);
        log.info("释放教室: ID={}", id);
    }
}
