package com.ems.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ems.entity.Notice;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface NoticeMapper extends BaseMapper<Notice> {

    @Select("SELECT n.*, u.real_name as publisher_name " +
            "FROM notice n " +
            "LEFT JOIN sys_user u ON n.publisher_id = u.id " +
            "ORDER BY n.publish_time DESC")
    List<Notice> selectAllWithPublisher();

    @Select("SELECT n.*, u.real_name as publisher_name " +
            "FROM notice n " +
            "LEFT JOIN sys_user u ON n.publisher_id = u.id " +
            "WHERE n.target_role IN ('ALL', #{role}) " +
            "ORDER BY n.publish_time DESC")
    List<Notice> selectByTargetRole(String role);
}
