package com.ems.service.impl;

import com.ems.entity.Notice;
import com.ems.mapper.NoticeMapper;
import com.ems.service.NoticeService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class NoticeServiceImpl implements NoticeService {

    private static final Logger log = LoggerFactory.getLogger(NoticeServiceImpl.class);

    @Autowired
    private NoticeMapper noticeMapper;

    @Override
    public List<Notice> list() {
        return noticeMapper.selectAllWithPublisher();
    }

    @Override
    public List<Notice> listByTargetRole(String role) {
        return noticeMapper.selectByTargetRole(role);
    }

    @Override
    public Notice getById(Long id) {
        return noticeMapper.selectById(id);
    }

    @Override
    @Transactional
    public Notice create(Notice notice, Long publisherId) {
        notice.setPublisherId(publisherId);
        notice.setPublishTime(LocalDateTime.now());
        notice.setCreateTime(LocalDateTime.now());
        noticeMapper.insert(notice);
        log.info("发布公告: ID={}, 标题={}", notice.getId(), notice.getTitle());
        return notice;
    }

    @Override
    @Transactional
    public void update(Notice notice) {
        noticeMapper.updateById(notice);
        log.info("更新公告: ID={}", notice.getId());
    }

    @Override
    @Transactional
    public void delete(Long id) {
        noticeMapper.deleteById(id);
        log.info("删除公告: ID={}", id);
    }
}
